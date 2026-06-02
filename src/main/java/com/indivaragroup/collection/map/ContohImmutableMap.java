package com.indivaragroup.collection.map;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ContohImmutableMap {
    public static void main(String[] args) {
        // Cara 1: map kosong immutable
        Map mapKosong = Collections.emptyMap();
        // Cara 2: map dengan 1 pasangan key-value
        Map satuData = Collections.singletonMap("key", "value");
        // Cara 3: cara modern Java 9+
        Map mapModern = Map.of("k1", "v1", "k2", "v2", "k3", "v3");
        // Cara 4: konversi dari map yang ada
        Map existingMap = new HashMap<>();
        existingMap.put("nama","Budi");
        existingMap.put("kota","Jakarta");
        Map immutableDariExisting = Collections.unmodifiableMap(existingMap);
        System.out.println("mapKosong = " + mapKosong);
        System.out.println("satuData = " + satuData);
        System.out.println("mapModern = " + mapModern);
        System.out.println("immutableDariExisting = " + immutableDariExisting);
        // Coba tambah data ke immutable map
        try {
            mapKosong.put("x","y");
        } catch (UnsupportedOperationException e) {
            System.out.println("mapKosong tidak bisa diubah: " + e);
        }
        try {
            satuData.put("x","y");
        } catch (UnsupportedOperationException e) {
            System.out.println("satuData tidak bisa diubah: " + e);
        }
        try {
            mapModern.put("x","y");
        } catch (UnsupportedOperationException e) {
            System.out.println("mapModern tidak bisa diubah: " + e);
        }
        try {
            immutableDariExisting.put("x","y");
        } catch (UnsupportedOperationException e) {
            System.out.println("immutableDariExisting tidak bisa diubah: " + e);
        }
    }
}
