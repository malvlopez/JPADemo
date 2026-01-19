package com.example.JPADemo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.JPADemo.model.Person;

import java.util.List;

@Repository
    public interface IPersonRepository extends JpaRepository <Person, Long> {

}
