/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.responsi.model;

import com.pbo.responsi.config.Database;
import com.pbo.responsi.dto.CartItemDTO;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class RealCartRepository implements CartRepository {

    @Override
    public List<CartItemDTO> findAll() {
        List<CartItemDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM cart";
        try (Connection conn = Database.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new CartItemDTO(
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void save(CartItemDTO item
    ) {
        String sql = "INSERT INTO cart(name, price , quantity) VALUES (?,?,?)";
        try (Connection conn = Database.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, CartItemDTO.getName());
            pstmt.setString(2, CartItemDTO.getPrice());
            pstmt.setString(3, CartItemDTO.getQuantity());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;    
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateQuantity(String name, int newQty
    ) {
        String sql = "UPDATE cart set price =?, quantity = ? WHERE name=?" ;
        try (Connection conn = Database.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, CartItemDTO.getName());
            pstmt.setString(2, CartItemDTO.getPrice());
            pstmt.setString(3, CartItemDTO.getQuantity());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;    
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String name
    ) {
        String sql = "DELETE FROM cart WHERE name = ? " ;
        try (Connection conn = Database.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, name);
            int rows = pstmt.executeUpdate();
            return rows > 0;    
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

}
