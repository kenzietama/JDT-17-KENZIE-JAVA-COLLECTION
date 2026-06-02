package com.indivaragroup.collection.map;

import java.util.SortedMap;
import java.util.TreeMap;

public class ContohSortedMap {
    public static void main(String[] args) {
        TreeMap nilaiMahasiswa = new TreeMap();
        // Tambah data acak
        nilaiMahasiswa.put("Citra", 88);
        nilaiMahasiswa.put("Andi", 75);
        nilaiMahasiswa.put("Budi", 92);
        nilaiMahasiswa.put("Dewi", 85);
        // Print hasilnya (otomatis terurut A-Z berdsarkan key
        System.out.println("Isi TreeMap: " + nilaiMahasiswa);
        // mengambil key terkecil dab terbesar
        System.out.println("Key pertama: " + nilaiMahasiswa.firstKey());
        System.out.println("Key terakhir: " + nilaiMahasiswa.lastKey());
        // Ambil semua data dengan key < "C"
        SortedMap<String, Integer> dataSebelumC = nilaiMahasiswa.headMap("C");
        System.out.println("headMap(\"C\"): " + dataSebelumC);
        // Ambil semua data dengan key >= "C"
        SortedMap<String, Integer> dataMulaiC = nilaiMahasiswa.tailMap("C");
        System.out.println("tailMap(\"C\"): " + dataMulaiC);
    }
}
