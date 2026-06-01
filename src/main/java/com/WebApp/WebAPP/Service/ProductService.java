package com.WebApp.WebAPP.Service;

import com.WebApp.WebAPP.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
    List<Product> listProduct = new ArrayList<>(Arrays.asList(
            new Product(101,"Iphone",50000),
            new Product(102,"Camera",20000),
            new Product(103,"MacBook-Pro",200000)));

        public List<Product> getProducts()
        {
            return listProduct;
        }

        public Product getProductById(int productId)
        {
            for(int i=0;i<listProduct.size();i++){
                if(listProduct.get(i).getProdid()==productId)
                {
                    return listProduct.get(i);
                }
            }
            return null;
        }

        public void addProduct(Product product)
        {
            listProduct.add(product);
        }

        public void updateProduct(Product product)
        {
            int Idx=0;
            for(int i=0;i<listProduct.size();i++)
            {
                if(listProduct.get(i).getProdid()==product.getProdid())
                {
                    Idx=i;
                }
            }

            listProduct.set(Idx,product);
        }

        public void deleteProduct(int productid)
        {
            int idx=0;

            for(int i=0;i<listProduct.size();i++)
            {
                if(listProduct.get(i).getProdid()==productid)
                {
                    idx=i;
                }
            }

            listProduct.remove(idx);
        }
}
