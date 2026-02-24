package com.mycompany.no2.java;

import java.util.Scanner;

public class No2Java {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM MENENTUKAN NILAI TERBESAR ===");

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        System.out.print("Masukkan angka ketiga: ");
        int c = input.nextInt();

        int terbesar;

        if (a >= b && a >= c) {
            terbesar = a;
        } else if (b >= a && b >= c) {
            terbesar = b;
        } else {
            terbesar = c;
        }

        System.out.println("Nilai terbesar adalah: " + terbesar);

        input.close();
    }
}