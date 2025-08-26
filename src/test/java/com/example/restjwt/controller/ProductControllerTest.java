package com.example.restjwt.controller;

import com.example.restjwt.model.Product;
import com.example.restjwt.security.CustomUserDetailsService;
import com.example.restjwt.security.JwtService;
import com.example.restjwt.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.WithMockUser;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private ProductService productService;

  // Mock security dependencies used by filter
  @MockBean
  private JwtService jwtService;

  @MockBean
  private CustomUserDetailsService customUserDetailsService;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  @WithMockUser(username = "user@example.com", roles = {"USER"})
  void listProducts_okWithToken() throws Exception {
    when(jwtService.validateToken(Mockito.anyString())).thenReturn(true);
    when(jwtService.extractUsername(Mockito.anyString())).thenReturn("user@example.com");
    UserDetails ud = User.withUsername("user@example.com").password("x").roles("USER").build();
    when(customUserDetailsService.loadUserByUsername("user@example.com")).thenReturn(ud);

    when(productService.findAll()).thenReturn(List.of());

    mockMvc.perform(get("/api/products"))
        .andExpect(status().isOk());
  }

  @Test
  void createProduct_unauthorizedWithoutToken() throws Exception {
    Product p = Product.builder().name("Phone").price(new BigDecimal("999.99")).build();
    String json = objectMapper.writeValueAsString(p);

    mockMvc.perform(post("/api/products")
        .contentType(MediaType.APPLICATION_JSON)
        .content(json))
        .andExpect(status().isForbidden()); // Spring Security returns 403 when anonymous access is denied
  }
}
