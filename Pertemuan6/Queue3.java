/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Pertemuan6;

import java.util.Scanner;
/**
 *
 * @author FUCKRI
 */
public class Queue3 {
    static int maxSize = 5;
    static String[] antrianCetak = new String[maxSize];
    static int rear = -1;
    static int currentSize = 0;

    // Fungsi a: Tambah dokumen ke antrian (Enqueue)
    public static void tambahDokumen(String namaFile) {
        if (currentSize < maxSize) {
            rear++;
            antrianCetak[rear] = namaFile;
            currentSize++;
            System.out.println("Tambah: " + namaFile);
        } else {
            System.out.println("Buffer penuh! Tunggu hingga dokumen lain selesai dicetak.");
        }
    }

    // Fungsi b: Cetak dokumen (Dequeue)
    public static void cetakDokumen() {
        if (currentSize > 0) {
            System.out.println("Cetak -> " + antrianCetak[0]);
            // Mekanisme pergeseran (Shifting)
            for (int i = 0; i < rear; i++) {
                antrianCetak[i] = antrianCetak[i + 1];
            }
            rear--;
            currentSize--;
        } else {
            System.out.println("Tidak ada dokumen dalam antrian");
        }
    }

    // Fungsi c: Lihat dokumen berikutnya (Peek)
    public static void lihatBerikutnya() {
        if (currentSize > 0) {
            System.out.println("Dokumen berikutnya: " + antrianCetak[0]);
        } else {
            System.out.println("Tidak ada dokumen dalam antrian");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        String file;

        do {
            System.out.println("\n--- BUFFER PRINTER ---");
            System.out.println("1. Tambah Dokumen");
            System.out.println("2. Cetak Dokumen");
            System.out.println("3. Lihat Dokumen Berikutnya");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // Membersihkan buffer scanner

            switch (pilihan) {
                case 1:
                    System.out.print("Nama file: ");
                    file = input.nextLine();
                    tambahDokumen(file);
                    break;
                case 2:
                    cetakDokumen();
                    break;
                case 3:
                    lihatBerikutnya();
                    break;
            }
        } while (pilihan != 4);
        input.close();
    }
    
}
