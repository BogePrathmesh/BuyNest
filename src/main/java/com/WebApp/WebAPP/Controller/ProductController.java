package com.WebApp.WebAPP.Controller;

import com.WebApp.WebAPP.Model.Product;
import com.WebApp.WebAPP.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController{

    @Autowired
     ProductService service;

    //By defualt method is get
    //@RequestMapping("/products")
    @GetMapping("/products")
    public List<Product> getProductInfo()
    {

        return service.getProducts();
    }

    @GetMapping("/products/{productId}")
    public Product getProductById(@PathVariable int productId) //PathVarible Annotation is used to match the Variable name in Routes and function
    {
        return service.getProductById(productId);
    }


    @PostMapping("/products")
    public void addProduct(@RequestBody Product product)
    {
        service.addProduct(product);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product product)
    {
        System.out.println("Inside the Product");
        service.updateProduct(product);
    }

    @DeleteMapping("/products/{productid}")
    public void deleteProduct(@PathVariable int productid)
    {
        System.out.println("Inside the Delete");
        service.deleteProduct(productid);
    }
}
