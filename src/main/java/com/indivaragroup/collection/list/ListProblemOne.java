package com.indivaragroup.collection.list;

import java.util.ArrayList;
import java.util.List;

public class ListProblemOne {
    public static void tampilkanData(List data) {
        data.add("Data Tidak Sengaja");
        System.out.println("Data dalam method:" + data);
    }

    public static void main(String[] args) {
        ArrayList data = new ArrayList();
        data.add("Budi");
        data.add("Siti");

        System.out.println("Sebelum method dipanggil: " + data);
        tampilkanData(data);
        System.out.println("Sesudah method dippanggil: " + data);
    }
}
