package com.tcc.faltaoque.repository;

import com.tcc.faltaoque.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, String> {

    @Query("SELECT p FROM Purchase p " +
            "JOIN p.pantry pantry " +
            "JOIN pantry.users u " +
            "WHERE u.email = :userEmail AND p.id = :purchaseId")
    Optional<Purchase> findByUserEmailAndId(String userEmail, String purchaseId);

    @Query("SELECT p FROM Purchase p " +
            "JOIN p.pantry pantry " +
            "JOIN pantry.users u " +
            "WHERE u.email = :userEmail")
    List<Purchase> findAllByUserEmail(String userEmail);

    @Query("SELECT p FROM Purchase p " +
            "JOIN p.pantry pantry " +
            "JOIN pantry.users u " +
            "WHERE u.email = :userEmail AND pantry.id = :pantryId")
    List<Purchase> findAllByUserEmailAndPantryId(String userEmail, String pantryId);

    Optional<Purchase> findByQrCodeId(String qrCodeId);
}
