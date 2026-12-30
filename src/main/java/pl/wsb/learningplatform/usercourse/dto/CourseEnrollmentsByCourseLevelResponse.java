package pl.wsb.learningplatform.usercourse.dto;

import pl.wsb.learningplatform.usercourse.repository.CourseLevelEnrollmentCount;

public class CourseEnrollmentsByCourseLevelResponse {
    private String courseLevel;
    private Long enrollmentsCount;

    public CourseEnrollmentsByCourseLevelResponse(String courseLevel, Long enrollmentsCount) {
        this.courseLevel = courseLevel;
        this.enrollmentsCount = enrollmentsCount;
    }

    public static CourseEnrollmentsByCourseLevelResponse from(CourseLevelEnrollmentCount data) {
        return new CourseEnrollmentsByCourseLevelResponse(data.getCourseLevel().toString(), data.getEnrollmentCount());
    }

    public String getCourseLevel() {
        return courseLevel;
    }

    public Long getEnrollmentsCount() {
        return enrollmentsCount;
    }
}
