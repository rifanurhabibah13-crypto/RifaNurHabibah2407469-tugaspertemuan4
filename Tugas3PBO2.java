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

public class Tugas3PBO2 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Menampilkan Banyaknya Bilangan Ganjil ===");
        System.out.println("Masukkan bilangan untuk batas awal: ");
        int awal = input.nextInt();
        
        System.out.println("Masukkan bilangan untuk batas akhir: ");
        int akhir = input.nextInt();
        
        System.out.println("Berikut daftar bilangan ganjilnya : ");
        for (int i = awal; i <= akhir; i++) {
            if (i % 2 != 0){
                System.out.println(i+"");
            }
        }
        input.close();
    }
}
