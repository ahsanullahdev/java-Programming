/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testproductabst;

/**
 *
 * @author DELL
 */
public abstract class Product
{
   protected String productName;
   protected double productPrc;
   protected int availableQty;
   
   public Product(String pnm,double ppc,int qty)
   {
       this.productName=pnm;
       this.productPrc=ppc;
       this.availableQty= qty;
       
   }
   
   public abstract void displayinfo();
   public abstract double finalPrice();
  
           
           
}
