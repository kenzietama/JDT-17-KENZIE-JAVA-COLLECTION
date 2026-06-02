package com.indivaragroup.employee.v1;

import com.indivaragroup.employee.dto.Employee;

import java.util.ArrayList;
import java.util.List;

// 2 kelas, 1 kelas objek pegawai isinya nama alamat gaji, jenis kelamin (, alamat = kota, ada yang single ada yang multiple
// main class nya buat 10 data yang isinya alamat
// buat beberapa function terpisah, pertama sort berdasarkan nama asc
// kedua filter berdasarkan jenis kelamin: print pria berapa, perempuan berapa
// ketiga sort berdasarkan kota, output jkt berapa, bandung berapa, yang sendiri sendiri berapa
// buat sort manual logic urutkan gaji terbesar ke terkecil

// remake project ini se clean mungkin code nya (diduplicate) yang dikumpulkan ya 2 ini before & after
// jangan pakai stream dulu, pakai comparator, collection dll, sort list

public class EmployeeServiceV1 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Budi Santoso", 'L', "Jakarta", 8000000));
        employees.add(new Employee("Siti Aminah", 'P', "Jakarta", 9500000));
        employees.add(new Employee("Andi Wijaya", 'L', "Surabaya", 7500000));
        employees.add(new Employee("Dewi Lestari", 'P', "Yogyakarta", 8200000));
        employees.add(new Employee("Rizky Pratama", 'L', "Surabaya", 12000000));
        employees.add(new Employee("Putri Indah", 'P', "Bandung", 6500000));
        employees.add(new Employee("Agus Prasetyo", 'L', "Jakarta", 7000000));
        employees.add(new Employee("Mega Utami", 'P', "Bandung", 11000000));
        employees.add(new Employee("Fajar Hidayat", 'L', "Yogyakarta", 8800000));
        employees.add(new Employee("Kartika Sari", 'P', "Surabaya", 9200000));

        sortByName(employees);
        System.out.println("-------------------------------------------------------------------------------------------");
        filterByGender(employees);
        System.out.println("-------------------------------------------------------------------------------------------");
        sortByAddress(employees);
        System.out.println("-------------------------------------------------------------------------------------------");
        sortBySalary(employees);
    }

    public static void sortByName(List<Employee> employees) {
        int n = employees.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Compare current name with the next name
                if (employees.get(j).getName().compareTo(employees.get(j + 1).getName()) > 0) {
                    // Swap the employee objects
                    Employee temp = employees.get(j);
                    employees.set(j, employees.get(j + 1));
                    employees.set(j + 1, temp);
                }
            }
        }
        for (Employee employee : employees) {
            employee.print();
        }
    }

    public static void filterByGender(List<Employee> employees) {
        int countL = 0;
        int countP = 0;
        for (Employee employee : employees) {
            if (employee.getGender() == 'L') {
                employee.print();
                countL++;
            }
        }
        System.out.println("Jumlah laki-laki: " + countL + "\n");
        for (Employee employee : employees) {
            if (employee.getGender() == 'P') {
                employee.print();
                countP++;
            }
        }
        System.out.println("Jumlah perempuan: " + countP);
    }

    public static void sortByAddress(List<Employee> employees) {
        int n = employees.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Compare current name with the next name
                if (employees.get(j).getAddress().compareTo(employees.get(j + 1).getAddress()) > 0) {
                    // Swap the employee objects
                    Employee temp = employees.get(j);
                    employees.set(j, employees.get(j + 1));
                    employees.set(j + 1, temp);
                }
            }
        }

        // jenis:
        List<String> city = new ArrayList<>();
        for (Employee employee : employees) {
            if(!city.contains(employee.getAddress())) {
                city.add(employee.getAddress());
            }
        }

        for (String cityName : city) {
            int count = 0;
            for (Employee employee : employees) {
                if(cityName.equals(employee.getAddress())) {
                    count++;
                }
            }
            System.out.println("Jumlah karyawan kota: " + cityName + ": " + count);
        }
    }

    public static void sortBySalary(List<Employee> employees) {
        int n = employees.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Compare current name with the next name
                if (employees.get(j+1).getSalary().compareTo(employees.get(j).getSalary()) > 0) {
                    // Swap the employee objects
                    Employee temp = employees.get(j+1);
                    employees.set(j + 1, employees.get(j));
                    employees.set(j, temp);
                }
            }
        }
        for (Employee employee : employees) {
            employee.print();
        }
    }
}
