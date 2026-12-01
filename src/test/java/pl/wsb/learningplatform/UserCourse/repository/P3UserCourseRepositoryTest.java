package pl.wsb.learningplatform.UserCourse.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.learningplatform.usercourse.repository.UserCourseRepository;
import pl.wsb.learningplatform.course.entity.CourseLevel;
import pl.wsb.learningplatform.usercourse.repository.CourseLevelEnrollmentCount;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class P3UserCourseRepositoryTest {
    @Autowired
    private UserCourseRepository userCourseRepository;

    @Test
    @DisplayName("P3 Ile zapisów przypada na każdy poziom kursu? Wynik: poziom kursu, liczba zapisów, od największej liczby.")
    void p3CourseLevelEnrollmentsByCourseLevel() {
        List<CourseLevelEnrollmentCount> found =
                userCourseRepository.courseLevelEnrollmentsByCourseLevel();

        assertThat(found).hasSize(3);
        assertThat(found)
                .extracting(CourseLevelEnrollmentCount::getCourseLevel)
                .containsExactlyInAnyOrder(
                        CourseLevel.BEGINNER,
                        CourseLevel.INTERMEDIATE,
                        CourseLevel.ADVANCED
                );
        assertThat(found)
                .filteredOn(row -> row.getCourseLevel() == CourseLevel.BEGINNER)
                .singleElement()
                .extracting(CourseLevelEnrollmentCount::getEnrollmentCount)
                .isEqualTo(2L);
        assertThat(found)
                .filteredOn(row -> row.getCourseLevel() == CourseLevel.INTERMEDIATE)
                .singleElement()
                .extracting(CourseLevelEnrollmentCount::getEnrollmentCount)
                .isEqualTo(2L);
        assertThat(found)
                .filteredOn(row -> row.getCourseLevel() == CourseLevel.ADVANCED)
                .singleElement()
                .extracting(CourseLevelEnrollmentCount::getEnrollmentCount)
                .isEqualTo(1L);
    }
}
