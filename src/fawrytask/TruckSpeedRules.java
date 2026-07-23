/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fawrytask;

/**
 *
 * @author yasmi
 */
public class TruckSpeedRules implements Rules{
     public Violation check (PhysicalRadar physicalradar){
         if (physicalradar.getcartype()==  CarType.Truck  && physicalradar.getspeed()>60 ){
         return new Violation(
         
         "speed of "+ physicalradar.getspeed() +"exceeded max allowed 60" ,
                 300   
         );
         }
         return null;
         
     }
    
}
