/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Delivery;

import anothername.ShippingMethod;

/**
 *
 * @author Honza
 */
public class Delivery {
    private String trackingNumber;
    private double weight;
    private ShippingMethod shipp;
    public Delivery(String trackingNumber, double weight, ShippingMethod shipp){
        this.trackingNumber = trackingNumber;
    }
}
