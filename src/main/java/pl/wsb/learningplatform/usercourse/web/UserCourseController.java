package pl.wsb.learningplatform.usercourse.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.learningplatform.usercourse.application.UserCourseService;
import pl.wsb.learningplatform.usercourse.dto.UserCourseResponse;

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
}
