package org.example.course_management_system.controller;

import org.example.course_management_system.dto.ApiResponse;
import org.example.course_management_system.dto.CourseCreateRequest;
import org.example.course_management_system.dto.CourseUpdateRequest;
import org.example.course_management_system.service.CourseService;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getPagedCourses(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(required = false) String sortBy,

            @RequestParam(defaultValue = "DESC") Sort.Direction direction) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Get courses successfully",
                        courseService.getPagedCourses(
                                page,
                                size,
                                sortBy,
                                direction
                        )
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getCourseById(@PathVariable Long id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Course found",
                            courseService.getCourseById(id)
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
    public ResponseEntity<ApiResponse<?>> createCourse(
            @RequestBody CourseCreateRequest request) {

        try {

            courseService.createCourse(request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Course created successfully",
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

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request) {

        try {

            courseService.updateCourse(id, request);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Course updated successfully",
                            null
                    )
            );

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
    public ResponseEntity<ApiResponse<?>> deleteCourse(
            @PathVariable Long id) {

        try {

            courseService.deleteCourse(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Course deleted successfully",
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