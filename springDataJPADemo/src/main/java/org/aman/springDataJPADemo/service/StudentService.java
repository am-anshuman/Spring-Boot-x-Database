package org.aman.springDataJPADemo.service;

import org.aman.springDataJPADemo.entity.Student;
import org.aman.springDataJPADemo.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student) {
        studentRepository.save(student);
    }

    public Student fetchStudentById(Long id) {
        Optional<Student> studentOptional = studentRepository.findById(id);

        return studentOptional.get();
    }

    public List<Student> fetchAllStudents(String name) {

        // Sort sort = Sort.by(Sort.Direction.ASC, "age");
        // Sort sort = Sort.by("age").descending();

        Sort sort =
                Sort.by("name").ascending().and(
                Sort.by("age").descending()
        );
        // List<Student> students = studentRepository.findAll(sort);

        Pageable pageable = PageRequest.of(0, 10);

        Page<Student> students = studentRepository.findAll(pageable);

        for (Student student : students.getContent()) {
            System.out.println(student);
        }

        return students.getContent();
    }
}
