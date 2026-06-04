package com.indivaragroup.employee.v3;

import com.indivaragroup.employee.dto.Employee;
import com.indivaragroup.employee.v2.EmployeeDataProvider;

import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

// 2 kelas, 1 kelas objek pegawai isinya nama alamat gaji, jenis kelamin (, alamat = kota, ada yang single ada yang multiple
// main class nya buat 10 data yang isinya alamat
// buat beberapa function terpisah, pertama sort berdasarkan nama asc
// kedua filter berdasarkan jenis kelamin: print pria berapa, perempuan berapa
// ketiga sort berdasarkan kota, output jkt berapa, bandung berapa, yang sendiri sendiri berapa
// buat sort manual logic urutkan gaji terbesar ke terkecil

// remake project ini se clean mungkin code nya (diduplicate) yang dikumpulkan ya 2 ini before & after
// jangan pakai stream dulu, pakai comparator, collection dll, sort list

// remake lagi pakai stream biar lebih clean

public class EmployeeServiceV3 {
    List<Employee> employees;

    public EmployeeServiceV3() {
        employees = EmployeeDataProvider.seed.get();
    }

    public void sortByName() {
        employees
                .stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(Employee::print);
    }

    public void countByGender() {
        employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()))
                .forEach((key, value) -> System.out.printf("Jumlah %s: %d %n", key == 'L' ? "Laki-laki" : "Perempuan", value));
    }

    public void countByAddress() {
        employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getAddress, Collectors.counting()))
                .forEach((key, value) -> System.out.println("Jumlah karyawan dengan alamat kota " + key + ": " + value));
    }

    public void sortBySalary() {
        employees
                .stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .forEach(Employee::print);
    }
}

