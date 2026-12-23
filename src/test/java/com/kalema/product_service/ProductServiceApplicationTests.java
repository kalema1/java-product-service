package com.kalema.product_service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mongodb.MongoDBContainer;

@SpringBootTest
@Testcontainers
class ProductServiceApplicationTests {

	@Container
	MongoDBContainer mongoDBContainer = new MongoDBContainer("mongo:4.42");

	@Test
	void contextLoads() {
	}

}
