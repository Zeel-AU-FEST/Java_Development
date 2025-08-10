package com.zeel.RestApp.Service;

import com.zeel.RestApp.DTO.Person;
import org.springframework.stereotype.Service;

import java.util.List;
public interface PersonService {
    public List<Person> getPersonData();
    public List<Person> getfilteredData(List<Person> personList);
}
