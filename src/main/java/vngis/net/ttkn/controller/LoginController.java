package vngis.net.ttkn.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import vngis.net.ttkn.common.StringUtils;
import vngis.net.ttkn.model.request.LoginForm;

@Controller
public class LoginController {

    @PostMapping("/login")
    public String login(@ModelAttribute("loginForm") LoginForm loginForm, HttpServletResponse response, Model model) {

        System.out.println("loginForm: " +  loginForm.getUsername() + " " + loginForm.getPassword());

        if ("admin".equals(loginForm.getUsername()) && "VnGis@2025".equals(loginForm.getPassword())) {
            // Successful login
            Cookie authCookie = new Cookie("authToken", StringUtils.randomString());
            authCookie.setMaxAge(60 * 60 * 24); // 24 hours
            authCookie.setPath("/");
            response.addCookie(authCookie);

            model.addAttribute("authToken", StringUtils.randomString());
            return "redirect:/";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }
}