package com.tcc.faltaoque.dto.request;

import com.tcc.faltaoque.enums.Suggestion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record GroceryListRequest(
		@NotBlank(message = "Por favor, digite o nome da lista")
		@Size(max = 100)
		String name,
		LocalDate date,
		Suggestion suggestion,
		String location,
		@NotBlank(message = "A lista deve fazer parte de uma despensa")
		@Size(max = 36, message = "O UUID deve possuir 36 caracteres")
		String pantryId) {

}
