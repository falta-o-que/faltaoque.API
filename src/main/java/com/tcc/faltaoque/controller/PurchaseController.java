package com.tcc.faltaoque.controller;

import com.tcc.faltaoque.dto.request.PurchaseRequest;
import com.tcc.faltaoque.dto.response.PantryProductResponse;
import com.tcc.faltaoque.dto.response.PurchaseResponse;
import com.tcc.faltaoque.service.PurchaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchases")
@RequiredArgsConstructor
@Tag(
        name = "Purchase",
        description = "Criar, editar, listar e excluir compras de uma despensa.")
@SecurityRequirement(name = "bearer-key")
public class PurchaseController {

    private final PurchaseService purchaseService;

    @Operation(summary = "Criar nova compra")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PostMapping
    public ResponseEntity<PurchaseResponse> createPurchase(Authentication authentication, @Valid @RequestBody PurchaseRequest purchaseRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(purchaseService.createPurchase(authentication.getName(), purchaseRequest));
    }

    @Operation(summary = "Editar compra")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<PurchaseResponse> editPurchase(
            Authentication authentication,
            @PathVariable String id,
            @Valid @RequestBody PurchaseRequest purchaseRequest
    ) {
        return ResponseEntity.ok(
                purchaseService.purchaseUpdate(
                        authentication.getName(),
                        id,
                        purchaseRequest
                )
        );
    }

    @Operation(summary = "Deletar compra")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchase(
            Authentication authentication,
            @PathVariable String id
    ) {
        purchaseService.deleteById(authentication.getName(), id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Listar todas as compras do usuário")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping
    public ResponseEntity<List<PurchaseResponse>> listAllPurchases(
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                purchaseService.listAllPurchases(authentication.getName())
        );
    }

    @Operation(summary = "Listar compras por despensa")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/pantry/{pantryId}")
    public ResponseEntity<List<PurchaseResponse>> listPurchasesByPantry(
            Authentication authentication,
            @PathVariable String pantryId
    ) {
        return ResponseEntity.ok(
                purchaseService.listPurchasesByPantry(authentication.getName(), pantryId)
        );
    }

    @Operation(summary = "Listar produtos de uma compra")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/{purchaseId}/products")
    public ResponseEntity<List<PantryProductResponse>> listProductsByPurchase(
            Authentication authentication,
            @PathVariable String purchaseId
    ) {
        return ResponseEntity.ok(
                purchaseService.listProductsByPurchase(authentication.getName(), purchaseId)
        );
    }

    @Operation(summary = "Buscar compra por id")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseResponse> findById(
            Authentication authentication,
            @PathVariable String id
    ) {
        return ResponseEntity.ok(
                purchaseService.findById(authentication.getName(), id)
        );
    }
}