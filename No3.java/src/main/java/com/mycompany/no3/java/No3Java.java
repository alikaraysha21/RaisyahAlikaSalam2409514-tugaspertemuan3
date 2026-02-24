package com.mycompany.no3.java;

import java.util.Scanner;

public class No3Java {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM BIAYA PARKIR ===");

        System.out.print("Jam Masuk (1-12): ");
        int masuk = input.nextInt();

        System.out.print("Jam Keluar (1-12): ");
        int keluar = input.nextInt();

        int lamaParkir;

        // Menghitung lama parkir
        if (keluar >= masuk) {
            lamaParkir = keluar - masuk;
        } else {
            lamaParkir = (12 - masuk) + keluar;
        }

        int tarif;

        // Menghitung tarif
        if (lamaParkir <= 2) {
            tarif = 1500;
        } else {
            tarif = 1500 + ((lamaParkir - 2) * 1000);
        }

        System.out.println("Lama Parkir: " + lamaParkir + " jam");
        System.out.println("Tarif Parkir: Rp " + tarif);

        input.close();
    }
}