package com.example.service.impl;

import com.example.config.OracleConnect;
import com.example.model.Product;
import com.example.service.ProductService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {


    public static  Connection con=OracleConnect.makeCon();


    //ADD NEW PRODUCT USING DAO
    @Override
    public boolean addProduct(Product product) {
        boolean flag=false;
        try {
            con.setAutoCommit(false);
            PreparedStatement ps=con.prepareStatement("insert into product values(?,?,?,?)");
            ps.setLong(1,product.getId());
            ps.setString(2,product.getPname());
            ps.setDouble(3,product.getPrice());
            ps.setInt(4,product.getQuantity());

            int rowsAffected=ps.executeUpdate();
            if(rowsAffected>0)
            {
                flag=true;
                con.commit();
            }
            else
            {
                flag=false;
                con.rollback();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return flag;

    }

    @Override
    public List<Product> getAll() {

        List<Product>pl=new ArrayList<>();
        try {
            Statement st = con.createStatement();
            ResultSet rs=st.executeQuery("select * from product");

            while(rs.next())
            {
                pl.add(new Product(rs.getLong("pid"),
                        rs.getString("pname"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")));

            }


        } catch (SQLException e) {
            IO.println(e);
        }
        return pl;
    }

    @Override
    public Product getAnyProduct(Long pid) {
        Product product=null;
         try {
            PreparedStatement ps = con.prepareStatement("select * from product where pid=?");
             ps.setLong(1,pid);
             ResultSet rs=ps.executeQuery();
             rs.next();
            product=new Product(rs.getLong("pid"),
                     rs.getString("pname"),
                     rs.getDouble("price"),
                     rs.getInt("quantity"));
        } catch (SQLException e) {
            IO.println(e);
        }

        return product;
    }

    @Override
    public boolean updateProduct(Long pid, Product product) {
        boolean stats=false;

        try {

            con.setAutoCommit(false);
            PreparedStatement ps=con.prepareStatement
                    ("update product set pname=?,price=?,quantity=? where pid=?");
           ps.setString(1,product.getPname());
            ps.setDouble(2,product.getPrice());
            ps.setInt(3,product.getQuantity());

            ps.setLong(4,pid);
            int t=ps.executeUpdate();
            if(t>0)
            {
               stats=true;
               con.commit();
            }
            else
            {
                stats=false;
                con.rollback();
            }



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return stats;
    }

    @Override
    public String deleteProduct(Long pid) {
        String status="";
        try {

            con.setAutoCommit(false);
            PreparedStatement ps=con.prepareStatement
                    ("delete from product where pid=?");
            ps.setLong(1,pid);
            int t=ps.executeUpdate();
            if(t>0)
            {
                status="product deleted with pid "+pid;
                con.commit();
            }
            else
            {
                status="product not deleted with pid "+pid;
                con.rollback();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return status;

    }
}
