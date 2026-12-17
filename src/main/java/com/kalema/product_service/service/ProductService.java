package com.kalema.product_service.service;


import com.kalema.product_service.dto.ProductRequest;
import com.kalema.product_service.dto.ProductResponse;
import com.kalema.product_service.model.Product;
import com.kalema.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    //    injecting the product repository into the service class
    // @RequiredArgsConstructor does the magic minus creating the constructor
    private final ProductRepository productRepository;

//    public ProductService(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }

    public void createProduct(ProductRequest productRequest) {

//        map product request to the product model.. creating a product instance
        Product product = Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .build();

//        save into the database
        productRepository.save(product);

//        logging message after saving. use @Slf4j from lombok
        log.info("product of ID {} is saved", product.getId());
    }

    public List<ProductResponse> getAllProducts() {
//        read all the products
        List<Product> products = productRepository.findAll();

//        make use of the stream and map method to map the product response to product model
//        and return a list of products
        return products.stream().map(this::mapToProductResponse).toList();
    }

    private ProductResponse mapToProductResponse(Product product) {

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }
}
