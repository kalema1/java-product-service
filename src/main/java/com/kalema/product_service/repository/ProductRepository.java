package com.kalema.product_service.repository;

import com.kalema.product_service.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

//repository creates a data access layer for managing Product on database(mongoDB)
@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
}
