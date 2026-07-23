/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fawrytask;

/**
 *
 * @author yasmi
 */
public class Violation {
    private String info;
    private int fee;
    
    public Violation(String info,int fee){
    this.fee=fee;
    this.info=info;
    }
    public String getinfo(){
    return info;
    }
    
    public int getfee(){
    return fee;
    }
}
