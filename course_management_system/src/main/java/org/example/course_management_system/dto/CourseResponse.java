package org.example.course_management_system.dto;

import org.example.course_management_system.model.CourseStatus;

public class CourseResponse {

    private Long id;
    private String title;
    private CourseStatus status;
    private String instructorName;

    public CourseResponse() {
    }

    public CourseResponse(Long id, String title, CourseStatus status, String instructorName) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.instructorName = instructorName;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }
}