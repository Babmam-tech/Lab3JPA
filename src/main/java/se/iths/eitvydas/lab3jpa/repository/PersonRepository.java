package se.iths.eitvydas.lab3jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.eitvydas.lab3jpa.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}
