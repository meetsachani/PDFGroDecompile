package oOOO0O0O.oOo00oo0;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00oo0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9911Wja3o2vx62 {
    @NotNull
    private static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int HISPj7KHQ7(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0OO("Unexpected hex digit: ", c));
    }

    public static final char[] Wja3o2vx62() {
        return HEX_DIGIT_CHARS;
    }
}
