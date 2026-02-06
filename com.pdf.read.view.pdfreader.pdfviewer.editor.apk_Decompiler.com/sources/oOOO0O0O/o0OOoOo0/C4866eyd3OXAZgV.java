package oOOO0O0O.o0oOooO0;

import android.graphics.PointF;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0oOooO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4866eyd3OXAZgV {
    private static final Pattern ALIGNMENT_OVERRIDE_PATTERN = Pattern.compile("\\\\an(\\d+)");
    private static final Pattern BRACES_PATTERN = Pattern.compile("\\{([^}]*)\\}");
    private static final Pattern MOVE_PATTERN;
    private static final String PADDED_DECIMAL_PATTERN = "\\s*\\d+(?:\\.\\d+)?\\s*";
    private static final Pattern POSITION_PATTERN;
    private static final String TAG = "SsaStyle.Overrides";
    public final int HISPj7KHQ7;
    public final PointF Wja3o2vx62;

    static {
        Object[] objArr = {PADDED_DECIMAL_PATTERN};
        int i = C4650Oooo0o0.HISPj7KHQ7;
        Locale locale = Locale.US;
        POSITION_PATTERN = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", objArr));
        MOVE_PATTERN = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[]{PADDED_DECIMAL_PATTERN}));
    }

    public C4866eyd3OXAZgV(int i, PointF pointF) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = pointF;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:4|5|6|(1:8)|9|10|(1:12)(1:13)|(2:15|21)(1:20)|18|1) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x001e */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x002a A[Catch:{ RuntimeException -> 0x0009 }] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0009 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0oOooO0.C4866eyd3OXAZgV HISPj7KHQ7(java.lang.String r6) {
        /*
            java.util.regex.Pattern r0 = BRACES_PATTERN
            java.util.regex.Matcher r6 = r0.matcher(r6)
            r0 = -1
            r1 = 0
            r2 = r0
        L_0x0009:
            boolean r3 = r6.find()
            if (r3 == 0) goto L_0x003b
            r3 = 1
            java.lang.String r4 = r6.group(r3)
            r4.getClass()
            android.graphics.PointF r5 = Wja3o2vx62(r4)     // Catch:{ RuntimeException -> 0x001e }
            if (r5 == 0) goto L_0x001e
            r1 = r5
        L_0x001e:
            java.util.regex.Pattern r5 = ALIGNMENT_OVERRIDE_PATTERN     // Catch:{ RuntimeException -> 0x0009 }
            java.util.regex.Matcher r4 = r5.matcher(r4)     // Catch:{ RuntimeException -> 0x0009 }
            boolean r5 = r4.find()     // Catch:{ RuntimeException -> 0x0009 }
            if (r5 == 0) goto L_0x0036
            java.lang.String r3 = r4.group(r3)     // Catch:{ RuntimeException -> 0x0009 }
            r3.getClass()     // Catch:{ RuntimeException -> 0x0009 }
            int r3 = oOOO0O0O.o0oOooO0.C4863DxDJysLV5r.HISPj7KHQ7(r3)     // Catch:{ RuntimeException -> 0x0009 }
            goto L_0x0037
        L_0x0036:
            r3 = r0
        L_0x0037:
            if (r3 == r0) goto L_0x0009
            r2 = r3
            goto L_0x0009
        L_0x003b:
            oOOO0O0O.o0oOooO0.eyd3OXAZgV r6 = new oOOO0O0O.o0oOooO0.eyd3OXAZgV
            r6.<init>(r2, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOooO0.C4866eyd3OXAZgV.HISPj7KHQ7(java.lang.String):oOOO0O0O.o0oOooO0.eyd3OXAZgV");
    }

    public static PointF Wja3o2vx62(String str) {
        String str2;
        String str3;
        Matcher matcher = POSITION_PATTERN.matcher(str);
        Matcher matcher2 = MOVE_PATTERN.matcher(str);
        boolean find = matcher.find();
        boolean find2 = matcher2.find();
        if (find) {
            if (find2) {
                C4632OooOOOo.BsUTWEAMAI(TAG, "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
            }
            str2 = matcher.group(1);
            str3 = matcher.group(2);
        } else if (!find2) {
            return null;
        } else {
            str2 = matcher2.group(1);
            str3 = matcher2.group(2);
        }
        str2.getClass();
        float parseFloat = Float.parseFloat(str2.trim());
        str3.getClass();
        return new PointF(parseFloat, Float.parseFloat(str3.trim()));
    }

    public static String eyd3OXAZgV(String str) {
        return BRACES_PATTERN.matcher(str).replaceAll("");
    }
}
