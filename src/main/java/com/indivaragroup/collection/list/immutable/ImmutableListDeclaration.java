package com.indivaragroup.collection.list.immutable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImmutableListDeclaration {
    public static void main(String[] args) {
        // Cara 1: list kosong immutable
        List list1 = Collections.emptyList();

        // Cara 2: list dengan 1 elemen
        List list2 = Collections.singletonList("Apel");

        // Cara 3: cara modern Java 9+
        List list3 = List.of("Apel", "Mangga", "Jeruk");

        // Cara 4: konversi dari list yang ada
        List existingList = new ArrayList<>();
        existingList.add("Pisang");
        existingList.add("Semangka");
        List list4 = Collections.unmodifiableList(existingList);

    }
}
