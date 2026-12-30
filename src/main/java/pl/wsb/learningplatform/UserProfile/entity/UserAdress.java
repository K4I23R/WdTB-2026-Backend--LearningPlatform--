package pl.wsb.learningplatform.UserProfile.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserAdress {
    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public String getCountry() {
        return country;
    }

    @Column(nullable = false, length = 100)
    private String street;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 100)
    private String country;

    protected UserAdress() {}

    public UserAdress(String street, String city, String country) {
        this.street = street;
        this.city = city;
        this.country = country;
    }
}
