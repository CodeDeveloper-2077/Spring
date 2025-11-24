package com.example.Lab9.service;

import com.example.Lab9.model.Person;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    private List<Person> people = new ArrayList<>();

    @PostConstruct
    public void init() {
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
        people.add(new Person("Piotr", "Wiśniewski"));
    }

    public List<Person> getPeople() {
        return new ArrayList<>(people);
    }

    public Optional<Person> getPerson(int index) {
        try {
            return Optional.of(people.get(index));
        } catch (IndexOutOfBoundsException e) {
            return Optional.empty();
        }
    }

    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    public boolean setPerson(int index, Person person) {
        try {
            if (person != null) {
                people.set(index, person);
                return true;
            }
            return false;
        } catch (IndexOutOfBoundsException e) {
            return false;
        }
    }

    public boolean removePerson(int index) {
        try {
            people.remove(index);
            return true;
        } catch (IndexOutOfBoundsException e) {
            return false;
        }
    }
}