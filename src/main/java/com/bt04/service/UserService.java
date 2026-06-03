package com.bt04.service;

import com.bt04.model.dto.UserResponse;
import com.bt04.model.entity.User;
import com.bt04.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    public UserResponse updateRole(Long id, String newRole) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        if (!newRole.equals("ROLE_CUSTOMER")
                && !newRole.equals("ROLE_STAFF")
                && !newRole.equals("ROLE_ADMIN")) {
            throw new RuntimeException("Role không hợp lệ: " + newRole);
        }

        user.setRole(newRole);
        userRepository.save(user);
        return toResponse(user);
    }

    public UserResponse getMe(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
        return toResponse(user);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );
    }
}