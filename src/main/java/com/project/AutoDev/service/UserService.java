package com.project.AutoDev.service;

import com.project.AutoDev.dto.auth.UserProfileResponse;

public interface UserService {

    UserProfileResponse getProfile(Long userId);
}
