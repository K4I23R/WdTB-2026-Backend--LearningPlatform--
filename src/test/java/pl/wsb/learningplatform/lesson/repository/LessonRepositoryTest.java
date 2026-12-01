package pl.wsb.learningplatform.lesson.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ContextConfiguration;
import pl.wsb.learningplatform.LearningPlatformApplication;
import pl.wsb.learningplatform.lesson.entity.Lesson;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ContextConfiguration(classes = LearningPlatformApplication.class)
public class LessonRepositoryTest {
    @Autowired
    private LessonRepository lessonRepository;

    @Test
    public void testFindByModuleId() {
        assertThat(lessonRepository.findByModuleId(1L))
                .extracting(Lesson::getTitle)
                .containsExactlyInAnyOrder("Budowa jachtu żaglowego", "Bezpieczeństwo na jachcie");
    }

    @Test
    public void testFindByTitleContainingIgnoreCase() {
        assertThat(lessonRepository.findByTitleContainingIgnoreCase("JAchtU"))
                .extracting(Lesson::getTitle)
                .containsExactly("Budowa jachtu żaglowego");
    }

    @Test
    public void testFindByDurationGreaterThanEqual() {
        assertThat(lessonRepository.findByDurationGreaterThanEqual(50.0f))
                .extracting(Lesson::getTitle)
                .containsExactlyInAnyOrder(
                        "Podstawowe manewry żaglowe",
                        "Nawigacja podstawowa",
                        "Zaawansowane manewry motorowodne",
                        "Zwroty przez sztag i rufę",
                        "Podstawy nawigacji");
    }

    @Test
    public void testFindByDurationLessThanEqual() {
        assertThat(lessonRepository.findByDurationLessThanEqual(40.0f))
                .extracting(Lesson::getTitle)
                .containsExactlyInAnyOrder(
                        "Bezpieczeństwo na jachcie",
                        "Manewrowanie łodzią motorową");
    }


    @Test
    public void testFindByCourseId() {
        assertThat(lessonRepository.findByCourseId(1L))
                .extracting(Lesson::getTitle)
                .containsExactlyInAnyOrder(
                        "Budowa jachtu żaglowego",
                        "Bezpieczeństwo na jachcie",
                        "Podstawowe manewry żaglowe"
                );
    }
}
