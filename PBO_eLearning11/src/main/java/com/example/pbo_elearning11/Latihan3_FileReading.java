package com.example.pbo_elearning11;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Latihan3_FileReading {
    public static void main(String[] args) {
        //menentukan file yang mau dibaca
        File fileInput = new File("nilai.txt");

        try {
            Scanner pembaca = new Scanner(fileInput);

            String namaTertinggi = "";
            int nilaiMax = -1;

            //loop, seama masih ada baris berikutnya
            while (pembaca.hasNextLine()) {
                String dataBaris = pembaca.nextLine();

                //memotong teks berdasarkan koma
                String[] data = dataBaris.split(",");

                String nama = data[0];
                int nilai = Integer.parseInt(data[1]);

                //logika mencari yang terbesar
                if (nilai > nilaiMax) {
                    nilaiMax = nilai;
                    namaTertinggi = nama;
                }
            }

            System.out.println("Mahasiswa dengan nilai tertinggi adalah: " + namaTertinggi);
            System.out.println("Dengan nilai: " + nilaiMax);

            pembaca.close(); //penutup scanner

        } catch (FileNotFoundException e) {
            System.out.println("Error: ile 'nilai.txt' tidak ditemukan!");
        }
    }
}
