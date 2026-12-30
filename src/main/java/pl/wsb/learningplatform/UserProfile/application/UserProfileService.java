package pl.wsb.learningplatform.UserProfile.application;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import pl.wsb.learningplatform.UserProfile.dto.UserProfileResponse;
import pl.wsb.learningplatform.UserProfile.repository.UserProfileRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;

    public UserProfileService(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    public List<UserProfileResponse> getAllUserProfiles() {
        return userProfileRepository.findAll().stream()
                .map(UserProfileResponse::from)
                .toList();
    }

    public UserProfileResponse getUserProfileById(Long id) {
        return userProfileRepository.findById(id)
                .map(UserProfileResponse::from)
                .orElseThrow(() -> new IllegalArgumentException("User profile with id " + id + " not found"));
    }


}
