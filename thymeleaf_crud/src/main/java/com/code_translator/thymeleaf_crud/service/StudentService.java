package com.code_translator.thymeleaf_crud.service;

// --- MISSING IMPORTS START HERE ---
import com.code_translator.thymeleaf_crud.model.Student;
import com.code_translator.thymeleaf_crud.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
// --- MISSING IMPORTS END HERE ---

@Service
public class StudentService {

        @Autowired
        private StudentRepository repo;

        public List<Student> listAll() {
                return repo.findAll();
        }

        public void save(Student student) {
                repo.save(student);
        }

        public Student get(Long id) {
                return repo.findById(id).orElse(null);
        }

        public void delete(Long id) {
                repo.deleteById(id);
        }
}