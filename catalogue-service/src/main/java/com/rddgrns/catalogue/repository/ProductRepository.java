package com.rddgrns.catalogue.repository;

import com.rddgrns.catalogue.entity.Product;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends CrudRepository<Product, Integer> {

    Iterable<Product> findByTitleLikeIgnoreCase(String title);
}
