package ru.kudryavtseva.ThirdApp.service;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.kudryavtseva.ThirdApp.exception.ValidationFailedExceptiontr;

@Service
public interface ValidationService {
    void isValid(BindingResult bindingResult) throws ValidationFailedExceptiontr;
}
