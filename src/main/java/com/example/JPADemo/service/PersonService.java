package com.example.JPADemo.service;

import com.example.JPADemo.model.Person;
import com.example.JPADemo.repository.IPersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService implements IPersonService{

    private final IPersonRepository personRepository;

    public PersonService(IPersonRepository personRepository){
        this.personRepository = personRepository;
    }

    @Override
    public List<Person> getPerson() {
        List<Person> listarPersonas = personRepository.findAll();
        return listarPersonas;
    }

    @Override
    public Person findPerson(Long id){
        return personRepository.findById(id).orElse(null);
    }

    @Override
    public void savePerson(Person person){
        personRepository.save(person);
    }

    @Override
    public void deletePerson(Long id){
        personRepository.deleteById(id);
    }

    @Override
    public Person updatePerson(Long id, Person datosNuevos){
        Person personaExistente = personRepository.findById(id).orElse(null);

        if (personaExistente==null){
            return null;
        }
        if (datosNuevos.getName() != null){
            personaExistente.setName(datosNuevos.getName());
        }
        if (datosNuevos.getLastName() != null){
            personaExistente.setLastName(datosNuevos.getLastName());
        }
        if (datosNuevos.getAge() !=null){
            personaExistente.setAge(datosNuevos.getAge());
        }
        return personRepository.save(personaExistente);
    }
}