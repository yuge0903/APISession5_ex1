package org.example.course_management_system.controller;

import org.example.course_management_system.dto.ApiResponse;
import org.example.course_management_system.service.StudentEnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/student-enrollments")
public class StudentEnrollmentController {

    private final StudentEnrollmentService studentEnrollmentService;

    public StudentEnrollmentController(StudentEnrollmentService studentEnrollmentService) {
        this.studentEnrollmentService = studentEnrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllStudentEnrollments() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Get all student enrollments successfully",
                        studentEnrollmentService.getAllStudentEnrollments()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getStudentEnrollmentById(
            @PathVariable Long id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Student Enrollment found",
                            studentEnrollmentService.getStudentEnrollmentById(id)
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<?>> enrollStudent(
            @RequestBody Map<String, Long> request) {

        try {

            Long studentId = request.get("studentId");
            Long courseId = request.get("courseId");

            studentEnrollmentService.enrollStudent(studentId, courseId);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Student enrolled successfully",
                            null
                    ));

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteStudentEnrollment(
            @PathVariable Long id) {

        try {

            studentEnrollmentService.deleteStudentEnrollment(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Student Enrollment deleted successfully",
                            null
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        }
    }
}