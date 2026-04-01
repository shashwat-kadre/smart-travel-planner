package com.travel.user.service;

import com.travel.user.dto.UserDTO;

public interface UserService {

    /**
     * @param userDTO Object containing User Details
     * @return User Creation Response
     */
    UserDTO createUser(UserDTO userDTO);

    /**
     * @param userId by which user needs to be fetched
     * @return Fetches the user associated with the 'id'
     */
    UserDTO fetchUser(Long userId);

    /**
     * @param username username for the user
     * @param password password for the user
     * @return Validates if the user is authenticated or not
     */
    Boolean validateUser(String username, String password);
}
