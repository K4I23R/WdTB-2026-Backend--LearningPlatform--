package pl.wsb.learningplatform.UserCourseRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.learningplatform.course.entity.CourseLevel;
import pl.wsb.learningplatform.usercourse.repository.UserCourseRepository;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class P1UserCourseRepositoryTest {
    @Autowired
    private UserCourseRepository userCourseRepository;

    @Test
    void p1findByCourse_LevelOrderByCourse_TitleAsc() {
        assertThat(userCourseRepository.findByCourse_LevelOrderByCourse_TitleAsc(CourseLevel.BEGINNER))
                .extracting(userCourse -> userCourse.getCourse().getTitle())
                .containsExactly(
                        "Manewrowanie jachtem żaglowym",
                        "Podstawy żeglarstwa"
                );
    }
}
