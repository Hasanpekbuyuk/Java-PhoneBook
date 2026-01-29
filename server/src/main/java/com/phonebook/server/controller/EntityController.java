package com.phonebook.server.controller;


import com.phonebook.server.entity.Person;
import com.phonebook.server.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entity")
@CrossOrigin(origins = "*")
public class EntityController {

    @Autowired
    private PersonRepository personRepository;

    @GetMapping("/list")
    public List<Person> listRecords(){
        return personRepository.findAll();
    }

    @PostMapping("/add")
    public ResponseEntity<String> addRecord(@RequestBody Person newPerson){
        personRepository.save(newPerson);
        return ResponseEntity.ok("Kayıt Başarılı.");
    }

    @GetMapping("/search/{term}")
    public List<Person> searchRecord(@PathVariable String term) {
        return personRepository.findByNameContainingIgnoreCaseOrPhoneNumberContaining(term, term);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteRecord(@PathVariable Integer id) {


        if (!personRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        personRepository.deleteById(id);

        return ResponseEntity.ok("Kayıt başarıyla silindi");
    }
}
