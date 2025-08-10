package com.Zeel.JPA_PROJECT1.Repo;

import com.Zeel.JPA_PROJECT1.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {}
