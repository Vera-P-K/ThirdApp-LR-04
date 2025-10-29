package ru.kudryavtseva.ThirdApp.service;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Instant;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Service
public class Service_Two {
    private String message;
    private Instant timestamp;

    // getters and setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}

@RestController
@RequestMapping("/service_Two")
public class Service_TwoController {

    private static final Logger logger = LoggerFactory.getLogger(Service_TwoController.class);

    @PostMapping("/process")
    public String processRequest(@RequestBody RequestData requestData) {
        // Получаем время получения запроса
        Instant receiveTime = Instant.now();

        // Получаем метку времени из запроса
        Instant startTime = requestData.getTimestamp();

        // Вычисляем разницу времени
        Duration duration = Duration.between(startTime, receiveTime);

        // Выводим в лог
        logger.info("Разница во времени между Service One и Service Two: {} миллисекунд", duration.toMillis());

        return "Request processed";
    }

}
