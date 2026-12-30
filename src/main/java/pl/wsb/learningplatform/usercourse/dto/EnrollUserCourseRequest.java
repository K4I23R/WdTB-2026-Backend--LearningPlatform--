package pl.wsb.learningplatform.usercourse.dto;

import jakarta.validation.constraints.NotNull;

public class EnrollUserCourseRequest {
    @NotNull
    private Long userId;
    @NotNull
    private Long courseId;

    public Long getUserId() {
        return userId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}
