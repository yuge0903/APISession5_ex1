package org.example.course_management_system.controller;

import org.example.course_management_system.dto.ApiResponse;
import org.example.course_management_system.dto.StudentCreateRequest;
import org.example.course_management_system.model.Student;
import org.example.course_management_system.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllStudents() {
        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Get all students successfully",
                        studentService.getAllStudents())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getStudentById(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(
                    new ApiResponse<>(true,
                            "Student found",
                            studentService.getStudentById(id))
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<?>> createStudent(
            @RequestBody StudentCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Student created successfully",
                        studentService.createStudent(request)
                ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        try {
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Student updated successfully",
                            studentService.updateStudent(id, student)
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteStudent(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Student deleted successfully",
                            studentService.deleteStudent(id)
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }
}