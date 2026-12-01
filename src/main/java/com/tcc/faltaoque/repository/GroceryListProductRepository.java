package com.tcc.faltaoque.repository;

import com.tcc.faltaoque.entity.GroceryListProduct;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface GroceryListProductRepository extends JpaRepository<GroceryListProduct, String> {

	@Query(
		"SELECT g FROM GroceryListProduct g " +
		"JOIN g.groceryList l " +
		"JOIN l.pantry p " +
		"JOIN p.users u " +
		"WHERE u.id = :userId AND g.id = :id")
	Optional<GroceryListProduct> findByUserIdAndId(String userId, String id);

	@Query(
		"SELECT g FROM GroceryListProduct g " +
		"JOIN g.groceryList l " +
		"JOIN l.pantry p " +
		"JOIN p.users u " +
		"WHERE u.id = :userId AND l.id = :groceryListId")
	List<GroceryListProduct> findByUserIdAndGroceryListId(String userId, String groceryListId);
}
