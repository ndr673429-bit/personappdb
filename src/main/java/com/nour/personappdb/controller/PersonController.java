/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nour.personappdb.controller;

/**
 *
 * @author user
 */
import com.nour.personappdb.model.Person;
import com.nour.personappdb.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;}

    @GetMapping("/")
    public String home() {
        return "redirect:/persons";}

    @GetMapping("/persons")
    public String showPersons(Model model) {
        model.addAttribute("persons", personService.getAllPersons());
        return "persons";}

    @GetMapping("/addperson")
    public String showAddPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "addperson";}

    @PostMapping("/addperson")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/persons";}
}
