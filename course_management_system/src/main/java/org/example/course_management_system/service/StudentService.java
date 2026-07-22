package org.example.course_management_system.service;

import org.example.course_management_system.dto.StudentCreateRequest;
import org.example.course_management_system.model.Student;
import org.example.course_management_system.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student createStudent(StudentCreateRequest request) {

        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());

        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student student) {

        Student oldStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        oldStudent.setName(student.getName());
        oldStudent.setEmail(student.getEmail());

        return studentRepository.save(oldStudent);
    }

    public Student deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        studentRepository.delete(student);

        return student;
    }
}