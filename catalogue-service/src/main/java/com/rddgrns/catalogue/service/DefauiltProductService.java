package com.rddgrns.catalogue.service;

import com.rddgrns.catalogue.entity.Product;
import com.rddgrns.catalogue.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DefauiltProductService implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Iterable<Product> findAllProducts(String filter) {
        if(filter == null || filter.isEmpty()) {
            return productRepository.findByTitleLikeIgnoreCase(filter);
        } else {
            return this.productRepository.findAll();
        }
    }

    @Override
    public Product createProduct(String title, String details) {
        return this.productRepository.save(new Product(null, title,details));
    }

    @Override
    public Optional<Product> findProduct(int productId) {
        return this.productRepository.findById(productId);
    }

    @Override
    @Transactional
    public void updateProduct(Integer id, String title, String details) {
        this.productRepository.findById(id)
                .ifPresentOrElse(product -> {
                    product.setTitle(title);
                    product.setDetails(details);

                    this.productRepository.save(product);
                }, () -> {
                    throw new NoSuchElementException("Product not found");
                });
    }

    @Transactional
    @Override
    public void deleteProduct(Integer id) {
        this.productRepository.deleteById(id);
    }
}
