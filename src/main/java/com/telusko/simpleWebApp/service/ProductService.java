package com.telusko.simpleWebApp.service;

import com.telusko.simpleWebApp.model.Product;
import com.telusko.simpleWebApp.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {


    final ProductRepo repo;

    // constructor based injection
    public ProductService(ProductRepo repo) {
        this.repo = repo;
    }

//    List<Product> products = new ArrayList<>(Arrays.asList(
//            new Product(101, "iPhone 15", 50000),
//            new Product(102, "Samsung Galaxy S24", 48000),
//            new Product(103, "OnePlus 12", 45000),
//            new Product(104, "Google Pixel 9", 47000),
//            new Product(105, "Redmi Note 13", 18000),
//            new Product(106, "Realme GT Neo", 22000),
//            new Product(107, "Vivo V30", 25000),
//            new Product(108, "Oppo Reno 11", 27000),
//            new Product(109, "Nothing Phone 2", 38000),
//            new Product(110, "Motorola Edge 50", 30000)
//    ));



    public List<Product> getProducts() {
        // return products;  if we have hardcoded data

        // using JpaRepository.
        return repo.findAll();
    }

    public Product getProductById(int prodId) {
//        return products.stream()
//                .filter(p -> p.getProdId() == prodId)
//                .findFirst().orElse(null);

        return repo.findById(prodId).orElse(null);
    }

    public void addProduct(Product prod) {
//        products.add(prod);

        repo.save(prod);
    }

    public void updateProduct(Product prod) {
//        for (int i = 0; i < products.size(); i++) {
//            if (products.get(i).getProdId() == prod.getProdId()) {
//                products.set(i, prod);
//                return;
//            }
//        }

        repo.save(prod);
    }

    public void deleteById(int prodId) {
//        for (int i = 0; i < products.size(); i++) {
//            if (products.get(i).getProdId() == prodId) {
//                products.remove(i);
//                return;
//            }
//        }

        repo.deleteById(prodId);
    }

}
