package com.example.pbo_elearning11;
import java.util.ArrayList;

public class Latihan1_WrapperClass {
    public static void main (String[] args) {
        //ArrayList String yg berisi angka
        ArrayList<String> listTeks = new ArrayList<>();
        listTeks.add("10");
        listTeks.add("20");
        listTeks.add("30");

        //ArrayList Integer untuk menampung hasil konversi
        ArrayList<Integer> listAngka = new ArrayList<>();

        //Mengubah string ke int
        for (String s : listTeks) {
            int angka = Integer.parseInt(s);
            listAngka.add(angka);
        }

        System.out.println("Hasil Konversi: " + listAngka);
    }
}
