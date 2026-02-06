package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.UUID;

public final class ij {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2433 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2434 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static long f2435 = -687744399354335608L;

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3449(String str, String str2) {
        int i = f2433 + 77;
        f2434 = i % 128;
        int i2 = i % 2;
        n.m3952(str, str2);
        if (i2 == 0) {
            f2433 = (f2434 + 23) % 128;
            return;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3450(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f2435     // Catch:{ all -> 0x0034 }
            char[] r9 = com.ironsource.adqualitysdk.sdk.i.f.m2954(r1, r9, r10)     // Catch:{ all -> 0x0034 }
            r10 = 4
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r10     // Catch:{ all -> 0x0034 }
        L_0x0014:
            int r1 = com.ironsource.adqualitysdk.sdk.i.f.f1976     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            if (r1 >= r2) goto L_0x0036
            int r2 = r1 + -4
            com.ironsource.adqualitysdk.sdk.i.f.f1975 = r2     // Catch:{ all -> 0x0034 }
            char r3 = r9[r1]     // Catch:{ all -> 0x0034 }
            int r4 = r1 % 4
            char r4 = r9[r4]     // Catch:{ all -> 0x0034 }
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0034 }
            long r5 = (long) r2     // Catch:{ all -> 0x0034 }
            long r7 = f2435     // Catch:{ all -> 0x0034 }
            long r5 = r5 * r7
            long r2 = r3 ^ r5
            int r2 = (int) r2     // Catch:{ all -> 0x0034 }
            char r2 = (char) r2     // Catch:{ all -> 0x0034 }
            r9[r1] = r2     // Catch:{ all -> 0x0034 }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r1     // Catch:{ all -> 0x0034 }
            goto L_0x0014
        L_0x0034:
            r9 = move-exception
            goto L_0x003f
        L_0x0036:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            int r2 = r2 - r10
            r1.<init>(r9, r10, r2)     // Catch:{ all -> 0x0034 }
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return r1
        L_0x003f:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ij.m3450(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m3452(String str, String str2) {
        f2434 = (f2433 + 103) % 128;
        n.m3961(str, str2);
        int i = f2433 + 81;
        f2434 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m3448(Context context) {
        SharedPreferences.Editor edit;
        String r1;
        f2434 = (f2433 + 19) % 128;
        SharedPreferences sharedPreferences = context.getSharedPreferences(m3450("ﳈ飻ᐊﲻ阜쥵?䚍끽荑鏒袦穗䔸", TextUtils.getTrimmedLength("")).intern(), 0);
        String string = sharedPreferences.getString(m3450("氕웍汦ꄗ蝄᮲홙셪凓꓈ᠰଅ韸ẽ䈔甿췘?蓼뻏", View.MeasureSpec.getMode(0)).intern(), (String) null);
        if (TextUtils.isEmpty(string)) {
            int i = f2434 + 13;
            f2433 = i % 128;
            if (i % 2 == 0) {
                string = UUID.randomUUID().toString();
                edit = sharedPreferences.edit();
                TextUtils.lastIndexOf("", '%', 1, 1);
                r1 = m3450("氕웍汦ꄗ蝄᮲홙셪凓꓈ᠰଅ韸ẽ䈔甿췘?蓼뻏", 0);
            } else {
                string = UUID.randomUUID().toString();
                edit = sharedPreferences.edit();
                r1 = m3450("氕웍汦ꄗ蝄᮲홙셪凓꓈ᠰଅ韸ẽ䈔甿췘?蓼뻏", TextUtils.lastIndexOf("", '0', 0, 0) + 1);
            }
            edit.putString(r1.intern(), string).commit();
            f2433 = (f2434 + 95) % 128;
        }
        return string;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static String m3451(Context context) {
        String str;
        String intern;
        int i;
        int i2 = f2434 + 37;
        f2433 = i2 % 128;
        if (i2 % 2 != 0 ? (str = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), m3450("䃮줗䴧䂏꟱道뽛瑱?㓇⮻", ViewConfiguration.getPressedStateDuration() >> 16).intern())) == null : (str = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), m3450("䃮줗䴧䂏꟱道뽛瑱?㓇⮻", ViewConfiguration.getPressedStateDuration() >>> 8).intern())) == null) {
            int i3 = f2434 + 43;
            f2433 = i3 % 128;
            if (i3 % 2 == 0) {
                intern = m3450("﯌晴៮ﮅﶽ鑊쪵뙠䆩퉯肟迃ᠻ䛍䈆헙昋᳻萡ጟ귱툟짗変栎᏷ꝩㆿ⹛喗羗龠⪿", ViewConfiguration.getScrollBarFadeDuration() >> 127).intern();
                i = 1;
            } else {
                intern = m3450("﯌晴៮ﮅﶽ鑊쪵뙠䆩퉯肟迃ᠻ䛍䈆헙昋᳻萡ጟ귱툟짗変栎᏷ꝩㆿ⹛喗羗龠⪿", ViewConfiguration.getScrollBarFadeDuration() >> 16).intern();
                i = 0;
            }
            m3452(intern, m3450("ྰ蒕괩࿳ឧ灌屓뗴걓㨾ቫ篐昻ﰜꠋ↳᠕ꙹ渞폙棫⏰굙闹틆淪匴俳铙뾪ᤣƔ康疸?뭺͜୑蓵絏앸셫䪕㜹轙蜖", View.MeasureSpec.getMode(i)).intern());
            str = m3448(context);
        }
        f2433 = (f2434 + 79) % 128;
        return str;
    }
}
