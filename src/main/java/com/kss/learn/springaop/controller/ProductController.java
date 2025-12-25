package com.kss.learn.springaop.controller;

import com.kss.learn.springaop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/getProduct")
    public ResponseEntity<String> getProduct() {
        System.out.println("Get Product Controller");
        return ResponseEntity.ok(productService.getProduct());
    }

}