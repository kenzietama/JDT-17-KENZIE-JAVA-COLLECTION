package com.indivaragroup.iterator.exam;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExampleIterator {
    public static void getExampleIterator(String[] args) {
        List<String> buah = new ArrayList();
        buah.add("Apel");
        buah.add("Mangga");
        buah.add("Jeruk");

        Iterator<String> iterator = buah.iterator();

        // Iterasi menggunakan Iterator
        while (iterator.hasNext()) {
            String item = iterator.next();

            // Hapus "Mangga" saat iterasi berlangsung
            if (item.equals("Mangga")) {
                iterator.remove();
            } else {
                System.out.println("Buah: " + item);
            }
        }
    }
}
