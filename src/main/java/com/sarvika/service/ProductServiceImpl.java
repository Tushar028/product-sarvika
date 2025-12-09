package com.sarvika.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sarvika.dto.ProductDTO;
import com.sarvika.entity.Product;
import com.sarvika.exception.ProductException;
import com.sarvika.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductRepository productRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public List<ProductDTO> getAllProducts() throws ProductException {
		List<Product> lst = productRepository.findAll();
		if(lst.isEmpty()) {
			throw new ProductException("service.PRODUCT_NOT_FOUND");
		}
		else {
			List<ProductDTO> ls = new ArrayList<>();
			lst.forEach(p -> {
				ProductDTO productDTO = new ProductDTO();
				productDTO.setId(p.getId());
				productDTO.setName(p.getName());
				productDTO.setPrice(p.getPrice());
				productDTO.setDescription(p.getDescription());
				ls.add(productDTO);
			});
			return ls;
		}
		
	}

	@Override
	public ProductDTO getProductById(Integer id) throws ProductException{
		Optional<Product> op = productRepository.findById(id);
		Product product = op.orElseThrow(() -> new ProductException("service.PRODUCT_NOT_FOUND"));
		ProductDTO productDTO = modelMapper.map(product, ProductDTO.class);
		return productDTO;
	}

	@Override
	public String updateProduct(Integer id, String name) throws ProductException {
		Optional<Product> op = productRepository.findById(id);
		Product product = op.orElseThrow(() -> new ProductException("service.PRODUCT_NOT_FOUND"));
		product.setName(name);
		return "Product Name is updated successfully";
	}

	@Override
	public String deleteProductById(Integer id) throws ProductException{
		Optional<Product> op = productRepository.findById(id);
		Product product = op.orElseThrow(() -> new ProductException("service.PRODUCT_NOT_FOUND"));
		productRepository.deleteById(id);
		return "Product is deleted successfully"; 
	}

	@Override
	public String addProduct(ProductDTO productDTO) throws ProductException{
		Optional<Product> op = productRepository.findById(productDTO.getId());
		if(op.isPresent()) {
			throw new ProductException("service.PRODUCT_Already_Present");
		}
		else {
			Product prod = modelMapper.map(productDTO, Product.class);
			productRepository.save(prod);
			return"Product added successfully";
		}
		
	}

}
