package com.WebApp.WebAPP.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

//Lombok is a Java library that automatically generates common code like getters, setters, constructors,
// toString(), equals(), and hashCode() during compilation.
//This @Data is lombox annotations
@Data
@AllArgsConstructor
public class Product {
    private int prodid;
    private String prodName;
    private int Price;

}
