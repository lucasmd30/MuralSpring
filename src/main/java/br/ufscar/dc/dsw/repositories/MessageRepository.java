package br.ufscar.dc.dsw.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

@Repository
public class MessageRepository {

    private static final Logger logger = LoggerFactory.getLogger(MessageRepository.class);
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss", new Locale("pt", "BR"));

    private final IMessageDAO messageDAO;

    public MessageRepository(IMessageDAO messageDAO) {
        this.messageDAO = messageDAO;
        logger.info("MessageRepository instantiated");
    }

    public void save(Message message) {
        message.setTimestamp(LocalDateTime.now().format(FORMATTER));
        var saved = messageDAO.save(message);
        logger.info("saving message: {}", saved);
    }

    public List<Message> getMessages() {
        return messageDAO.findAllOrderedByIdDesc();
    }
}

