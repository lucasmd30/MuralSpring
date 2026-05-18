package br.ufscar.dc.dsw.controllers;

import br.ufscar.dc.dsw.dto.SendMessageForm;
import br.ufscar.dc.dsw.repositories.Message;
import br.ufscar.dc.dsw.repositories.MessageRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Locale;

@Controller
public class PostarController {

    private static final Logger logger = LoggerFactory.getLogger(PostarController.class);

    private final MessageRepository messageRepository;
    private final MessageSource messageSource;

    public PostarController(MessageRepository messageRepository, MessageSource messageSource) {
        this.messageRepository = messageRepository;
        this.messageSource = messageSource;
    }

    @GetMapping("/postar")
    public String get(org.springframework.ui.Model model) {
        logger.info("GET /postar");
        model.addAttribute("sendMessageForm", new SendMessageForm());
        return "postar";
    }

    @PostMapping("/postar")
    public String post(@Valid @ModelAttribute SendMessageForm sendMessageForm,
                       BindingResult bindingResult,
                       RedirectAttributes redirectAttributes,
                       Locale locale) {
        logger.info("POST /postar - {}", sendMessageForm);

        if (sendMessageForm.getFrom() != null
                && sendMessageForm.getTo() != null
                && !sendMessageForm.getFrom().trim().isEmpty()
                && sendMessageForm.getFrom().equals(sendMessageForm.getTo())) {
            logger.info("From and to equals");
            bindingResult.reject("FromAndToSame");
        }

        if (bindingResult.hasErrors()) {
            return "postar";
        }

        var message = new Message();
        message.setFrom(sendMessageForm.getFrom());
        message.setTo(sendMessageForm.getTo());
        message.setMessage(sendMessageForm.getMessage());
        messageRepository.save(message);

        redirectAttributes.addFlashAttribute(
                "success",
                messageSource.getMessage("postar.success", null, locale)
        );
        return "redirect:/mensagens";
    }
}
