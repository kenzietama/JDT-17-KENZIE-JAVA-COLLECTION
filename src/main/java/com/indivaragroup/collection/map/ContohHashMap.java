package com.indivaragroup.collection.map;

import java.util.HashMap;
import java.util.Map;

public class ContohHashMap {
    public static void main(String[] args) {
        HashMap<String, Integer> nilaiMahasiswa =  new HashMap<>();
        // Tambah data
        nilaiMahasiswa.put("Budi", 85);
        nilaiMahasiswa.put("Siti", 92);
        nilaiMahasiswa.put("Andi", 78);
        // Print semua data
        System.out.println("Semua data nilai mahasiswa:");
        System.out.println(nilaiMahasiswa);
        // Ambil nilai Siti dengan get()
        System.out.println("Nilai siti: " + nilaiMahasiswa.get("Siti"));
        // Update nilai Budi dengan put() (key sama)
        nilaiMahasiswa.put("Budi", 90);
        // Cek apakah "Andi" ada dengan containsKey()
        System.out.println("Apakah Andi ada? " + nilaiMahasiswa.containsKey("Andi"));
        // Hapus "Andi" dengan remove()
        nilaiMahasiswa.remove("Andi");
        // Loop semua data menggunakan entrySet()
        System.out.println("Data setelah update dan hapus: ");
        for (Map.Entry<String, Integer> entry : nilaiMahasiswa.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
