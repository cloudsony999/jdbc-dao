package com.example;

import com.example.config.OracleConnect;
import com.example.model.Product;
import com.example.service.ProductService;
import com.example.service.impl.ProductServiceImpl;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class Main {
    static void main() {
        IO.println("version "+System.getProperty("java.version"));
        ProductService ps=new ProductServiceImpl();
        Product pr=new Product(1L,"tv",40000.0,10);
//        if(ps.addProduct(pr))
//            IO.println("PRODUCT ADDED!!!");
//        else
//            IO.println("PRODUCT NOT ADDED");
        List<Product> lk=ps.getAll();
        lk.forEach((h)->IO.println(h.getPname()+" "+h.getPrice()));
        IO.println("----------------------");

        Product product=ps.getAnyProduct(
                Long.parseLong(JOptionPane.showInputDialog("enter ID","type here")));
        IO.println(product.getPname()+" has the price of "+product.getPrice());

        IO.println("--------------");
        Product pr2=new Product(4L,"NEWCAMERA2",91000.0,101);

       if(ps.updateProduct(4L,pr2))
           IO.println("-----product updated-----------");

       IO.println(ps.deleteProduct(4l));


    }
}
