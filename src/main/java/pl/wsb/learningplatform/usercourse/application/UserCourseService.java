package pl.wsb.learningplatform.usercourse.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.learningplatform.UserProfile.repository.UserProfileRepository;
import pl.wsb.learningplatform.course.repository.CourseRepository;
import pl.wsb.learningplatform.usercourse.dto.CourseEnrollmentsByCourseLevelResponse;
import pl.wsb.learningplatform.usercourse.dto.EnrollUserCourseRequest;
import pl.wsb.learningplatform.usercourse.dto.UpdateProgressRequest;
import pl.wsb.learningplatform.usercourse.dto.UserCourseResponse;
import pl.wsb.learningplatform.usercourse.entity.UserCourse;
import pl.wsb.learningplatform.usercourse.repository.UserCourseRepository;

import java.util.Date;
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

    public List<CourseEnrollmentsByCourseLevelResponse> getCourseEnrollmentsByCourseLevel() {
        return userCourseRepository.courseLevelEnrollmentsByCourseLevel().stream()
                .map(CourseEnrollmentsByCourseLevelResponse::from)
                .toList();
    }

    @Transactional
    public UserCourseResponse EnrollUserInCourse(EnrollUserCourseRequest request) {
        var userProfile = userProfileRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User profile with id " + request.getUserId() + " not found"));
        var course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new IllegalArgumentException("Course with id " + request.getCourseId() + " not found"));

        Date now = new Date();
        var userCourse = userCourseRepository.save(new UserCourse(userProfile, course, 0, now, now));

        return UserCourseResponse.from(userCourse);
    }

    @Transactional
    public void updateUserCourseProgress(UpdateProgressRequest request, Long userCourseId) {
        var userCourse = userCourseRepository.findById(userCourseId)
                .orElseThrow(() -> new IllegalArgumentException("User course with id " + userCourseId + " not found"));

        userCourse.setProgress(request.getProgress());
        userCourse.setLastActivityDate(new Date());
        userCourseRepository.save(userCourse);
    }


}
