package com.indivaragroup.employee.dto;

public class Employee {
    private String name;
    private Character gender;
    private String address;
    private Integer salary;

    public Employee(String name, Character gender, String address, Integer salary) {
        this.name = name;
        this.gender = gender;
        this.address = address;
        this.salary = salary;
    }

    public void print() {
        System.out.printf("Nama: %-15s | Jenis Kelamin: %-15s | Alamat: %-15s | Gaji: %15d%n",
                getName(),
                (getGender() == 'L' ? "Laki-laki" : "Perempuan"),
                getAddress(),
                getSalary()
        );
    }

    public String getName() {
        return name;
    }

    public Character getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public Integer getSalary() {
        return salary;
    }
}
