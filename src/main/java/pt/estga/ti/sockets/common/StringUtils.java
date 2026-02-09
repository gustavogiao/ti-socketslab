package pt.estga.ti.sockets.common;

public final class StringUtils {
    private StringUtils() {}

    public static String reverse(String text) {
        if (text == null) return null;
        return new StringBuilder(text).reverse().toString();
    }
}
