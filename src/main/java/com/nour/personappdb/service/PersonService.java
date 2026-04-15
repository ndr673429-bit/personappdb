/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nour.personappdb.service;

/**
 *
 * @author user
 */
import com.nour.personappdb.model.Person;
import com.nour.personappdb.repository.PersonRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PersonService {
    private final PersonRepository personRepository;
    
    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;}
    
    public List<Person> getAllPersons() {
        return personRepository.findAll();}

    public void addPerson(Person person) {
        personRepository.save(person);}
}
