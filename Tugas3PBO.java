/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugas3pbo;

/**
 *
 * @author LENOVO
 */

import java.util.Scanner;

public class Tugas3PBO {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
                
        System.out.println("Masukkan nilai n ( n >= 1): ");
        int n = input.nextInt();
        
        if (n >= 1) {
            System.out.println("Bilangan yang muncul yaitu : ");
            
            for (int i=1; i<=n; i++) {
                System.out.println(i+"");
            }
            System.out.println("\nSelesai");
        }else{
            System.out.println("Angka yang anda masukkan harus lebih besar atau sama dengan 1");
        }
        input.close();
    }
}
