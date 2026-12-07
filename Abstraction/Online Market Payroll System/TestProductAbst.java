/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testproductabst;

/**
 *
 * @author DELL
 */
public class TestProductAbst {

    public static void main(String[] args)
    {
       
     Product [] pdct = new Product[3];
     pdct[0]= new Electronics("usb",1200,5);
     pdct[1]= new Electronics("usb",1200,5);
     pdct[2]= new Electronics("usb",1200,5);
     
     for(int i=0; i<pdct.length;i++)
     {
         pdct[i].displayinfo();
         System.out.printf(" final price : %f\n",pdct[i].finalPrice()); 
     }
     

        
        
        
        
        
    }
}
