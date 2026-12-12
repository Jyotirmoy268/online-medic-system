package com.onlinemedic.system.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AuthInterceptor implements HandlerInterceptor { //HandlerInterceptor -> Interface provided by Spring MVC

    @Override
    public boolean preHandle( // Executes before the controller
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        HttpSession session = request.getSession(false);

        String path = request.getServletPath(); //Retrieves the requested servlet path

        // Prevent caching of protected pages
        response.setHeader("Cache-Control", "no-store"); //Cache-Control: no-store -> Instructs browsers not to store protected responses

        // Authentication check
        if (session == null ||
                session.getAttribute("userId") == null ||
                session.getAttribute("role") == null) {

            if (path.startsWith("/admin/")) {

                response.sendRedirect("/admin/login");

            } else if (path.startsWith("/doctor/")) {

                response.sendRedirect("/doctor/login"); //sendRedirect() ->	Redirects the browser to another URL

            } else if (path.startsWith("/patient/") ||
                    path.equals("/doctors/search") ||
                    path.startsWith("/doctors/view/")) {

                response.sendRedirect("/patient/login");

            } else {

                response.sendError(403, "Access Denied");//Returns Forbidden status
            }

            return false; //return true ->	Allows the request to continue
                          // return false -> Stops the request
        }

        String role = (String) session.getAttribute("role");

        //admin permission
        if (path.startsWith("/admin/")) {

            if ("ADMIN".equals(role)) {
                return true;
            }

            response.sendError(403, "Access Denied");

            return false;
        }

        // Patient permissions
        if (path.equals("/patient/dashboard")
                || path.equals("/doctors/search")
                || path.startsWith("/patient/availability/")
                || path.startsWith("/patient/appointment/")
                || path.startsWith("/patient/prescription/")
                || path.equals("/patient/appointments")
                || path.equals("/patient/photo")
                || path.equals("/patient/photo/upload")) {

            if ("PATIENT".equals(role)) return true;

        }

        // Doctor permissions
        else if (path.equals("/doctor/dashboard")
                || path.equals("/doctor/availability")
                || path.startsWith("/doctor/availability/")
                || path.startsWith("/doctor/prescription/")
                || path.equals("/doctor/appointments")
                || path.startsWith("/doctor/appointments/")
                || path.equals("/doctor/photo/upload")) {

            if ("DOCTOR".equals(role)) return true;
        }


        // Doctor details permissions
        else if (path.startsWith("/doctors/view/")) {

            if ("PATIENT".equals(role) ||
                    "ADMIN".equals(role)) {

                return true;
            }
        }

        // Administrative permissions
        else if ("ADMIN".equals(role)) {

            return true;
        }

        response.sendError(403, "Access Denied");

        return false;
    }
}