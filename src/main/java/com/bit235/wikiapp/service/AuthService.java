/*
 * Student Name : Zhuang Mingyu
 * Student ID   : S1580570
 * Unit         : BIT235 - Object Oriented Programming (Java OOP)
 * Assessment   : Assessment 2 - Part A (Wiki Administrator Login and User Authentication)
 * File         : AuthService.java (service layer / authentication logic)
 */

package com.bit235.wikiapp.service;

// Makes this class a Spring managed bean so it can be injected into the controller
import org.springframework.stereotype.Service;

/**
 * Service layer of the login feature.
 *
 * The whole authentication rule lives here, so the controller only decides which page to
 * show and the service decides whether the credentials are acceptable. Part A has no
 * database: the single administrator account is hard coded as constants.
 */
@Service
public class AuthService {

    /** The only acceptable username: my first name in lower case (assessment requirement). */
    private static final String ADMIN_USERNAME = "mingyu";

    /** The only acceptable password (assessment requirement). */
    private static final String ADMIN_PASSWORD = "123";

    /**
     * Checks a submitted username and password against the hard coded administrator account.
     *
     * Validation steps:
     *   1. reject null values, because an unsubmitted field cannot be valid;
     *   2. reject empty or whitespace-only values (String.isBlank);
     *   3. compare the trimmed username case-insensitively and the password exactly,
     *      using String.equals so the content is compared instead of object identity.
     *
     * @param username the value typed in the Username box
     * @param password the value typed in the Password box
     * @return true when both values match, false otherwise
     */
    public boolean authenticate(String username, String password) {

        // Guard clause: a missing username or password fails immediately.
        if (username == null || password == null) {
            return false;
        }

        // Reject a submission where a box was left empty or contains only spaces.
        if (username.isBlank() || password.isBlank()) {
            return false;
        }

        // Normalise the username (trim spaces, ignore letter case) and keep the password exact,
        // so " Mingyu " is accepted but a wrong password is still rejected.
        String normalisedUsername = username.trim().toLowerCase();
        String normalisedPassword = password.trim();

        // Both parts must match - a correct username with a wrong password still fails.
        return ADMIN_USERNAME.equals(normalisedUsername) && ADMIN_PASSWORD.equals(normalisedPassword);
    }

    /**
     * @return the display name shown on the welcome page after a successful login
     */
    public String getDisplayName() {
        return "Mingyu";
    }
}