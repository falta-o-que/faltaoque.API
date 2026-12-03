package com.tcc.faltaoque.repository;

import com.tcc.faltaoque.entity.GroceryList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface GroceryListRepository extends JpaRepository<GroceryList, String> {

	@Query(
		"SELECT l FROM GroceryList l " +
		"JOIN l.pantry p " +
		"JOIN p.users u " +
		"WHERE u.id = :userId AND l.id = :id")
	Optional<GroceryList> findByUserIdAndId(String userId, String id);

	boolean existsByIdAndPantryId(String id, String pantryId);

	List<GroceryList> findByPantryId(String pantryId);

}
