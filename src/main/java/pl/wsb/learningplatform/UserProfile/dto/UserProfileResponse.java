package pl.wsb.learningplatform.UserProfile.dto;

import pl.wsb.learningplatform.UserProfile.entity.UserAdress;
import pl.wsb.learningplatform.UserProfile.entity.UserProfile;

public class UserProfileResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String street;
    private String city;
    private String country;
    private Long UserAccountId;

    public UserProfileResponse(Long id, String firstName, String lastName, String email, String street, String city, String country, Long userAccountId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.street = street;
        this.city = city;
        this.country = country;
        this.UserAccountId = userAccountId;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public Long getUserAccountId() {
        return UserAccountId;
    }

    public static UserProfileResponse from(UserProfile userProfile) {
        UserAdress address = userProfile.getAddress();
        return new UserProfileResponse(
                userProfile.getId(),
                userProfile.getFirstName(),
                userProfile.getLastName(),
                userProfile.getEmail(),
                address.getStreet(),
                address.getCity(),
                address.getCountry(),
                userProfile.getUserAccountId()
        );
    }
}
