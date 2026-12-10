package com.aurelius.portal.config;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Prevents user-impersonation via request headers unless the requester
 * is authenticated and has the ADMIN role.
 */
@Component
public class ImpersonationProtectionFilter implements Filter {

    private static final String IMPERSONATE_HEADER = "X-Impersonate-User";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String impersonate = req.getHeader(IMPERSONATE_HEADER);
        if (impersonate != null && !impersonate.isBlank()) {
            if (req.getUserPrincipal() == null || !req.isUserInRole("ADMIN")) {
                res.sendError(HttpServletResponse.SC_FORBIDDEN, "Impersonation denied: insufficient authentication/authorization");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
