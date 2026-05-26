/*
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan6;
 import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Queue {

    // Inisialisasi array dan variabel kontrol
    static int maxSize = 5;
    static int[] queue = new int[maxSize];
    static int front = 0;
    static int rear = -1;
    static int currentSize = 0;

    // Method untuk menambah data (Enqueue)
    public static void enqueue(int data) {
        if (currentSize < maxSize) {
            rear++;
            queue[rear] = data;
            currentSize++;
            System.out.println("Data " + data + " berhasil masuk ke antrian.");
        } else {
            System.out.println("Antrian Penuh! Tidak bisa menambah data.");
        }
    }

    // Method untuk menghapus data (Dequeue)
    public static void dequeue() {
        if (currentSize > 0) {
            System.out.println("Data " + queue[front] + " berhasil keluar dari antrian.");
            // Geser elemen ke depan (Shift)
            for (int i = 0; i < rear; i++) {
                queue[i] = queue[i + 1];
            }
            rear--;
            currentSize--;
        } else {
            System.out.println("Antrian Kosong! Tidak ada data untuk dihapus.");
        }
    }

    // Method untuk menampilkan isi queue (Display)
    public static void display() {
        if (currentSize == 0) {
            System.out.println("Antrian saat ini kosong.");
        } else {
            System.out.print("Isi Antrian: ");
            for (int i = 0; i <= rear; i++) {
                System.out.print("[" + queue[i] + "] ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan, data;

        do {
            System.out.println("\n=== MENU QUEUE ===");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Pilih menu (1-4): ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan angka: ");
                    data = input.nextInt();
                    enqueue(data);
                    break;
                case 2:
                    dequeue();
                    break;
                case 3:
                    display();
                    break;
                case 4:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 4);
        
        input.close();
    }
}   

