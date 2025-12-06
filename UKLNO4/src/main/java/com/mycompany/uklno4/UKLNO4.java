/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklno4;

/**
 *
 * @author LOQ
 */

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class UKLNO4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        
        int angkaRandom = rand.nextInt(100) + 1; // angka 1 - 100
        ArrayList<Integer> tebakanUser = new ArrayList<>();

        int tebakan = 0;

        System.out.println("=== Permainan Tebak Angka ===");
        System.out.println("Saya sudah memilih angka antara 1 sampai 100.");
        System.out.println("Coba tebak!");

        while (tebakan != angkaRandom) {
            System.out.print("Masukkan tebakan: ");
            tebakan = input.nextInt();

            tebakanUser.add(tebakan);

            if (tebakan > angkaRandom) {
                System.out.println("Tebakan terlalu tinggi!");
            } else if (tebakan < angkaRandom) {
                System.out.println("Tebakan terlalu rendah!");
            } else {
                System.out.println("Anda menebak dengan benar!");
            }
        }

        // Tampilkan semua tebakan user
        System.out.println("\nDaftar semua tebakan Anda:");
        for (int t : tebakanUser) {
            System.out.print(t + " ");
        }

        System.out.println("\nPermainan selesai.");
    }
}
