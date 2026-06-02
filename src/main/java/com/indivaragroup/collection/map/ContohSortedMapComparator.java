package com.indivaragroup.collection.map;

import java.util.Comparator;
import java.util.TreeMap;

public class ContohSortedMapComparator {
    public static void main(String[] args) {
        // Treemap dengan urutan Z-A
        TreeMap<String, Integer> nilaiMahasiswaZtoA = new TreeMap<>(Comparator.reverseOrder());
        nilaiMahasiswaZtoA.put("Citra", 88);
        nilaiMahasiswaZtoA.put("Andi", 75);
        nilaiMahasiswaZtoA.put("Budi", 92);
        nilaiMahasiswaZtoA.put("Dewi", 85);
        System.out.println("TreeMap urutan Z-A: " + nilaiMahasiswaZtoA);
        // TreeMap berdasrkan panjang string
        TreeMap<String, Integer> nilaiMahasiswaBerdasarkanPanjang = new TreeMap<>(Comparator.comparingInt(String::length));
        nilaiMahasiswaBerdasarkanPanjang.put("Citra", 88);
        nilaiMahasiswaBerdasarkanPanjang.put("Andi", 75);
        nilaiMahasiswaBerdasarkanPanjang.put("Budi", 92);
        nilaiMahasiswaBerdasarkanPanjang.put("Dewi", 85);
        System.out.println("TreeMap berdasarkan panjang key: " + nilaiMahasiswaBerdasarkanPanjang.keySet());
    }
}
