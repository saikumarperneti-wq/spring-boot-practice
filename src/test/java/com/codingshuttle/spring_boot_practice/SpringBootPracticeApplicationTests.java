package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Product;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class SpringBootPracticeApplicationTests {

//	@Autowired
//	ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

//	@Test
//	void createProducts(){
//		Product product = Product.builder()
//				.sku("TV123")
//				.title("LG")
//				.price(BigDecimal.valueOf(1500))
//				.build();
//
//		Product product2 = Product.builder()
//				.sku("TVABC")
//				.title("Samsung")
//				.price(BigDecimal.valueOf(1300))
//				.build();
//
//		productRepository.save(product);
//		productRepository.save(product2);
//	}
//
//	@Test
//	void validateDistinct(){
//		List<Product> productList = productRepository.findDistinctByTitle("Samsung");
//		System.out.println(productList);
//	}
//
//	@Test
//	void validateAnd(){
//		List<Product> productList = productRepository.findBySkuAndTitle("TV123", "LG");
//		System.out.println(productList);
//	}
//
//	@Test
//	void validateOr(){
//		List<Product> productList = productRepository.findBySkuOrTitle("TV123", "Samsung");
//		System.out.println(productList);
//	}
//
//	@Test
//	void validateLike(){
//		List<Product> productList = productRepository.findByTitleLike("LG");
//		System.out.println(productList);
//	}
//
//	@Test
//	void validateContaining(){
//		List<Product> productList = productRepository.findBySkuContaining("123");
//		System.out.println(productList);
//	}
//
//	@Test
//	void validateJPQL(){
//		List<Product> productList = productRepository.getProductsByTitleAndSku("Samsung", "TVABC");
//		System.out.println(productList);
//	}*/

}
