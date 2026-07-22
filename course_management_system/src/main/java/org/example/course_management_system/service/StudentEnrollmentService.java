package org.example.course_management_system.service;

import org.example.course_management_system.model.Course;
import org.example.course_management_system.model.Student;
import org.example.course_management_system.model.StudentEnrollment;
import org.example.course_management_system.repository.CourseRepository;
import org.example.course_management_system.repository.StudentEnrollmentRepository;
import org.example.course_management_system.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentEnrollmentService {

    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentEnrollmentService(StudentEnrollmentRepository studentEnrollmentRepository,
                                    StudentRepository studentRepository,
                                    CourseRepository courseRepository) {
        this.studentEnrollmentRepository = studentEnrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<StudentEnrollment> getAllStudentEnrollments() {
        return studentEnrollmentRepository.findAll();
    }

    public StudentEnrollment getStudentEnrollmentById(Long id) {
        return studentEnrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student Enrollment not found"));
    }

    public void enrollStudent(Long studentId, Long courseId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        studentEnrollmentRepository.save(enrollment);
    }

    public void deleteStudentEnrollment(Long id) {

        StudentEnrollment enrollment = studentEnrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student Enrollment not found"));

        studentEnrollmentRepository.delete(enrollment);
    }

}