package com.sarvika.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import com.sarvika.dto.ProductDTO;
import com.sarvika.entity.Product;
import com.sarvika.exception.ProductException;
import com.sarvika.service.ProductService;

@RestController
@RequestMapping("/sarvika")
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	@GetMapping("/products")
	public ResponseEntity<List<ProductDTO>> getAllProducts() throws ProductException{
		List<ProductDTO> products = productService.getAllProducts();
		return new ResponseEntity<>(products, HttpStatus.OK);
	}
	
	@GetMapping("/products/{id}")
	public ResponseEntity<ProductDTO> getProductById(@PathVariable Integer id) throws ProductException{
		ProductDTO productDTO = productService.getProductById(id);
		return new ResponseEntity<>(productDTO, HttpStatus.OK);
	}
	
	@PostMapping("/products")
	public ResponseEntity<String> addProduct(@Valid @RequestBody ProductDTO productDTO) throws ProductException{
		System.out.println(productDTO);
		String message = productService.addProduct(productDTO);
		return new ResponseEntity<>(message, HttpStatus.OK); 
	}
	@PutMapping("/update/products")
	public ResponseEntity<String> updateProduct(Integer id, String name) throws ProductException{
		String message = productService.updateProduct(id, name);
		return new ResponseEntity<>(message, HttpStatus.OK); 
	}
	
	@DeleteMapping("/products/{id}")
	public ResponseEntity<String> deleteProductById(@PathVariable Integer id) throws ProductException{
		String message = productService.deleteProductById(id);
		return new ResponseEntity<>(message, HttpStatus.OK); 
	}
	
}
