package com.incidentbuddy.incident_management.services;

import com.incidentbuddy.incident_management.payloads.AuthenticationResponse;
import com.incidentbuddy.incident_management.payloads.LoginRequestDto;
import com.incidentbuddy.incident_management.payloads.UserDto;
import com.incidentbuddy.incident_management.payloads.UserRequestDto;

public interface AuthService {
    /**
     * The `registerAdmin` method in the `AuthService` interface is used for
     * registering an admin user.
     * It takes a `UserRequestDto` object containing the necessary information for
     * registering an admin
     * user as a parameter. The method processes this information and returns an
     * `AuthenticationResponse` object, which likely contains details about the
     * registration status and
     * possibly a token for authentication purposes.
     * 
     * @param userDto
     * @return
     */
    public AuthenticationResponse registerAdmin(UserRequestDto userDto);

    /**
     * The `registerReporter` method in the `AuthService` interface is used for
     * registering a user as a
     * reporter. It takes a `UserRequestDto` object as a parameter, which typically
     * contains the
     * necessary information to register a new user. This method processes the
     * provided user information
     * to register the user as a reporter and returns an `AuthenticationResponse`
     * object, which may
     * contain details about the registration status and possibly a token for
     * further authorization.
     * 
     * @param userDto
     * @return
     */
    public AuthenticationResponse registerReporter(UserRequestDto userDto);

    /**
     * This method in the `AuthService` interface is used for authenticating a user
     * based on the
     * provided login credentials. It takes a `LoginRequestDto` object as a
     * parameter, which typically
     * contains the user's login information such as username and password. The
     * method then processes
     * this information to authenticate the user and returns an
     * `AuthenticationResponse` object, which
     * may contain details about the authentication status and possibly a token for
     * further
     * authorization.
     * 
     * @param userDto
     * @return
     */
    public AuthenticationResponse authenticate(LoginRequestDto userDto);

    /**
     * This method in the `AuthService` interface is defining a contract for a
     * service that retrieves a
     * user by their email address. It takes an email address as a parameter and is
     * expected to return
     * a `UserDto` object corresponding to that email address. This method allows
     * the application to
     * fetch user details based on their email for authentication or other purposes.
     * 
     * @param email
     * @return
     */
    public UserDto getUserByEmail(String email);
}
