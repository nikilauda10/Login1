package com.example.validacion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @PostMapping("/login")
    public String login(@RequestParam String correo, @RequestParam String password) {

        if (correo.equals("nicho@utez") || password.equals("1234")) {
            return "<h2>Bienvenido " + correo + "</h2>";
        }
        return "<h1>Credenciales incorrectas</h1>";
    }
}
