package red.vortx.textcolorplugin;

import net.kyori.adventure.text.format.TextColor;

public class MyColor implements TextColor {

    private final int value;
    private final String code;

    public MyColor(int value, String code) {
        this.value = value;
        this.code = code;
    }

    public static MyColor of(int value) {
        String code = code = toChatCode(value);
        return new MyColor(value, code);
    }

    public static String toChatCode(int rgb) {
        String hex = String.format("%06x", rgb);
        StringBuilder builder = new StringBuilder("§x");
        for (String code : hex.toLowerCase().split("")) {
            builder.append('§').append(code);
        }
        return builder.toString();
    }

    @Override
    public int value() {
        return this.value;
    }

    @Override
    public String toString() {
        return this.code;
    }

}
