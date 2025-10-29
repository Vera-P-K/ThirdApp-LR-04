package ru.kudryavtseva.ThirdApp.service;
import org.springframework.stereotype.Service;
import ru.kudryavtseva.ThirdApp.model.Request;

@Service
public interface ModifyRequestService {
    void modify(Request request);

}
