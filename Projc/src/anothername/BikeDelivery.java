/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package anothername;

/**
 *
 * @author Honza
 */
public class BikeDelivery implements ShippingMethod{
    private static double BASE_PRICE = 300;
    private static double PRICE_PER_KG = 25;
    @Override
      public double ShippingMethod(double weight) {
        if(weight > 5){
            throw new IllegalArgumentException();
        }
        else{
            return BASE_PRICE;
        }
    }
    
}
