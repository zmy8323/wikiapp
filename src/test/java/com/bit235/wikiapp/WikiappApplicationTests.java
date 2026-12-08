/*
 * Student Name : Zhuang Mingyu
 * Student ID   : S1580570
 * Unit         : BIT235 - Object Oriented Programming (Java OOP)
 * Assessment   : Assessment 2 - Part A (Wiki Administrator Login and User Authentication)
 * File         : WikiappApplicationTests.java (unit tests)
 */

package com.bit235.wikiapp;

import com.bit235.wikiapp.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Static imports keep the assertions short and readable
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies that the Spring context starts and that the authentication rule behaves correctly.
 */
@SpringBootTest
class WikiappApplicationTests {

    /** The class under test has no dependencies, so it can be created directly. */
    private final AuthService authService = new AuthService();

    /** The controllers, service and template engine must all start without an error. */
    @Test
    void contextLoads() {
        // An empty body is enough: a failure to start the context fails this test automatically.
    }

    /** The correct username and password are accepted. */
    @Test
    void correctCredentialsAreAccepted() {
        assertTrue(authService.authenticate("mingyu", "123"));
    }

    /** Upper case and surrounding spaces in the username are tolerated. */
    @Test
    void usernameIsCaseAndSpaceInsensitive() {
        assertTrue(authService.authenticate("  MINGYU ", "123"));
    }

    /** A correct username with a wrong password must fail. */
    @Test
    void wrongPasswordIsRejected() {
        assertFalse(authService.authenticate("mingyu", "1234"));
    }

    /** A correct password with a wrong username must fail. */
    @Test
    void wrongUsernameIsRejected() {
        assertFalse(authService.authenticate("zhuang", "123"));
    }

    /** An empty submission must return false instead of throwing an exception. */
    @Test
    void emptyCredentialsAreRejected() {
        assertFalse(authService.authenticate("", ""));
        assertFalse(authService.authenticate(null, null));
    }
}