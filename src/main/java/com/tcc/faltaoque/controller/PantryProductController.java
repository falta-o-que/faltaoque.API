package com.tcc.faltaoque.controller;

import com.tcc.faltaoque.dto.request.PantryProductRequest;
import com.tcc.faltaoque.dto.response.PantryProductDeleteResponse;
import com.tcc.faltaoque.dto.response.PantryProductResponse;
import com.tcc.faltaoque.service.PantryProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Tag(
        name = "Pantry-product",
        description = "Criar, editar, listar e excluir produtos de uma compra.")
@SecurityRequirement(name = "bearer-key")
public class PantryProductController {

    private final PantryProductService pantryProductService;

    @Operation(summary = "Adicionar novo produto à compra")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PostMapping
    public ResponseEntity<PantryProductResponse> addProduct (Authentication authentication, @Valid @RequestBody PantryProductRequest pantryProductRequest){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pantryProductService.addProduct(authentication.getName(), pantryProductRequest));
    }

    @Operation(summary = "Editar produto")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<PantryProductResponse> editProduct (Authentication authentication, @PathVariable String id, @Valid @RequestBody PantryProductRequest pantryProductRequest){
        return ResponseEntity.ok(
                pantryProductService.productUpdate(
                        authentication.getName(),
                        id,
                        pantryProductRequest
                ));
    }

    @Operation(summary = "Deletar produto")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @DeleteMapping("/{productId}")
    public ResponseEntity<PantryProductDeleteResponse> deletePurchaseProduct( Authentication authentication, @PathVariable String productId) {
        return ResponseEntity.ok(
                pantryProductService.deletePurchaseProduct(
                        authentication.getName(),
                        productId
                )
        );
    }

    @Operation(summary = "Listar todos os produtos de uma compra")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/purchase/{purchaseId}")
    public ResponseEntity<List<PantryProductResponse>> listAllProducts(
            Authentication authentication,
            @PathVariable String purchaseId
    ) {
        return ResponseEntity.ok(
                pantryProductService.listAllProducts(
                        authentication.getName(),
                        purchaseId
                )
        );
    }

    @Operation(summary = "Listar produtos de uma compra por categoria")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/{purchaseId}/category/{categoryId}")
    public ResponseEntity<List<PantryProductResponse>> listProductsByCategory( Authentication authentication, @PathVariable String purchaseId, @PathVariable int categoryId) {
        return ResponseEntity.ok(
                pantryProductService.listProductsByPurchaseAndCategory(
                        authentication.getName(),
                        purchaseId,
                        categoryId
                )
        );

    }

    @Operation(summary = "Buscar produtos de uma compra por nome")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/{purchaseId}/name")
    public ResponseEntity<List<PantryProductResponse>> findByName( Authentication authentication, @PathVariable String purchaseId, @RequestParam String name) {
        return ResponseEntity.ok(
                pantryProductService.filterByName(
                        authentication.getName(),
                        purchaseId,
                        name
                )
        );
    }

    @Operation(summary = "Buscar produto por id")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<PantryProductResponse> findById( Authentication authentication, @PathVariable String id){
        return ResponseEntity.ok(
                pantryProductService.findProductById(
                        authentication.getName(),
                        id
                )
        );
    }
}
