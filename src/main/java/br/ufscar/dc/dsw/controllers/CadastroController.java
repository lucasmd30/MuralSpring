package br.ufscar.dc.dsw.controllers;

import br.ufscar.dc.dsw.dto.RegisterUserForm;
import br.ufscar.dc.dsw.repositories.UserRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Locale;

@Controller
public class CadastroController {

    private static final Logger logger = LoggerFactory.getLogger(CadastroController.class);

    private final UserRepository userRepository;
    private final MessageSource messageSource;

    public CadastroController(UserRepository userRepository, MessageSource messageSource) {
        this.userRepository = userRepository;
        this.messageSource = messageSource;
    }

    @GetMapping("/cadastro")
    public String showCadastro(Model model) {
        if (!model.containsAttribute("registerUserForm")) {
            model.addAttribute("registerUserForm", new RegisterUserForm());
        }
        return "cadastro";
    }

    @PostMapping("/cadastro")
    public String register(@Valid @ModelAttribute RegisterUserForm registerUserForm,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes,
                           Locale locale) {
        logger.info("POST /cadastro - {}", registerUserForm);

        if (!registerUserForm.getPassword().equals(registerUserForm.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "PasswordMismatch");
        }

        if (userRepository.findByUsername(registerUserForm.getUsername()).isPresent()) {
            bindingResult.rejectValue("username", "DuplicateUsername");
        }

        if (bindingResult.hasErrors()) {
            return "cadastro";
        }

        userRepository.save(registerUserForm.getUsername(), registerUserForm.getPassword(), "USER");
        redirectAttributes.addFlashAttribute(
                "success",
                messageSource.getMessage("cadastro.success", null, locale)
        );
        return "redirect:/login";
    }
}
