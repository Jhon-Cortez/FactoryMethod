/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factorymethod;

/**
 *
 * @author rikyf
 */
public class FactoryMotorBike extends CreateVehicle{

    @Override
    public Vehicle factoryMethod() {
        return new MotorBike();
    }
    
}
