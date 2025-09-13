/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.posttestpbo2.service;

import com.mycompany.posttestpbo2.model.TempatWisata;
import java.util.ArrayList;

public class WisataService {
    private ArrayList<TempatWisata> daftarWisata = new ArrayList<>();

    public WisataService() {
        // Data default (20 tempat wisata di Kaltim)
        daftarWisata.add(new TempatWisata("Lamin Etam", "Samarinda", "Budaya"));
        daftarWisata.add(new TempatWisata("Bukit Bangkirai", "Kutai Kartanegara", "Alam"));
        daftarWisata.add(new TempatWisata("Danau Labuan Cermin", "Berau", "Alam"));
        daftarWisata.add(new TempatWisata("Masjid Islamic Center", "Samarinda", "Religi"));
        daftarWisata.add(new TempatWisata("Pulau Derawan", "Berau", "Bahari"));
        daftarWisata.add(new TempatWisata("Goa Haji Mangku", "Kepulauan Derawan", "Alam"));
        daftarWisata.add(new TempatWisata("Air Terjun Jantur Inar", "Kutai Barat", "Alam"));
        daftarWisata.add(new TempatWisata("Museum Mulawarman", "Tenggarong", "Sejarah"));
        daftarWisata.add(new TempatWisata("Taman Nasional Kutai", "Kutai Timur", "Konservasi"));
        daftarWisata.add(new TempatWisata("Air Terjun Telaga Biru", "Kutai Timur", "Alam"));
        daftarWisata.add(new TempatWisata("Gunung Embun", "Balikpapan", "Alam"));
        daftarWisata.add(new TempatWisata("Pantai Melawai", "Balikpapan", "Bahari"));
        daftarWisata.add(new TempatWisata("Pantai Lamaru", "Balikpapan", "Bahari"));
        daftarWisata.add(new TempatWisata("Air Terjun Pinang Seribu", "Samarinda", "Alam"));
        daftarWisata.add(new TempatWisata("Taman Tepian Mahakam", "Samarinda", "Kota"));
        daftarWisata.add(new TempatWisata("Desa Budaya Pampang", "Samarinda", "Budaya"));
        daftarWisata.add(new TempatWisata("Danau Nyadeng", "Samarinda", "Alam"));
        daftarWisata.add(new TempatWisata("Pantai Tanjung Batu", "Berau", "Bahari"));
        daftarWisata.add(new TempatWisata("Pulau Kakaban (Danau Ubur-Ubur)", "Berau", "Bahari"));
        daftarWisata.add(new TempatWisata("Pulau Maratua", "Berau", "Bahari"));
    }

    // CREATE
    public void tambahWisata(TempatWisata wisata) {
        daftarWisata.add(wisata);
        System.out.println("✔ Tempat wisata berhasil ditambahkan!");
    }

    // READ
    public void tampilkanWisata() {
        if (daftarWisata.isEmpty()) {
            System.out.println("✘ Belum ada data tempat wisata.");
        } else {
            System.out.println("\n=== Daftar Tempat Wisata Kalimantan Timur ===");
            for (int i = 0; i < daftarWisata.size(); i++) {
                TempatWisata w = daftarWisata.get(i);
                System.out.println((i + 1) + ". " + w.getNama() +
                                   " | Lokasi: " + w.getLokasi() +
                                   " | Kategori: " + w.getKategori());
            }
        }
    }

    // UPDATE
    public void updateWisata(int index, TempatWisata wisataBaru) {
        if (index >= 0 && index < daftarWisata.size()) {
            daftarWisata.set(index, wisataBaru);
            System.out.println("✔ Data berhasil diupdate!");
        } else {
            System.out.println("✘ Indeks tidak valid!");
        }
    }

    // DELETE
    public void hapusWisata(int index) {
        if (index >= 0 && index < daftarWisata.size()) {
            daftarWisata.remove(index);
            System.out.println("✔ Data berhasil dihapus!");
        } else {
            System.out.println("✘ Indeks tidak valid!");
        }
    }

    public int getJumlahWisata() {
        return daftarWisata.size();
    }
}
