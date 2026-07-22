package org.example.course_management_system.dto;

import org.example.course_management_system.model.CourseStatus;

public class CourseCreateRequest {

    private String title;
    private CourseStatus status;
    private Long instructorId;

    public CourseCreateRequest() {
    }

    public CourseCreateRequest(String title, CourseStatus status, Long instructorId) {
        this.title = title;
        this.status = status;
        this.instructorId = instructorId;
    }

    public String getTitle() {
        return title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public Long getInstructorId() {
        return instructorId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }

    public void setInstructorId(Long instructorId) {
        this.instructorId = instructorId;
    }
}