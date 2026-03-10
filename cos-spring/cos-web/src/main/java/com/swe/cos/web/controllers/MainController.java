/*
MIT License

Copyright (c) 2026 Omar Abdullwahhab

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
 */
package com.swe.cos.web.controllers;

import com.swe.cos.web.config.CosAuthentication;
import com.swe.cos.web.config.CosSecurityUser;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/")
public class MainController extends ControllerBase {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(MainController.class);

    private final AuthenticationManager authenticationManager;

    public MainController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @GetMapping({"/", "/dashboard"})
    public String index() {
        return "Dashboard";
    }

    @GetMapping("/login")
    public String login(
            Model model,
            @RequestParam(name = "error", required = false) String error,
            @RequestParam(name = "logout", required = false) String logout,
            @RequestParam(name = "sessionExpired", required = false) String sessionExpired,
            @RequestParam(name = "message", required = false) String message
    ) {
        logger.info("login: error: {}, logout: {}, sessionExpired: {}, message: {}", error, logout, sessionExpired, message);
        model.addAttribute("user", new CosSecurityUser());

        boolean hasError = error != null;
        boolean isLogout = logout != null;
        boolean isSessionExpired = sessionExpired != null;

        model.addAttribute("hasError", hasError);
        model.addAttribute("isLogout", isLogout);
        model.addAttribute("isSessionExpired", isSessionExpired);

        if (message != null && !message.isBlank()) {
            model.addAttribute("message", message);
        } else if (hasError) {
            model.addAttribute("message", "Invalid user ID or password.");
        } else if (isSessionExpired) {
            model.addAttribute("message", "Your session expired. Please sign in again.");
        } else if (isLogout) {
            model.addAttribute("message", "You have been logged out.");
        }

        return "Login";
    }

    @PostMapping("/login")
    public String doLogin(
            @RequestParam("userId") String userId,
            @RequestParam("password") String password,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {

        logger.info("doLogin: userId: {}, password: {}", userId, password);
        try {
            CosSecurityUser u = new CosSecurityUser(userId, "", password, "");
            Authentication authRequest = new CosAuthentication(u);

            Authentication authResult = authenticationManager.authenticate(authRequest);

            var context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authResult);
            SecurityContextHolder.setContext(context);

            HttpSession session = request.getSession(true);
            session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);

            return "redirect:/";
        } catch (AuthenticationException ex) {
            // Keep details out of the URL; just signal "error" and let GET /login build the message.
            redirectAttributes.addAttribute("error", "1");
            return "redirect:/login";
        }
    }

    @GetMapping("/logout")
    public String doLogout(HttpServletRequest request, RedirectAttributes redirectAttributes) {
        SecurityContextHolder.clearContext();
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        redirectAttributes.addAttribute("logout", "1");
        return "redirect:/login";
    }
}