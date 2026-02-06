package oOOO0O0O.o0Oo0Oo0;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooOo0  reason: case insensitive filesystem */
public abstract class C4665OooOo0 {
    private static final Pattern CONTENT_RANGE_WITH_SIZE = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");
    private static final Pattern CONTENT_RANGE_WITH_START_AND_END = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = "HttpUtil";

    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long HISPj7KHQ7(java.lang.String r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "Inconsistent headers ["
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            java.lang.String r2 = "]"
            java.lang.String r3 = "HttpUtil"
            if (r1 != 0) goto L_0x0025
            long r4 = java.lang.Long.parseLong(r10)     // Catch:{ NumberFormatException -> 0x0011 }
            goto L_0x0027
        L_0x0011:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "Unexpected Content-Length ["
            r1.<init>(r4)
            r1.append(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.eyd3OXAZgV(r3, r1)
        L_0x0025:
            r4 = -1
        L_0x0027:
            boolean r1 = android.text.TextUtils.isEmpty(r11)
            if (r1 != 0) goto L_0x0094
            java.util.regex.Pattern r1 = CONTENT_RANGE_WITH_START_AND_END
            java.util.regex.Matcher r1 = r1.matcher(r11)
            boolean r6 = r1.matches()
            if (r6 == 0) goto L_0x0094
            r6 = 2
            java.lang.String r6 = r1.group(r6)     // Catch:{ NumberFormatException -> 0x0080 }
            r6.getClass()     // Catch:{ NumberFormatException -> 0x0080 }
            long r6 = java.lang.Long.parseLong(r6)     // Catch:{ NumberFormatException -> 0x0080 }
            r8 = 1
            java.lang.String r1 = r1.group(r8)     // Catch:{ NumberFormatException -> 0x0080 }
            r1.getClass()     // Catch:{ NumberFormatException -> 0x0080 }
            long r8 = java.lang.Long.parseLong(r1)     // Catch:{ NumberFormatException -> 0x0080 }
            long r6 = r6 - r8
            r8 = 1
            long r6 = r6 + r8
            r8 = 0
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 >= 0) goto L_0x005d
            r4 = r6
            goto L_0x0094
        L_0x005d:
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x0094
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0080 }
            r1.<init>(r0)     // Catch:{ NumberFormatException -> 0x0080 }
            r1.append(r10)     // Catch:{ NumberFormatException -> 0x0080 }
            java.lang.String r10 = "] ["
            r1.append(r10)     // Catch:{ NumberFormatException -> 0x0080 }
            r1.append(r11)     // Catch:{ NumberFormatException -> 0x0080 }
            r1.append(r2)     // Catch:{ NumberFormatException -> 0x0080 }
            java.lang.String r10 = r1.toString()     // Catch:{ NumberFormatException -> 0x0080 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r3, r10)     // Catch:{ NumberFormatException -> 0x0080 }
            long r4 = java.lang.Math.max(r4, r6)     // Catch:{ NumberFormatException -> 0x0080 }
            goto L_0x0094
        L_0x0080:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected Content-Range ["
            r10.<init>(r0)
            r10.append(r11)
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.eyd3OXAZgV(r3, r10)
        L_0x0094:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo0.C4665OooOo0.HISPj7KHQ7(java.lang.String, java.lang.String):long");
    }

    public static long Wja3o2vx62(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        Matcher matcher = CONTENT_RANGE_WITH_SIZE.matcher(str);
        if (!matcher.matches()) {
            return -1;
        }
        String group = matcher.group(1);
        group.getClass();
        return Long.parseLong(group);
    }
}
