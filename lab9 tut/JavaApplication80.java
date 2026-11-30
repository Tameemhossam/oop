/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication80;


public class JavaApplication80 {

    
    public static void main(String[] args) {
   
           Empolyee p2 = new Manager("maadi" ,"t" , 3000);
          p2.displayinfo();
          if(p2 instanceof Manager){
           Empolyee s2 = (Empolyee) p2;
           s2.displayinfo();
    }
    
}}
