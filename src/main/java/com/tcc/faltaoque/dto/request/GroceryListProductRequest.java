package com.tcc.faltaoque.dto.request;

import com.tcc.faltaoque.enums.UnitOfMeasure;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record GroceryListProductRequest(
		@NotBlank(message = "Por favor, digite o nome do produto")
		@Size(max = 100)
		String name,
		int quantity,
		Double contentValue,
		UnitOfMeasure unitOfMeasure,
		@NotBlank(message = "O produto deve fazer parte de uma lista")
		@Size(max = 36, message = "O UUID deve possuir 36 caracteres")
		String groceryList,
		@NotNull(message = "Por favor, selecione um categoria")
		int category
) {
}
