package pl.wsb.learningplatform.course.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class CourseRepositoryTest {
    @Autowired
    private CourseRepository courseRepository;

    @Test
    public void testFindByTitleContainingIgnoreCase() {
        assertThat(courseRepository.findByTitleContainingIgnoreCase("JACHTEM"))
                .extracting(course -> course.getTitle())
                .containsExactly("Manewrowanie jachtem żaglowym");
    }

    @Test
    public void testFindByDescriptionContainingIgnoreCase() {
        assertThat(courseRepository.findByDescriptionContainingIgnoreCase("KOMPAS"))
                .extracting(course -> course.getTitle())
                .containsExactly("Nawigacja morska i śródlądowa");
    }

    @Test
    public void testFindByPractical() {
        assertThat(courseRepository.findByPractical(true))
                .extracting(course -> course.getTitle())
                .containsExactlyInAnyOrder(
                        "Podstawy żeglarstwa",
                        "Manewrowanie jachtem żaglowym",
                        "Nawigacja morska i śródlądowa",
                        "Technika prowadzenia łodzi motorowej",
                        "Zaawansowane manewry motorowodne"
                );
        assertThat(courseRepository.findByPractical(false)).isEmpty();
    }

    @Test
    public void testFindByCoursePrize_PriceGreaterThanEqual() {
        assertThat(courseRepository.findByCoursePrize_PriceGreaterThanEqual(149.99f))
                .extracting(course -> course.getTitle())
                .containsExactlyInAnyOrder(
                        "Manewrowanie jachtem żaglowym",
                        "Technika prowadzenia łodzi motorowej",
                        "Zaawansowane manewry motorowodne"
                );
        assertThat(courseRepository.findByCoursePrize_PriceGreaterThanEqual(250.0f)).isEmpty();
    }

    @Test
    public void testFindByCoursePrize_PriceLessThanEqual() {
        assertThat(courseRepository.findByCoursePrize_PriceLessThanEqual(119.5f))
                .extracting(course -> course.getTitle())
                .containsExactlyInAnyOrder(
                        "Podstawy żeglarstwa",
                        "Nawigacja morska i śródlądowa"
                );
        assertThat(courseRepository.findByCoursePrize_PriceLessThanEqual(0.0f))
                .extracting(course -> course.getTitle())
                .containsExactly("Podstawy żeglarstwa");
    }
}
