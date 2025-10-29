package ru.kudryavtseva.ThirdApp.service;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import ru.kudryavtseva.ThirdApp.exception.UnsupportedCodeException;
import ru.kudryavtseva.ThirdApp.exception.ValidationFailedException;

@Service
@Qualifier("RequestUnsupportedCodeException")
@Validated

public class RequestUnsupportedCodeException implements ValidationService {
    @Override
    public void isValid(BindingResult bindingResult) throws UnsupportedCodeException {
        for(
                FieldError error : bindingResult.getFieldErrors()){
            if(error.getField().matches("^(?!.*123).*$")){
                throw new UnsupportedCodeException(bindingResult.getFieldError().toString());
            }
        }
    }

}
