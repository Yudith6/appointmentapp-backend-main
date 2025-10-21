package com.health.service;

import com.health.model.Product;
import java.util.List;

public interface IProductService {
    List<Product> findAll();
    Product findById(Integer id);
    Product save(Product product);
    void delete(Integer id);
}


