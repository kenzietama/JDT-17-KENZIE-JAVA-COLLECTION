package com.indivaragroup.collection.set.immutable;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class ExampleImmutableSet {
    public static void main(String[] args) {
        // Cara 1: set kosong immutable
        Set setKosong = Collections.emptySet();

        // Cara 2: set dengan 1 elemen
        Set setSatu = Collections.singleton("Apel");

        // Cara 3: cara moden Java 9+
        Set setModern = Set.of("Apel", "Mangga", "Jeruk");

        // Cara 4: konversi dari set yang ada
        Set existingSet = new LinkedHashSet<>();
        existingSet.add("Semangka");
        existingSet.add("Pisang");
        Set setTidakBisaDiubah = Collections.unmodifiableSet(existingSet);

        System.out.println("setKosong: " + setKosong);
        System.out.println("setSatu: " + setSatu);
        System.out.println("setModern: " + setModern);
        System.out.println("setTidakBisaDiubah: " + setTidakBisaDiubah);
    }
}
