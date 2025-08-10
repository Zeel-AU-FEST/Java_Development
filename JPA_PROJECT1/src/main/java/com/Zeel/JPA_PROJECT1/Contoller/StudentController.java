package com.Zeel.JPA_PROJECT1.Contoller;

import com.Zeel.JPA_PROJECT1.Entity.Student;
import com.Zeel.JPA_PROJECT1.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/std")
public class StudentController {
    @Autowired
    StudentService service;

    @PostMapping("/save")
    public Student createStudent(@RequestBody Student student)
    {
        return service.savestudnet(student);
    }

    @GetMapping("all")
    public List<Student> getallstudents()
    {
        return  service.getAllStudentsData();
    }

    @GetMapping("{id}")
    public Optional<Student> getstudentbyid(@PathVariable Integer id)
    {
        return service.getstudent(id);
    }

    @PutMapping("{id}")
    public Student updateStudent(@PathVariable Integer id,@RequestBody Student student)
    {
        return service.updatestudent(id,student);

    }
    @PatchMapping("{id}")
    public Student PartialUpdate(@PathVariable("id") Integer myid,@RequestBody Student student)
    {
        return service.partialupdate(myid,student);
    }

    @DeleteMapping("{id}")

    public List<Student> delete(@PathVariable("id") Integer myid,Student student)
    {
        return service.delete(myid,student);
    }

}
