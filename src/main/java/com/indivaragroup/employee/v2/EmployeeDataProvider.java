package com.indivaragroup.employee.v2;

import com.indivaragroup.employee.dto.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class EmployeeDataProvider {
    private EmployeeDataProvider() {

    }

    public static final Supplier<List<Employee>> seed = () -> {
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

        return employees;
    };
}
