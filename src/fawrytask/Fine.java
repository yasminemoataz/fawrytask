/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fawrytask;

import java.util.List;

/**
 *
 * @author yasmi
 */
public class Fine {
    private String carplates;
    private List<Violation> violations;
    
    public Fine(String platenumber,
                List<Violation> violations) {

        this.carplates = platenumber;
        this.violations = violations;
    }
    
    public double gettotalamounut(){
    
    double total=0;
    for(Violation v : violations){
    total+= v.getfee();
    }
    
        return total;
    }
    
     
    public String getPlateNumber() {
        return carplates;
    }
    
    public List<Violation> getViolations() {
        return violations;
    }
    
    public void printfine(){
    System.out.println("Traffic fine for car "+ carplates);
    System.out.println("total amount :" + gettotalamounut() +"EGP");
    System.out.println("Violations :");
     for (Violation v : violations) {
            System.out.println("- " + v.getinfo() + " : " + v.getfee() + " EGP");
        }

    
    }
}
