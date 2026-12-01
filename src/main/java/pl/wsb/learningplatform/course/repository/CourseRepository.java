package pl.wsb.learningplatform.course.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.learningplatform.course.entity.Course;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTitleContainingIgnoreCase(String title);
    List<Course> findByDescriptionContainingIgnoreCase(String description);
    List<Course> findByPractical(boolean practical);
    List<Course> findByCoursePrize_PriceGreaterThanEqual(Float price);
    List<Course> findByCoursePrize_PriceLessThanEqual(Float price);
}
