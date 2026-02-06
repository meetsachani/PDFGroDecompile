package oOOO0O0O.o0OOooO0;

import com.fasterxml.jackson.core.Version;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0OOooO0.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C4492BsUTWEAMAI {
    private static final Pattern V_SEP = Pattern.compile("[-_./;:]");

    public static Version HISPj7KHQ7() {
        String[] split = V_SEP.split("2.7.4");
        int i = 0;
        int Wja3o2vx62 = Wja3o2vx62(split[0]);
        int Wja3o2vx622 = split.length > 1 ? Wja3o2vx62(split[1]) : 0;
        if (split.length > 2) {
            i = Wja3o2vx62(split[2]);
        }
        return new Version(Wja3o2vx62, Wja3o2vx622, i, split.length > 3 ? split[3] : null, "com.fasterxml.jackson.core", "jackson-core");
    }

    public static int Wja3o2vx62(String str) {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt > '9' || charAt < '0') {
                break;
            }
            i = (i * 10) + (charAt - '0');
        }
        return i;
    }

    public static final void eyd3OXAZgV() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }
}
