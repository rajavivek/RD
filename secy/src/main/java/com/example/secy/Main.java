package com.example.secy;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class Main {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("asd","werwer","sdf");

        Map<String,Long> collect = list.stream()
                .flatMap(e -> Arrays.asList(e.split("")).stream())
                // .flatMap(e -> Arrays.stream(e))
                .collect(groupingBy(e -> e, counting()));
//                .collect(Collectors.toList());
        System.out.println(collect);


        List<Employee> emps = List.of(
                new Employee(1, "Alice", 95000),
                new Employee(2, "Bob", 87000),
                new Employee(3, "Charlie", 105000),
                new Employee(4, "David", 99000),
                new Employee(5, "Eva", 88000),
                new Employee(6, "Frank", 105000)  // Duplicate top salary
        );

        Optional<Employee> first = emps.stream()
//                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .sorted(Comparator.comparing(Employee::salary))
                .skip(2)
                .findFirst();

        Optional<Employee> first1 = emps.stream()
                .sorted((a,b) -> b.salary().compareTo(a.salary()))
                .skip(2)
                .findFirst();


        System.out.println(first.get());


    }
}

record Employee(int id, String name, Integer salary) {}
