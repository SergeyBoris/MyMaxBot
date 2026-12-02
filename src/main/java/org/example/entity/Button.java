package org.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Button {
    private final String type;
    private final String text;
    private final String payload;

    public Button(String type, String text, String payload) {
       this.type = type;
       this.text = text;
       this.payload = payload;
    }


}
