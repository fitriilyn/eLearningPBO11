package com.example.pbo_elearning11;
import java.io.FileWriter;
import  java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Latihan4_FileWriting {
    public static void main (String[] args) {
        try {
            //menyiapkan file
            FileWriter penulis = new FileWriter("log.txt", true);

            //mengambil waktu sekarang
            LocalDateTime waktuSekarang = LocalDateTime.now();
            DateTimeFormatter formatWaktu = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String waktuFormat = waktuSekarang.format(formatWaktu);

            //pesan yang dicatat
            String pesan = "User menjalankan program Latihan 4";

            //ditulis ke file
            penulis.write("[" + waktuFormat + "] " + pesan + "\n");

            penulis.close();

            System.out.println("Aktivitas berhasil dicatat di data.txt!");

        } catch (IOException e) {
            System.out.println("Terjadi error saat menulis file");
        }
    }
}
