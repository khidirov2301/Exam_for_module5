package task3;

import com.github.javafaker.Faker;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static Random random = new Random();
    public static Faker faker = new Faker();
    public static void main(String[] args) {
        List<Employee> employeeList = getEmployee();
        /*Map<String, List<Employee>> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getPosition));
        collect.forEach((str,list)->{
            System.out.print(str + "----->");
            list.stream().max(Comparator.comparing(Employee::getAge))
                    .ifPresent(emp-> System.out.println("Eng Yoshi Katta Ishchi ----->" + emp));
        });
        System.out.println("--------------------------------------------------------------------------------------------");

        Map<String, List<Employee>> collect2 = employeeList.stream().collect(Collectors.groupingBy(Employee::getPosition));
        collect.forEach((str,list)->{
            System.out.print(str + "----->");
            list.stream().min(Comparator.comparing(Employee::getAge))
                    .ifPresent(emp-> System.out.println("Eng Yoshi Kichik Ishchi ----->" + emp));
        });*/

      /*  // ishchilar oyligi kamayish tartiba position boyich
        Map<String, List<Employee>> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getPosition));
        collect.forEach((str,list)->{
            System.out.print(str + "---->");
            list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).forEach(System.out::println);
        });*/

        employeeList.stream().filter(emp->emp.getAge() > 40)
                .sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3)
                .forEach(System.out::println);




    }

    public static List<Employee> getEmployee(){


        List<Employee> employeeList = new ArrayList<>();
        String gender = "MALE";

        for (int i = 0; i < 500; i++) {
            if (random.nextBoolean()){
                gender = "FAMELE";
            }
            employeeList.add(new Employee(UUID.randomUUID().toString()
                    ,faker.name().fullName()
                    ,random.nextInt(18,50),faker.job().position(),
                    random.nextDouble(1000,5000),gender));
        }
        return employeeList;
    }

}
