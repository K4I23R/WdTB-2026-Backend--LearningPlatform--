package pl.wsb.learningplatform.UserProfile.entity;

import jakarta.persistence.*;
import pl.wsb.learningplatform.account.domain.UserAccount;

@Entity
@Table(name = "user_profiles")
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Embedded
    @Column(nullable = true)
    private UserAdress address;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserAccount userAccount;

    protected UserProfile() {}

    public UserProfile(String firstName, String lastName, String email, UserAdress address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        if (address != null) {
            this.address = address;
        }
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UserAdress getAddress() {
        return address;
    }

    public Long getUserAccountId() {
        return userAccount.getId();
    }
}
