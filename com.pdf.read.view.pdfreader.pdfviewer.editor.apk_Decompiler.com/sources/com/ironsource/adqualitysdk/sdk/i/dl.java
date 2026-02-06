package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import org.json.JSONObject;

public final class dl {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f1727 = 1;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static long f1728 = 4877835772717127964L;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1729;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f1730;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String f1731;

    /* renamed from: ｋ  reason: contains not printable characters */
    private boolean f1732;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f1733;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f1734;

    public dl(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f1730 = jSONObject.optString(m2730("奫精ᾛ댵풠框跜", 41843 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern());
            this.f1733 = jSONObject.optString(m2730("奿竔ḿ㎄ퟯ", (ViewConfiguration.getLongPressTimeout() >> 16) + 9127).intern());
            this.f1734 = jSONObject.optString(m2730("她粓ኆ⢋캡", 9719 - Color.red(0)).intern());
            this.f1731 = jSONObject.optString(m2730("奫ხ쩐薯缩㚊", 18839 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))).intern());
            this.f1732 = jSONObject.optBoolean(m2730("奩ᤲ?顎堐ᢹ?鯶宾ᨪ", 16477 - TextUtils.getTrimmedLength("")).intern());
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m2731() {
        String str;
        int i = f1727 + 5;
        int i2 = i % 128;
        f1729 = i2;
        if (i % 2 != 0) {
            str = this.f1730;
            int i3 = 43 / 0;
        } else {
            str = this.f1730;
        }
        f1727 = (i2 + 67) % 128;
        return str;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m2732() {
        String str;
        int i = f1727 + 43;
        int i2 = i % 128;
        f1729 = i2;
        if (i % 2 != 0) {
            str = this.f1734;
            int i3 = 7 / 0;
        } else {
            str = this.f1734;
        }
        f1727 = (i2 + 41) % 128;
        return str;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m2733() {
        int i = f1727 + 71;
        f1729 = i % 128;
        if (i % 2 == 0) {
            return this.f1733;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final boolean m2734() {
        int i = f1729 + 71;
        int i2 = i % 128;
        f1727 = i2;
        if (i % 2 != 0) {
            boolean z = this.f1732;
            int i3 = i2 + 77;
            f1729 = i3 % 128;
            if (i3 % 2 == 0) {
                return z;
            }
            throw null;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2735() {
        int i = f1729 + 1;
        f1727 = i % 128;
        if (i % 2 != 0) {
            return this.f1731;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2730(java.lang.String r6, int r7) {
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
            long r4 = f1728     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dl.m2730(java.lang.String, int):java.lang.String");
    }
}
