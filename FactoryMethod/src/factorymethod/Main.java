/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package factorymethod;

/**
 *
 * @author rikyf
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        CreateVehicle factory;
        Vehicle vehicle;

        // Create a car
        factory = new FactoryCar();
        vehicle = factory.factoryMethod();
        vehicle.drive();

        // Create a motorcycle
        factory = new FactoryMotorBike();
        vehicle = factory.factoryMethod();
        vehicle.drive();

    }
    
}
