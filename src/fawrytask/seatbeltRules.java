/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fawrytask;

/**
 *
 * @author yasmi
 */
public class seatbeltRules implements Rules {
    
    public Violation check (PhysicalRadar physicalradar){
     if (!physicalradar.isseatbealt()) {
         return new Violation(
         "seatbealt not fastend",
                 100
         );
     }
        return null;
      
    }
}
