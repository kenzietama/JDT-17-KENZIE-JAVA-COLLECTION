package com.indivaragroup;

import com.indivaragroup.employee.v2.EmployeeServiceV2;
import com.indivaragroup.employee.v3.EmployeeServiceV3;

public class Main {
    public static void main(String[] args) {
//        JavCollection app = new JavCollection();
//        app.input();

        // 2 kelas, 1 kelas objek pegawai isinya nama alamat gaji, jenis kelamin (, alamat = kota, ada yang single ada yang multiple
        // main class nya buat 10 data yang isinya alamat
        // buat beberapa function terpisah, pertama sort berdasarkan nama asc
        // kedua filter berdasarkan jenis kelamin: print pria berapa, perempuan berapa
        // ketiga sort berdasarkan kota, output jkt berapa, bandung berapa, yang sendiri sendiri berapa
        // buat sort manual logic urutkan gaji terbesar ke terkecil

        // remake project ini se clean mungkin code nya (diduplicate) yang dikumpulkan ya 2 ini before & after
        // jangan pakai stream dulu, pakai comparator, collection dll, sort list

//        EmployeeServiceV2 service = new EmployeeServiceV2();
//        service.sortByName();
//        System.out.println();
//        service.countByGender();
//        System.out.println();
//        service.countByAddress();
//        System.out.println();
//        service.sortBySalary();

        EmployeeServiceV3 service = new EmployeeServiceV3();
        service.sortByName();
        System.out.println();
        service.countByGender();
        System.out.println();
        service.countByAddress();
        System.out.println();
        service.sortBySalary();
    }
}