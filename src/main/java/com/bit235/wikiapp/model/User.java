/*
 * Student Name : Zhuang Mingyu
 * Student ID   : S1580570
 * Unit         : BIT235 - Object Oriented Programming (Java OOP)
 * Assessment   : Assessment 2 - Part A (Wiki Administrator Login and User Authentication)
 * File         : User.java (model class)
 */

package com.bit235.wikiapp.model;

/**
 * Model class that represents one user of the Wiki.
 *
 * In Part A this object is used in two ways:
 *   1. as the form backing bean for the login page - Spring MVC creates a User and copies the
 *      submitted "username" and "password" request parameters into it (data binding);
 *   2. as the object that is handed to the service layer for authentication.
 *
 * Part B will extend this class with roles and a database id.
 */
public class User {

    /** The account name typed into the login form. */
    private String username;

    /** The password typed into the login form. */
    private String password;

    /**
     * Empty constructor. Spring needs it to instantiate the object before binding the
     * request parameters onto it.
     */
    public User() {
        // Nothing to initialise - the fields stay null until the framework or the code sets them.
    }

    /**
     * Convenience constructor, used by the tests and by the service to compare credentials.
     *
     * @param username the account name
     * @param password the plain text password
     */
    public User(String username, String password) {
        // "this." refers to the object's own field, separating it from the parameter name.
        this.username = username;
        this.password = password;
    }

    /** @return the account name stored in this object */
    public String getUsername() {
        return username;
    }

    /** @param username the account name to store (called by Spring during data binding) */
    public void setUsername(String username) {
        this.username = username;
    }

    /** @return the password stored in this object */
    public String getPassword() {
        return password;
    }

    /** @param password the password to store (called by Spring during data binding) */
    public void setPassword(String password) {
        this.password = password;
    }
}