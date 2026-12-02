package org.example.entity.mapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.constants.Const;
import org.example.entity.Button;
import org.example.entity.ContragentButton;
import org.example.entity.InlineKeyboard;
import org.example.entity.KeyBoard;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class ContragentKeyboardLoader {

    private final JdbcTemplate jdbc;

    private static final String SQL = """
        SELECT keyboard_key, type, layout
        FROM dbo.contragent_keyboards
        WHERE contragent = ? AND enabled = 1
        """;

    public Map<String, InlineKeyboard> load(String contragent,
                                            Map<String, ContragentButton> buttons) {
        Map<String, InlineKeyboard> result = new LinkedHashMap<>();
        try {
            jdbc.query(SQL, rs -> {
                String key    = rs.getString("keyboard_key");
                String type   = rs.getString("type");
                String layout = rs.getString("layout");

                List<List<Button>> grid = parseLayout(layout, buttons, contragent, key);
                if (grid.isEmpty()) {
                    log.warn("[{}] клавиатура '{}' пуста — пропускаем", contragent, key);
                    return;
                }
                result.put(key, new InlineKeyboard(type, new KeyBoard(grid)));
            }, contragent);

            log.info("[{}] Загружено клавиатур: {}", contragent, result.size());
        } catch (Exception e) {
            log.error("[{}] Ошибка загрузки клавиатур: {}", contragent, e.getMessage(), e);
        }
        result.put("KEYBOARD_END_PHOTO",Const.KEYBOARD_END_PHOTO);
        return result;
    }

    /** "a,b|c|d" → [[a,b],[c],[d]]. null-safe, пропускает неизвестные payload. */
    private List<List<Button>> parseLayout(String layout,
                                           Map<String, ContragentButton> buttons,
                                           String contragent, String kbKey) {
        if (layout == null || layout.isBlank()) return List.of();

        List<List<Button>> grid = new ArrayList<>();
        for (String row : layout.split("\\|")) {
            List<Button> rowButtons = new ArrayList<>();
            for (String payload : row.split(",")) {
                String p = payload.trim();
                if (p.isEmpty()) continue;

                Button btn = buttons.get(p);
                if (btn == null) {
                    log.warn("[{}] клавиатура '{}': кнопка '{}' не найдена — пропускаем",
                            contragent, kbKey, p);
                    continue;
                }
                rowButtons.add(btn);
            }
            if (!rowButtons.isEmpty()) grid.add(rowButtons);
        }

        return grid;
    }
}