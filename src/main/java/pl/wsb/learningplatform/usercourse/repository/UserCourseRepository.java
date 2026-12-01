package pl.wsb.learningplatform.usercourse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.learningplatform.course.entity.CourseLevel;
import pl.wsb.learningplatform.usercourse.entity.UserCourse;

import java.util.List;

public interface UserCourseRepository extends JpaRepository<UserCourse, Long> {
    List<UserCourse> findByCourse_LevelOrderByCourse_TitleAsc(CourseLevel course_level);

    @Query("""
            select c.level as courseLevel, count(uc) as enrollmentCount
            from UserCourse uc join uc.course c
            group by c.level
            order by count(uc) desc
            """)
    List<CourseLevelEnrollmentCount> courseLevelEnrollmentsByCourseLevel();
}
