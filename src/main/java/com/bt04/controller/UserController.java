package com.bt04.controller;

import com.bt04.model.dto.UpdateRoleRequest;
import com.bt04.model.dto.UserResponse;
import com.bt04.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/role")
    public UserResponse updateRole(@PathVariable Long id,
                                   @RequestBody UpdateRoleRequest request) {
        return userService.updateRole(id, request.getRole());
    }

    @GetMapping("/me")
    public UserResponse getMe(Authentication auth) {
        return userService.getMe(auth.getName());
    }
}