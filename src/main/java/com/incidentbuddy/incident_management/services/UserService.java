package com.incidentbuddy.incident_management.services;

import java.util.List;

import com.incidentbuddy.incident_management.payloads.TeamDto;
import com.incidentbuddy.incident_management.payloads.UserDto;

public interface UserService {
    /**
     * 
     * This method signature is defining a method named `getUser` in the
     * `UserService` interface. It
     * takes an `Integer` parameter `id` and is expected to return a `UserDto`
     * object. The method is
     * intended to retrieve a user by their ID.
     * 
     * @param id
     * @return
     */
    UserDto getUser(Integer id);

    /**
     * The `updateUser` method in the `UserService` interface is defined to update a
     * user's
     * information. It takes a `UserDto` object representing the user to be updated
     * and a `String`
     * parameter `email` which likely indicates the new email address for the user.
     * The method is
     * expected to return a `UserDto` object, presumably representing the updated
     * user after the
     * changes have been applied.
     * 
     * @param userDto
     * @param email
     * @return
     */
    UserDto updateUser(UserDto userDto, String email);

    /**
     * The `deleteUser` method in the `UserService` interface is defined to delete a
     * user based on their
     * ID. It takes an `Integer` parameter `id` representing the ID of the user to
     * be deleted. The
     * method does not return any value (`void`), indicating that it performs the
     * deletion operation
     * without returning any specific result.
     * 
     * @param id
     */
    void deleteUser(Integer id);

    /**
     * The `getUserByEmail` method in the `UserService` interface is defined to
     * retrieve a user by their
     * email address. It takes a `String` parameter `email` representing the email
     * address of the user to
     * be retrieved. The method is expected to return a `UserDto` object
     * representing the user with the
     * specified email address.
     * 
     * @param email
     * @return
     */
    UserDto getUserByEmail(String email);

    /**
     * The `getUserById` method in the `UserService` interface is defined to
     * retrieve a user by their
     * ID. It takes an `Integer` parameter `id` representing the ID of the user to
     * be retrieved. The
     * method is expected to return a `UserDto` object representing the user with
     * the specified ID.
     * 
     * @param id
     * @return
     */
    UserDto getUserById(Integer id);

    /**
     * The `getAllUsers()` method in the `UserService` interface is defined to
     * retrieve a list of all
     * users. It does not take any parameters and is expected to return a list of
     * `UserDto` objects,
     * each representing a user in the system. This method allows fetching all user
     * information at once.
     * 
     * @return
     */
    List<UserDto> getAllUsers();

    /**
     * The `getTeamByUserId` method in the `UserService` interface is defined to
     * retrieve the team
     * associated with a specific user identified by their `userId`. It takes an
     * `Integer` parameter
     * `userId` representing the ID of the user for whom the team information is
     * being retrieved. The
     * method is expected to return a `TeamDto` object representing the team to
     * which the user belongs.
     * 
     * @param userId
     * @return
     */
    public TeamDto getTeamByUserId(Integer userId);

    public Boolean isTeamLead(String email);
}

// done
