package com.tcc.faltaoque.repository;

import com.tcc.faltaoque.entity.PantryProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PantryProductRepository extends JpaRepository<PantryProduct, String> {

    @Query(
    "SELECT pp FROM PantryProduct pp " +
    "JOIN pp.purchase p " +
    "JOIN p.pantry pantry " +
    "JOIN pantry.users u " +
    "WHERE u.email = :userEmail AND pp.id = :productId "
)
    Optional<PantryProduct> findByUserEmailAndProductId(String userEmail, String productId);
    List<PantryProduct> findByPurchaseId(String purchaseId);

    List<PantryProduct> findByPurchaseIdAndCategoryId(String purchaseId, int categoryId);

    List<PantryProduct> findByPurchaseIdAndName(String purchaseId, String name);

}
