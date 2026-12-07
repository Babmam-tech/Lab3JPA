package se.iths.eitvydas.lab3jpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.eitvydas.lab3jpa.model.Person;
import se.iths.eitvydas.lab3jpa.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Main implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);

    }

    private final PersonRepository personRepository;

    public Main(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("1. Skapa ny person");
            System.out.println("2. Visa alla personer");
            System.out.println("3. Avsluta");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    System.out.println("Förnamn: ");
                    String firstName = scanner.nextLine();
                    System.out.println("Efternamn: ");
                    String lastName = scanner.nextLine();
                    System.out.println("Inkomst: ");
                    Double income = Double.parseDouble(scanner.nextLine());
                    System.out.println("Födelsedag (yyyy-MM-dd): ");
                    LocalDate dob = LocalDate.parse(scanner.nextLine());

                    Person person = new Person(firstName, lastName, dob, income);
                    personRepository.save(person);
                }
                case "2" -> {
                    List<Person> persons = personRepository.findAll();
                    for (Person p : persons) {
                        System.out.println(p);
                    }
                }
                case "3" -> running = false;
                default -> System.out.println("Ogiltigt val");
            }
        }
    }
}

