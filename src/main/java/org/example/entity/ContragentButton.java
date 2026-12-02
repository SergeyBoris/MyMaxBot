package org.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

/**
 * Кнопка контрагента. Расширяет обычную Button полями для flow:
 *  - params        → параметры, которые установятся в UserUploadSession при нажатии
 *  - nextMessage   → что показать пользователю после нажатия
 *  - nextKeyBoard  → какую клавиатуру показать (имя, а не объект — разрывает цикл)
 *
 * Служебные поля помечены @JsonIgnore — в API max.ru они не уходят.
 */
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ContragentButton extends Button {

    @JsonIgnore
    private Map<String, String> params;

    @JsonIgnore
    private String nextKeyBoard;

    @JsonIgnore
    private String nextMessage;

    /** Конструктор для обычной кнопки без служебных данных. */
    public ContragentButton(String type, String text, String payload) {
        super(type, text, payload);
    }

    /** Полный конструктор (для сборки из БД в одну строку, если нужно). */
    public ContragentButton(String type, String text, String payload,
                            Map<String, String> params,
                            String nextKeyBoard,
                            String nextMessage) {
        super(type, text, payload);
        this.params = params;
        this.nextKeyBoard = nextKeyBoard;
        this.nextMessage = nextMessage;
    }

    // ---------- builder-style: удобно собирать кнопку в initButtons() ----------

    public ContragentButton withParams(Map<String, String> p) {
        this.params = p;
        return this;
    }

    public ContragentButton withNextKeyBoard(String keyboardName) {
        this.nextKeyBoard = keyboardName;
        return this;
    }

    public ContragentButton withNextMessage(String msg) {
        this.nextMessage = msg;
        return this;
    }
}