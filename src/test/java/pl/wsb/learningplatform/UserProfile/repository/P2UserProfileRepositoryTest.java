package pl.wsb.learningplatform.UserProfile.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.learningplatform.UserProfile.entity.UserProfile;
import pl.wsb.learningplatform.course.entity.CourseLevel;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2UserProfileRepositoryTest {

    @Autowired
    private UserProfileRepository userProfiles;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Kursanci zapisani na co najmniej jeden kurs o podanym poziomie, każdy kursant tylko raz")
    void p2StudentsOnLevel() {
        List<UserProfile> found = userProfiles.findStudentsEnrolledOnCourseLevel(CourseLevel.INTERMEDIATE);

        // z data.sql i p2.sql: INTERMEDIATE mają Maria Wiśniewska i Tomasz Wójcik (ten drugi dwa kursy, liczy się raz)
        assertThat(found).hasSize(2);
        assertThat(found).extracting(UserProfile::getLastName)
                .containsExactlyInAnyOrder("Wiśniewska", "Wójcik");
    }
}
