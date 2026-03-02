/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask4;

/**
 *
 * @author lab_services_student
 */


public class IceTask4 {

    public static void showCollege(){
        System.out.println("Name of collage: Emeris");
    }
    
    public static void calculateSum(int num1, int num2){
        System.out.println("Sum is: " + (num1+num2));
    }
    
    public static int multiplyNumbers(int a, int b){
    
    return a*b; 
    }
    
    
    public static void main(String[] args) {
        System.out.println("Hello World!");
        showCollege();
        calculateSum(100,50);
        int results = multiplyNumbers(10,99);
        System.out.println("The answer is:" + results);
    }
}
