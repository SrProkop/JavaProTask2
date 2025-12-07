package org.example;


import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final List<String> LIST_ONE = Arrays.asList(null, "", "ABC", "ABC", "QQ");
    private static final List<String> LIST_TWO = Arrays.asList("ABC", "CDE", "EE");
    private static final List<String> LIST_THREE = Arrays.asList("ABC", "CDEF", "EE");
    private static final List<Integer> LIST_FOUR = Arrays.asList(5, 2, 10, 9, 4, 3, 10, 1, 13);
    private static final List<Employee> LIST_FIVE_AND_SIX = Arrays.asList(
            new Employee("Глеб", 20, "Инженер"),
            new Employee("Александр", 39, "Инженер"),
            new Employee("Анна", 50, "Уборщица"),
            new Employee("Павел", 32, "Инженер"),
            new Employee("Василий", 27, "Инженер"),
            new Employee("Полина", 20, "Администратор")
    );
    private static final String STRING_SEVEN = "Мама мыла Окно, окно было довольно";
    private static final List<String> LIST_EIGHT = Arrays.asList("Мама мыла Окно, окно было довольно", "кровать");

    public static void main(String[] args) {
        System.out.println("Method one: " + firstMethod(LIST_ONE));
        System.out.println("Method two: " + secondMethod(LIST_TWO));
        System.out.println("Method three: " + thirdMethod(LIST_THREE));
        System.out.println("Method four: " + fourthMethod(LIST_FOUR));
        System.out.println("Method five: " + fifthMethod(LIST_FIVE_AND_SIX));
        System.out.println("Method six: " + sixthMethod(LIST_FIVE_AND_SIX));
        System.out.println("Method seven: " + seventhMethod(STRING_SEVEN));
        System.out.println("Method eight: " + eighthMethod(LIST_EIGHT));
    }

    public static List<String> firstMethod(List<String> list) {
        return list.stream()
                .filter(string -> string != null && !string.isEmpty())
                .distinct()
                .toList();
    }

    public static List<String> secondMethod(List<String> list) {
        return list.stream()
                .flatMap(string -> string.chars().mapToObj(c -> String.valueOf((char) c)))
                .distinct()
                .toList();

    }

    public static String thirdMethod(List<String> list) {
        return list.stream()
                .max(Comparator.comparing(String::length))
                .orElse(null);
    }

    public static Integer fourthMethod(List<Integer> list) {
        return list.stream()
                .sorted(Collections.reverseOrder())
                .skip(2)
                .findFirst()
                .orElse(null);
    }

    public static List<String> fifthMethod(List<Employee> list) {
        return list.stream()
                .filter(employee -> employee.getJobTitle().equals("Инженер"))
                .sorted(Comparator.comparing(Employee::getAge).reversed())
                .map(Employee::getName)
                .limit(3)
                .toList();
    }

    public static Double sixthMethod(List<Employee> list) {
        return list.stream()
                .filter(employee -> employee.getJobTitle().equals("Инженер"))
                .mapToInt(Employee::getAge)
                .average()
                .orElse(0);
    }

    public static Map<Integer, List<String>> seventhMethod(String string) {
        return Arrays.stream(string.split("[^\\p{L}]+"))
                .map(String::toLowerCase)
                .distinct()
                .collect(Collectors.groupingBy(String::length));
    }

    public static List<String> eighthMethod(List<String> list) {
        return list.stream()
                .flatMap(s -> Arrays.stream(s.split("[^\\p{L}]+")))
                .distinct()
                .collect(Collectors.groupingBy(String::length, Collectors.toList()))
                .get(list.stream().
                        flatMap(s -> Arrays.stream(s.split("[^\\p{L}]+")))
                        .distinct()
                        .max(Comparator.comparing(String::length))
                        .orElse("").length());
    }
}