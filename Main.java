package com.tgs2r;

import java.util.Scanner;
import java.util.Locale;
import java.text.NumberFormat;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        Locale indonesia = new Locale("id", "ID");
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(indonesia);

        String golongan;
        int jamLembur;
        double gajiPokok = 0;
        double gajiLembur = 0;

        while (true) {
            System.out.print("Masukkan golongan (A/B/C):");
            golongan = input.next().toUpperCase();

            if (!golongan.equals("A") &&
                !golongan.equals("B") &&
                !golongan.equals("C")) {
                    System.out.println("Golongan tidak valid. Silahkan masukkan golongan yang benar");
        }else{
            break;
        }
    }
    while(true){
        System.out.print("Masukkan jam Lembur Karyawan : ");
        jamLembur = input.nextInt();
        if(jamLembur >= 1) {
            break;
        }else{
            System.out.println("Jam lembur tidak valid. Silahkan masukkan jam lembur yang benar");
        }
    }
    switch (golongan) {
        case "A":
            gajiPokok = 5000000;
            break;
        case "B":
            gajiPokok = 6500000;
            break;
        case "C":
            gajiPokok = 9500000;
            break;
        default:
            break;
    }
    double persenanLembur;
    if (jamLembur == 1){
        persenanLembur = 0.30;
    }else if (jamLembur == 2){
        persenanLembur = 0.32;
    }else if (jamLembur == 3){
        persenanLembur = 0.34;
    }else if (jamLembur == 4){
        persenanLembur = 0.36;
    }else{
        persenanLembur = 0.38;
    }
    gajiLembur = gajiPokok * persenanLembur;
    double totalPenghasilan = gajiPokok + gajiLembur;

    System.out.println("----------TOTAL PENGHASILAN KARYAWAN--------------");
    System.out.println();
    System.out.println("Golongan:" + golongan);
    System.out.println("Gaji Pokok:" + rupiah.format(gajiPokok));
    System.out.println("Gaji Lembur:" + rupiah.format(gajiLembur));
    System.out.println("Total Penghasilan:" + rupiah.format(totalPenghasilan));

    input.close();
    
    }
}