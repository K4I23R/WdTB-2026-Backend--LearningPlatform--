package pl.wsb.learningplatform.usercourse.dto;

import pl.wsb.learningplatform.usercourse.entity.UserCourse;

import java.util.Date;

public class UserCourseResponse {
    private Long id;
    private Long userId;
    private Long courseId;
    private Integer progress;
    private Date enrollmentDate;
    private Date lastActivityDate;

    public UserCourseResponse(Long id, Long userId, Long courseId, Integer progress, Date enrollmentDate, Date lastActivityDate) {
        this.id = id;
        this.userId = userId;
        this.courseId = courseId;
        this.progress = progress;
        this.enrollmentDate = enrollmentDate;
        this.lastActivityDate = lastActivityDate;
    }

    public static UserCourseResponse from(UserCourse userCourse) {
        return new UserCourseResponse(
                userCourse.getId(),
                userCourse.getUserProfile().getId(),
                userCourse.getCourse().getId(),
                userCourse.getProgress(),
                userCourse.getEnrollmentDate(),
                userCourse.getLastActivityDate()
        );
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public Integer getProgress() {
        return progress;
    }

    public Date getEnrollmentDate() {
        return enrollmentDate;
    }

    public Date getLastActivityDate() {
        return lastActivityDate;
    }
}