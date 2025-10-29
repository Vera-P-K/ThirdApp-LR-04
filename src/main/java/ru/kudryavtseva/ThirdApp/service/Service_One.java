package ru.kudryavtseva.ThirdApp.service;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.Instant;

@Service
public class Service_One {
    private final RestTemplate restTemplate;

    public Service_One(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void sendRequestToService2() {
        // Записываем время отправки
        Instant startTime = Instant.now();

        // Создаем объект для отправки
        RequestData requestData = new RequestData();
        requestData.setMessage("Hello from Service One");
        requestData.setTimestamp(startTime);

        // Отправляем запрос в Service_Two
        restTemplate.postForObject("http://localhost:8084/Service_Two/process", requestData, String.class);
    }
}
