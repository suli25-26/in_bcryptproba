package com.example;

import java.util.List;

public class Folyam {
    public static void main(String[] args) {
        List<Integer> list = List.of(25, 31, 27, 42, 53, 18);

        List<Integer> filteredList = list.stream().filter(num -> num > 30).toList();

        filteredList.forEach(num -> System.out.print(num + " "));
        System.out.println();
        System.out.println(filteredList);

        List<Employee> empList = List.of(
                new Employee(1, "Erős István", "Szeged", 395),
                new Employee(2, "Por Ferenc", "Pécs", 401),
                new Employee(3, "Vad Áron", "Szeged", 395),
                new Employee(4, "Lőcs Árpád", "Pécs", 395),
                new Employee(5, "Lap Irén", "Szeged", 401));

        List<Employee> filtEmps = empList.stream()
                .filter(emp -> emp.getCity().equals("Pécs") && emp.getSalary() > 400)
                .toList();

        System.out.println(filtEmps);

        // Aggregáció
        int sum = list.stream().mapToInt(num -> num).sum();
        System.out.println("Összeg: " + sum);

        List<Double> doubleList = List.of(1.2, 3.7, 4.8, 2.4, 1.8);
        double sum2 = doubleList.stream().mapToDouble(num -> num).sum();
        System.out.println("Összeg: " + sum2);

        int sumSalary = empList
                .stream()
                .mapToInt(emp -> emp.getSalary())
                .sum();
        System.out.println("Fizetések összege: " + sumSalary);

        int sumSalary2 = 0;
        for (int i = 0; i < empList.size(); i++) {
            sumSalary2 += empList.get(i).getSalary();
        }
        System.out.println("Fizetések újra: " + sumSalary2);

        int sum3 = list.stream().reduce(0, Integer::sum);
        System.out.println("Összeg: " + sum3);

    }

}
