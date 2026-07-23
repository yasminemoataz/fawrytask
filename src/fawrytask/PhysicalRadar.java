/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fawrytask;

import java.time.LocalDate;

/**
 *
 * @author yasmi
 */

public class PhysicalRadar {
   private String platenumber;
   private LocalDate date=LocalDate.now();
   private  double speed;
   private  boolean seatbealt;
   private CarType cartype;
   
   
   public PhysicalRadar(String platenumber,LocalDate date, CarType carType, double speed, boolean seatbel){

    this.cartype=carType;
    this.date=date;
    this.platenumber=platenumber;
    this.speed=speed;
    this.seatbealt=seatbel;
}
   
   
    public String getplatenumber(){return platenumber;}
    public double getspeed(){return speed;}
    public boolean isseatbealt(){return seatbealt;}
    public CarType getcartype(){return cartype;}
    public LocalDate getDate() { return date; }


   
}
