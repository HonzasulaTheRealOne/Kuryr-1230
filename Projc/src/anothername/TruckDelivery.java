/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package anothername;

/**
 *
 * @author Honza
 */
public class TruckDelivery implements ShippingMethod{
    private static double BASE_PRICE = 100;
    private static double PRICE_PER_KG = 10;
    @Override
      public double ShippingMethod(double weight) {
        return BASE_PRICE + weight*PRICE_PER_KG;
    }
    
}
