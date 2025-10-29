package ru.kudryavtseva.ThirdApp.service;
import org.springframework.stereotype.Service;
import ru.kudryavtseva.ThirdApp.model.Response;

@Service
public interface ModifyResponseService {
    Response modify(Response response);
}
