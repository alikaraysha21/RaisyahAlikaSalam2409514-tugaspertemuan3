package com.mycompany.no1.java;

import java.util.Scanner;

public class No1Java {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM CEK BILANGAN RIBUAN ===");

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        System.out.print("Masukkan angka ketiga: ");
        int c = input.nextInt();

        // Cek angka pertama
        if (a >= 1000 && a <= 9999) {
            System.out.println(a + " adalah bilangan ribuan");
        } else {
            System.out.println(a + " bukan bilangan ribuan");
        }

        // Cek angka kedua
        if (b >= 1000 && b <= 9999) {
            System.out.println(b + " adalah bilangan ribuan");
        } else {
            System.out.println(b + " bukan bilangan ribuan");
        }

        // Cek angka ketiga
        if (c >= 1000 && c <= 9999) {
            System.out.println(c + " adalah bilangan ribuan");
        } else {
            System.out.println(c + " bukan bilangan ribuan");
        }

        input.close();
    }
}