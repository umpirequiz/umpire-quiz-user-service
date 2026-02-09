package nl.wc.userservice.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserDtoTest {

    @Test
    void userDtoCreationTest() {
        UserDto u = new UserDto();
        u.setToken("peter");
        u.setUsername("peter");
        u.setAdmin(false);

        UserDto u2 = new UserDto( "u", " ", true);
        u2.setUsername("peter");

        assertThat(u.getUsername()).isEqualTo("peter");
        assertThat(u.getToken()).isEqualTo("peter");
        assertThat(u.isAdmin()).isEqualTo(false);

        assertThat(u2.getUsername()).isEqualTo("peter");
    }

}