package com.sd.lld.creationalDesignPattern.builder;

public class Main {

    public static void main(String[] args) {

     Employee employee = new EmployeeBuilder().setName("John")
                .setAge(30)
                .setAddress("Bangalore")
                .setDepartment("IT")
                .setPhone("9876543210").build();
        System.out.println(employee);

    }
}
