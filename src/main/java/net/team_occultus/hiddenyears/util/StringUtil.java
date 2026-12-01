package net.team_occultus.hiddenyears.util;

public class StringUtil {
    public static String toVarName(String name) {
        StringBuilder varName = new StringBuilder();
        boolean isU = false;
        for (char c : name.toCharArray()) {
            if (c != '_') {
                if (isU) {
                    c = Character.toUpperCase(c);
                    isU = false;
                }
                varName.append(c);
            } else isU = true;
        }
        return varName.toString();
    }
}
