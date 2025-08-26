package com.example.restjwt.service;

import com.example.restjwt.exception.ResourceNotFoundException;
import com.example.restjwt.model.Product;
import com.example.restjwt.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

  @Mock
  private ProductRepository productRepository;

  @InjectMocks
  private ProductService productService;

  @BeforeEach
  void setup() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void createProduct() {
    Product p = Product.builder().name("Laptop").price(new BigDecimal("1999.99")).build();
    when(productRepository.save(any(Product.class))).thenAnswer(inv -> {
      Product arg = inv.getArgument(0);
      arg.setId(1L);
      return arg;
    });

    Product saved = productService.create(p);
    assertNotNull(saved.getId());
    verify(productRepository).save(any(Product.class));
  }

  @Test
  void getNonExistingProduct_throws() {
    when(productRepository.findById(999L)).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> productService.findById(999L));
  }

  @Test
  void updateProduct() {
    Product existing = Product.builder().id(1L).name("Old").price(new BigDecimal("10")).build();
    when(productRepository.findById(1L)).thenReturn(Optional.of(existing));
    when(productRepository.save(any(Product.class))).thenAnswer(i -> i.getArgument(0));

    Product input = Product.builder().name("New").price(new BigDecimal("20")).build();
    Product out = productService.update(1L, input);
    assertEquals("New", out.getName());
    assertEquals(new BigDecimal("20"), out.getPrice());
  }
}
