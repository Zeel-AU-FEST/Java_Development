package com.zeel.RestApp.Service.Implementation;

import com.zeel.RestApp.DTO.Person;
import com.zeel.RestApp.Service.PersonService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonServiceImplementation implements PersonService {

    private final List<Person> personList = new ArrayList<>();
    @Value("${user.gender}")
    String userGender;
    public PersonServiceImplementation() {
        personList.add(new Person("Sang Yan", "Male", "Shanghai", 24, "Mtech"));
        personList.add(new Person("Zhang Linghe", "Male", "Beijing", 25, "Doctor"));
        personList.add(new Person("Zeel Patel", "Female", "Kadi", 21, "Btech"));
        personList.add(new Person("xyz", "Female", "Ahmedabad", 27, "Bcom"));
    }

    @Override
    public List<Person> getPersonData() {
        return personList;
    }

    @Override
    public List<Person> getfilteredData(List<Person> personList) {
     List<Person> filteredpersonList = new ArrayList<>();
        for (Person obj:personList)
        {
            if (!userGender.equalsIgnoreCase(obj.getGender()))
            {
                filteredpersonList.add(obj);
            }
        }
        return filteredpersonList;
    }
}
