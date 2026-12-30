package pl.wsb.learningplatform.UserProfile.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.learningplatform.UserProfile.application.UserProfileService;
import pl.wsb.learningplatform.UserProfile.dto.UserProfileResponse;

import java.util.List;

@RestController
@RequestMapping("/api/user-profiles")
public class UserProfileController {
    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @GetMapping
    public List<UserProfileResponse> getUserProfiles() {
        return userProfileService.getAllUserProfiles();
    }

    @GetMapping("/{id}")
    public UserProfileResponse getUserProfileById(@PathVariable Long id) {
        return userProfileService.getUserProfileById(id);
    }
}