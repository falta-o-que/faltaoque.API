package com.tcc.faltaoque.service;

import com.tcc.faltaoque.entity.GroceryList;
import com.tcc.faltaoque.entity.GroceryListProduct;
import com.tcc.faltaoque.entity.Category;
import com.tcc.faltaoque.entity.User;
import com.tcc.faltaoque.mapper.GroceryListProductMapper;
import com.tcc.faltaoque.dto.request.GroceryListProductRequest;
import com.tcc.faltaoque.dto.response.GroceryListProductResponse;
import com.tcc.faltaoque.repository.GroceryListProductRepository;
import com.tcc.faltaoque.repository.GroceryListRepository;
import com.tcc.faltaoque.repository.CategoryRepository;
import com.tcc.faltaoque.repository.UserRepository;
import com.tcc.faltaoque.exception.GroceryListProductNotFoundException;
import com.tcc.faltaoque.exception.GroceryListNotFoundException;
import com.tcc.faltaoque.exception.CategoryNotFoundException;
import com.tcc.faltaoque.exception.InvalidCredentialsException;
import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GroceryListProductService {

	private final GroceryListProductRepository groceryListProductRepository;
	private final GroceryListRepository groceryListRepository;
	private final CategoryRepository categoryRepository;
	private final UserRepository userRepository;

	public List<GroceryListProductResponse> listAllGroceryListProducts() {
		return groceryListProductRepository.findAll()
			.stream()
			.map(groceryListProduct -> GroceryListProductMapper.toResponse(
				groceryListProduct,
				groceryListProduct.getGroceryList(),
				groceryListProduct.getCategory()))
			.toList();
	}

	public GroceryListProductResponse listGroceryListProductById(String userEmail, String id) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(InvalidCredentialsException::new);

		GroceryListProduct groceryListProduct = groceryListProductRepository
			.findByUserIdAndId(
				user.getId(),
				id)
			.orElseThrow(() -> new GroceryListProductNotFoundException(id));

		return GroceryListProductMapper.toResponse(
			groceryListProduct,
			groceryListProduct.getGroceryList(),
			groceryListProduct.getCategory());
	}

	public GroceryListProductResponse createGroceryListProduct(
	String userEmail, GroceryListProductRequest groceryListProductRequest) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(InvalidCredentialsException::new);

		Category category = categoryRepository.findById(
			groceryListProductRequest.category())
		.orElseThrow(() -> new CategoryNotFoundException(
			groceryListProductRequest.category()));

		GroceryList groceryList = groceryListRepository
			.findByUserIdAndId(
				user.getId(),
				groceryListProductRequest.groceryList())
			.orElseThrow(() -> new GroceryListNotFoundException(
				groceryListProductRequest.groceryList()));

		GroceryListProduct groceryListProduct = GroceryListProductMapper.toEntity(
			groceryListProductRequest,
			groceryList,
			category);
		groceryListProductRepository.save(groceryListProduct);

		return GroceryListProductMapper.toResponse(
			groceryListProduct,
			groceryListProduct.getGroceryList(),
			groceryListProduct.getCategory());
	}

	public GroceryListProductResponse updateGroceryListProduct(
	String userEmail, String id,
	GroceryListProductRequest groceryListProductRequest) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(InvalidCredentialsException::new);

		Category category = categoryRepository.findById(
			groceryListProductRequest.category())
		.orElseThrow(() -> new CategoryNotFoundException(
			groceryListProductRequest.category()));

		GroceryList groceryList = groceryListRepository
			.findByUserIdAndId(
				user.getId(),
				groceryListProductRequest.groceryList())
			.orElseThrow(() -> new GroceryListNotFoundException(
				groceryListProductRequest.groceryList()));

		GroceryListProduct groceryListProduct = groceryListProductRepository
			.findByUserIdAndId(
				user.getId(),
				id)
			.orElseThrow(() -> new GroceryListProductNotFoundException(id));

		groceryListProduct.setName(groceryListProductRequest.name());
		groceryListProduct.setQuantity(groceryListProductRequest.quantity());
		groceryListProduct.setContentValue(groceryListProductRequest.contentValue());
		groceryListProduct.setUnitOfMeasure(groceryListProductRequest.unitOfMeasure());
		groceryListProduct.setGroceryList(groceryList);
		groceryListProduct.setCategory(category);

		groceryListProductRepository.save(groceryListProduct);

		return GroceryListProductMapper.toResponse(
			groceryListProduct,
			groceryListProduct.getGroceryList(),
			groceryListProduct.getCategory());
	}

	public GroceryListProductResponse updateGroceryListProductStatus(
	String userEmail, String id) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(InvalidCredentialsException::new);

		GroceryListProduct groceryListProduct = groceryListProductRepository
			.findByUserIdAndId(
				user.getId(),
				id)
			.orElseThrow(() -> new GroceryListProductNotFoundException(id));

		groceryListProduct.setTaken(!groceryListProduct.isTaken());
		groceryListProductRepository.save(groceryListProduct);

		return GroceryListProductMapper.toResponse(
			groceryListProduct,
			groceryListProduct.getGroceryList(),
			groceryListProduct.getCategory());
	}

	public void deleteGroceryListProduct(String userEmail, String id) {
		User user = userRepository.findByEmail(userEmail)
			.orElseThrow(InvalidCredentialsException::new);

		GroceryListProduct groceryListProduct = groceryListProductRepository
			.findByUserIdAndId(
				user.getId(),
				id)
			.orElseThrow(() -> new GroceryListProductNotFoundException(id));

		groceryListProductRepository.deleteById(id);
	}

}
