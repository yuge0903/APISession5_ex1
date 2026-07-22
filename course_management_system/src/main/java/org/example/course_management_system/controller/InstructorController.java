package org.example.course_management_system.controller;

import org.example.course_management_system.dto.ApiResponse;
import org.example.course_management_system.dto.InstructorCreateRequest;
import org.example.course_management_system.model.Instructor;
import org.example.course_management_system.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllInstructors() {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Get all instructors successfully",
                        instructorService.getAllInstructors()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getInstructorById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor found",
                            instructorService.getInstructorById(id)
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<?>> createInstructor(
            @RequestBody InstructorCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Instructor created successfully",
                                instructorService.createInstructor(request)
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateInstructor(
            @PathVariable Long id,
            @RequestBody Instructor instructor) {

        try {
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor updated successfully",
                            instructorService.updateInstructor(id, instructor)
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteInstructor(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor deleted successfully",
                            instructorService.deleteInstructor(id)
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }
}