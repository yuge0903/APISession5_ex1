package org.example.course_management_system.dto;

public class StudentEnrollmentCreateRequest {

    private Long studentId;
    private Long courseId;

    public StudentEnrollmentCreateRequest() {
    }

    public StudentEnrollmentCreateRequest(Long studentId, Long courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}