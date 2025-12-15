package co.istad.genericType;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SchoolSystem {
    public static void main(String[] args) {

        Person student = new Student("Dara", "male", 1.8F, 99.3);
        Person teacher = new Teacher("kanha", "Female", 1.8F, BigDecimal.valueOf(1500));
        Person p1 = new Person("Tola", "male", 1.7F);

        List<Person> people = new ArrayList<>();
        people.add(student);
        people.add(teacher);
        people.add(p1);

        School<Person> school = new School<>();
        school.setData(people);

        school.getData().forEach(person -> {
            System.out.println("-> Name  : " + person.getName());
            System.out.println("-> Gender : " + person.getGender());
            System.out.println("-> Height : " + person.getHeight());

            if (person instanceof Student obj) {
                System.out.println("-> Score : " + obj.getScore());
            } else if (person instanceof Teacher obj) {
                System.out.println("-> Salary : " + obj.getSalary());
            } else {
                System.out.println("> Invalid information..!");
            }
            System.out.println("---------------------------------");
            System.out.println();
        });
    }
}
