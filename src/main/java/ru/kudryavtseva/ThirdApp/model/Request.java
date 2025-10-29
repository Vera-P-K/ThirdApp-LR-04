package ru.kudryavtseva.ThirdApp.model;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Request {
    @NotBlank
    private String uid;

    private String operationUid;
    private String systemName;
    private String systemTime;
    private String source;
    private Integer communicationId;
    private Integer  templateId;
    private Integer productCode;
    private Integer smsCode;


}
