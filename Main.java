/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.posttestpbo2.main;

import com.mycompany.posttestpbo2.model.TempatWisata;
import com.mycompany.posttestpbo2.service.WisataService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WisataService service = new WisataService();
        int pilihan;

        do {
            System.out.println("\n=== Manajemen Tempat Wisata Kaltim ===");
            System.out.println("1. Tambah Tempat Wisata");
            System.out.println("2. Lihat Daftar Wisata");
            System.out.println("3. Update Data Wisata");
            System.out.println("4. Hapus Data Wisata");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine(); // Buang newline

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Wisata   : ");
                    String nama = sc.nextLine();
                    System.out.print("Lokasi        : ");
                    String lokasi = sc.nextLine();
                    System.out.print("Kategori      : ");
                    String kategori = sc.nextLine();

                    service.tambahWisata(new TempatWisata(nama, lokasi, kategori));
                    break;

                case 2:
                    service.tampilkanWisata();
                    break;

                case 3:
                    service.tampilkanWisata();
                    if (service.getJumlahWisata() > 0) {
                        System.out.print("Pilih nomor wisata yang mau diupdate: ");
                        int idx = sc.nextInt() - 1;
                        sc.nextLine();
                        System.out.print("Nama Baru     : ");
                        String namaBaru = sc.nextLine();
                        System.out.print("Lokasi Baru   : ");
                        String lokasiBaru = sc.nextLine();
                        System.out.print("Kategori Baru : ");
                        String kategoriBaru = sc.nextLine();

                        service.updateWisata(idx, new TempatWisata(namaBaru, lokasiBaru, kategoriBaru));
                    }
                    break;

                case 4:
                    service.tampilkanWisata();
                    if (service.getJumlahWisata() > 0) {
                        System.out.print("Pilih nomor wisata yang mau dihapus: ");
                        int idx = sc.nextInt() - 1;
                        service.hapusWisata(idx);
                    }
                    break;

                case 5:
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default:
                    System.out.println("⚠ Pilihan tidak valid.");
            }
        } while (pilihan != 5);

        sc.close();
    }
}
