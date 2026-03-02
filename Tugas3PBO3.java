/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugas3pbo;

/**
 *
 * @author LENOVO
 */
import java.util.Scanner;

public class Tugas3PBO3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Perhitungan Faktorial Bilangan ===");
        System.out.println("Masukkan nilai n (n >= 0): ");
        int n = input.nextInt();
        
        long hasil = 1;
        
        if (n < 0) {
            System.out.println("Angka yang anda masukkan tidak valid!");
        }else{
            System.out.println(n +"! = ");
            
            if (n == 0) {
                System.out.println("1");
            }else{
                for (int i = n; i >= 1; i--){
                    hasil *= i;
                    System.out.print(i);
                    
                    if (i > 1){
                        System.out.print("*");
                    }
                }
            }
            System.out.println("=" + hasil);
        }
        input.close();
    }
}
    
