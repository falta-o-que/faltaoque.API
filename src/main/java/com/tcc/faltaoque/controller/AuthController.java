package com.tcc.faltaoque.controller;

import com.tcc.faltaoque.service.AuthService;
import com.tcc.faltaoque.dto.request.UserRequest;
import com.tcc.faltaoque.dto.request.UserLoginRequest;
import com.tcc.faltaoque.dto.response.UserResponse;
import com.tcc.faltaoque.dto.response.TokenResponse;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(
	name = "Auth",
	description = "Criar novos usuários e realizar login")
public class AuthController {

	private final AuthService authService;

	@Operation(summary = "Criar um novo usuário")
	@PostMapping("/sign-up")
	public ResponseEntity<UserResponse> createUser(
	@RequestBody @Valid UserRequest userRequest) {
		return ResponseEntity
			.status(HttpStatus.CREATED)
			.body(authService.createUser(userRequest));
	}

	@Operation(summary = "Realizar login")
	@PostMapping("/login")
	public ResponseEntity<TokenResponse> login(
	@RequestBody @Valid UserLoginRequest userLoginRequest) {
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(authService.login(userLoginRequest));
	}

	@Operation(
		summary = "Renovar o token do usuário",
		security = @SecurityRequirement(name = "bearer-key"))
	@GetMapping("/refresh")
	public ResponseEntity<TokenResponse> refresh(@RequestHeader("Authorization")
	@Parameter(hidden = true) String header) {
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(authService.refresh(header));
	}

}
