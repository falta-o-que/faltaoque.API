package com.tcc.faltaoque.mapper;

import com.tcc.faltaoque.dto.request.PantryProductRequest;
import com.tcc.faltaoque.dto.response.PantryProductDeleteResponse;
import com.tcc.faltaoque.dto.response.PantryProductResponse;
import com.tcc.faltaoque.entity.Category;
import com.tcc.faltaoque.entity.PantryProduct;
import com.tcc.faltaoque.entity.Purchase;
import java.time.LocalDate;
import lombok.experimental.UtilityClass;

@UtilityClass
public class PantryProductMapper {

    public static PantryProduct toEntity(PantryProductRequest request, Purchase purchase, Category category) {
        return PantryProduct
                .builder()
                .name(request.name())
                .quantity(request.quantity())
                .currentQuantity(request.quantity())
                .contentValue(request.contentValue())
                .unitOfMeasure(request.unitOfMeasure())
                .price(request.price())
                .brand(request.brand())
                .expirationDate(request.expirationDate())
                .purchase(purchase)
                .category(category)
                .build();
    }

    public static PantryProductResponse toResponse(PantryProduct response, Purchase purchase, Category category) {
        return PantryProductResponse
                .builder()
                .id(response.getId())
                .name(response.getName())
                .quantity(response.getQuantity())
                .currentQuantity(response.getCurrentQuantity())
                .isInPantry(response.getIsInPantry())
                .contentValue(response.getContentValue())
                .unitOfMeasure(response.getUnitOfMeasure())
                .finishDate(response.getFinishDate())
                .isDeleted(response.isDeleted())
                .price(response.getPrice())
                .brand(response.getBrand())
                .expirationDate(response.getExpirationDate())
                .purchase(purchase.getId())
                .category(category.getId())
                .build();
    }

    public static void updateEntity (PantryProduct product, PantryProductRequest request) {
        product.setName(request.name());
        product.setQuantity(request.quantity());
        product.setCurrentQuantity(request.currentQuantity());
        product.setContentValue(request.contentValue());
        product.setUnitOfMeasure(request.unitOfMeasure());
        product.setPrice(request.price());
        product.setBrand(request.brand());
        product.setExpirationDate(request.expirationDate());

        if (product.getCurrentQuantity() == 0) {
            product.setIsInPantry(false);
            product.setFinishDate(LocalDate.now());
        }
    }

    public static PantryProductDeleteResponse pantryProductDeleteResponse(PantryProduct response) {
        return new PantryProductDeleteResponse(
                response.isDeleted()
        );
    }

}
