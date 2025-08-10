package com.zeel.RestApp.Controller;

import com.zeel.RestApp.DTO.Person;
import com.zeel.RestApp.Service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class TinderController {
@Autowired
    PersonService personService;

@GetMapping("/getPersons")
      public List<Person> getAllPerson()
      {
          List<Person> allpersonData = personService.getPersonData();
          List<Person> filtereddata = personService.getfilteredData(allpersonData);
          return filtereddata;

      }
      @PostMapping("/create-person")
      public Person createuser(@RequestBody Person person)
      {
            return person;
      }
}
