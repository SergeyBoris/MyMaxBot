package org.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class InlineKeyboard {

    private String type;
    private KeyBoard payload;

    public InlineKeyboard(String type, KeyBoard payload) {
        this.type = type;
        this.payload = payload;
    }
}
