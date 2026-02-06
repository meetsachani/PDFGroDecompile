package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.do  reason: invalid class name */
public final class Cdo {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static char f1749 = '櫫';

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f1750 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f1751;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static long f1752;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1753;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean f1754;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean f1755;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f1756;

    public Cdo(JSONObject jSONObject) {
        this.f1755 = jSONObject.optBoolean(m2746(View.MeasureSpec.getSize(0), (char) Color.alpha(0), "ꣻऀꮖ齆", "말䰹䶱炕ۑ?溼䬨씩", "\u0000\u0000\u0000\u0000").intern());
        this.f1754 = jSONObject.optBoolean(m2746(-369488159 - Color.green(0), (char) (1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), "﨎ᗩ쁮", "没?Ӥ돵쌊▵떻", "\u0000\u0000\u0000\u0000").intern());
        this.f1756 = dw.m2847(jSONObject.optString(m2746(ViewConfiguration.getMinimumFlingVelocity() >> 16, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 54390), "諟閁癁棔", "壆ꅈ묆了뺜筗", "\u0000\u0000\u0000\u0000").intern()));
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final boolean m2747() {
        int i = f1751 + 9;
        f1750 = i % 128;
        if (i % 2 != 0) {
            return this.f1755;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final boolean m2748() {
        int i = (f1750 + 85) % 128;
        f1751 = i;
        boolean z = this.f1754;
        f1750 = (i + 107) % 128;
        return z;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2749() {
        String str;
        int i = f1750 + 57;
        int i2 = i % 128;
        f1751 = i2;
        if (i % 2 != 0) {
            str = this.f1756;
            int i3 = 50 / 0;
        } else {
            str = this.f1756;
        }
        int i4 = i2 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f1750 = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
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
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2746(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
            long r5 = f1752     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f1753     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f1749     // Catch:{ all -> 0x007c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.Cdo.m2746(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
