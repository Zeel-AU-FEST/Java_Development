package com.Zeel.JPA_PROJECT1.Service;
import com.Zeel.JPA_PROJECT1.Entity.Student;
import com.Zeel.JPA_PROJECT1.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public Student savestudnet(Student student)
    {
        return studentRepo.save(student);
    }


    public List<Student> getAllStudentsData()
    {
        List<Student> studentList=studentRepo.findAll();
        return studentList;
    }

    public Optional<Student> getstudent(Integer id)
    {
           return studentRepo.findById(id);
    }

    public  Student updatestudent(Integer id,Student student)
    {
        Optional<Student> studentbyid=studentRepo.findById(id);
         Student save=null;
        if (studentbyid.isPresent())
        {
            Student dbstudent=studentbyid.get();
            dbstudent.setName(student.getName());
            dbstudent.setAge(student.getAge());
            dbstudent.setEmail(student.getEmail());
             save= studentRepo.save(dbstudent);
            return save;
        }
        else
        {
            System.out.println("No Data Found to Update!");
            return save;
        }
    }
    public Student partialupdate(Integer id,Student student)
    {
        Optional<Student> studentbyid=studentRepo.findById(id);
        Student save=null;
        if (studentbyid.isPresent())
        {
            Student dbstudent=studentbyid.get();
            if (student.getName()!=null)
            {
             dbstudent.setName(student.getName());
            }
            if (student.getAge()!=null)
            {
                 dbstudent.setAge(student.getAge());
            }
            if (student.getEmail()!=null)
            {
                dbstudent.setEmail(student.getEmail());
            }
            save= studentRepo.save(dbstudent);
            return save;
        }
        else
        {
            System.out.println("No Data Found to Update!");
            return save;
        }
    }

    public List<Student> delete(Integer id,Student student)
    {
        Optional<Student> studentbyid=studentRepo.findById(id);
        if (studentbyid.isPresent())
        {
            studentRepo.delete(student);
        }
        else {
      System.out.println("No student found dear!");
        }
        List<Student> studentList=studentRepo.findAll();
        return studentList;
    }
}
