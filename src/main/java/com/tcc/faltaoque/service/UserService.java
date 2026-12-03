package com.tcc.faltaoque.service;

import com.tcc.faltaoque.entity.User;
import com.tcc.faltaoque.entity.Color;
import com.tcc.faltaoque.repository.UserRepository;
import com.tcc.faltaoque.repository.ColorRepository;
import com.tcc.faltaoque.mapper.UserMapper;
import com.tcc.faltaoque.mapper.PantryMapper;
import com.tcc.faltaoque.dto.request.UserRequest;
import com.tcc.faltaoque.dto.response.UserResponse;
import com.tcc.faltaoque.dto.response.PantryResponse;
import com.tcc.faltaoque.exception.UserNotFoundException;
import com.tcc.faltaoque.exception.ColorNotFoundException;
import com.tcc.faltaoque.exception.InvalidCredentialsException;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final ColorRepository colorRepository;
	private final PasswordEncoder passwordEncoder;

	public List<UserResponse> listAllUsers() {
		return userRepository.findAll()
			.stream()
			.map(user -> UserMapper.toResponse(user, user.getAvatar()))
			.collect(Collectors.toList());
	}

	public UserResponse findUserById(String id) {
		User user = userRepository.findById(id)
			.orElseThrow(() -> new UserNotFoundException(id));
		return UserMapper.toResponse(user, user.getAvatar());
	}

	public UserResponse listCurrentUserInfo(String userEmail) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(() -> new InvalidCredentialsException());

		return UserMapper.toResponse(user, user.getAvatar());
	}

	public List<PantryResponse> listAllPantriesByUser(String userEmail) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(() -> new InvalidCredentialsException());

		return user.getPantries()
			.stream()
			.map(pantry -> PantryMapper.toResponse(
				pantry, pantry.getColor(), pantry.getShareInvite()))
			.collect(Collectors.toList());
	}

	public UserResponse updateUser(String userEmail, UserRequest userRequest) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(() -> new InvalidCredentialsException());
		Color color = colorRepository.findById(userRequest.avatar())
			.orElseThrow(() -> new ColorNotFoundException(userRequest.avatar()));

		user.setName(userRequest.name());
		user.setEmail(userRequest.email());
		user.setPassword(passwordEncoder.encode(userRequest.password()));
		user.setAvatar(color);

		userRepository.save(user);
		return UserMapper.toResponse(user, user.getAvatar());
	}

	public void deleteUser(String userEmail) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(() -> new InvalidCredentialsException());

		user.setIsActive(false);
		userRepository.save(user);
	}
}
