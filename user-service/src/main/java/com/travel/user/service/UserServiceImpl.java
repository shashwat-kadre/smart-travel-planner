package com.travel.user.service;

import static com.travel.common.CommonConstants.USER_NOT_FOUND;

import com.travel.common.exception.UserNotFoundException;
import com.travel.user.config.UserConfig;
import com.travel.user.dto.UserDTO;
import com.travel.user.entity.UserEntity;
import com.travel.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserConfig config;

    @Override
    public Boolean validateUser(String username, String password) {
        return config.getUsername().equals(username)
                && config.getPassword().equals(password);
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        UserEntity userEntity = userRepository.save(UserEntity.builder()
                .name(userDTO.name())
                .email(userDTO.email())
                .build());

        return UserDTO.builder()
                .name(userEntity.getName())
                .email(userEntity.getEmail())
                .build();
    }

    @Override
    public UserDTO fetchUser(Long userId) {
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND.concat(
                        String.valueOf(userId))));
        return UserDTO.builder()
                .name(userEntity.getName())
                .email(userEntity.getEmail())
                .build();
    }
}
