/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.pbo.responsi;

import com.pbo.responsi.controller.Controller;
import com.pbo.responsi.dto.CartItemDTO;
import com.pbo.responsi.model.CartRepository;
import com.pbo.responsi.model.FakeCartRepository;
import com.pbo.responsi.service.DiscountStrategy;
import com.pbo.responsi.service.NoDiscountStrategy;
import com.pbo.responsi.view.CartView;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author farhannivta
 */
public class Responsi {

    public static void main(String[] args) {
        CartRepository repository = new FakeCartRepository();
        DiscountStrategy discountStrategy = new NoDiscountStrategy();

        CartView view = new CartView();
        
        new Controller(repository, view);
    }
}
