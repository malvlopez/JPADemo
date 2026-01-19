package com.example.JPADemo.service;

import com.example.JPADemo.model.Person;

import java.util.List;

public interface IPersonService {
    public List<Person> getPerson();

    public Person findPerson(Long id);

    public void savePerson(Person person);

    public void deletePerson(Long id);

    public Person updatePerson(Long id, Person datosNuevos);
}