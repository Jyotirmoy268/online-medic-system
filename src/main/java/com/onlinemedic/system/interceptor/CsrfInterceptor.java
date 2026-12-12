package com.onlinemedic.system.interceptor;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class CsrfInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        // Generate token for GET requests
        if ("GET".equalsIgnoreCase(request.getMethod())) {

            HttpSession session = request.getSession();

            if (session.getAttribute("csrfToken") == null) {

                String token = UUID.randomUUID().toString();

                session.setAttribute("csrfToken", token);
            }

            return true;
        }

        // Verify token for POST requests
        if ("POST".equalsIgnoreCase(request.getMethod())) {

            HttpSession session = request.getSession(false);

            if (session == null) {

                response.sendError(403, "Invalid CSRF Token");

                return false;
            }

            String sessionToken =
                    (String) session.getAttribute("csrfToken");

            String requestToken =
                    request.getParameter("csrfToken");

            if (sessionToken == null ||
                    !sessionToken.equals(requestToken)) {

                response.sendError(403, "Invalid CSRF Token");

                return false;
            }
        }

        return true;
    }
}
/*
        UUID -> Universally Unique Identifier
        UUID.randomUUID() -> Generates a random identifier using a cryptographically strong random generator
        request.getMethod() ->	Retrieves the HTTP request method
        request.getParameter() ->	Retrieves the submitted form parameter
        csrfToken -> Security token used to verify the request
        equals() -> Compares the stored and submitted tokens

        session.getAttribute("csrfToken") (in java) = ${sessionScope.csrfToken} (in jstl)

 */