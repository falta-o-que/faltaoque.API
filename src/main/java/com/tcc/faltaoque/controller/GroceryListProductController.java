package com.tcc.faltaoque.controller;

import com.tcc.faltaoque.service.GroceryListProductService;
import com.tcc.faltaoque.dto.request.GroceryListProductRequest;
import com.tcc.faltaoque.dto.response.GroceryListProductResponse;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/grocery-list-products")
@RequiredArgsConstructor
@Tag(
	name = "Grocery List Product",
	description = "Listar, adicionar, editar ou excluir produtos das listas de compras")
@SecurityRequirement(name = "bearer-key")
public class GroceryListProductController {

	private final GroceryListProductService groceryListProductService;

	@Operation(summary = "Listar todos os produtos de todas as listas")
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public ResponseEntity<List<GroceryListProductResponse>> listAllGroceryListProducts() {
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(groceryListProductService.listAllGroceryListProducts());
	}

	@Operation(summary = "Buscar um produto de uma lista do usuário autenticado pelo id")
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<GroceryListProductResponse> listGroceryListProductById(
	Authentication authentication, @PathVariable String id) {
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(groceryListProductService.listGroceryListProductById(
				authentication.getName(),
				id));
	}

	@Operation(summary = "Adicionar um produto a uma lista de compras do usuário autenticado")
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	@PostMapping
	public ResponseEntity<GroceryListProductResponse> createGroceryListProduct(
	Authentication authentication,
	@RequestBody @Valid GroceryListProductRequest groceryListProductRequest) {
		return ResponseEntity
			.status(HttpStatus.CREATED)
			.body(groceryListProductService.createGroceryListProduct(
				authentication.getName(),
				groceryListProductRequest));
	}

	@Operation(summary = "Atualizar um produto de uma lista de compras do usuário autenticado")
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<GroceryListProductResponse> updateGroceryListProduct(
	Authentication authentication, @PathVariable String id,
	@RequestBody @Valid GroceryListProductRequest groceryListProductRequest) {
		return ResponseEntity.status(HttpStatus.OK).body(groceryListProductService
			.updateGroceryListProduct(
				authentication.getName(),
				id,
				groceryListProductRequest));
	}

	@Operation(summary = "Atualizar o status um produto de uma lista de compras do usuário autenticado")
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	@PutMapping("/{id}/status")
	public ResponseEntity<GroceryListProductResponse> updateGroceryListProductStatus(
	Authentication authentication, @PathVariable String id) {
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(groceryListProductService.updateGroceryListProductStatus(
				authentication.getName(),
				id));
	}

	@Operation(summary = "Deletar um produto de uma lista de compras do usuário autenticado")
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteGroceryListProduct(
	Authentication authentication, @PathVariable String id) {
		groceryListProductService.deleteGroceryListProduct(
			authentication.getName(),
			id);
		return ResponseEntity
			.status(HttpStatus.NO_CONTENT)
			.build();
	}

}
