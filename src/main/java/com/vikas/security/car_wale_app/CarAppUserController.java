package com.vikas.security.car_wale_app;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class CarAppUserController {
	
	@GetMapping("/home")
    public String home() {
        return "Home URL, has no auth required";
    }

    @GetMapping("/user/useraction")
    @PreAuthorize("hasRole('USER')")  // Use hasRole for role-based access control
    public String userProfile() {
        return "this is User action";
    }

    @GetMapping("/admin/adminaction")
    @PreAuthorize("hasRole('ADMIN')")  // Use hasRole for role-based access control
    public String adminProfile() {
        return "this is Admin action";
    }
}
