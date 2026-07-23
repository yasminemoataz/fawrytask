/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fawrytask;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author yasmi
 */
public class FawryTask {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Rules> rules = new ArrayList<>();
        rules.add(new seatbeltRules());
        rules.add(new TruckSpeedRules());
        rules.add(new PVCarSpeedRules());
        
        Radar radar = new Radar(rules);
        
       
        PhysicalRadar reading1 = new PhysicalRadar("ABC1234", LocalDate.now(), CarType.Private, 94, false);
        PhysicalRadar reading2 = new PhysicalRadar("XYZ789", LocalDate.now(), CarType.Truck, 50, true);
        PhysicalRadar reading3 = new PhysicalRadar("TRK555", LocalDate.now(), CarType.Truck, 70, false);
        
        Fine fine1 = radar.processObservation(reading1);
        if (fine1 != null) {
            fine1.printfine();
        }
        
        System.out.println(); 
        
        Fine fine2 = radar.processObservation(reading2);
        if (fine2 != null) {
            fine2.printfine();
        } else {
            System.out.println("No violations for " + reading2.getplatenumber());
        }
        
        System.out.println();
        
        Fine fine3 = radar.processObservation(reading3);
        if (fine3 != null) {
            fine3.printfine();
        }
    }
}
