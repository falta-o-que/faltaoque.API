package com.tcc.faltaoque.exception;

public class GroceryListProductNotFoundException extends RuntimeException {

	public GroceryListProductNotFoundException(String id) {
		super("Não há um produto nas listas de compras com o id: " + id);
	}
}
