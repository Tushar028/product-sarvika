package com.sarvika.service;

import java.util.List;

import com.sarvika.dto.ProductDTO;
import com.sarvika.exception.ProductException;

public interface ProductService {
	
	public List<ProductDTO> getAllProducts() throws ProductException;
	public ProductDTO getProductById(Integer id) throws ProductException;
	public String updateProduct(Integer id, String name) throws ProductException;
	public String deleteProductById(Integer id) throws ProductException;
	public String addProduct(ProductDTO productDTO) throws ProductException;
}
