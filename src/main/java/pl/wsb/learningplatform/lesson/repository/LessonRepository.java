package pl.wsb.learningplatform.lesson.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.learningplatform.lesson.entity.Lesson;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByModuleId(Long moduleId);
    List<Lesson> findByTitleContainingIgnoreCase(String title);
    List<Lesson> findByDurationGreaterThanEqual(Float duration);
    List<Lesson> findByDurationLessThanEqual(Float duration);

    @Query("""
            select l
            from CourseModule cm join cm.module m1 join Lesson l on l.module.id = m1.id
            where cm.course.id = :courseId
            """)
    List<Lesson> findByCourseId(@Param("courseId") Long courseId);
}
