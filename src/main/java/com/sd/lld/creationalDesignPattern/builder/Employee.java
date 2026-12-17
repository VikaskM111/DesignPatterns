package com.sd.lld.creationalDesignPattern.builder;

public class Employee {

    private String name;
    private int age;
    private String address;
    private String department;
    private String phone;
    private String email;



    public Employee(EmployeeBuilder employeeBuilder) {
        this.name = employeeBuilder.name;
        this.age = employeeBuilder.age;
        this.address = employeeBuilder.address;
        this.department = employeeBuilder.department;
        this.phone = employeeBuilder.phone;
        this.email = employeeBuilder.email;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                ", department='" + department + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
