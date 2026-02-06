package oOOO0O0O.oOo0o0oO;

import io.ktor.util.date.InvalidDateStringException;
import io.ktor.util.date.Month;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo0o0oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9924DxDJysLV5r {
    @NotNull
    private final String pattern;

    public C9924DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "pattern");
        this.pattern = str;
        if (str.length() <= 0) {
            throw new IllegalStateException("Date parser pattern shouldn't be empty.".toString());
        }
    }

    public static void HISPj7KHQ7(C9928eyd3OXAZgV eyd3oxazgv, char c, String str) {
        Month month;
        if (c == 's') {
            eyd3oxazgv.BsUTWEAMAI(Integer.valueOf(Integer.parseInt(str)));
        } else if (c == 'm') {
            eyd3oxazgv.DxDJysLV5r(Integer.valueOf(Integer.parseInt(str)));
        } else if (c == 'h') {
            eyd3oxazgv.eyd3OXAZgV(Integer.valueOf(Integer.parseInt(str)));
        } else if (c == 'd') {
            eyd3oxazgv.Wja3o2vx62(Integer.valueOf(Integer.parseInt(str)));
        } else {
            int i = 0;
            if (c == 'M') {
                Month.Companion.getClass();
                Month[] values = Month.values();
                int length = values.length;
                while (true) {
                    if (i >= length) {
                        month = null;
                        break;
                    }
                    month = values[i];
                    if (C8255OooO0o0.OooO0o(month.getValue(), str)) {
                        break;
                    }
                    i++;
                }
                if (month != null) {
                    eyd3oxazgv.HISPj7KHQ7 = month;
                    return;
                }
                throw new IllegalStateException("Invalid month: ".concat(str).toString());
            } else if (c == 'Y') {
                eyd3oxazgv.R7N8DF4OVS(Integer.valueOf(Integer.parseInt(str)));
            } else if (c == 'z') {
                if (!str.equals("GMT")) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else if (c != '*') {
                while (i < str.length()) {
                    if (str.charAt(i) == c) {
                        i++;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOo0o0oO.eyd3OXAZgV, java.lang.Object] */
    public final C9927Wja3o2vx62 Wja3o2vx62(String str) {
        C8255OooO0o0.OooOOO0(str, "dateString");
        ? obj = new Object();
        char charAt = this.pattern.charAt(0);
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i2 < this.pattern.length()) {
            try {
                if (this.pattern.charAt(i2) == charAt) {
                    i2++;
                } else {
                    int i4 = (i3 + i2) - i;
                    String substring = str.substring(i3, i4);
                    C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    HISPj7KHQ7(obj, charAt, substring);
                    try {
                        charAt = this.pattern.charAt(i2);
                        int i5 = i4;
                        i = i2;
                        i2++;
                        i3 = i5;
                    } catch (Throwable unused) {
                        i3 = i4;
                        throw new InvalidDateStringException(str, i3, this.pattern);
                    }
                }
            } catch (Throwable unused2) {
                throw new InvalidDateStringException(str, i3, this.pattern);
            }
        }
        if (i3 < str.length()) {
            String substring2 = str.substring(i3);
            C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
            HISPj7KHQ7(obj, charAt, substring2);
        }
        return obj.HISPj7KHQ7();
    }
}
