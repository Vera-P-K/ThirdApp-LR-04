package ru.kudryavtseva.ThirdApp.model;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.extern.slf4j.Slf4j;
@Slf4j

public enum Codes {
    SUCCESS("success"),

    FAILED("failed");

    private final String name;

    Codes(String name){
        this.name = name;
    };

    @JsonValue
    public String getName(){
        return name;
    }

    @Override
    public String toString(){
        return name;
    }
}
