package pl.wsb.learningplatform.UserProfile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.learningplatform.UserProfile.entity.UserProfile;
import pl.wsb.learningplatform.course.entity.CourseLevel;

import java.util.List;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    // P2: kursanci zapisani na co najmniej jeden kurs o podanym poziomie, każdy kursant tylko raz
    @Query("""
            select distinct p
            from UserCourse uc join uc.userProfile p join uc.course c
            where c.level = :level
            """)
    List<UserProfile> findStudentsEnrolledOnCourseLevel(@Param("level") CourseLevel level);
}
