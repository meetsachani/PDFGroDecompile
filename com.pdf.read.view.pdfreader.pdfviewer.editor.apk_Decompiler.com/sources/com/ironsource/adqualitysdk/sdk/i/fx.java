package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.adqualitysdk.sdk.i.ay;

public final class fx extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2064 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f2065 = '您';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2066;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2067;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f2068;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static boolean m2999() {
        f2064 = (f2067 + 115) % 128;
        try {
            if (Prode.m270()) {
                f2067 = (f2064 + 69) % 128;
                return true;
            }
            Class.forName(m3000(TextUtils.indexOf("", '0') + 1, (char) View.getDefaultSize(0, 0), "싙䴏຅岪", "눯꜊版㾿萻㏅᫯ꌧ䉓뎴❩氊鵹졌ᄆᆿᩂ릵☪?杜?㟢Ꙭ?䢋ၺ륪灕獘鱇搋䉴喕ﳭ⻾", "\u0000\u0000\u0000\u0000").intern());
            return true;
        } catch (Throwable unused) {
            return false;
        }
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
    private static java.lang.String m3000(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
            long r5 = f2068     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f2066     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f2065     // Catch:{ all -> 0x007c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fx.m3000(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3001() {
        int gidForName;
        int absoluteGravity;
        int i = f2064 + 5;
        f2067 = i % 128;
        if (i % 2 != 0) {
            gidForName = -1 - Process.getGidForName("");
            absoluteGravity = Gravity.getAbsoluteGravity(1, 0);
        } else {
            gidForName = -1 - Process.getGidForName("");
            absoluteGravity = Gravity.getAbsoluteGravity(0, 0);
        }
        String intern = m3000(gidForName, (char) absoluteGravity, "ﵷ巫疅ኲ", "ᶇ◹鐞全뮡葅혩浽紿潪⨄鉸碛Ṁ垚省뜷䗆髎⧂蜞鋵僘魇蘋Ａ띞饛ꈏ添", "\u0000\u0000\u0000\u0000").intern();
        int i2 = f2064 + 27;
        f2067 = i2 % 128;
        if (i2 % 2 == 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3002() {
        f2064 = (f2067 + 39) % 128;
        String intern = m3000(11823 - AndroidCharacter.getMirror('0'), (char) (46605 - TextUtils.lastIndexOf("", '0', 0)), "ￅꜭค޶", "৹偉࿋鱞䗴", "\u0000\u0000\u0000\u0000").intern();
        f2064 = (f2067 + 61) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3003() {
        int i = f2064 + 97;
        f2067 = i % 128;
        if (i % 2 == 0) {
            return MobileAds.class;
        }
        int i2 = 94 / 0;
        return MobileAds.class;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3004() {
        int i = f2067 + 31;
        f2064 = i % 128;
        if (i % 2 == 0) {
            m2999();
            throw null;
        } else if (!m2999()) {
            return new ay(m3002());
        } else {
            ay.d dVar = new ay.d(m3002());
            f2064 = (f2067 + 85) % 128;
            return dVar;
        }
    }
}
