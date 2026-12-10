package co.edu.sena.adso.acadex.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login() {
        return "login"; // el POST lo procesa Spring Security (RF-01)
    }

    @GetMapping("/admin")
    public String admin() { return "admin/index"; }

    @GetMapping("/instructor")
    public String instructor() { return "instructor/index"; }
}
