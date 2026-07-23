/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fawrytask;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author yasmi
 */
public class Radar {
    private List<Rules> rules;
    private List<Fine> allFines;
    
    public Radar(List<Rules> rules){
    this.rules=rules;
    this.allFines = new ArrayList<>();
    }
    
    public Fine processObservation(PhysicalRadar observation) {
        List<Violation> violations = new ArrayList<>();
        
       for (int i = 0; i < rules.size(); i++) {
        Rules rule = rules.get(i);
        Violation v= rule.check(observation);
        if (v != null) {
            violations.add(v);
        }
         }
    
    if (violations.isEmpty()) {
        return null;
    }
    
    Fine fine = new Fine(observation.getplatenumber(), violations);
    allFines.add(fine);
    return fine;
}
}
