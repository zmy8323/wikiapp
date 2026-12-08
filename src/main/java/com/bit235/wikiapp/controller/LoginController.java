/*
 * Student Name : Zhuang Mingyu
 * Student ID   : S1580570
 * Unit         : BIT235 - Object Oriented Programming (Java OOP)
 * Assessment   : Assessment 2 - Part A (Wiki Administrator Login and User Authentication)
 * File         : LoginController.java (controller layer / request handling)
 */

package com.bit235.wikiapp.controller;

// Model objects passed between the controller and the views
import com.bit235.wikiapp.model.User;
// Service that holds the authentication rule
import com.bit235.wikiapp.service.AuthService;
// HttpSession keeps the logged in user between requests
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
// Model carries attributes from the controller to the Thymeleaf template
import org.springframework.ui.Model;
// Request mapping annotations for GET and POST
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controller of the Wiki login flow.
 *
 * URL map:
 *   GET  /        -> redirect to /login
 *   GET  /login   -> login page with an empty User object in the model
 *   POST /login   -> validate with AuthService; success: store the user in the session and
 *                    redirect to /home, failure: show the login page again with an error message
 *   GET  /home    -> welcome page, only reachable while a user is stored in the session
 *   GET  /logout  -> clear the session and return to the login page
 */
@Controller
public class LoginController {

    /** Service used to check the credentials; final because it is set once in the constructor. */
    private final AuthService authService;

    /**
     * Constructor injection: Spring passes the AuthService bean in when this controller is created.
     *
     * @param authService the service bean created from the @Service annotated class
     */
    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Entry point of the application. A redirect keeps the address bar on /login, so pressing
     * refresh sends a GET request instead of re-posting the password.
     *
     * @return a redirect instruction to the login URL
     */
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    /**
     * Shows the login form.
     *
     * @param model container for the attributes the template can read
     * @return the template name "login", resolved by Thymeleaf to templates/login.html
     */
    @GetMapping("/login")
    public String showLoginPage(Model model) {
        // An empty User is the form backing object used by th:object="${user}" in login.html
        model.addAttribute("user", new User());
        return "login";
    }

    /**
     * Processes the submitted login form.
     *
     * @ModelAttribute binds the submitted fields username and password to a new User object.
     *
     * @param user    the credentials typed by the visitor
     * @param session the HTTP session, used to remember the logged in user
     * @param model   used to send the error message back to the login page
     * @return a redirect to /home on success, otherwise the login view with an error message
     */
    @PostMapping("/login")
    public String handleLogin(@ModelAttribute("user") User user,
                              HttpSession session,
                              Model model) {

        // Ask the service layer whether the credentials are acceptable.
        boolean authenticated = authService.authenticate(user.getUsername(), user.getPassword());

        if (authenticated) {
            // Store the logged in name in the session so /home can check it on the next request.
            session.setAttribute("username", authService.getDisplayName());
            // Post/Redirect/Get: the browser is sent to /home, so a refresh shows the page again
            // instead of submitting the form a second time.
            return "redirect:/home";
        }

        // Failure: rebuild an empty form object, expose the message and stay on the login page.
        model.addAttribute("user", new User());
        model.addAttribute("errorMessage", "Invalid username or password");
        return "login";
    }

    /**
     * Welcome page. It is protected by a simple session check, which is the Part A replacement
     * for a full Spring Security configuration.
     *
     * @param session the HTTP session of the current browser
     * @param model   carries the username to the welcome page
     * @return the "home" view, or a redirect to /login when nobody is logged in
     */
    @GetMapping("/home")
    public String home(HttpSession session, Model model) {

        // Read the value stored at login time; it is null when the visitor never logged in.
        Object loggedInUser = session.getAttribute("username");

        // Guard clause: an anonymous visitor is sent back to the login page.
        if (loggedInUser == null) {
            return "redirect:/login";
        }

        // Expose the name so home.html can greet the user.
        model.addAttribute("username", loggedInUser.toString());
        return "home";
    }

    /**
     * Logs the user out by invalidating the session, then returns to the login page.
     *
     * @param session the session to destroy
     * @return a redirect to /login
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // Removes every attribute and invalidates the session id - the user is now anonymous.
        session.invalidate();
        return "redirect:/login";
    }
}