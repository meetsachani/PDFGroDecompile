package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

public class jr {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2784 = 1;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static char[] f2785 = {'6', 'g', 'k', 's', '4', 'f', 'l', ':', 'o', 'f', '1', 'l', ':', 'y', 243, 238, 233, 237, 'p', 217, 217, 225, 226, 217, 208, 209, 219, 223, 213, 213, 'l', 214, 219, 221, 223, 228, 224, '^', 177, 178, 184, '1', 'h', 'm', 'g', '`', 'i', 'n', 'k', 'k', 'd', 'h', 'j', 'b', '6', 'p', 'l', 'l', ' ', 'R', 'Z', 'c', 'k', 'f', 'j', 'n', 'v', 'e', '[', 'k', 's', 'm', 'l', 's', ']', 'V', 'i', 'i', 'k', 'i', 'j', 'q', 'p'};

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f2786 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static char f2787 = 'ˌ';

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2788;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f2789;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private ao f2790;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Context f2791;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private long f2792;

    public jr(Context context, ao aoVar, long j) {
        this.f2791 = context;
        this.f2790 = aoVar;
        this.f2792 = j;
        new gp(context);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public JSONObject m3753(JSONObject jSONObject, boolean z, boolean z2, boolean z3) throws JSONException {
        JSONObject r2 = kc.m3870(jSONObject == null ? new JSONObject() : jSONObject);
        r2.put(m3751(ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 64494), "呥뫻", "撛襽煎搚씐", "\u0000\u0000\u0000\u0000").intern(), this.f2790.m513());
        String r0 = this.f2790.m518();
        if (!TextUtils.isEmpty(r0)) {
            r2.put(m3751(View.getDefaultSize(0, 0), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1311), "۔늄ẝ笅", "䛕멾鐼῅", "\u0000\u0000\u0000\u0000").intern(), r0);
        }
        if (z2) {
            f2786 = (f2784 + 33) % 128;
            if (this.f2792 > 0) {
                r2.put(m3752(false, new int[]{0, 4, 0, 0}, "\u0000\u0001\u0001\u0001").intern(), this.f2792);
            }
            r2.put(m3751(View.MeasureSpec.getMode(0) + 758450404, (char) (30109 - ((byte) KeyEvent.getModifierMetaStateMask())), "㔈鸭赵", "愎ܪづ呹빔", "\u0000\u0000\u0000\u0000").intern(), this.f2790.m512());
            r2.put(m3752(true, new int[]{4, 3, 0, 2}, "\u0001\u0001\u0000").intern(), this.f2790.m510());
            r2.put(m3752(false, new int[]{7, 3, 0, 0}, "\u0001\u0000\u0001").intern(), this.f2790.m514());
            r2.put(m3752(true, new int[]{10, 2, 0, 0}, "\u0001\u0000").intern(), this.f2790.m522());
            r2.put(m3751(ViewConfiguration.getScrollDefaultDelay() >> 16, (char) (2405 - KeyEvent.keyCodeFromString("")), "❠叠斄젉", "魇⥋", "\u0000\u0000\u0000\u0000").intern(), ((double) Calendar.getInstance().getTimeZone().getRawOffset()) / 3600000.0d);
            r2.put(m3751(Drawable.resolveOpacity(0, 0) + 1296659128, (char) (18929 - TextUtils.indexOf("", '0')), "렭䥲㹉", "⽓ᰴ섘", "\u0000\u0000\u0000\u0000").intern(), IronSourceAdQuality.getSDKVersion());
            r2.put(m3752(true, new int[]{12, 1, 0, 1}, "\u0000").intern(), jw.m3774());
            r2.put(m3752(false, new int[]{13, 5, Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 0}, "\u0000\u0000\u0001\u0001\u0001").intern(), Build.MODEL);
            r2.put(m3752(true, new int[]{18, 12, 110, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000").intern(), Build.MANUFACTURER);
            r2.put(m3751(-1 - TextUtils.indexOf("", '0'), (char) (ViewConfiguration.getPressedStateDuration() >> 16), "墘珄୷㏇", "?뗼瘘㍉鏡岠㇙ꂆ", "\u0000\u0000\u0000\u0000").intern(), m3752(false, new int[]{30, 7, 116, 1}, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000").intern());
            r2.put(m3751(1217061422 - MotionEvent.axisFromString(""), (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 26541), "⿵諢깈퉧", "昪貂玫", "\u0000\u0000\u0000\u0000").intern(), jy.m3809());
            jw.m3775(this.f2791, r2);
            jy.m3816(this.f2791, r2);
            jy.m3799(this.f2791, r2, z3);
            jy.m3811(r2);
            jy.m3807(r2);
            r2.put(m3752(true, new int[]{37, 4, 70, 0}, "\u0000\u0001\u0000\u0001").intern(), z);
            jy.m3803(this.f2791, r2);
            jy.m3800(r2);
            try {
                JSONObject jSONObject2 = new JSONObject(this.f2790.m508());
                jSONObject2.remove(m3752(true, new int[]{41, 13, 0, 0}, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001").intern());
                if (jSONObject2.length() > 0) {
                    f2784 = (f2786 + 119) % 128;
                    r2.putOpt(m3752(false, new int[]{54, 4, 0, 4}, "\u0001\u0001\u0000\u0000").intern(), jSONObject2);
                }
            } catch (Exception e) {
                n.m3958(m3752(false, new int[]{58, 25, 0, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001").intern(), m3751(View.resolveSizeAndState(0, 0, 0), (char) ((Process.getThreadPriority(0) + 20) >> 6), "腨ꏲ꘻䲆", "灷麬ꎷ䶷݆ꠦ齿꧖⾪ｩ겤鬙䛍懕쟓έ醿猧뿕瘴蘣晶곿룘㡗঴㏉獣못Ḓنڌ", "\u0000\u0000\u0000\u0000").intern(), e);
            }
        }
        return r2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final ao m3754() {
        int i = f2784 + 49;
        f2786 = i % 128;
        if (i % 2 == 0) {
            return this.f2790;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3751(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            if (r11 == 0) goto L_0x0006
            char[] r11 = r11.toCharArray()
        L_0x0006:
            char[] r11 = (char[]) r11
            if (r10 == 0) goto L_0x000e
            char[] r10 = r10.toCharArray()
        L_0x000e:
            char[] r10 = (char[]) r10
            if (r9 == 0) goto L_0x0016
            char[] r9 = r9.toCharArray()
        L_0x0016:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.j.f2591
            monitor-enter(r0)
            java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x007c }
            char[] r9 = (char[]) r9     // Catch:{ all -> 0x007c }
            java.lang.Object r11 = r11.clone()     // Catch:{ all -> 0x007c }
            char[] r11 = (char[]) r11     // Catch:{ all -> 0x007c }
            r1 = 0
            char r2 = r9[r1]     // Catch:{ all -> 0x007c }
            r8 = r8 ^ r2
            char r8 = (char) r8     // Catch:{ all -> 0x007c }
            r9[r1] = r8     // Catch:{ all -> 0x007c }
            r8 = 2
            char r2 = r11[r8]     // Catch:{ all -> 0x007c }
            char r7 = (char) r7     // Catch:{ all -> 0x007c }
            int r2 = r2 + r7
            char r7 = (char) r2     // Catch:{ all -> 0x007c }
            r11[r8] = r7     // Catch:{ all -> 0x007c }
            int r7 = r10.length     // Catch:{ all -> 0x007c }
            char[] r8 = new char[r7]     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r1     // Catch:{ all -> 0x007c }
        L_0x003b:
            int r1 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            if (r1 >= r7) goto L_0x007e
            int r2 = r1 + 2
            int r2 = r2 % 4
            int r3 = r1 + 3
            int r3 = r3 % 4
            int r1 = r1 % 4
            char r1 = r9[r1]     // Catch:{ all -> 0x007c }
            int r1 = r1 * 32718
            char r2 = r11[r2]     // Catch:{ all -> 0x007c }
            int r1 = r1 + r2
            r4 = 65535(0xffff, float:9.1834E-41)
            int r1 = r1 % r4
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2590 = r1     // Catch:{ all -> 0x007c }
            char r5 = r9[r3]     // Catch:{ all -> 0x007c }
            int r5 = r5 * 32718
            int r5 = r5 + r2
            int r5 = r5 / r4
            char r2 = (char) r5     // Catch:{ all -> 0x007c }
            r11[r3] = r2     // Catch:{ all -> 0x007c }
            r9[r3] = r1     // Catch:{ all -> 0x007c }
            int r2 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            char r3 = r10[r2]     // Catch:{ all -> 0x007c }
            r1 = r1 ^ r3
            long r3 = (long) r1     // Catch:{ all -> 0x007c }
            long r5 = f2789     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f2788     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f2787     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = (int) r3     // Catch:{ all -> 0x007c }
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            r8[r2] = r1     // Catch:{ all -> 0x007c }
            int r2 = r2 + 1
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r2     // Catch:{ all -> 0x007c }
            goto L_0x003b
        L_0x007c:
            r7 = move-exception
            goto L_0x0085
        L_0x007e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x007c }
            r7.<init>(r8)     // Catch:{ all -> 0x007c }
            monitor-exit(r0)     // Catch:{ all -> 0x007c }
            return r7
        L_0x0085:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jr.m3751(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3752(boolean r12, int[] r13, java.lang.String r14) {
        /*
            if (r14 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r14 = r14.getBytes(r0)
        L_0x0008:
            byte[] r14 = (byte[]) r14
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x0038 }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x0038 }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x0038 }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x0038 }
            char[] r8 = f2785     // Catch:{ all -> 0x0038 }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
            if (r14 == 0) goto L_0x0049
            char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            r8 = r1
        L_0x0027:
            int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r10 >= r4) goto L_0x0048
            byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
            if (r11 != r3) goto L_0x003a
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
            goto L_0x0041
        L_0x0038:
            r12 = move-exception
            goto L_0x008b
        L_0x003a:
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
        L_0x0041:
            char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
            int r10 = r10 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
            goto L_0x0027
        L_0x0048:
            r9 = r2
        L_0x0049:
            if (r7 <= 0) goto L_0x0058
            char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
        L_0x0058:
            if (r12 == 0) goto L_0x006f
            char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x005e:
            int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r14 >= r4) goto L_0x006e
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
            r12[r14] = r2     // Catch:{ all -> 0x0038 }
            int r14 = r14 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
            goto L_0x005e
        L_0x006e:
            r9 = r12
        L_0x006f:
            if (r6 <= 0) goto L_0x0084
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x0073:
            int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r12 >= r4) goto L_0x0084
            char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
            r1 = r13[r5]     // Catch:{ all -> 0x0038 }
            int r14 = r14 - r1
            char r14 = (char) r14     // Catch:{ all -> 0x0038 }
            r9[r12] = r14     // Catch:{ all -> 0x0038 }
            int r12 = r12 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
            goto L_0x0073
        L_0x0084:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
            r12.<init>(r9)     // Catch:{ all -> 0x0038 }
            monitor-exit(r0)     // Catch:{ all -> 0x0038 }
            return r12
        L_0x008b:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jr.m3752(boolean, int[], java.lang.String):java.lang.String");
    }
}
