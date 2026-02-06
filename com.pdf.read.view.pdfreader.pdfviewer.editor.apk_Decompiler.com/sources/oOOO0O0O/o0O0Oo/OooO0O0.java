package oOOO0O0O.o0o0Oo;

import androidx.media3.common.ParserException;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

public abstract class OooO0O0 {
    private static final Pattern COMMENT = Pattern.compile("^NOTE([ \t].*)?$");
    private static final String WEBVTT_HEADER = "WEBVTT";

    public static float HISPj7KHQ7(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long Wja3o2vx62(String str) {
        int i = C1919OooOo0o.HISPj7KHQ7;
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

    public static void eyd3OXAZgV(C1913OooOOOo oooOOOo) {
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        Charset charset = C5391OyIbF7L6XB.eyd3OXAZgV;
        String OooO0o0 = oooOOOo.OooO0o0(charset);
        if (OooO0o0 == null || !OooO0o0.startsWith(WEBVTT_HEADER)) {
            oooOOOo.OooOooO(BsUTWEAMAI);
            throw ParserException.createForMalformedContainer("Expected WEBVTT. Got " + oooOOOo.OooO0o0(charset), (Throwable) null);
        }
    }
}
