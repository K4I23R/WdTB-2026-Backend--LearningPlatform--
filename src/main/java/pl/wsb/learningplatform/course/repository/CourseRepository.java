package pl.wsb.learningplatform.course.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.learningplatform.course.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
