package org.example.util;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class UserCredentialsUtilTest {

    @Test
    void usernameIsFirstNameDotLastName() {
        assertEquals("John.Smith", UserCredentialsUtil.generateUsername("John", "Smith", Set.of()));
    }

    @Test
    void takenUsernameGetsNextFreeNumber() {
        assertEquals("John.Smith2", UserCredentialsUtil.generateUsername(
                "John", "Smith", Set.of("John.Smith", "John.Smith1")));
    }

    @Test
    void passwordIsRandomAndTenCharactersLong() {
        String password = UserCredentialsUtil.generatePassword();

        assertEquals(10, password.length());
        assertNotEquals(password, UserCredentialsUtil.generatePassword());
    }
}
