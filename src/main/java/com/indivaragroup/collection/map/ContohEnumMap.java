package com.indivaragroup.collection.map;

import com.indivaragroup.collection.set.enumset.Hari;

import java.util.EnumMap;
import java.util.Map;

public class ContohEnumMap {
    public static void main(String[] args) {
        EnumMap<Hari, String> jadwal = new EnumMap<>(Hari.class);

        // Tambah data
        jadwal.put(Hari.SENIN, "Meeting");
        jadwal.put(Hari.RABU, "Workshop");
        jadwal.put(Hari.JUMAT, "Review");

        // Print semua jadwal
        for (Map.Entry<Hari, String> entry : jadwal.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // Ambil jadwal hari tertentu
        System.out.println("Jadwal RABU: " + jadwal.get(Hari.RABU));

        // Cek apakah hari tertentu ada jadwal
        System.out.println("Apakah ada jadwal di KAMIS? " + jadwal.containsKey(Hari.KAMIS));
    }
}
