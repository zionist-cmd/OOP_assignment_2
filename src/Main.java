import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main{
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Student("Almas", "Zhanakov", 3.00));
        people.add(new Student("Nurai", "Nabumanova", 2.62));
        people.add(new Employee("Amirzhan", "Isabek", "Project Manager", 300000.00));
        people.add(new Employee("Yelaman", "Tynishtik", "Senior backend", 30000.00)); // in dollars))

        Collections.sort(people);
        printData(people);

    }

    public static void printData(Iterable<Person> people) {
        for (Person p: people) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", p, p.getPaymentAmount());
        }
    }
}