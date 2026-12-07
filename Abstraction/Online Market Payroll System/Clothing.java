/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testproductabst;

/**
 *
 * @author DELL
 */
public class Clothing extends Product 
{
    public Clothing(String pnm,double ppc,int qty)
    {
        super(pnm,ppc,qty);
              
    }
    @Override
     public double finalPrice()
     {
         return super.productPrc-(super.productPrc*(15/100));
     }
     @Override
    public void displayinfo()
    {
        System.out.println("----------------------clothing--------------------");
        System.out.printf("product name : %s\n",super.productName);  
        System.out.printf("original price : %f\n ",super.productPrc);
        System.out.printf("total quantity  :%d \n ",super.availableQty);
        System.out.printf("discount applied is 15%");
        System.out.printf("final price : %f\n ",this.finalPrice());
        
    }
    
    
    
    
    
    
    
}
