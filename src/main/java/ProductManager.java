/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Tirth
 */
public class ProductManager {

    public double getPriceAfterTax(double price, double taxRate) {
        return price + (price * taxRate);
    }
}
