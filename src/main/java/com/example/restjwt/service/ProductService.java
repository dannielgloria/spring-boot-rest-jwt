package com.example.restjwt.service;

import com.example.restjwt.exception.ResourceNotFoundException;
import com.example.restjwt.model.Product;
import com.example.restjwt.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

  @Autowired
  private ProductRepository productRepository;

  public List<Product> findAll() {
    return productRepository.findAll();
  }

  public Product findById(Long id) {
    return productRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
  }

  public Product create(Product p) {
    p.setId(null);
    return productRepository.save(p);
  }

  public Product update(Long id, Product p) {
    Product existing = findById(id);
    existing.setName(p.getName());
    existing.setDescription(p.getDescription());
    existing.setPrice(p.getPrice());
    return productRepository.save(existing);
  }

  public void delete(Long id) {
    Product existing = findById(id);
    productRepository.delete(existing);
  }
}
