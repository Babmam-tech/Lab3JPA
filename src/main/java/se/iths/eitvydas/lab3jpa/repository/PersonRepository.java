package se.iths.eitvydas.lab3jpa.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.eitvydas.lab3jpa.model.Person;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Integer> {

    @EntityGraph(attributePaths = "tasks")
    Optional<Person> findWithTasksById(Integer id);
}
