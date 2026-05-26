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
public class Queue2 {
        static int maxSize = 10; // Kapasitas loket
    static int[] antrian = new int[maxSize];
    static int rear = -1;
    static int currentSize = 0;

    // Menu a: Ambil nomor antrian (Enqueue)
    public static void ambilNomor(int nomor) {
        if (currentSize < maxSize) {
            rear++;
            antrian[rear] = nomor;
            currentSize++;
            System.out.println("Ambil nomor: " + nomor);
        } else {
            System.out.println("Maaf, antrean loket sudah penuh.");
        }
    }

    // Menu b: Panggil antrian (Dequeue)
    public static void panggilAntrian() {
        if (currentSize > 0) {
            System.out.println("Panggil -> nomor " + antrian[0]);
            // Geser antrean ke depan
            for (int i = 0; i < rear; i++) {
                antrian[i] = antrian[i + 1];
            }
            rear--;
            currentSize--;
        } else {
            System.out.println("Antrian kosong");
        }
    }

    // Menu c: Tampilkan antrian yang menunggu (Display)
    public static void tampilkanAntrian() {
        if (currentSize == 0) {
            System.out.println("Tidak ada antrean yang menunggu.");
        } else {
            System.out.print("Antrean saat ini: ");
            for (int i = 0; i <= rear; i++) {
                System.out.print(antrian[i] + (i == rear ? "" : ", "));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan, nomor;

        do {
            System.out.println("\n--- SIMULASI LOKET ---");
            System.out.println("1. Ambil Nomor Antrian");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nomor antrean: ");
                    nomor = input.nextInt();
                    ambilNomor(nomor);
                    break;
                case 2:
                    panggilAntrian();
                    break;
                case 3:
                    tampilkanAntrian();
                    break;
            }
        } while (pilihan != 4);
        input.close();
    }
}
