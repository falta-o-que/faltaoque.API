package com.tcc.faltaoque.service;

import com.tcc.faltaoque.dto.request.PurchaseRequest;
import com.tcc.faltaoque.dto.response.PantryProductResponse;
import com.tcc.faltaoque.dto.response.PurchaseResponse;
import com.tcc.faltaoque.entity.Location;
import com.tcc.faltaoque.entity.Pantry;
import com.tcc.faltaoque.entity.PantryProduct;
import com.tcc.faltaoque.entity.Purchase;
import com.tcc.faltaoque.exception.*;
import com.tcc.faltaoque.mapper.PantryProductMapper;
import com.tcc.faltaoque.mapper.PurchaseMapper;
import com.tcc.faltaoque.repository.LocationRepository;
import com.tcc.faltaoque.repository.PantryProductRepository;
import com.tcc.faltaoque.repository.PantryRepository;
import com.tcc.faltaoque.repository.PurchaseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class PurchaseService {

    private final PurchaseRepository purchaseRepository;
    private final LocationRepository locationRepository;
    private final PantryRepository pantryRepository;
    private final PantryProductRepository pantryProductRepository;


    //Função para atualizar totalPrice e totalProducts
    public void updatePurchaseTotals(String purchaseId) {
        Purchase purchase = purchaseRepository.findById(purchaseId)
                .orElseThrow(() -> new PurchaseNotFoundException(purchaseId));

        List<PantryProduct> products = pantryProductRepository.findByPurchaseId(purchaseId);

        BigDecimal totalPrice = products.stream()
                .map(product -> product.getPrice().multiply(
                        BigDecimal.valueOf(product.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int totalProducts = products.stream()
                .mapToInt(PantryProduct::getQuantity)
                .sum();

        purchase.setTotalPrice(totalPrice);
        purchase.setTotalProducts(totalProducts);

        purchaseRepository.save(purchase);
    }

    //Criar nova compra
    @Transactional
    public PurchaseResponse createPurchase(String userEmail, PurchaseRequest purchaseRequest) {
        String qrCodeId = purchaseRequest.qrCodeId();

        if (qrCodeId != null && purchaseRepository.findByQrCodeId(qrCodeId).isPresent()) {
            throw new AlreadyExistingPurchaseException(qrCodeId);
        }

        Pantry pantry = pantryRepository.findById(purchaseRequest.pantryId())
                .orElseThrow(() -> new PantryNotFoundException(purchaseRequest.pantryId()));

        if (purchaseRequest.location() != null) {
            Location location = locationRepository.findById(purchaseRequest.location())
                .orElseThrow(() -> new LocationNotFoundException(purchaseRequest.location()));

            Purchase purchase = PurchaseMapper.toEntity(purchaseRequest, location, pantry);
            Purchase savedPurchase = purchaseRepository.save(purchase);

            return PurchaseMapper.toResponse(
                savedPurchase, savedPurchase.getLocation(), savedPurchase.getPantry());
        } else {
            Purchase purchase = PurchaseMapper.toEntity(purchaseRequest, null, pantry);
            Purchase savedPurchase = purchaseRepository.save(purchase);

            return PurchaseMapper.toResponse(
                savedPurchase, savedPurchase.getLocation(), savedPurchase.getPantry());
        }
    }

    //Editar compra
    @Transactional
    public PurchaseResponse purchaseUpdate(String userEmail, String id, PurchaseRequest purchaseRequest) {
        Purchase purchase = purchaseRepository.findByUserEmailAndId(userEmail, id)
                .orElseThrow(() -> new PurchaseNotFoundException(id));

        Location location = locationRepository.findById(purchaseRequest.location())
                .orElseThrow(() -> new LocationNotFoundException(purchaseRequest.location()));

        Pantry pantry = pantryRepository.findById(purchaseRequest.pantryId())
                .orElseThrow(() -> new PantryNotFoundException(purchaseRequest.pantryId()));

        PurchaseMapper.updateEntity(purchase, purchaseRequest);

        purchase.setLocation(location);
        purchase.setPantry(pantry);

        purchaseRepository.save(purchase);

        return PurchaseMapper.toResponse(purchase, location, pantry);
    }

    //Deletar compra
    public void deleteById(String userEmail, String id) {
        Purchase purchase = purchaseRepository.findByUserEmailAndId(userEmail, id)
                .orElseThrow(() -> new PurchaseNotFoundException(id));

        purchaseRepository.delete(purchase);
    }

    //Listar compra por id
    public PurchaseResponse findById(String userEmail, String id) {
        Purchase purchase = purchaseRepository.findByUserEmailAndId(userEmail, id)
                .orElseThrow(() -> new PurchaseNotFoundException(id));

        return PurchaseMapper.toResponse(
                purchase,
                purchase.getLocation(),
                purchase.getPantry()
        );
    }

    //Listar todas as compras
    public List<PurchaseResponse> listAllPurchases(String userEmail) {
        return purchaseRepository.findAllByUserEmail(userEmail)
                .stream()
                .map(purchase -> PurchaseMapper.toResponse(
                        purchase,
                        purchase.getLocation(),
                        purchase.getPantry()
                ))
                .toList();
    }

    //Listar compras por despensa
    public List<PurchaseResponse> listPurchasesByPantry(String userEmail, String pantryId) {
        return purchaseRepository.findAllByUserEmailAndPantryId(userEmail, pantryId)
                .stream()
                .map(purchase -> PurchaseMapper.toResponse(
                        purchase,
                        purchase.getLocation(),
                        purchase.getPantry()
                ))
                .toList();
    }

    public List<PantryProductResponse> listProductsByPurchase(String userEmail, String purchaseId) {
        Purchase purchase = purchaseRepository.findByUserEmailAndId(userEmail, purchaseId)
                .orElseThrow(() -> new PurchaseNotFoundException(purchaseId));

        return pantryProductRepository.findByPurchaseId(purchase.getId())
                .stream()
                .map(product -> PantryProductMapper.toResponse(
                        product,
                        product.getPurchase(),
                        product.getCategory()
                ))
                .toList();
    }

}
