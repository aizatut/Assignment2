package models;

        import java.util.ArrayList;
import java.util.Collections;

public class MyApplication {

    public static void printData(Iterable<Person> list) {
        for (Person p : list) {
            System.out.println(
                    p.toString() + " earns " + p.getPaymentAmount() + " tenge"
            );
        }
    }

    public static void main(String[] args) {

        ArrayList<Person> list = new ArrayList<Person>();

        list.add(new Student("Ana", "Lee", 3.75));
        list.add(new Student("Ben", "Kim", 2.69));
        list.add(new Student("Tom", "Fox", 4.00));
        list.add(new Student("Mia", "Ray", 1.67));

        list.add(new Employee("Ivan", "Ivanov", "Manager", 29945.78));
        list.add(new Employee("Alex", "Petrov", "Engineer", 67890.00));

        Collections.sort(list);

        printData(list);
    }
}
