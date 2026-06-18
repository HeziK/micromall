package com.hekai.micromall.product.entity;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class TestProduct {

    private String id;
    private int quantity;

}
