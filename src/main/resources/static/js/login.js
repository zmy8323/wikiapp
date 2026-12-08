/*
 * Student Name : Zhuang Mingyu
 * Student ID   : S1580570
 * Unit         : BIT235 - Object Oriented Programming (Java OOP)
 * Assessment   : Assessment 2 - Part A (Wiki Administrator Login and User Authentication)
 * File         : login.js (small amount of client side behaviour for the login page)
 *
 * The login itself is handled on the server by LoginController and AuthService; this file only
 * adds two conveniences: showing or hiding the typed password, and disabling the button while
 * the form is being submitted so it cannot be sent twice.
 */

// Find the elements needed on the page (they exist only on login.html).
const passwordInput = document.getElementById('password');
const toggleButton = document.getElementById('pwToggle');
const loginForm = document.getElementById('loginForm');
const loginButton = document.getElementById('loginBtn');

// Guard clause: if the elements are missing, stop instead of throwing an error.
if (passwordInput && toggleButton && loginForm && loginButton) {

    // Switch the input type between password (dots) and text (readable).
    toggleButton.addEventListener('click', () => {
        const showing = passwordInput.type === 'text';
        passwordInput.type = showing ? 'password' : 'text';
        toggleButton.textContent = showing ? '\u{1F441}' : '\u{1F576}';
    });

    // Once the valid form is submitted, lock the button until the server answers with a new page.
    loginForm.addEventListener('submit', () => {
        loginButton.disabled = true;
        loginButton.textContent = 'Signing in...';
    });
}