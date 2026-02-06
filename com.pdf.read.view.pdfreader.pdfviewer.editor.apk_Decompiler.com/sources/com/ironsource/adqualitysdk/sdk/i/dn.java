package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public final class dn {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f1740 = 154;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f1741 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f1742;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private String f1743;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f1744;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ISAdQualityAdType f1745 = ISAdQualityAdType.UNKNOWN;

    /* renamed from: ｋ  reason: contains not printable characters */
    private List<String> f1746;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private JSONObject f1747;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f1748;

    public dn(JSONObject jSONObject) {
        this.f1744 = dw.m2847(jSONObject.optString(m2739(-TextUtils.lastIndexOf("", '0', 0, 0), 4 - View.MeasureSpec.makeMeasureSpec(0, 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 266, "￵\u0004\t\u0000", false).intern()));
        String r1 = dw.m2847(jSONObject.optString(m2739(ExpandableListView.getPackedPositionGroup(0) + 2, (Process.myPid() >> 22) + 6, 255 - TextUtils.lastIndexOf("", '0', 0, 0), "￾￻￿\n\u0013￮", true).intern()));
        if (!TextUtils.isEmpty(r1)) {
            this.f1745 = ISAdQualityAdType.fromInt(Integer.parseInt(r1));
        }
        this.f1747 = jSONObject.optJSONObject(m2739(6 - Gravity.getAbsoluteGravity(0, 0), ExpandableListView.getPackedPositionGroup(0) + 6, Color.argb(0, 0, 0, 0) + 261, "\b\u0002￶\u0007￶\u0005", true).intern());
        this.f1746 = kc.m3865(jSONObject, m2739(3 - TextUtils.getOffsetAfter("", 0), Gravity.getAbsoluteGravity(0, 0) + 10, TextUtils.getOffsetBefore("", 0) + 261, "\t￸￶\b￺￾\t￾\u000b￾", true).intern(), (List<String>) new ArrayList());
        this.f1748 = dw.m2847(jSONObject.optString(m2739(View.resolveSize(0, 0) + 1, 11 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), Gravity.getAbsoluteGravity(0, 0) + 259, "\t\r\u0000￼\u000e￝\u0000\u0003\u000b￼", false).intern()));
        this.f1743 = dw.m2847(jSONObject.optString(m2739(1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 14 - Color.alpha(0), 258 - View.getDefaultSize(0, 0), "\n\u000f�￺￮\u0001�\u000f\u000b￟�\f\f�", false).intern()));
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final String m2740() {
        int i = f1741 + 91;
        int i2 = i % 128;
        f1742 = i2;
        if (i % 2 == 0) {
            String str = this.f1743;
            f1741 = (i2 + 55) % 128;
            return str;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final ISAdQualityAdType m2741() {
        int i = f1742;
        ISAdQualityAdType iSAdQualityAdType = this.f1745;
        int i2 = i + 97;
        f1741 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 27 / 0;
        }
        return iSAdQualityAdType;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m2742() {
        int i = f1742;
        String str = this.f1744;
        f1741 = (i + 15) % 128;
        return str;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m2743() {
        int i = f1741 + 31;
        f1742 = i % 128;
        if (i % 2 == 0) {
            return this.f1748;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final List<String> m2744() {
        List<String> list;
        int i = f1741;
        int i2 = i + 53;
        f1742 = i2 % 128;
        if (i2 % 2 != 0) {
            list = this.f1746;
            int i3 = 39 / 0;
        } else {
            list = this.f1746;
        }
        f1742 = (i + 51) % 128;
        return list;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final JSONObject m2745() {
        int i = f1741 + 29;
        f1742 = i % 128;
        if (i % 2 == 0) {
            return this.f1747;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2739(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
            monitor-enter(r0)
            char[] r1 = new char[r7]     // Catch:{ all -> 0x002f }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x0010:
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r3 >= r7) goto L_0x0031
            char r3 = r9[r3]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
            int r4 = r4 + r8
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            char r4 = r1[r3]     // Catch:{ all -> 0x002f }
            int r5 = f1740     // Catch:{ all -> 0x002f }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = r3 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
            goto L_0x0010
        L_0x002f:
            r6 = move-exception
            goto L_0x0067
        L_0x0031:
            if (r6 <= 0) goto L_0x0048
            com.ironsource.adqualitysdk.sdk.i.b.f696 = r6     // Catch:{ all -> 0x002f }
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            java.lang.System.arraycopy(r1, r2, r6, r2, r7)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r2, r1, r9, r8)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r8, r1, r2, r9)     // Catch:{ all -> 0x002f }
        L_0x0048:
            if (r10 == 0) goto L_0x0060
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x004e:
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r8 >= r7) goto L_0x005f
            int r9 = r7 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x002f }
            r6[r8] = r9     // Catch:{ all -> 0x002f }
            int r8 = r8 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r8     // Catch:{ all -> 0x002f }
            goto L_0x004e
        L_0x005f:
            r1 = r6
        L_0x0060:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
            r6.<init>(r1)     // Catch:{ all -> 0x002f }
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            return r6
        L_0x0067:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dn.m2739(int, int, int, java.lang.String, boolean):java.lang.String");
    }
}
