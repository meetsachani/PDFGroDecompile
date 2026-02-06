package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class jv {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2813 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static long f2814 = -4897670081812094941L;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2815 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static String m3772(String str) {
        try {
            Mac instance = Mac.getInstance("HmacSHA1");
            instance.init(new SecretKeySpec(m3773("⁣ꗉ⬍냾㛙밿Ǉ蜥൵鋷ᠯ鹉掴滯穼￈䕢쭟働홑屢⇨ꝒⲚ닉㡗부̛襫ຩ鐇ᨁ", 34211 - View.combineMeasuredStates(0, 0)).intern().getBytes(m3773("⁶蹜簳⪏颷", ExpandableListView.getPackedPositionGroup(0) + 44587).intern()), instance.getAlgorithm()));
            String r11 = ic.m3411(instance.doFinal(str.replaceAll(m3773(" ", 55603 - TextUtils.getOffsetAfter("", 0)).intern(), "").replaceAll(m3773(" ", (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 28978).intern(), "").getBytes(m3773("⁶蹜簳⪏颷", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 44587).intern())));
            int i = f2815 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f2813 = i % 128;
            if (i % 2 == 0) {
                return r11;
            }
            throw null;
        } catch (Exception e) {
            String intern = m3773("⁢䇣Քꚢ죞橴讼ⷸ", 25013 - View.getDefaultSize(0, 0)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3773("⁦퉊쑧骞財", 61979 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern());
            sb.append(e.getLocalizedMessage());
            n.m3961(intern, sb.toString());
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3773(java.lang.String r6, int r7) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
            monitor-enter(r0)
            com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
            int r7 = r6.length     // Catch:{ all -> 0x002d }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
            r1 = 0
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
        L_0x0013:
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r2 = r6.length     // Catch:{ all -> 0x002d }
            if (r1 >= r2) goto L_0x002f
            char r2 = r6[r1]     // Catch:{ all -> 0x002d }
            int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
            int r3 = r3 * r1
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x002d }
            long r4 = f2814     // Catch:{ all -> 0x002d }
            long r2 = r2 ^ r4
            int r2 = (int) r2     // Catch:{ all -> 0x002d }
            char r2 = (char) r2     // Catch:{ all -> 0x002d }
            r7[r1] = r2     // Catch:{ all -> 0x002d }
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            goto L_0x0013
        L_0x002d:
            r6 = move-exception
            goto L_0x0036
        L_0x002f:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
            r6.<init>(r7)     // Catch:{ all -> 0x002d }
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            return r6
        L_0x0036:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jv.m3773(java.lang.String, int):java.lang.String");
    }
}
