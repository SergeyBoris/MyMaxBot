package org.example.entity.mapper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.constants.Const;
import org.example.entity.ContragentButton;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class ContragentButtonLoader {

    private final JdbcTemplate jdbc;
    private final ObjectMapper mapper;

    private static final String SQL = """
        SELECT type, text, payload, params_json, next_message, next_keyboard
        FROM dbo.contragent_buttons
        WHERE contragent = ? AND enabled = 1
        """;

    public Map<String, ContragentButton> load(String contragent) {
        Map<String, ContragentButton> result = new LinkedHashMap<>();
        try {
            jdbc.query(SQL, rs -> {
                ContragentButton btn = new ContragentButton(
                        rs.getString("type") != null ? rs.getString("type") : "callback",
                        rs.getString("text"),
                        rs.getString("payload"));

                String paramsJson = rs.getString("params_json");
                if (paramsJson != null && !paramsJson.isBlank()) {
                    try {
                        Map<String, String> p = mapper.readValue(
                                paramsJson, new TypeReference<Map<String, String>>() {});
                        btn.withParams(p);
                    } catch (Exception e) {
                        log.error("[{}] битый params_json у кнопки {}: {}",
                                contragent, rs.getString("payload"), e.getMessage());
                        // кнопка всё равно загрузится, но без params
                    }
                }

                String nextMessage = rs.getString("next_message");
                if (nextMessage != null && !nextMessage.isBlank()) {
                    btn.withNextMessage(nextMessage);
                }

                String nextKeyboard = rs.getString("next_keyboard");
                if (nextKeyboard != null && !nextKeyboard.isBlank()) {
                    btn.withNextKeyBoard(nextKeyboard);
                }

                result.put(btn.getPayload(), btn);
            }, contragent);

            log.info("[{}] Загружено кнопок: {}", contragent, result.size());
        } catch (Exception e) {
            log.error("[{}] Ошибка загрузки кнопок: {}", contragent, e.getMessage(), e);
        }

        return result;
    }
}
