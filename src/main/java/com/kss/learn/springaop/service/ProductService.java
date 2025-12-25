package com.kss.learn.springaop.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public String getProduct(){
        System.out.println("getProduct");
        return "Sample Product";
    }

}