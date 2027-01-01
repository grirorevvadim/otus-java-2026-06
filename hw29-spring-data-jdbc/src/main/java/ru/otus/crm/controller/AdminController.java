package ru.otus.crm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.otus.crm.dto.ClientForm;
import ru.otus.crm.service.ClientService;

@Controller
@RequestMapping("/admin/users")
public class AdminController {

    private final ClientService clientService;

    public AdminController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public String clientsPage(Model model) {
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("clientForm", new ClientForm("", "", ""));
        return "clients";
    }

    @PostMapping
    public String createClient(@ModelAttribute ClientForm form) {
        clientService.createClient(form.name(), form.street(), form.phoneList());
        return "redirect:/admin/users";
    }
}
