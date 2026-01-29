package com.phonebook.server.repository;

import com.phonebook.server.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer> {

    List<Person> findByNameContainingIgnoreCaseOrPhoneNumberContaining(String name,String phone);

    List<Person> findByName(String name);
}
