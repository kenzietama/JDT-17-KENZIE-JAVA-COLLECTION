package com.indivaragroup.employee.v2;

import com.indivaragroup.employee.dto.Employee;

import java.util.List;
import java.util.Comparator;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

// 2 kelas, 1 kelas objek pegawai isinya nama alamat gaji, jenis kelamin (, alamat = kota, ada yang single ada yang multiple
// main class nya buat 10 data yang isinya alamat
// buat beberapa function terpisah, pertama sort berdasarkan nama asc
// kedua filter berdasarkan jenis kelamin: print pria berapa, perempuan berapa
// ketiga sort berdasarkan kota, output jkt berapa, bandung berapa, yang sendiri sendiri berapa
// buat sort manual logic urutkan gaji terbesar ke terkecil

// remake project ini se clean mungkin code nya (diduplicate) yang dikumpulkan ya 2 ini before & after
// jangan pakai stream dulu, pakai comparator, collection dll, sort list

public class EmployeeServiceV2 {
    List<Employee> employees;

    public EmployeeServiceV2() {
        employees = EmployeeDataProvider.seed.get();
    }

    public void sortByName() {
        employees.sort(Comparator.comparing(Employee::getName));
        for (Employee employee : employees) {
            employee.print();
        }
    }

    public void countByGender() {
        int countL = 0;
        for (Employee employee : employees) {
            if (employee.getGender() == 'L') {
                countL++;
            }
        }
        System.out.println("Jumlah laki-laki: " + countL);
        System.out.println("Jumlah perempuan: " + (employees.size()-countL));
    }

    public void countByAddress() {
        Map<String, Integer> cityData = new HashMap<>();
        for (Employee employee : employees) {
            cityData.merge(employee.getAddress(), 1, Integer::sum);
        }
        for (Map.Entry<String, Integer> entry : cityData.entrySet()) {
            System.out.println("Jumlah karyawan dengan alamat kota " + entry.getKey() + ": " + entry.getValue());
        }
    }

    public void sortBySalary() {
        employees.sort(Comparator.comparing(Employee::getSalary));
        Collections.reverse(employees);
        for (Employee employee : employees) {
            employee.print();
        }
    }
}
