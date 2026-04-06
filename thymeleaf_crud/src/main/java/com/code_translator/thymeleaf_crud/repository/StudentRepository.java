package com.code_translator.thymeleaf_crud.repository;

import com.code_translator.thymeleaf_crud.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
