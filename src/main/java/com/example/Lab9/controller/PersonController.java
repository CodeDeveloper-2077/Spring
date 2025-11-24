package com.example.Lab9.controller;

import com.example.Lab9.model.Person;
import com.example.Lab9.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/people")
public class PersonController {
    
    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people-list";
    }

    @GetMapping("/{index}")
    public String getPerson(@PathVariable int index, Model model) {
        personService.getPerson(index).ifPresent(person -> model.addAttribute("person", person));
        model.addAttribute("index", index);
        return "person-details";
    }

    @GetMapping("/add")
    public String addPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping("/add")
    public String addPersonSubmit(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}
