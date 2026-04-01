package br.edu.ifsp.bra;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")

public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public String addUser(@RequestBody User user) {
        service.add(user);
        return ("Usuário adicionado!");
    }

    @GetMapping("/{login}")
    public User getUser(@PathVariable String login) {
        return service.find(login);
    }

    @DeleteMapping("/{login}")
    public String deleteUser(@PathVariable String login) {
        boolean removed = service.remove(login);
        return removed ? "Usuário removido!" : "Usuário não encontrado!";
    }
}
