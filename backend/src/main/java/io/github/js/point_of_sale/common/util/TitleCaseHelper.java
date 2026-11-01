package io.github.js.point_of_sale.common.util;


import org.springframework.stereotype.Component;

@Component
public class TitleCaseHelper {

    public String toTitleCase(String string) {
        if (string == null || string.isEmpty()) {
            return string;
        }
        return string.substring(0, 1).toUpperCase()
                + string.substring(1);
    }
}
