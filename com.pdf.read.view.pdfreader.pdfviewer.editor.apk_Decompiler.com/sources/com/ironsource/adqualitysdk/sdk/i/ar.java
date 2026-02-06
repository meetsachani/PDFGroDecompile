package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.as;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public final class ar extends as.AnonymousClass3 {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f360 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f361;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f362 = 80902793371995309L;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f363 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int[] f364 = {184801126, -1639353577, -274655506, 1648228947, -1057480481, 1068008412, 123411374, -1006540659, -1715508370, -553615642, -2114135597, 8010784, 1319891523, -680565863, 1621223362, 1899910779, 1537152614, -2094689366};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f365 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final int f366 = ((int) TimeUnit.SECONDS.toMillis(120));

    public ar(au auVar) {
        m529(new int[]{2064642512, -613354505, -92546326, -1347088344}, ImageFormat.getBitsPerPixel(0) + 8).intern();
        m529(new int[]{-288167223, 1809715455, 749762090, -1856919781, 330684367, -511995380}, 9 - View.combineMeasuredStates(0, 0)).intern();
        m576(auVar);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final long m531() {
        JSONObject r0;
        int i;
        int packedPositionChild;
        int i2 = f361 + 113;
        f360 = i2 % 128;
        if (i2 % 2 == 0) {
            r0 = m575();
            i = (PointF.length(1.0f, 0.0f) > 1.0f ? 1 : (PointF.length(1.0f, 0.0f) == 1.0f ? 0 : -1));
            packedPositionChild = 38131 / ExpandableListView.getPackedPositionChild(0);
        } else {
            r0 = m575();
            i = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            packedPositionChild = 38131 - ExpandableListView.getPackedPositionChild(0);
        }
        long optLong = r0.optLong(m530(i, (char) packedPositionChild, "蚾貔", "꾎盧", "䲭瑆沩ğ").intern(), 0);
        f360 = (f361 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return optLong;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final long m532() {
        f361 = (f360 + 27) % 128;
        long optLong = m575().optLong(m530(1219151686 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (56056 - View.resolveSizeAndState(0, 0, 0)), "䘠꫇䯚", "곒ï", "䲭瑆沩ğ").intern(), 0);
        int i = f360 + 3;
        f361 = i % 128;
        if (i % 2 == 0) {
            return optLong;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final String m533() {
        JSONObject jSONObject;
        int i = f360 + 115;
        f361 = i % 128;
        if (i % 2 == 0 ? (jSONObject = m575().optJSONObject(m530(-1942049510 - (Process.myPid() >> 22), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 39885), "ᩩ㺭춌", "䒬韁촾", "䲭瑆沩ğ").intern())) != null : (jSONObject = m575().optJSONObject(m530(-1942049510 / (Process.myPid() + 102), (char) (39885 - View.MeasureSpec.makeMeasureSpec(0, 1)), "ᩩ㺭춌", "䒬韁촾", "䲭瑆沩ğ").intern())) != null) {
            return jSONObject.optString(m530(-945719977 - ExpandableListView.getPackedPositionChild(0), (char) (6401 - Color.alpha(0)), "壴ꅵǇน", "", "䲭瑆沩ğ").intern(), m529(new int[]{-288167223, 1809715455, 749762090, -1856919781, 330684367, -511995380}, TextUtils.indexOf("", '0', 0, 0) + 10).intern());
        }
        String intern = m529(new int[]{-288167223, 1809715455, 749762090, -1856919781, 330684367, -511995380}, -16777207 - Color.rgb(0, 0, 0)).intern();
        int i2 = f361 + 75;
        f360 = i2 % 128;
        if (i2 % 2 != 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final long m534() {
        JSONObject r0;
        String r3;
        int i = f360 + 105;
        f361 = i % 128;
        if (i % 2 != 0) {
            r0 = m575();
            r3 = m529(new int[]{-1968164846, 1771119708}, 5 / TextUtils.getOffsetAfter("", 1));
        } else {
            r0 = m575();
            r3 = m529(new int[]{-1968164846, 1771119708}, TextUtils.getOffsetAfter("", 0) + 2);
        }
        return r0.optLong(r3.intern(), 0);
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final String m535() {
        JSONObject jSONObject;
        int i = f361 + 59;
        f360 = i % 128;
        if (i % 2 != 0 ? (jSONObject = m575().optJSONObject(m530((ViewConfiguration.getTouchSlop() >> 8) - 1942049510, (char) (39885 - (Process.myTid() >> 22)), "ᩩ㺭춌", "䒬韁촾", "䲭瑆沩ğ").intern())) != null : (jSONObject = m575().optJSONObject(m530(-1942049510 >>> (ViewConfiguration.getTouchSlop() << 44), (char) (39885 >> (Process.myTid() - 58)), "ᩩ㺭춌", "䒬韁촾", "䲭瑆沩ğ").intern())) != null) {
            return jSONObject.optString(m530(-2020579062 - ImageFormat.getBitsPerPixel(0), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 33912), "஗適碇誄", "찿", "䲭瑆沩ğ").intern(), m529(new int[]{2064642512, -613354505, -92546326, -1347088344}, 6 - TextUtils.lastIndexOf("", '0')).intern());
        }
        String intern = m529(new int[]{2064642512, -613354505, -92546326, -1347088344}, TextUtils.getCapsMode("", 0, 0) + 7).intern();
        int i2 = f360 + 89;
        f361 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
        return intern;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final List<String> m536() {
        List<String> r0 = m574().m659();
        r0.addAll(kc.m3865(m575(), m529(new int[]{-311205064, -1346332935}, Color.green(0) + 3).intern(), (List<String>) new ArrayList()));
        int i = f361 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f360 = i % 128;
        if (i % 2 != 0) {
            return r0;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final List<String> m537() {
        List<String> r0 = m574().m662();
        r0.addAll(kc.m3865(m575(), m530((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) - 1619279477, (char) (59130 - (ViewConfiguration.getScrollBarSize() >> 8)), "诮篁犯", "娊䀃౓", "䲭瑆沩ğ").intern(), (List<String>) new ArrayList()));
        f361 = (f360 + 17) % 128;
        return r0;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final int m538() {
        f360 = (f361 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        int optInt = m575().optInt(m529(new int[]{-52602431, 1162499507}, 3 - TextUtils.getTrimmedLength("")).intern(), 9850);
        f361 = (f360 + 29) % 128;
        return optInt;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final int m539() {
        f360 = (f361 + 41) % 128;
        int optInt = m575().optInt(m530((ViewConfiguration.getScrollBarSize() >> 8) - 299405563, (char) (3125 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), "Հ❯㗮稌", "쭅倯?", "䲭瑆沩ğ").intern(), this.f366);
        f360 = (f361 + 65) % 128;
        return optInt;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final int m540() {
        f360 = (f361 + 75) % 128;
        int optInt = m575().optInt(m530(2132691028 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (56076 - View.MeasureSpec.makeMeasureSpec(0, 0)), "呖Ṉ౿맛", "뀺촐ᇝ", "䲭瑆沩ğ").intern(), 40);
        int i = f361 + 15;
        f360 = i % 128;
        if (i % 2 != 0) {
            return optInt;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m529(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f364.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.f1609 = (c << 16) + c2;
                        d.f1607 = (c3 << 16) + c4;
                        d.m2565(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.f1609 ^ iArr2[i4];
                            d.f1609 = i5;
                            int r7 = d.m2564(i5) ^ d.f1607;
                            int i6 = d.f1609;
                            d.f1609 = r7;
                            d.f1607 = i6;
                        }
                        int i7 = d.f1609;
                        int i8 = d.f1607;
                        d.f1609 = i8;
                        d.f1607 = i7;
                        int i9 = i7 ^ iArr2[16];
                        d.f1607 = i9;
                        int i10 = i8 ^ iArr2[17];
                        d.f1609 = i10;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        cArr[2] = (char) (i9 >>> 16);
                        cArr[3] = (char) i9;
                        d.m2565(iArr2);
                        int i11 = d.f1606;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.f1606 = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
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
    private static java.lang.String m530(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
            long r5 = f362     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f365     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f363     // Catch:{ all -> 0x007c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ar.m530(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
