package com.example.pbo_elearning11;
import java.io.*;
import java.util.Scanner;

enum StatusBuku {
    TERSEDIA, DIPINJAM
}

class Buku {
    String judul;
    String pengarang;
    int tahun;
    StatusBuku status;

    //konstruktor untuk mengisi data buku
    Buku(String judul, String pengarang, int tahun, StatusBuku status) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahun = tahun;
        this.status = status;
    }

    //mengubah data buku jadi baris teks agar bisa disimpan ke file
    public String formatData() {
        return judul + "," + pengarang + "," + status;
    }
}

public class Latihan5_perpus {
    public static void  main(String[] args) {
        //menyimpan data buku baru
        Buku buku1 = new Buku("Laskar Pelangi", "Andrea Hirata", 2005, StatusBuku.TERSEDIA);
        simpanKeFile (buku1);

        Buku buku2 = new Buku("Laut Bercerita", "Leila S.Chudori", 2017, StatusBuku.TERSEDIA);
        simpanKeFile (buku2);

        //mencari buku berdasarkan judul
        System.out.println("\n===== Hasil Pencarian =====");
        cariBuku("Laut Bercerita");
    }

    //fungsi untuk menyimpan ke file
    public static void simpanKeFile(Buku b) {
        try (FileWriter fw = new FileWriter("perpus.txt", true)) {
            fw.write(b.formatData() + "\n");
            System.out.println("Buku " + b.judul + " berhasil disimpan");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan ke file");
        }
    }

    //fungsi untuk membaca dan mencari buku
    public static void cariBuku (String kataKunci) {
        File file = new File("perpus.txt");
        try (Scanner pembaca = new Scanner(file)) {
            boolean ketemu = false;
            while (pembaca.hasNextLine()) {
                String baris = pembaca.nextLine();
                //cek judul buku apakah mengandung kata kunci
                if (baris.toLowerCase().contains(kataKunci.toLowerCase())) {
                    System.out.println("Data ditemukan: " + baris);
                    ketemu = true;
                }
            }
            if (!ketemu) {
                System.out.println("Buku tidak ditemukan");
            }
        } catch (FileNotFoundException e) {
            System.out.println("File database (perpus.txt) belum ada");
        }
    }
}
