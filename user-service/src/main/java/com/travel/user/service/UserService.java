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
}
