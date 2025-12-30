package com.example.pbo_elearning11;

enum Level {
    BEGINNER(0), INTERMEDIATE(100), EXPERT(500);

    //variabel untuk menyimpan poin
    private final int poinMinimal;

    Level(int poin) {
        this.poinMinimal = poin;
    }

    //fungsi untuk mengambil angka poinnya
    public int getPoinMinimal() {
        return poinMinimal;
    }
}

public class Latihan2_Enum {
    public static void main(String[] args) {
        Level statusUser = Level.INTERMEDIATE;

        System.out.println("Status: " + statusUser);
        System.out.println("Poin yang dibutuhkan: " + statusUser.getPoinMinimal());
    }
}
