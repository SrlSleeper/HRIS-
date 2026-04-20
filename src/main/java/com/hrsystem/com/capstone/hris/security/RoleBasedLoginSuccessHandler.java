package com.hrsystem.com.capstone.hris.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RoleBasedLoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {
        var authorities = authentication.getAuthorities();

        if (authorities.stream().anyMatch(a -> "ROLE_SUPER_ADMIN".equals(a.getAuthority()))
                || authorities.stream().anyMatch(a -> "ROLE_HR_ADMIN".equals(a.getAuthority()))) {
            response.sendRedirect("/admin/dashboard");
            return;
        }

        response.sendRedirect("/employee/dashboard");
    }
}
