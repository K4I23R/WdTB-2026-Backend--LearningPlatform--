package pl.wsb.learningplatform.usercourse.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.learningplatform.UserProfile.repository.UserProfileRepository;
import pl.wsb.learningplatform.course.repository.CourseRepository;
import pl.wsb.learningplatform.usercourse.dto.UserCourseResponse;
import pl.wsb.learningplatform.usercourse.repository.UserCourseRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class UserCourseService {
    private final UserCourseRepository userCourseRepository;
    private final UserProfileRepository userProfileRepository;
    private final CourseRepository courseRepository;

    public UserCourseService(UserCourseRepository userCourseRepository, UserProfileRepository userProfileRepository, CourseRepository courseRepository) {
        this.userCourseRepository = userCourseRepository;
        this.userProfileRepository = userProfileRepository;
        this.courseRepository = courseRepository;
    }

    public List<UserCourseResponse> getAllUserCourses() {
        return userCourseRepository.findAll().stream()
                .map(UserCourseResponse::from)
                .toList();
    }

    public UserCourseResponse getUserCourseById(Long id) {
        return userCourseRepository.findById(id)
                .map(UserCourseResponse::from)
                .orElseThrow(() -> new IllegalArgumentException("User course with id " + id + " not found"));
    }
}
