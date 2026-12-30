package pl.wsb.learningplatform.usercourse.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.learningplatform.usercourse.application.UserCourseService;
import pl.wsb.learningplatform.usercourse.dto.CourseEnrollmentsByCourseLevelResponse;
import pl.wsb.learningplatform.usercourse.dto.EnrollUserCourseRequest;
import pl.wsb.learningplatform.usercourse.dto.UpdateProgressRequest;
import pl.wsb.learningplatform.usercourse.dto.UserCourseResponse;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/user-courses")
public class UserCourseController {
    private final UserCourseService userCourseService;

    public UserCourseController(UserCourseService userCourseService) {
        this.userCourseService = userCourseService;
    }

    @GetMapping
    public List<UserCourseResponse> getUserCourses() {
        return userCourseService.getAllUserCourses();
    }

    @GetMapping("/{id}")
    public UserCourseResponse getUserCourseById(@PathVariable Long id) {
        return userCourseService.getUserCourseById(id);
    }

    @PostMapping("/enroll")
    public ResponseEntity<UserCourseResponse> enrollUserInCourse(@Valid @RequestBody EnrollUserCourseRequest request) {
        UserCourseResponse response = userCourseService.EnrollUserInCourse(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.getId()).toUri();
        return ResponseEntity.created(location).body(response);
    }

    @PatchMapping("/{id}/progress")
    public void updateUserCourseProgress(@RequestBody UpdateProgressRequest request, @PathVariable Long id) {
        userCourseService.updateUserCourseProgress(request, id);
    }

    @GetMapping("/course-level-enrollments")
    public List<CourseEnrollmentsByCourseLevelResponse> getCourseEnrollmentsByCourseLevel() {
        return userCourseService.getCourseEnrollmentsByCourseLevel();
    }
}
