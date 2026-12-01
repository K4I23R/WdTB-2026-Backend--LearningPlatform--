package pl.wsb.learningplatform.usercourse.repository;

import pl.wsb.learningplatform.course.entity.CourseLevel;

public interface CourseLevelEnrollmentCount {
    CourseLevel getCourseLevel();
    long getEnrollmentCount();
}
