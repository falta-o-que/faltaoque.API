package com.tcc.faltaoque.service;

import com.tcc.faltaoque.dto.request.PantryProductRequest;
import com.tcc.faltaoque.dto.response.PantryProductDeleteResponse;
import com.tcc.faltaoque.dto.response.PantryProductResponse;
import com.tcc.faltaoque.entity.Category;
import com.tcc.faltaoque.entity.PantryProduct;
import com.tcc.faltaoque.entity.Purchase;
import com.tcc.faltaoque.exception.*;
import com.tcc.faltaoque.mapper.PantryProductMapper;
import com.tcc.faltaoque.repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class PantryProductService {

    private final PantryProductRepository pantryProductRepository;
    private final PurchaseRepository purchaseRepository;
    private final CategoryRepository categoryRepository;
    private final PurchaseService purchaseService;

    //Adicionar produtos
    @Transactional
    public PantryProductResponse addProduct(
            String userEmail, PantryProductRequest pantryProductRequest
    ) {
        Purchase purchase = purchaseRepository
                .findByUserEmailAndId(
                        userEmail, pantryProductRequest.purchase())
                .orElseThrow(() -> new PurchaseNotFoundException(pantryProductRequest.purchase()
                ));

        Category category = categoryRepository.findById(pantryProductRequest.category())
                .orElseThrow(() -> new CategoryNotFoundException(pantryProductRequest.category())
                );

        PantryProduct pantryProduct = PantryProductMapper.toEntity(pantryProductRequest, purchase, category);

        PantryProduct savedProduct = pantryProductRepository.save(pantryProduct);

        purchaseService.updatePurchaseTotals(savedProduct.getPurchase().getId());

        return PantryProductMapper.toResponse(
                savedProduct,
                savedProduct.getPurchase(),
                savedProduct.getCategory()
        );
    }


    //Editar produto
    @Transactional
    public PantryProductResponse productUpdate(
            String userEmail,
            String id,
            PantryProductRequest pantryProductRequest
    ) {
        PantryProduct product = pantryProductRepository
                .findByUserEmailAndProductId(userEmail, id)
                .orElseThrow(() -> new PantryProductNotFoundException(id));

        String oldPurchaseId = product.getPurchase().getId();

        Purchase purchase = purchaseRepository
                .findByUserEmailAndId(
                        userEmail,
                        pantryProductRequest.purchase()
                )
                .orElseThrow(() -> new PurchaseNotFoundException(
                        pantryProductRequest.purchase()
                ));

        Category category = categoryRepository.findById(
                pantryProductRequest.category()
        ).orElseThrow(() -> new CategoryNotFoundException(
                pantryProductRequest.category()
        ));

        PantryProductMapper.updateEntity(product, pantryProductRequest);

        product.setPurchase(purchase);
        product.setCategory(category);

        pantryProductRepository.save(product);

        purchaseService.updatePurchaseTotals(oldPurchaseId);

        if (!oldPurchaseId.equals(purchase.getId())) {
            purchaseService.updatePurchaseTotals(purchase.getId());
        }

        return PantryProductMapper.toResponse(product, purchase, category);
    }

    //Deletar produto
    @Transactional
    public PantryProductDeleteResponse deletePurchaseProduct(String userEmail, String productId) {
        PantryProduct product = pantryProductRepository
                .findByUserEmailAndProductId(userEmail, productId)
                .orElseThrow(() -> new PantryProductNotFoundException(productId));

        product.setDeleted(true);

        pantryProductRepository.save(product);

        purchaseService.updatePurchaseTotals(product.getPurchase().getId());

        return PantryProductMapper.pantryProductDeleteResponse(product);
    }

    //Achar produto por id
    public PantryProductResponse findProductById(
            String userEmail,
            String id
    ) {
        PantryProduct product = pantryProductRepository
                .findByUserEmailAndProductId(userEmail, id)
                .orElseThrow(() -> new PantryProductNotFoundException(id));

        return PantryProductMapper.toResponse(
                product,
                product.getPurchase(),
                product.getCategory()
        );
    }

    //Listar todos os produtos
    public List<PantryProductResponse> listAllProducts(
            String userEmail,
            String purchaseId
    ) {
        Purchase purchase = purchaseRepository
                .findByUserEmailAndId(userEmail, purchaseId)
                .orElseThrow(() -> new PurchaseNotFoundException(purchaseId));

        List<PantryProduct> products =
                pantryProductRepository.findByPurchaseId(purchase.getId());

        return products.stream()
                .map(pantryProduct -> PantryProductMapper.toResponse(
                        pantryProduct,
                        pantryProduct.getPurchase(),
                        pantryProduct.getCategory()
                ))
                .toList();
    }

    //Listar produtos por categoria
    public List<PantryProductResponse> listProductsByPurchaseAndCategory(String userEmail, String purchaseId, int categoryId) {
        Purchase purchase = purchaseRepository
                .findByUserEmailAndId(userEmail, purchaseId)
                .orElseThrow(() -> new PurchaseNotFoundException(purchaseId));

        categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException(categoryId));

        List<PantryProduct> products =
                pantryProductRepository.findByPurchaseIdAndCategoryId(
                        purchase.getId(),
                        categoryId
                );

        if (products.isEmpty()) {
            throw new ProductCategoryNotFoundException(categoryId);
        }

        return products.stream()
                .map(pantryProduct -> PantryProductMapper.toResponse(
                        pantryProduct,
                        pantryProduct.getPurchase(),
                        pantryProduct.getCategory()
                ))
                .toList();
    }

    //Filtar produtos por nome
    public List<PantryProductResponse> filterByName(String userEmail, String purchaseId, String name) {
        Purchase purchase = purchaseRepository
                .findByUserEmailAndId(userEmail, purchaseId)
                .orElseThrow(() -> new PurchaseNotFoundException(purchaseId));

        List<PantryProduct> products =
                pantryProductRepository.findByPurchaseIdAndName(
                        purchase.getId(),
                        name
                );

        if (products.isEmpty()) {
            throw new ProductNameNotFoundException(name);
        }

        return products.stream()
                .map(product -> PantryProductMapper.toResponse(
                        product,
                        product.getPurchase(),
                        product.getCategory()
                ))
                .toList();
    }

}
