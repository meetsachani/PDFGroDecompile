package oOOO0O0O.o0oOo0o0;

import java.util.regex.Pattern;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public abstract class OooO0OO {
    private static final Pattern COMMENT = Pattern.compile("^NOTE([ \t].*)?$");
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String WEBVTT_HEADER = "WEBVTT";

    public static float HISPj7KHQ7(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long Wja3o2vx62(String str) {
        int i = C4650Oooo0o0.HISPj7KHQ7;
        String[] split = str.split("\\.", 2);
        long j = 0;
        for (String parseLong : split[0].split(":", -1)) {
            j = (j * 60) + Long.parseLong(parseLong);
        }
        long j2 = j * 1000;
        if (split.length == 2) {
            j2 += Long.parseLong(split[1]);
        }
        return j2 * 1000;
    }
}
