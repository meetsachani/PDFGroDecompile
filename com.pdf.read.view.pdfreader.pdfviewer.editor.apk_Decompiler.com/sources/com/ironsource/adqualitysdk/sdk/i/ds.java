package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.dy;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class ds {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f1795 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f1796 = ((f1795 + 61) % 128);

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static char[] f1797;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static long f1798;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static Map<ee, ee> f1799 = new HashMap();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Map<fq, fq> f1800 = new HashMap();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f1801;

    /* renamed from: ｋ  reason: contains not printable characters */
    private int f1802 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f1803;

    public interface e<T> {
        /* renamed from: ﾇ  reason: contains not printable characters */
        T m2829(List<dy> list);
    }

    static {
        m2813();
    }

    public ds(String str, String str2) {
        this.f1803 = str;
        this.f1801 = str2;
    }

    /* renamed from: リ  reason: contains not printable characters */
    private boolean m2777(List<dy> list) {
        if (this.f1802 < list.size()) {
            int i = f1795 + 83;
            f1796 = i % 128;
            if (i % 2 != 0) {
                return true;
            }
            throw null;
        }
        int i2 = f1795 + 99;
        f1796 = i2 % 128;
        if (i2 % 2 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        if ((!m2777(r7)) != false) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        if (m2777(r7) != true) goto L_0x0067;
     */
    /* renamed from: ヶ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.dy m2778(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r7) {
        /*
            r6 = this;
            int r0 = f1796
            int r0 = r0 + 93
            int r1 = r0 % 128
            f1795 = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x001d
            boolean r0 = r6.m2777(r7)     // Catch:{ Exception -> 0x001b }
            r3 = 30
            int r3 = r3 / 0
            if (r0 == r2) goto L_0x0025
            goto L_0x0067
        L_0x0019:
            r7 = move-exception
            throw r7
        L_0x001b:
            r7 = move-exception
            goto L_0x0043
        L_0x001d:
            boolean r0 = r6.m2777(r7)     // Catch:{ Exception -> 0x001b }
            r0 = r0 ^ r2
            if (r0 == 0) goto L_0x0025
            goto L_0x0067
        L_0x0025:
            int r0 = f1796
            int r0 = r0 + 7
            int r0 = r0 % 128
            f1795 = r0
            int r0 = r6.f1802     // Catch:{ Exception -> 0x001b }
            java.lang.Object r7 = r7.get(r0)     // Catch:{ Exception -> 0x001b }
            com.ironsource.adqualitysdk.sdk.i.dy r7 = (com.ironsource.adqualitysdk.sdk.i.dy) r7     // Catch:{ Exception -> 0x001b }
            int r0 = f1796
            int r0 = r0 + 107
            int r2 = r0 % 128
            f1795 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0042
            return r7
        L_0x0042:
            throw r1
        L_0x0043:
            java.lang.String r0 = ""
            int r2 = android.os.Process.getGidForName(r0)
            int r2 = r2 + 38
            r3 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r0, r3)
            int r4 = 1201 - r4
            r5 = 40744(0x9f28, float:5.7095E-41)
            int r0 = android.text.TextUtils.lastIndexOf(r0, r3)
            int r0 = r0 + r5
            char r0 = (char) r0
            java.lang.String r0 = m2812(r2, r4, r0)
            java.lang.String r0 = r0.intern()
            r6.m2817(r0, r7)
        L_0x0067:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2778(java.util.List):com.ironsource.adqualitysdk.sdk.i.dy");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
        if (m2777(r7) != true) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004c, code lost:
        r0 = r6.f1802;
        r6.f1802 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        return r7.get(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (m2777(r7) != false) goto L_0x004c;
     */
    /* renamed from: 丫  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.dy m2779(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r7) {
        /*
            r6 = this;
            int r0 = f1796
            int r0 = r0 + 63
            int r1 = r0 % 128
            f1795 = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x001c
            boolean r0 = r6.m2777(r7)     // Catch:{ Exception -> 0x001a }
            r3 = 50
            int r3 = r3 / r2
            if (r0 == 0) goto L_0x0023
            goto L_0x004c
        L_0x0018:
            r7 = move-exception
            throw r7
        L_0x001a:
            r7 = move-exception
            goto L_0x0059
        L_0x001c:
            boolean r0 = r6.m2777(r7)     // Catch:{ Exception -> 0x001a }
            r3 = 1
            if (r0 == r3) goto L_0x004c
        L_0x0023:
            int r7 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ Exception -> 0x001a }
            r0 = 16777240(0x1000018, float:2.3509954E-38)
            int r7 = r7 + r0
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x001a }
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            int r0 = 1145 - r0
            int r2 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ Exception -> 0x001a }
            int r2 = r2 >> 16
            r3 = 61735(0xf127, float:8.6509E-41)
            int r3 = r3 - r2
            char r2 = (char) r3     // Catch:{ Exception -> 0x001a }
            java.lang.String r7 = m2812(r7, r0, r2)     // Catch:{ Exception -> 0x001a }
            java.lang.String r7 = r7.intern()     // Catch:{ Exception -> 0x001a }
            r6.m2817(r7, r1)     // Catch:{ Exception -> 0x001a }
            goto L_0x007e
        L_0x004c:
            int r0 = r6.f1802     // Catch:{ Exception -> 0x001a }
            int r2 = r0 + 1
            r6.f1802 = r2     // Catch:{ Exception -> 0x001a }
            java.lang.Object r7 = r7.get(r0)     // Catch:{ Exception -> 0x001a }
            com.ironsource.adqualitysdk.sdk.i.dy r7 = (com.ironsource.adqualitysdk.sdk.i.dy) r7     // Catch:{ Exception -> 0x001a }
            return r7
        L_0x0059:
            r0 = 0
            float r2 = android.graphics.PointF.length(r0, r0)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            int r2 = 34 - r2
            int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r3 = r3 >> 16
            int r3 = 1168 - r3
            float r4 = android.media.AudioTrack.getMaxVolume()
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            int r0 = r0 + -1
            char r0 = (char) r0
            java.lang.String r0 = m2812(r2, r3, r0)
            java.lang.String r0 = r0.intern()
            r6.m2817(r0, r7)
        L_0x007e:
            int r7 = f1795
            int r7 = r7 + 3
            int r0 = r7 % 128
            f1796 = r0
            int r7 = r7 % 2
            if (r7 == 0) goto L_0x008b
            return r1
        L_0x008b:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2779(java.util.List):com.ironsource.adqualitysdk.sdk.i.dy");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:56:0x015c, code lost:
        if (r6.equals(m2812(android.view.View.MeasureSpec.getMode(0) + 1, android.widget.ExpandableListView.getPackedPositionGroup(0), (char) android.widget.ExpandableListView.getPackedPositionGroup(0)).intern()) == false) goto L_0x013f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0091 A[Catch:{ Exception -> 0x0065 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00cf A[Catch:{ Exception -> 0x0065 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0212  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02b7 A[Catch:{ Exception -> 0x0065 }] */
    /* renamed from: 爫  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.ee m2780(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r19) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            r3 = 48
            com.ironsource.adqualitysdk.sdk.i.dy r4 = r18.m2779(r19)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r5 = r1.f1801     // Catch:{ Exception -> 0x0065 }
            int r6 = r4.m2861()     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.dm r5 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r5, r6)     // Catch:{ Exception -> 0x0065 }
            boolean r6 = r4.m2852()     // Catch:{ Exception -> 0x0065 }
            r7 = 57091(0xdf03, float:8.0002E-41)
            r8 = 40
            java.lang.String r10 = ""
            r11 = 0
            r13 = 1
            r14 = 0
            r15 = 0
            if (r6 == 0) goto L_0x00e8
            java.lang.String r4 = r4.m2864()     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.dy r6 = r18.m2779(r19)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r6 = r6.m2864()     // Catch:{ Exception -> 0x0065 }
            int r9 = r6.hashCode()     // Catch:{ Exception -> 0x0065 }
            if (r9 == r8) goto L_0x0068
            r8 = 61
            if (r9 == r8) goto L_0x003d
            goto L_0x008e
        L_0x003d:
            float r8 = android.graphics.PointF.length(r14, r14)     // Catch:{ Exception -> 0x0065 }
            int r8 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            int r8 = r8 + r13
            int r9 = android.text.TextUtils.indexOf(r10, r3, r15, r15)     // Catch:{ Exception -> 0x0065 }
            int r9 = 789 - r9
            int r10 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ Exception -> 0x0065 }
            int r10 = r10 >> 16
            r14 = 54635(0xd56b, float:7.656E-41)
            int r14 = r14 - r10
            char r10 = (char) r14     // Catch:{ Exception -> 0x0065 }
            java.lang.String r8 = m2812(r8, r9, r10)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x0065 }
            boolean r6 = r6.equals(r8)     // Catch:{ Exception -> 0x0065 }
            if (r6 == 0) goto L_0x008e
            r9 = r15
            goto L_0x008f
        L_0x0065:
            r0 = move-exception
            goto L_0x034e
        L_0x0068:
            int r8 = android.graphics.drawable.Drawable.resolveOpacity(r15, r15)     // Catch:{ Exception -> 0x0065 }
            int r8 = r8 + r13
            int r9 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ Exception -> 0x0065 }
            int r9 = r9 >> 8
            int r9 = r9 + 110
            long r16 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x0065 }
            int r10 = (r16 > r11 ? 1 : (r16 == r11 ? 0 : -1))
            int r10 = 1 - r10
            char r10 = (char) r10     // Catch:{ Exception -> 0x0065 }
            java.lang.String r8 = m2812(r8, r9, r10)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r8 = r8.intern()     // Catch:{ Exception -> 0x0065 }
            boolean r6 = r6.equals(r8)     // Catch:{ Exception -> 0x0065 }
            if (r6 == 0) goto L_0x008e
            r9 = r13
            goto L_0x008f
        L_0x008e:
            r9 = -1
        L_0x008f:
            if (r9 == 0) goto L_0x00cf
            if (r9 == r13) goto L_0x00a2
            int r0 = r1.f1802     // Catch:{ Exception -> 0x0065 }
            int r0 = r0 - r13
            r1.f1802 = r0     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.el r0 = new com.ironsource.adqualitysdk.sdk.i.el     // Catch:{ Exception -> 0x0065 }
            r0.<init>(r4, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r0)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x00a2:
            com.ironsource.adqualitysdk.sdk.i.eb r6 = new com.ironsource.adqualitysdk.sdk.i.eb     // Catch:{ Exception -> 0x0065 }
            long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r15)     // Catch:{ Exception -> 0x0065 }
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            int r13 = r13 - r8
            int r8 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x0065 }
            int r8 = r8 >> 16
            int r8 = 151 - r8
            int r9 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ Exception -> 0x0065 }
            int r9 = r9 >> 16
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ Exception -> 0x0065 }
            java.lang.String r7 = m2812(r13, r8, r7)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r7 = r7.intern()     // Catch:{ Exception -> 0x0065 }
            java.util.List r0 = r1.m2800((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r0, (java.lang.String) r7)     // Catch:{ Exception -> 0x0065 }
            r6.<init>(r4, r0, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r6)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x00cf:
            com.ironsource.adqualitysdk.sdk.i.dx r6 = new com.ironsource.adqualitysdk.sdk.i.dx     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.el r7 = new com.ironsource.adqualitysdk.sdk.i.el     // Catch:{ Exception -> 0x0065 }
            r7.<init>(r4, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r4 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r7)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.el r4 = (com.ironsource.adqualitysdk.sdk.i.el) r4     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r18.m2819((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r19)     // Catch:{ Exception -> 0x0065 }
            r6.<init>(r4, r0, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r6)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x00e8:
            boolean r6 = r4.m2863()     // Catch:{ Exception -> 0x0065 }
            if (r6 == 0) goto L_0x00f3
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r1.m2810((com.ironsource.adqualitysdk.sdk.i.dy) r4)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x00f3:
            boolean r6 = r4.m2855()     // Catch:{ Exception -> 0x0065 }
            if (r6 == 0) goto L_0x0107
            com.ironsource.adqualitysdk.sdk.i.dz r0 = new com.ironsource.adqualitysdk.sdk.i.dz     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = r4.m2864()     // Catch:{ Exception -> 0x0065 }
            r0.<init>(r4, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r0)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x0107:
            boolean r6 = r4.m2853()     // Catch:{ Exception -> 0x0065 }
            if (r6 == 0) goto L_0x0112
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r1.m2805((com.ironsource.adqualitysdk.sdk.i.dy) r4, (java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r0)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x0112:
            boolean r6 = r4.m2856()     // Catch:{ Exception -> 0x0065 }
            if (r6 == 0) goto L_0x0316
            int r6 = f1795
            int r6 = r6 + 119
            int r9 = r6 % 128
            f1796 = r9
            r9 = 2
            int r6 = r6 % r9
            if (r6 == 0) goto L_0x030a
            java.lang.String r6 = r4.m2864()     // Catch:{ Exception -> 0x0065 }
            int r7 = r6.hashCode()     // Catch:{ Exception -> 0x0065 }
            r2 = 33
            r14 = 4
            if (r7 == r2) goto L_0x01dd
            if (r7 == r8) goto L_0x01bd
            r2 = 45
            if (r7 == r2) goto L_0x0195
            r2 = 91
            if (r7 == r2) goto L_0x0161
            r2 = 123(0x7b, float:1.72E-43)
            if (r7 == r2) goto L_0x0142
        L_0x013f:
            r2 = -1
            goto L_0x0210
        L_0x0142:
            int r2 = android.view.View.MeasureSpec.getMode(r15)     // Catch:{ Exception -> 0x0065 }
            int r2 = r2 + r13
            int r7 = android.widget.ExpandableListView.getPackedPositionGroup(r11)     // Catch:{ Exception -> 0x0065 }
            int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r11)     // Catch:{ Exception -> 0x0065 }
            char r8 = (char) r8     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = m2812(r2, r7, r8)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x0065 }
            boolean r2 = r6.equals(r2)     // Catch:{ Exception -> 0x0065 }
            if (r2 == 0) goto L_0x013f
        L_0x015e:
            r2 = r9
            goto L_0x0210
        L_0x0161:
            long r7 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x0065 }
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            long r7 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ Exception -> 0x0065 }
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            int r7 = r7 + 788
            int r8 = android.text.TextUtils.getTrimmedLength(r10)     // Catch:{ Exception -> 0x0065 }
            int r8 = 24787 - r8
            char r8 = (char) r8     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = m2812(r2, r7, r8)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x0065 }
            boolean r2 = r6.equals(r2)     // Catch:{ Exception -> 0x0065 }
            if (r2 == 0) goto L_0x013f
            int r2 = f1795
            int r2 = r2 + 99
            int r6 = r2 % 128
            f1796 = r6
            int r2 = r2 % r9
            if (r2 != 0) goto L_0x0192
        L_0x018f:
            r2 = r15
            goto L_0x0210
        L_0x0192:
            r2 = r13
            goto L_0x0210
        L_0x0195:
            int r2 = android.text.TextUtils.indexOf(r10, r10, r15)     // Catch:{ Exception -> 0x0065 }
            int r2 = r2 + r13
            long r7 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ Exception -> 0x0065 }
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            int r7 = 781 - r7
            int r8 = android.os.Process.getThreadPriority(r15)     // Catch:{ Exception -> 0x0065 }
            int r8 = r8 + 20
            int r8 = r8 >> 6
            int r8 = 12675 - r8
            char r8 = (char) r8     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = m2812(r2, r7, r8)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x0065 }
            boolean r2 = r6.equals(r2)     // Catch:{ Exception -> 0x0065 }
            if (r2 == 0) goto L_0x013f
            r2 = r14
            goto L_0x0210
        L_0x01bd:
            int r2 = android.text.TextUtils.lastIndexOf(r10, r3, r15, r15)     // Catch:{ Exception -> 0x0065 }
            int r2 = -r2
            int r7 = android.text.TextUtils.getTrimmedLength(r10)     // Catch:{ Exception -> 0x0065 }
            int r7 = 110 - r7
            int r8 = android.view.KeyEvent.keyCodeFromString(r10)     // Catch:{ Exception -> 0x0065 }
            char r8 = (char) r8     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = m2812(r2, r7, r8)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x0065 }
            boolean r2 = r6.equals(r2)     // Catch:{ Exception -> 0x0065 }
            if (r2 == r13) goto L_0x018f
            goto L_0x013f
        L_0x01dd:
            int r2 = android.view.View.MeasureSpec.getMode(r15)     // Catch:{ Exception -> 0x0065 }
            int r2 = r2 + r13
            r7 = 0
            float r8 = android.graphics.PointF.length(r7, r7)     // Catch:{ Exception -> 0x0065 }
            int r8 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            int r7 = 791 - r8
            int r8 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ Exception -> 0x0065 }
            int r8 = r8 >> 16
            int r8 = r8 + 25771
            char r8 = (char) r8     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = m2812(r2, r7, r8)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x0065 }
            boolean r2 = r6.equals(r2)     // Catch:{ Exception -> 0x0065 }
            if (r2 == 0) goto L_0x013f
            int r2 = f1796
            int r2 = r2 + 37
            int r6 = r2 % 128
            f1795 = r6
            int r2 = r2 % r9
            if (r2 == 0) goto L_0x020f
            goto L_0x015e
        L_0x020f:
            r2 = 3
        L_0x0210:
            if (r2 == 0) goto L_0x02b7
            if (r2 == r13) goto L_0x028a
            if (r2 == r9) goto L_0x027c
            r6 = 3
            if (r2 == r6) goto L_0x026e
            if (r2 == r14) goto L_0x0253
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0065 }
            r0.<init>()     // Catch:{ Exception -> 0x0065 }
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r11)     // Catch:{ Exception -> 0x0065 }
            int r2 = r2 + 21
            r5 = 0
            float r6 = android.util.TypedValue.complexToFraction(r15, r5, r5)     // Catch:{ Exception -> 0x0065 }
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            int r5 = r5 + 812
            int r6 = android.view.KeyEvent.keyCodeFromString(r10)     // Catch:{ Exception -> 0x0065 }
            r7 = 47819(0xbacb, float:6.7009E-41)
            int r6 = r6 + r7
            char r6 = (char) r6     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = m2812(r2, r5, r6)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x0065 }
            r0.append(r2)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r4.m2864()     // Catch:{ Exception -> 0x0065 }
            r0.append(r2)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0065 }
            r1.m2803((java.lang.String) r0)     // Catch:{ Exception -> 0x0065 }
            r2 = 0
            return r2
        L_0x0253:
            com.ironsource.adqualitysdk.sdk.i.eu r2 = new com.ironsource.adqualitysdk.sdk.i.eu     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.fg r4 = new com.ironsource.adqualitysdk.sdk.i.fg     // Catch:{ Exception -> 0x0065 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r15)     // Catch:{ Exception -> 0x0065 }
            r4.<init>(r6, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r4 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r4)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r18.m2780(r19)     // Catch:{ Exception -> 0x0065 }
            r2.<init>(r4, r0, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x026e:
            com.ironsource.adqualitysdk.sdk.i.fc r2 = new com.ironsource.adqualitysdk.sdk.i.fc     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r18.m2782(r19)     // Catch:{ Exception -> 0x0065 }
            r2.<init>(r0, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x027c:
            com.ironsource.adqualitysdk.sdk.i.ec r2 = new com.ironsource.adqualitysdk.sdk.i.ec     // Catch:{ Exception -> 0x0065 }
            java.util.Map r0 = r18.m2784(r19)     // Catch:{ Exception -> 0x0065 }
            r2.<init>(r0, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x028a:
            com.ironsource.adqualitysdk.sdk.i.dv r2 = new com.ironsource.adqualitysdk.sdk.i.dv     // Catch:{ Exception -> 0x0065 }
            r4 = 0
            float r6 = android.graphics.PointF.length(r4, r4)     // Catch:{ Exception -> 0x0065 }
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            int r13 = r13 - r4
            long r6 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x0065 }
            int r4 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            int r4 = 812 - r4
            int r6 = android.text.TextUtils.indexOf(r10, r3, r15, r15)     // Catch:{ Exception -> 0x0065 }
            int r6 = r6 + 10415
            char r6 = (char) r6     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = m2812(r13, r4, r6)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x0065 }
            java.util.List r0 = r1.m2800((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r0, (java.lang.String) r4)     // Catch:{ Exception -> 0x0065 }
            r2.<init>(r0, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r0 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)     // Catch:{ Exception -> 0x0065 }
            return r0
        L_0x02b7:
            com.ironsource.adqualitysdk.sdk.i.ei r2 = new com.ironsource.adqualitysdk.sdk.i.ei     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r4 = r18.m2819((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r19)     // Catch:{ Exception -> 0x0065 }
            r2.<init>(r4, r5)     // Catch:{ Exception -> 0x0065 }
            com.ironsource.adqualitysdk.sdk.i.ee r2 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)     // Catch:{ Exception -> 0x0065 }
            int r4 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x0065 }
            int r4 = r4 >> 8
            int r4 = r4 + r13
            long r5 = android.os.SystemClock.uptimeMillis()     // Catch:{ Exception -> 0x0065 }
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            int r5 = 152 - r5
            int r6 = android.os.Process.myTid()     // Catch:{ Exception -> 0x0065 }
            int r6 = r6 >> 22
            r7 = 57091(0xdf03, float:8.0002E-41)
            int r7 = r7 - r6
            char r6 = (char) r7     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = m2812(r4, r5, r6)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x0065 }
            int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x0065 }
            int r5 = r5 >> 16
            int r5 = r5 + 19
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r15)     // Catch:{ Exception -> 0x0065 }
            int r6 = r6 + 792
            float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ Exception -> 0x0065 }
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            int r7 = 16661 - r7
            char r7 = (char) r7     // Catch:{ Exception -> 0x0065 }
            java.lang.String r5 = m2812(r5, r6, r7)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x0065 }
            r1.m2818((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r0, (java.lang.String) r4, (java.lang.Object) r2, (java.lang.String) r5)     // Catch:{ Exception -> 0x0065 }
            return r2
        L_0x030a:
            java.lang.String r0 = r4.m2864()     // Catch:{ Exception -> 0x0065 }
            r0.hashCode()     // Catch:{ Exception -> 0x0065 }
            r2 = 0
            throw r2     // Catch:{ all -> 0x0313 }
        L_0x0313:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x0316:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0065 }
            r0.<init>()     // Catch:{ Exception -> 0x0065 }
            int r2 = android.os.Process.myTid()     // Catch:{ Exception -> 0x0065 }
            int r2 = r2 >> 22
            int r2 = 17 - r2
            float r5 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ Exception -> 0x0065 }
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = r5 + 831
            float r7 = android.graphics.PointF.length(r6, r6)     // Catch:{ Exception -> 0x0065 }
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            r7 = 34816(0x8800, float:4.8788E-41)
            int r6 = r6 + r7
            char r6 = (char) r6     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = m2812(r2, r5, r6)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x0065 }
            r0.append(r2)     // Catch:{ Exception -> 0x0065 }
            r0.append(r4)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0065 }
            r1.m2803((java.lang.String) r0)     // Catch:{ Exception -> 0x0065 }
        L_0x034c:
            r2 = 0
            goto L_0x0371
        L_0x034e:
            int r2 = android.view.ViewConfiguration.getTouchSlop()
            int r2 = r2 >> 8
            int r2 = 16 - r2
            int r4 = android.view.ViewConfiguration.getTouchSlop()
            int r4 = r4 >> 8
            int r4 = 849 - r4
            char r3 = android.text.AndroidCharacter.getMirror(r3)
            int r3 = 5909 - r3
            char r3 = (char) r3
            java.lang.String r2 = m2812(r2, r4, r3)
            java.lang.String r2 = r2.intern()
            r1.m2817(r2, r0)
            goto L_0x034c
        L_0x0371:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2780(java.util.List):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* renamed from: ﬤ  reason: contains not printable characters */
    private Pair<String, ee> m2781(List<dy> list) {
        f1795 = (f1796 + 19) % 128;
        dy r0 = m2779(list);
        if (!r0.m2859()) {
            StringBuilder sb = new StringBuilder();
            sb.append(m2812(24 - TextUtils.getTrimmedLength(""), 1095 - AndroidCharacter.getMirror('0'), (char) ((Process.getThreadPriority(0) + 20) >> 6)).intern());
            sb.append(r0);
            m2817(sb.toString(), (Throwable) null);
        }
        String r02 = r0.m2864();
        m2818(list, m2812((ViewConfiguration.getTapTimeout() >> 16) + 1, 1071 - KeyEvent.normalizeMetaState(0), (char) (KeyEvent.getDeadChar(0, 0) + 43323)).intern(), (Object) r02, m2812(48 - ExpandableListView.getPackedPositionGroup(0), Color.green(0) + 1072, (char) (55982 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern());
        Pair<String, ee> pair = new Pair<>(r02, m2819(list));
        f1795 = (f1796 + 87) % 128;
        return pair;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x008b, code lost:
        if (r1.equals(m2812(-android.view.MotionEvent.axisFromString(""), 788 - android.text.TextUtils.indexOf("", ""), (char) (50186 - android.text.AndroidCharacter.getMirror('0'))).intern()) != true) goto L_0x008d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x009e  */
    /* renamed from: טּ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.ee m2782(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r11) {
        /*
            r10 = this;
            int r0 = f1795
            int r0 = r0 + 25
            int r0 = r0 % 128
            f1796 = r0
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r10.m2780(r11)
        L_0x000c:
            boolean r1 = r10.m2777(r11)
            if (r1 == 0) goto L_0x00a4
            int r1 = f1795
            int r1 = r1 + 105
            int r1 = r1 % 128
            f1796 = r1
            com.ironsource.adqualitysdk.sdk.i.dy r1 = r10.m2779(r11)
            java.lang.String r1 = r1.m2864()
            int r2 = r1.hashCode()
            r3 = 46
            r4 = 1
            r5 = 0
            if (r2 == r3) goto L_0x0067
            r3 = 91
            if (r2 == r3) goto L_0x0031
            goto L_0x008d
        L_0x0031:
            r2 = 0
            float r3 = android.graphics.PointF.length(r2, r2)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            int r2 = r2 + r4
            long r6 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)
            r8 = 0
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r3 = 788 - r3
            int r6 = android.view.View.resolveSize(r5, r5)
            int r6 = r6 + 24787
            char r6 = (char) r6
            java.lang.String r2 = m2812(r2, r3, r6)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x008d
            int r1 = f1796
            int r1 = r1 + 85
            int r2 = r1 % 128
            f1795 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0065
            goto L_0x008e
        L_0x0065:
            r5 = r4
            goto L_0x008e
        L_0x0067:
            java.lang.String r2 = ""
            int r3 = android.view.MotionEvent.axisFromString(r2)
            int r3 = -r3
            int r2 = android.text.TextUtils.indexOf(r2, r2)
            int r2 = 788 - r2
            r6 = 48
            char r6 = android.text.AndroidCharacter.getMirror(r6)
            r7 = 50186(0xc40a, float:7.0326E-41)
            int r7 = r7 - r6
            char r6 = (char) r7
            java.lang.String r2 = m2812(r3, r2, r6)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == r4) goto L_0x008e
        L_0x008d:
            r5 = -1
        L_0x008e:
            if (r5 == 0) goto L_0x009e
            if (r5 == r4) goto L_0x0098
            int r11 = r10.f1802
            int r11 = r11 - r4
            r10.f1802 = r11
            return r0
        L_0x0098:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r10.m2798((com.ironsource.adqualitysdk.sdk.i.ee) r0, (java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r11)
            goto L_0x000c
        L_0x009e:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r10.m2806((com.ironsource.adqualitysdk.sdk.i.ee) r0, (java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r11)
            goto L_0x000c
        L_0x00a4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2782(java.util.List):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* renamed from: סּ  reason: contains not printable characters */
    private List<ee> m2783(List<dy> list) {
        List<ee> r5 = m2801(list, m2812(-TextUtils.lastIndexOf("", '0', 0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 774, (char) (ExpandableListView.getPackedPositionType(0) + 17409)).intern(), new e<ee>() {

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static int f1813 = 1;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static int[] f1814 = {-713207209, 403412497, -135770848, -1055493810, -66274607, 40927945, 650387516, -1526373789, -1830171084, -1548328009, -1298250336, 1894290000, -873957090, 1939164739, -1939738749, 428919924, -1519831712, 1784452603};

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int f1815;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static String m2826(int[] iArr, int i) {
                String str;
                synchronized (d.f1608) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[(iArr.length << 1)];
                        int[] iArr2 = (int[]) f1814.clone();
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

            /* renamed from: ﾒ  reason: contains not printable characters */
            private ee m2827(List<dy> list) {
                ee r5 = ds.m2795(ds.this, list);
                if (!(r5 instanceof dz)) {
                    f1815 = (f1813 + 87) % 128;
                    if (!(r5 instanceof el)) {
                        ds dsVar = ds.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append(m2826(new int[]{-1786278312, 1777611502, -1049640754, -627381821, -290230035, 1671156136, -835390686, 2073806926, 1082719200, -456463951, -1366067718, -502191781, 1563471463, 116013824, 536230759, 722997805}, View.resolveSize(0, 0) + 32).intern());
                        sb.append(r5);
                        ds.m2808(dsVar, sb.toString());
                        return null;
                    }
                }
                f1815 = (f1813 + 15) % 128;
                return r5;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* synthetic */ Object m2828(List list) {
                f1815 = (f1813 + 27) % 128;
                ee r2 = m2827(list);
                f1813 = (f1815 + 119) % 128;
                return r2;
            }
        });
        f1795 = (f1796 + 89) % 128;
        return r5;
    }

    /* renamed from: ףּ  reason: contains not printable characters */
    private Map<String, ee> m2784(List<dy> list) {
        HashMap hashMap = new HashMap();
        Iterator<T> it2 = m2801(list, m2812((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1, -16776452 - Color.rgb(0, 0, 0), (char) TextUtils.getOffsetBefore("", 0)).intern(), new e<Pair<String, ee>>() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ Object m2822(List list) {
                return ds.m2809(ds.this, list);
            }
        }).iterator();
        while (it2.hasNext()) {
            int i = f1796 + 15;
            f1795 = i % 128;
            if (i % 2 == 0) {
                Pair pair = (Pair) it2.next();
                hashMap.put(pair.first, pair.second);
            } else {
                Pair pair2 = (Pair) it2.next();
                hashMap.put(pair2.first, pair2.second);
                throw null;
            }
        }
        int i2 = f1795 + 95;
        f1796 = i2 % 128;
        if (i2 % 2 != 0) {
            return hashMap;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x009c, code lost:
        if ((!r5.equals(m2812((android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 2, 769 - android.text.TextUtils.getCapsMode("", 0, 0), (char) (android.widget.ExpandableListView.getPackedPositionType(0) + 18)).intern())) != false) goto L_0x013c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x01a1  */
    /* renamed from: ﭖ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.ee m2785(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r18) {
        /*
            r17 = this;
            r0 = r17
            int r1 = f1795
            int r1 = r1 + 117
            int r2 = r1 % 128
            f1796 = r2
            r2 = 2
            int r1 = r1 % r2
            r3 = 0
            if (r1 == 0) goto L_0x01af
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r17.m2786(r18)
            boolean r4 = r17.m2777(r18)
            if (r4 == 0) goto L_0x01ae
            java.lang.String r4 = r0.f1801
            int r5 = r1.m2891()
            com.ironsource.adqualitysdk.sdk.i.dm r4 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r4, r5)
            com.ironsource.adqualitysdk.sdk.i.dy r5 = r17.m2779(r18)
            java.lang.String r5 = r5.m2864()
            int r6 = r5.hashCode()
            r7 = 60
            r8 = 3
            r9 = 4
            r10 = 5
            r11 = 0
            r13 = 1
            r14 = 0
            if (r6 == r7) goto L_0x010e
            r7 = 62
            java.lang.String r15 = ""
            if (r6 == r7) goto L_0x00e7
            r7 = 1084(0x43c, float:1.519E-42)
            if (r6 == r7) goto L_0x00c5
            r7 = 1921(0x781, float:2.692E-42)
            if (r6 == r7) goto L_0x00a0
            r7 = 1952(0x7a0, float:2.735E-42)
            if (r6 == r7) goto L_0x007b
            r7 = 1983(0x7bf, float:2.779E-42)
            if (r6 == r7) goto L_0x0052
            goto L_0x013c
        L_0x0052:
            int r6 = android.view.ViewConfiguration.getScrollBarSize()
            int r6 = r6 >> 8
            int r6 = r6 + r2
            long r15 = android.widget.ExpandableListView.getPackedPositionForChild(r14, r14)
            int r7 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            int r7 = 776 - r7
            int r11 = android.view.KeyEvent.normalizeMetaState(r14)
            int r11 = r11 + 28476
            char r11 = (char) r11
            java.lang.String r6 = m2812(r6, r7, r11)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == r13) goto L_0x0078
            goto L_0x013c
        L_0x0078:
            r14 = r10
            goto L_0x013d
        L_0x007b:
            int r6 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r6 = r6 >> 16
            int r6 = r6 + r2
            int r7 = android.text.TextUtils.getCapsMode(r15, r14, r14)
            int r7 = 769 - r7
            int r11 = android.widget.ExpandableListView.getPackedPositionType(r11)
            int r11 = r11 + 18
            char r11 = (char) r11
            java.lang.String r6 = m2812(r6, r7, r11)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            r5 = r5 ^ r13
            if (r5 == 0) goto L_0x013d
            goto L_0x013c
        L_0x00a0:
            int r6 = android.graphics.Color.red(r14)
            int r6 = r6 + r2
            int r7 = android.view.ViewConfiguration.getLongPressTimeout()
            int r7 = r7 >> 16
            int r7 = r7 + 775
            int r11 = android.view.View.resolveSizeAndState(r14, r14, r14)
            int r11 = r11 + 21053
            char r11 = (char) r11
            java.lang.String r6 = m2812(r6, r7, r11)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x013c
            r14 = r9
            goto L_0x013d
        L_0x00c5:
            int r6 = android.graphics.Color.alpha(r14)
            int r6 = r6 + r2
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r7 = r7 >> 16
            int r7 = r7 + 771
            int r11 = android.view.Gravity.getAbsoluteGravity(r14, r14)
            char r11 = (char) r11
            java.lang.String r6 = m2812(r6, r7, r11)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x013c
            r14 = r13
            goto L_0x013d
        L_0x00e7:
            int r6 = android.view.View.MeasureSpec.getSize(r14)
            int r6 = r6 + r13
            r7 = 48
            int r7 = android.text.TextUtils.indexOf(r15, r7, r14, r14)
            int r7 = r7 + 775
            float r11 = android.media.AudioTrack.getMinVolume()
            r12 = 0
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            int r11 = 17409 - r11
            char r11 = (char) r11
            java.lang.String r6 = m2812(r6, r7, r11)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x013c
            r14 = r8
            goto L_0x013d
        L_0x010e:
            long r6 = android.widget.ExpandableListView.getPackedPositionForChild(r14, r14)
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            int r6 = -r6
            int r7 = android.view.Gravity.getAbsoluteGravity(r14, r14)
            int r7 = 773 - r7
            int r11 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r11 = r11 >> 16
            int r11 = r11 + 18785
            char r11 = (char) r11
            java.lang.String r6 = m2812(r6, r7, r11)
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x013c
            int r5 = f1796
            int r5 = r5 + 33
            int r5 = r5 % 128
            f1795 = r5
            r14 = r2
            goto L_0x013d
        L_0x013c:
            r14 = -1
        L_0x013d:
            if (r14 == 0) goto L_0x01a1
            if (r14 == r13) goto L_0x0193
            if (r14 == r2) goto L_0x0185
            if (r14 == r8) goto L_0x0177
            if (r14 == r9) goto L_0x0169
            if (r14 == r10) goto L_0x014f
            int r2 = r0.f1802
            int r2 = r2 - r13
            r0.f1802 = r2
            return r1
        L_0x014f:
            com.ironsource.adqualitysdk.sdk.i.eq r5 = new com.ironsource.adqualitysdk.sdk.i.eq
            com.ironsource.adqualitysdk.sdk.i.ee r6 = r17.m2785(r18)
            r5.<init>(r1, r6, r4)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r5)
            int r4 = f1795
            int r4 = r4 + 29
            int r5 = r4 % 128
            f1796 = r5
            int r4 = r4 % r2
            if (r4 == 0) goto L_0x0168
            return r1
        L_0x0168:
            throw r3
        L_0x0169:
            com.ironsource.adqualitysdk.sdk.i.ew r2 = new com.ironsource.adqualitysdk.sdk.i.ew
            com.ironsource.adqualitysdk.sdk.i.ee r3 = r17.m2785(r18)
            r2.<init>(r1, r3, r4)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r1
        L_0x0177:
            com.ironsource.adqualitysdk.sdk.i.ep r2 = new com.ironsource.adqualitysdk.sdk.i.ep
            com.ironsource.adqualitysdk.sdk.i.ee r3 = r17.m2785(r18)
            r2.<init>(r1, r3, r4)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r1
        L_0x0185:
            com.ironsource.adqualitysdk.sdk.i.ev r2 = new com.ironsource.adqualitysdk.sdk.i.ev
            com.ironsource.adqualitysdk.sdk.i.ee r3 = r17.m2785(r18)
            r2.<init>(r1, r3, r4)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r1
        L_0x0193:
            com.ironsource.adqualitysdk.sdk.i.ez r2 = new com.ironsource.adqualitysdk.sdk.i.ez
            com.ironsource.adqualitysdk.sdk.i.ee r3 = r17.m2785(r18)
            r2.<init>(r1, r3, r4)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r1
        L_0x01a1:
            com.ironsource.adqualitysdk.sdk.i.es r2 = new com.ironsource.adqualitysdk.sdk.i.es
            com.ironsource.adqualitysdk.sdk.i.ee r3 = r17.m2785(r18)
            r2.<init>(r1, r3, r4)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
        L_0x01ae:
            return r1
        L_0x01af:
            r17.m2786(r18)
            r17.m2777(r18)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2785(java.util.List):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0060, code lost:
        if (r3.equals(m2812(3 - (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 784 - (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) (android.os.Process.myPid() >> 22)).intern()) == false) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00f5, code lost:
        if ((r3 % 2) == 0) goto L_0x00c7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0141  */
    /* renamed from: ﭴ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.ee m2786(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r18) {
        /*
            r17 = this;
            r0 = r17
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r17.m2788(r18)
            boolean r2 = r17.m2777(r18)
            if (r2 == 0) goto L_0x014e
            java.lang.String r2 = r0.f1801
            int r3 = r1.m2891()
            com.ironsource.adqualitysdk.sdk.i.dm r2 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r2, r3)
            com.ironsource.adqualitysdk.sdk.i.dy r3 = r17.m2779(r18)
            java.lang.String r3 = r3.m2864()
            int r4 = r3.hashCode()
            r5 = 43
            r6 = 48
            r7 = 0
            r9 = 0
            r10 = 3
            r11 = 2
            r12 = 1
            if (r4 == r5) goto L_0x00c9
            r13 = 45
            r14 = 0
            if (r4 == r13) goto L_0x0098
            r9 = 1376(0x560, float:1.928E-42)
            if (r4 == r9) goto L_0x0065
            r6 = 1440(0x5a0, float:2.018E-42)
            if (r4 == r6) goto L_0x003d
            goto L_0x00f8
        L_0x003d:
            float r4 = android.view.ViewConfiguration.getScrollFriction()
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            int r4 = 3 - r4
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r6 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            int r6 = 784 - r6
            int r7 = android.os.Process.myPid()
            int r7 = r7 >> 22
            char r7 = (char) r7
            java.lang.String r4 = m2812(r4, r6, r7)
            java.lang.String r4 = r4.intern()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x00f8
        L_0x0062:
            r9 = r10
            goto L_0x00f9
        L_0x0065:
            int r4 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r4 = r4 >> 16
            int r4 = 2 - r4
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r7 = r7 >> 16
            int r7 = 781 - r7
            char r8 = android.text.AndroidCharacter.getMirror(r6)
            int r6 = r6 - r8
            char r6 = (char) r6
            java.lang.String r4 = m2812(r4, r7, r6)
            java.lang.String r4 = r4.intern()
            boolean r3 = r3.equals(r4)
            r3 = r3 ^ r12
            if (r3 == r12) goto L_0x00f8
            int r3 = f1795
            int r3 = r3 + 115
            int r4 = r3 % 128
            f1796 = r4
            int r3 = r3 % r11
            if (r3 != 0) goto L_0x0096
            goto L_0x0062
        L_0x0096:
            r9 = r11
            goto L_0x00f9
        L_0x0098:
            long r15 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)
            int r4 = (r15 > r7 ? 1 : (r15 == r7 ? 0 : -1))
            int r4 = 1 - r4
            int r6 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r6 = r6 >> 8
            int r6 = 780 - r6
            float r7 = android.view.ViewConfiguration.getScrollFriction()
            int r7 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            int r7 = 12676 - r7
            char r7 = (char) r7
            java.lang.String r4 = m2812(r4, r6, r7)
            java.lang.String r4 = r4.intern()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x00f8
            int r3 = f1796
            int r3 = r3 + 47
            int r3 = r3 % 128
            f1795 = r3
        L_0x00c7:
            r9 = r12
            goto L_0x00f9
        L_0x00c9:
            java.lang.String r4 = ""
            int r4 = android.text.TextUtils.getCapsMode(r4, r9, r9)
            int r4 = 1 - r4
            int r7 = android.widget.ExpandableListView.getPackedPositionChild(r7)
            int r7 = r7 + 780
            char r6 = android.text.AndroidCharacter.getMirror(r6)
            int r6 = 6439 - r6
            char r6 = (char) r6
            java.lang.String r4 = m2812(r4, r7, r6)
            java.lang.String r4 = r4.intern()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x00f8
            int r3 = f1795
            int r3 = r3 + 39
            int r4 = r3 % 128
            f1796 = r4
            int r3 = r3 % r11
            if (r3 != 0) goto L_0x00f9
            goto L_0x00c7
        L_0x00f8:
            r9 = -1
        L_0x00f9:
            if (r9 == 0) goto L_0x0141
            if (r9 == r12) goto L_0x0133
            if (r9 == r11) goto L_0x011b
            if (r9 == r10) goto L_0x010f
            int r2 = r0.f1802
            int r2 = r2 - r12
            r0.f1802 = r2
            int r2 = f1795
            int r2 = r2 + 99
            int r2 = r2 % 128
            f1796 = r2
            return r1
        L_0x010f:
            com.ironsource.adqualitysdk.sdk.i.er r3 = new com.ironsource.adqualitysdk.sdk.i.er
            com.ironsource.adqualitysdk.sdk.i.el r1 = (com.ironsource.adqualitysdk.sdk.i.el) r1
            r3.<init>(r1, r2)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r3)
            return r1
        L_0x011b:
            com.ironsource.adqualitysdk.sdk.i.ey r3 = new com.ironsource.adqualitysdk.sdk.i.ey
            com.ironsource.adqualitysdk.sdk.i.el r1 = (com.ironsource.adqualitysdk.sdk.i.el) r1
            r3.<init>(r1, r2)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r3)
            int r2 = f1795
            int r2 = r2 + r5
            int r3 = r2 % 128
            f1796 = r3
            int r2 = r2 % r11
            if (r2 == 0) goto L_0x0131
            return r1
        L_0x0131:
            r1 = 0
            throw r1
        L_0x0133:
            com.ironsource.adqualitysdk.sdk.i.eu r3 = new com.ironsource.adqualitysdk.sdk.i.eu
            com.ironsource.adqualitysdk.sdk.i.ee r4 = r17.m2786(r18)
            r3.<init>(r1, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r3)
            return r1
        L_0x0141:
            com.ironsource.adqualitysdk.sdk.i.fd r3 = new com.ironsource.adqualitysdk.sdk.i.fd
            com.ironsource.adqualitysdk.sdk.i.ee r4 = r17.m2786(r18)
            r3.<init>(r1, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.ee r1 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r3)
        L_0x014e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2786(java.util.List):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    private fq m2787(List<dy> list) {
        m2804(list, m2812(1 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 42, (char) Color.green(0)).intern(), m2812(Color.argb(0, 0, 0, 0) + 38, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 726, (char) (61103 - TextUtils.lastIndexOf("", '0'))).intern());
        fq r6 = m2814((fq) new fj());
        int i = f1795 + 73;
        f1796 = i % 128;
        if (i % 2 != 0) {
            return r6;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0082, code lost:
        if (r3.equals(m2812(android.widget.ExpandableListView.getPackedPositionGroup(0) + 1, 785 - android.text.TextUtils.getOffsetBefore("", 0), (char) android.text.TextUtils.getTrimmedLength("")).intern()) != false) goto L_0x00b7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00df  */
    /* renamed from: ﮉ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.ee m2788(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r11) {
        /*
            r10 = this;
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r10.m2782(r11)
            boolean r1 = r10.m2777(r11)
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == r2) goto L_0x00ed
            int r1 = f1795
            int r1 = r1 + 15
            int r1 = r1 % 128
            f1796 = r1
            java.lang.String r1 = r10.f1801
            int r3 = r0.m2891()
            com.ironsource.adqualitysdk.sdk.i.dm r1 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r1, r3)
            com.ironsource.adqualitysdk.sdk.i.dy r3 = r10.m2779(r11)
            java.lang.String r3 = r3.m2864()
            int r4 = r3.hashCode()
            r5 = 37
            r6 = 2
            r7 = 0
            if (r4 == r5) goto L_0x0085
            r5 = 42
            java.lang.String r8 = ""
            if (r4 == r5) goto L_0x0064
            r5 = 47
            if (r4 == r5) goto L_0x003c
            goto L_0x00b6
        L_0x003c:
            int r4 = android.text.TextUtils.getOffsetBefore(r8, r7)
            int r4 = r4 + r2
            int r5 = android.view.ViewConfiguration.getPressedStateDuration()
            int r5 = r5 >> 16
            int r5 = 786 - r5
            r9 = 48
            int r7 = android.text.TextUtils.indexOf(r8, r9, r7)
            r8 = 64925(0xfd9d, float:9.098E-41)
            int r7 = r7 + r8
            char r7 = (char) r7
            java.lang.String r4 = m2812(r4, r5, r7)
            java.lang.String r4 = r4.intern()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x00b6
            r7 = r2
            goto L_0x00b7
        L_0x0064:
            r4 = 0
            int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r4)
            int r4 = r4 + r2
            int r5 = android.text.TextUtils.getOffsetBefore(r8, r7)
            int r5 = 785 - r5
            int r8 = android.text.TextUtils.getTrimmedLength(r8)
            char r8 = (char) r8
            java.lang.String r4 = m2812(r4, r5, r8)
            java.lang.String r4 = r4.intern()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x00b6
            goto L_0x00b7
        L_0x0085:
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()
            int r4 = r4 >> 16
            int r4 = r4 + r2
            int r5 = android.os.Process.getThreadPriority(r7)
            int r5 = r5 + 20
            int r5 = r5 >> 6
            int r5 = r5 + 787
            float r7 = android.media.AudioTrack.getMinVolume()
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            char r7 = (char) r7
            java.lang.String r4 = m2812(r4, r5, r7)
            java.lang.String r4 = r4.intern()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x00b6
            int r3 = f1795
            int r3 = r3 + 23
            int r3 = r3 % 128
            f1796 = r3
            r7 = r6
            goto L_0x00b7
        L_0x00b6:
            r7 = -1
        L_0x00b7:
            if (r7 == 0) goto L_0x00df
            if (r7 == r2) goto L_0x00d1
            if (r7 == r6) goto L_0x00c3
            int r11 = r10.f1802
            int r11 = r11 - r2
            r10.f1802 = r11
            return r0
        L_0x00c3:
            com.ironsource.adqualitysdk.sdk.i.ex r2 = new com.ironsource.adqualitysdk.sdk.i.ex
            com.ironsource.adqualitysdk.sdk.i.ee r11 = r10.m2788(r11)
            r2.<init>(r0, r11, r1)
            com.ironsource.adqualitysdk.sdk.i.ee r11 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r11
        L_0x00d1:
            com.ironsource.adqualitysdk.sdk.i.et r2 = new com.ironsource.adqualitysdk.sdk.i.et
            com.ironsource.adqualitysdk.sdk.i.ee r11 = r10.m2788(r11)
            r2.<init>(r0, r11, r1)
            com.ironsource.adqualitysdk.sdk.i.ee r11 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r11
        L_0x00df:
            com.ironsource.adqualitysdk.sdk.i.fa r2 = new com.ironsource.adqualitysdk.sdk.i.fa
            com.ironsource.adqualitysdk.sdk.i.ee r11 = r10.m2788(r11)
            r2.<init>(r0, r11, r1)
            com.ironsource.adqualitysdk.sdk.i.ee r11 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r11
        L_0x00ed:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2788(java.util.List):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private fk m2789(List<dy> list) {
        ArrayList arrayList = new ArrayList();
        dy r1 = m2778(list);
        while (!r1.m2860(m2812(1 - View.resolveSizeAndState(0, 0, 0), 764 - (KeyEvent.getMaxKeyCode() >> 16), (char) (TextUtils.indexOf("", '0', 0, 0) + 1)).intern())) {
            f1796 = (f1795 + 9) % 128;
            arrayList.add(m2815(list));
            r1 = m2778(list);
            f1796 = (f1795 + 107) % 128;
        }
        this.f1802++;
        return (fk) m2814((fq) new fk(arrayList));
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private fq m2790(List<dy> list) {
        m2804(list, m2812(1 - Color.green(0), 110 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (TextUtils.lastIndexOf("", '0', 0) + 1)).intern(), m2812((ViewConfiguration.getDoubleTapTimeout() >> 16) + 43, 310 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern());
        ee r1 = m2819(list);
        m2804(list, m2812(1 - (KeyEvent.getMaxKeyCode() >> 16), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 150, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 57091)).intern(), m2812(47 - TextUtils.indexOf("", ""), 353 - (KeyEvent.getMaxKeyCode() >> 16), (char) (TextUtils.indexOf("", "", 0) + 11368)).intern());
        fq r10 = m2814((fq) new fu(r1, m2815(list)));
        int i = f1795 + 77;
        f1796 = i % 128;
        if (i % 2 == 0) {
            int i2 = 72 / 0;
        }
        return r10;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private fq m2791(List<dy> list) {
        fq fqVar;
        f1795 = (f1796 + 85) % 128;
        if (m2778(list).m2860(m2812((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1, 43 - (ViewConfiguration.getTapTimeout() >> 16), (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)))).intern())) {
            fqVar = m2814((fq) new fo((ee) null));
            f1796 = (f1795 + 11) % 128;
        } else {
            fqVar = m2814((fq) new fo(m2819(list)));
        }
        m2818(list, m2812((Process.myPid() >> 22) + 1, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 43, (char) Color.argb(0, 0, 0, 0)).intern(), (Object) fqVar, m2812(36 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 655, (char) Color.alpha(0)).intern());
        return fqVar;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private fq m2792(List<dy> list) {
        m2804(list, m2812((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), TextUtils.indexOf("", '0', 0, 0) + 44, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), m2812((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 34, MotionEvent.axisFromString("") + 692, (char) (16767 - (ViewConfiguration.getTapTimeout() >> 16))).intern());
        fq r9 = m2814((fq) new fm());
        int i = f1796 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1795 = i % 128;
        if (i % 2 != 0) {
            int i2 = 22 / 0;
        }
        return r9;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private fq m2793(List<dy> list) {
        m2804(list, m2812(1 - View.resolveSize(0, 0), -1 - TextUtils.lastIndexOf("", '0'), (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 1)).intern(), m2812(Color.red(0) + 44, 401 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 38819)).intern());
        fk r1 = m2789(list);
        m2804(list, m2812(5 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 444, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), m2812((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 53, 449 - (Process.myTid() >> 22), (char) (-1 - Process.getGidForName(""))).intern());
        m2804(list, m2812(1 - KeyEvent.getDeadChar(0, 0), 111 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), m2812(41 - View.getDefaultSize(0, 0), ((byte) KeyEvent.getModifierMetaStateMask()) + 503, (char) (48436 - (ViewConfiguration.getTapTimeout() >> 16))).intern());
        dy r4 = m2779(list);
        m2802(r4, dy.e.f1858, r1, m2812(27 - (ViewConfiguration.getFadingEdgeLength() >> 16), 543 - View.MeasureSpec.getSize(0), (char) (TextUtils.indexOf("", "") + 20739)).intern());
        m2804(list, m2812(-TextUtils.indexOf("", '0', 0), 151 - Drawable.resolveOpacity(0, 0), (char) (Drawable.resolveOpacity(0, 0) + 57091)).intern(), m2812(39 - View.combineMeasuredStates(0, 0), 570 - ExpandableListView.getPackedPositionGroup(0), (char) (TextUtils.indexOf("", '0') + 49123)).intern());
        m2804(list, m2812(1 - TextUtils.getOffsetAfter("", 0), ViewConfiguration.getMaximumFlingVelocity() >> 16, (char) (-1 - TextUtils.lastIndexOf("", '0', 0))).intern(), m2812(TextUtils.getOffsetBefore("", 0) + 46, 610 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) (2036 - TextUtils.lastIndexOf("", '0', 0))).intern());
        fq r13 = m2814((fq) new fv(r1, m2789(list), (el) m2796((ee) new el(r4.m2864(), dm.m2736(this.f1801, r4.m2861())))));
        int i = f1795 + 47;
        f1796 = i % 128;
        if (i % 2 != 0) {
            return r13;
        }
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private fq m2794(List<dy> list) {
        fq r5 = m2814((fq) new ft(m2801(list, m2812(1 - (ViewConfiguration.getPressedStateDuration() >> 16), View.combineMeasuredStates(0, 0) + 43, (char) View.MeasureSpec.getSize(0)).intern(), new e<ee>() {

            /* renamed from: ﺙ  reason: contains not printable characters */
            private static int f1806 = 1;

            /* renamed from: ﻏ  reason: contains not printable characters */
            private static int f1807 = 0;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static boolean f1808 = true;

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static int f1809 = 155;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static boolean f1810 = true;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static char[] f1811 = {224, 275, 267, 256, 254, 271, 255, 187, 273, 252, 269, 260, 253, 263, 272};

            /* renamed from: ﻐ  reason: contains not printable characters */
            private ee m2823(List<dy> list) {
                int i = f1806 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                f1807 = i % 128;
                if (i % 2 == 0) {
                    ee r6 = ds.this.m2819(list);
                    if ((r6 instanceof el) || (r6 instanceof dx)) {
                        f1806 = (f1807 + 27) % 128;
                        return r6;
                    }
                    ds dsVar = ds.this;
                    StringBuilder sb = new StringBuilder();
                    sb.append(m2824((String) null, (int[]) null, TextUtils.getOffsetAfter("", 0) + 127, "").intern());
                    sb.append(r6);
                    ds.m2808(dsVar, sb.toString());
                    return null;
                }
                boolean z = ds.this.m2819(list) instanceof el;
                throw null;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﾒ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m2824(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
                /*
                    if (r8 == 0) goto L_0x0008
                    java.lang.String r0 = "ISO-8859-1"
                    byte[] r8 = r8.getBytes(r0)
                L_0x0008:
                    byte[] r8 = (byte[]) r8
                    if (r5 == 0) goto L_0x0010
                    char[] r5 = r5.toCharArray()
                L_0x0010:
                    char[] r5 = (char[]) r5
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
                    monitor-enter(r0)
                    char[] r1 = f1811     // Catch:{ all -> 0x0042 }
                    int r2 = f1809     // Catch:{ all -> 0x0042 }
                    boolean r3 = f1808     // Catch:{ all -> 0x0042 }
                    r4 = 0
                    if (r3 == 0) goto L_0x004b
                    int r5 = r8.length     // Catch:{ all -> 0x0042 }
                    com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
                    char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
                    com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                L_0x0025:
                    int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                    if (r6 >= r3) goto L_0x0044
                    int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                    int r3 = r3 + -1
                    int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = r3 - r4
                    byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
                    int r3 = r3 + r7
                    char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                    int r3 = r3 - r2
                    char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                    r5[r6] = r3     // Catch:{ all -> 0x0042 }
                    int r4 = r4 + 1
                    com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                    goto L_0x0025
                L_0x0042:
                    r5 = move-exception
                    goto L_0x00a5
                L_0x0044:
                    java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
                    r6.<init>(r5)     // Catch:{ all -> 0x0042 }
                    monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                    return r6
                L_0x004b:
                    boolean r8 = f1810     // Catch:{ all -> 0x0042 }
                    if (r8 == 0) goto L_0x007a
                    int r6 = r5.length     // Catch:{ all -> 0x0042 }
                    com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
                    char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
                    com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                L_0x0056:
                    int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                    if (r8 >= r3) goto L_0x0073
                    int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                    int r3 = r3 + -1
                    int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = r3 - r4
                    char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
                    int r3 = r3 - r7
                    char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                    int r3 = r3 - r2
                    char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                    r6[r8] = r3     // Catch:{ all -> 0x0042 }
                    int r4 = r4 + 1
                    com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                    goto L_0x0056
                L_0x0073:
                    java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
                    r5.<init>(r6)     // Catch:{ all -> 0x0042 }
                    monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                    return r5
                L_0x007a:
                    int r5 = r6.length     // Catch:{ all -> 0x0042 }
                    com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
                    char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
                    com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                L_0x0081:
                    int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                    if (r8 >= r3) goto L_0x009e
                    int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                    int r3 = r3 + -1
                    int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                    int r3 = r3 - r4
                    r3 = r6[r3]     // Catch:{ all -> 0x0042 }
                    int r3 = r3 - r7
                    char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                    int r3 = r3 - r2
                    char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                    r5[r8] = r3     // Catch:{ all -> 0x0042 }
                    int r4 = r4 + 1
                    com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                    goto L_0x0081
                L_0x009e:
                    java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
                    r6.<init>(r5)     // Catch:{ all -> 0x0042 }
                    monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                    return r6
                L_0x00a5:
                    monitor-exit(r0)
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.AnonymousClass3.m2824(java.lang.String, int[], int, java.lang.String):java.lang.String");
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* synthetic */ Object m2825(List list) {
                f1806 = (f1807 + 89) % 128;
                ee r3 = m2823(list);
                int i = f1806 + 57;
                f1807 = i % 128;
                if (i % 2 != 0) {
                    int i2 = 69 / 0;
                }
                return r3;
            }
        })));
        int i = f1795 + 23;
        f1796 = i % 128;
        if (i % 2 == 0) {
            int i2 = 70 / 0;
        }
        return r5;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ ee m2795(ds dsVar, List list) {
        int i = f1796 + 9;
        f1795 = i % 128;
        if (i % 2 == 0) {
            ee r2 = dsVar.m2780(list);
            f1795 = (f1796 + 57) % 128;
            return r2;
        }
        dsVar.m2780(list);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private fq m2799(List<dy> list) {
        fq fqVar;
        m2804(list, m2812(AndroidCharacter.getMirror('0') - '/', (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 110, (char) TextUtils.indexOf("", "")).intern(), m2812((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 40, TextUtils.getOffsetAfter("", 0) + 111, (char) (52479 - TextUtils.getCapsMode("", 0, 0))).intern());
        ee r1 = m2819(list);
        m2818(list, m2812(1 - TextUtils.getTrimmedLength(""), 151 - KeyEvent.getDeadChar(0, 0), (char) (57090 - TextUtils.indexOf("", '0'))).intern(), (Object) r1, m2812(TextUtils.lastIndexOf("", '0', 0) + 45, TextUtils.indexOf("", "", 0, 0) + 152, (char) (TextUtils.lastIndexOf("", '0') + 50358)).intern());
        fq r0 = m2815(list);
        if (m2777(list)) {
            int i = f1796 + 19;
            f1795 = i % 128;
            if (i % 2 == 0 ? m2778(list).m2860(m2812(View.resolveSizeAndState(0, 0, 0) + 4, 195 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (20275 - (ViewConfiguration.getScrollDefaultDelay() >> 16))).intern()) : m2778(list).m2860(m2812(5 % View.resolveSizeAndState(0, 1, 1), 31964 << (ExpandableListView.getPackedPositionForChild(1, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(1, 0) == 0 ? 0 : -1)), (char) ((ViewConfiguration.getScrollDefaultDelay() % 0) + 12869)).intern())) {
                this.f1802++;
                fqVar = m2815(list);
                f1795 = (f1796 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
                return m2814((fq) new fp(r1, r0, fqVar));
            }
        }
        fqVar = null;
        return m2814((fq) new fp(r1, r0, fqVar));
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m2808(ds dsVar, String str) {
        int i = f1795 + 27;
        f1796 = i % 128;
        int i2 = i % 2;
        dsVar.m2803(str);
        if (i2 != 0) {
            int i3 = f1796 + 81;
            f1795 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m2813() {
        char[] cArr = new char[1307];
        ByteBuffer.wrap("\u0000{\u0000m\"«Eèh\u0002W®bÐôóÀ\u0016\u001f9Z\\u~ú¡ÛÄ\u001eç+\ng,OÊr\\(¸}ÚÆýÕ ¢C3fq«ÊÎçñ#\u0014J6Yà|ý(ÂKä\u0007£*ùM\u0007p^\u0000;\u0000i\"¨\u0000f\"¡EîB>`ï\u0007¼*OÉ\u0014V¼ÛÌö;\u0015n0L\u0000b\"¼Eùh\u000bS\u0000c\"¡Eòh\u001eQ®hÐ¡óÇ\na(©OðãÁO¦\u000e¾´~û6ÖÀ5\u0010±njM[¨ÜâòÀ#\u001f\u0010zÛY½´®Wñ\u0013Ì+ü\u0006§d\u001fC\u001e/ýèØ³6P\u0015\u000ep4Oáª\u0000(ÌîWC¤æG³b\u001c_?8Úâõ¤²Qmw\bú+ÓÆàj=¾çYt\u0016|1kì\u001bÀªDg*\u0002\u0000=ÌØ¿ú-]°\bS\u000e´('Ë\u001eæCºß*ÄÜæ\u001d\t¬¬OùjÒ\u0014\u00157rÒ¨ýî×º\u001be=\u0000 #ÎÉè1r¶½Q|Â\u001e=9!äD¢ÄL,oc\nY5ÃÐóò\"U¸R[\u0006ì $Ã\u0017îD÷´¢VcqP\u001c\bOVm\nÜ'<\u0000f\"¡EîhJK®rÐµóÖ\u0016\u00159S\\i~´¡ÜÄVç7\nz,OÛr\u0010.¸8ÚýÑ ¢C6fq«ÖÎçñ!\u0014A6Yà|ì%Â\nä\u0007æ*³MJp\u0017Æ¶\u0001ÑNüê\u001fû:ÉD\u001agf¹­êÈÅê\u00155fPösÚ¸/Û{æ°\u0001,N#iz´F×ÐòÉ\u001c%?nZ@eÖ£¢iÍGÇÂå\u0013E¯®LúiÅ\u0017\u00184cÑýþöÙ¹\u0007fw\u0003¾ ÍÌë$lµ¿RÇÆ\u001d#:vçZ¡×Oalr\tK6Ó©ñ(\u0004»WX\u0005§\u0000w\"¦Eõh\u0006]®&Ð§óÖ\u0016\u00119J\\i~·¡ÍÄ\u0018ç0\n2,OÆr\u0013?¸tÚý àC5f>«ÕÎäñ:\u0014K6Y¥|ê|ÂHä\u0007æ*õMBp\u0017Öµë,\u001f\u000eÎiDn§5NüÏß¾:y\u0015\"p\u0001Rß¥èpËX&Z\u0000ëc©^z¹F\u0019öúÑµ\foVJV¤÷ºâÝK8 \u001aþuP³QîbÈù+À\u0006ac\\<¾óôÕ×(2wmK×µ\u001fÒFÿé\u001cè9ÑG\u0016du¶®ðËÊé\u00176SõpÄ»0Øyåÿ\u0002/ÞMejt·NÔñÍ\u001f <lYEf§¡yÎ\nëC\bUàs?\u0000½\u0017Úæçè\u0005 \"HO\u0010\u0000c\"¯Eèh\tP\u0000t\"¼EåhJK®rÐµóÖ\u0016\u00159S\\i~´¡ÜÄVç7\nz,OÛr\u0010.¸8ÚýÑ ¢C6fq«ÖÎçñ!\u0014A6Yà|ì%Â\nä\u0007æ*÷M\u0003pDµ¤Øºû\u001b\u001eBAec¦Å©\u0003ÌYïd\u0011¬½WøÜÕ=6d\u0013\u0012mNó«=}áWÃ\u001cøybZ\u0003·N»òïÏ$(\u001a\u0005\fg°@åþ\u0002ÛE5´\u0016âsÓL\u0015©u¢äÔÁØ\"\u0011>Y­ºÒð~Í#Qns¤\u0014ì9\u001aÚRÿk°¢G\u0010h\\\r{/ºðÃU¶1[p}\u001eÄ#\u001eÄ+éw¬qï\u001227pÙ¿Mú\n×ë4²\u0011ÄoFL!©à½ãÁ\u0018\u001e9{üXÉµnð(Í¾*Ê\u0007e$B0\u000füÞÙ7a\u0014/q\u000fNÐ«æræ[ÃL ß}è[=¸\rQ\u0007%ZB\u001doü¥©Ó×Rô#\u0011ä>¿[yB¦8ÃíàÅ\rÇ+xH.uúË¿ÍÝqú$'WDÆat¬?É\u0012öÖ\u0013¿1c^\u0015{SÀÅ±ã~\u0000Z-\u0005Jòwå,²Bß\u0012üº\u0019ê\u0000r\"«Eèh\u001fJ®hÐôóÑ\u0016\u00049_\\x~¿¡ÅÄ\u0013ç*\nf,ÀOÝr\u0014%¸mÚýÐ ¢C5fp«Îÿñ?\u0014P6Yà|©gÂ\rA\u001dcÃ\u0004)tÊ,ïYØ²©Wnx5\u001d\u0016?Èà²g¦OKMmì\u000e¹3lÔ@ù\u000bý¼ëa\u0002A'\u0005É³ê²°]U3w­\u0018=ÊÞ\u0004îÓÌ\u0011«B®eá@Ø>\u0011\u001dwøà×ý²È\u000bOl*£\täÇÂ>¡jì{VÀ49\u0013qÎ^­f9Ed \\\u001fÆúãØ+·\u0004VqÌ,½\nséQ\u0000}\u0000&\"è\u0000|\"²\u0000/\"á\u0000!\"óI]D?R\u0001pÎo\u0002MÏ\u0018Ü1®\u0000+\"å\u0000-\"ã\u0000*ý³\u0000%Ãô`ÕVdAxc²\u0004ú)\fÊDï}¦²W\u0006xG\u001dv?¼àÔ\r¦6K'mÒ\u000e3N(óºkÿ2ÒÙ1\u0014¨j|I\u001d¬ÞæçÄ~\u001b\u0013~Ø]ý°¸_õ\nÈÅ/¡Uª Íùà\u0012\u0003H&cX·{Ö\u0015±ZÔ,ö®)ÇL\u001do!|¤À\u0016¦4JS\f~èµ¸Æ\u0011å\"\u0000í/¸JhO·9ÒúñÎ\u001c\u0000E\"¶Eìh\u000f[®rÐ±óÆ\u0016P9W\\h~¿¡ÆÄ\u0002ç-\nt,OËr\u000ej¸zÚýÀ ¢C7fq«\u0000r\"«Eúh\u0006]®eÐ óË\u0016\u001f9P\\,~¹¡ÄÄ\u0017ç7\na,ÀOÀr\u001d'¸}Úý ñC8fq«ÖÎìñv\u0014F6Yà|è3ÂFä\u0007©*ãM\u0007pTÞµ®ØãûH\u001e_Ajc¤Ï©\rÌ]ï~\u0011±4ÉW\u001azb7¿öâ\u0005T(fK?mÃÅçD\u0001­æN¤k\u0015B6-Óûüá»Md8\u0001ü\"×Ïé?3·æP}\u001fu8$å\u000eÊ£M3n2\u000b\u001e4ÝÑ³ó-\u0018¹,Z\u0000n\"»Eðh\u0006Ã^áÁ«\"Hg\u0000s\"»Eìh\u000fJ®&Ð§óÊ\u0016\u001f9K\\`~¾¡Ä\u0014ç!\n2,OÁr\u0010&¸wÚýÑ æCpf|«Îéñv\u0014I6Y´|æ3ÂNäØ\u0007¯*úM\u0014p_µ­Øîû\u0001\u001eYAj\u0000E\"¶Eìh\u000f[®rÐ±óÆ\u0016P9m\\x~¨¡ÁÄ\u0018ç#\n2,OÛr\bj¸ÚýÀ ¢©\u0001ÚÄø\u0013]²ªQ¶tÃ\n\u001f)uÌþããÊ¤\u001b{s\u001e´=Ðö,e¨òObÙ\u0000$'vúC¼ÕR&q4\u0014D+Îªì=N¦VE\u0018è>#Ý\rð\u001a­ªøH$o\u0007\u0002F!æÄ¿¹[\u001f6C4aÿ\u0006·+FÈ@í-ä°U]z\n\u001f0=¢â@¤xIjoÏ\f1PÖzû`\u0000'ñrÓ´Þ5zo_D!\u0002ñç2È}­\u000bPá55\u0016CûZÝ¡¾©/d\u0002IT+¤\fýÑÖ\u0000E\"¶Eÿh\u000fH®rÐ½óÍ\u0016\u001e9\u001e\\{~²¡ÁÄ\u001aç!\n2,OËr\b>¸qÚýÓ ¢C>f{«ÎÎ¨ñ\"\u0014K6Y¥|àb½ÚØ÷(\u0014o1UOlê9¦9Ã\\á>æ[=x\u0006\u0015³·Ðìí>\n\u0006'VE¯bô¿Ü\u0016ùM\u0017ë4óQÊn\tw©õÆãÆ\u0000\u0010]h{±\u0013µÒÉÿ-\u001cn9GGÇLmn\tÄ$'ÇsâZ¿îZx\u0000 \"¬Eéh\u001e\u0018®tÐ±óÁ\u0016\u00159W\\z~¿¡ÌÄV\u0000 \"ãE¼\u0000P\"¯Eîh\u0019]®tÐû=\u0001\u001fþx¿UH¶\u00009íâÎÓ+G\u0004\u000ea4CçùCÚ57'\u0011ÄrO\r¨o&çÀ\u001d¡~s[ µÏ".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1307);
        f1797 = cArr;
        f1798 = -7701051313826553138L;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static fq m2814(fq fqVar) {
        f1795 = (f1796 + 51) % 128;
        fq fqVar2 = f1800.get(fqVar);
        if (fqVar2 == null) {
            int i = f1795 + 75;
            f1796 = i % 128;
            if (i % 2 != 0) {
                f1800.put(fqVar, fqVar);
            } else {
                f1800.put(fqVar, fqVar);
                throw null;
            }
        } else {
            fqVar = fqVar2;
        }
        f1795 = (f1796 + 99) % 128;
        return fqVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0018, code lost:
        if (r0 == null) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0025, code lost:
        if (r0 == null) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        f1799.put(r2, r2);
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.ironsource.adqualitysdk.sdk.i.ee m2796(com.ironsource.adqualitysdk.sdk.i.ee r2) {
        /*
            int r0 = f1796
            int r0 = r0 + 11
            int r1 = r0 % 128
            f1795 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x001d
            java.util.Map<com.ironsource.adqualitysdk.sdk.i.ee, com.ironsource.adqualitysdk.sdk.i.ee> r0 = f1799
            java.lang.Object r0 = r0.get(r2)
            com.ironsource.adqualitysdk.sdk.i.ee r0 = (com.ironsource.adqualitysdk.sdk.i.ee) r0
            r1 = 10
            int r1 = r1 / 0
            if (r0 != 0) goto L_0x001b
            goto L_0x0027
        L_0x001b:
            r2 = r0
            goto L_0x002c
        L_0x001d:
            java.util.Map<com.ironsource.adqualitysdk.sdk.i.ee, com.ironsource.adqualitysdk.sdk.i.ee> r0 = f1799
            java.lang.Object r0 = r0.get(r2)
            com.ironsource.adqualitysdk.sdk.i.ee r0 = (com.ironsource.adqualitysdk.sdk.i.ee) r0
            if (r0 != 0) goto L_0x001b
        L_0x0027:
            java.util.Map<com.ironsource.adqualitysdk.sdk.i.ee, com.ironsource.adqualitysdk.sdk.i.ee> r0 = f1799
            r0.put(r2, r2)
        L_0x002c:
            int r0 = f1796
            int r0 = r0 + 119
            int r1 = r0 % 128
            f1795 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0039
            return r2
        L_0x0039:
            r2 = 0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2796(com.ironsource.adqualitysdk.sdk.i.ee):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Pair m2809(ds dsVar, List list) {
        f1796 = (f1795 + 29) % 128;
        Pair<String, ee> r1 = dsVar.m2781(list);
        int i = f1795 + 67;
        f1796 = i % 128;
        if (i % 2 != 0) {
            return r1;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final fk m2820(List<dy> list) {
        f1796 = (f1795 + 31) % 128;
        this.f1802 = 0;
        m2804(list, m2812(View.resolveSizeAndState(0, 0, 0) + 1, '0' - AndroidCharacter.getMirror('0'), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), m2812(Drawable.resolveOpacity(0, 0) + 42, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))).intern());
        fk r10 = m2789(list);
        int i = f1795 + 73;
        f1796 = i % 128;
        if (i % 2 != 0) {
            return r10;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private fq m2811(List<dy> list) {
        m2804(list, m2812(1 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (KeyEvent.getMaxKeyCode() >> 16) + 110, (char) (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), m2812(41 - View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getEdgeSlop() >> 16) + 200, (char) (-1 - TextUtils.indexOf("", '0'))).intern());
        ee r0 = m2807(list, m2812(1 - (ViewConfiguration.getTapTimeout() >> 16), 43 - Color.alpha(0), (char) (Process.getGidForName("") + 1)).intern());
        ee r2 = m2819(list);
        m2818(list, m2812(TextUtils.indexOf("", "") + 1, 43 - TextUtils.indexOf("", "", 0, 0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), (Object) r2, m2812(33 - (ViewConfiguration.getWindowTouchSlop() >> 8), 241 - (ViewConfiguration.getTapTimeout() >> 16), (char) (38048 - (ViewConfiguration.getFadingEdgeLength() >> 16))).intern());
        fq r10 = m2814((fq) new fr(r0, r2, m2807(list, m2812(TextUtils.getOffsetAfter("", 0) + 1, 151 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 57091)).intern()), m2815(list)));
        int i = f1795 + 119;
        f1796 = i % 128;
        if (i % 2 != 0) {
            return r10;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x01c3, code lost:
        switch(r16) {
            case 0: goto L_0x0269;
            case 1: goto L_0x0262;
            case 2: goto L_0x025b;
            case 3: goto L_0x0254;
            case 4: goto L_0x024d;
            case 5: goto L_0x0246;
            case 6: goto L_0x023f;
            case 7: goto L_0x0238;
            case 8: goto L_0x0224;
            case 9: goto L_0x021d;
            default: goto L_0x01c6;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x01c6, code lost:
        r0.f1802--;
        r1 = m2819(r20);
        m2818(r20, m2812((android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 43 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (1 - (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)))).intern(), (java.lang.Object) r1, m2812(30 - android.text.TextUtils.lastIndexOf("", '0'), 79 - (android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (48857 - (android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16))).intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x021c, code lost:
        return m2814((com.ironsource.adqualitysdk.sdk.i.fq) new com.ironsource.adqualitysdk.sdk.i.fs(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x021d, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0223, code lost:
        return m2794(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0224, code lost:
        r4 = r20;
        r1 = m2793(r20);
        r2 = f1796 + 5;
        f1795 = r2 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0232, code lost:
        if ((r2 % 2) == 0) goto L_0x0237;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0234, code lost:
        r2 = 60 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0237, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0238, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x023e, code lost:
        return m2789(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x023f, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0245, code lost:
        return m2787(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0246, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x024c, code lost:
        return m2792(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x024d, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0253, code lost:
        return m2791(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0254, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x025a, code lost:
        return m2790(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x025b, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0261, code lost:
        return m2811(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0262, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0268, code lost:
        return m2799(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0273, code lost:
        return m2814((com.ironsource.adqualitysdk.sdk.i.fq) new com.ironsource.adqualitysdk.sdk.i.fs((com.ironsource.adqualitysdk.sdk.i.ee) null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0072, code lost:
        r16 = 4;
     */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.fq m2815(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r20) {
        /*
            r19 = this;
            r0 = r19
            com.ironsource.adqualitysdk.sdk.i.dy r1 = r19.m2779(r20)
            java.lang.String r1 = r1.m2864()
            int r2 = r1.hashCode()
            r4 = 6
            r6 = 0
            r8 = 8
            r9 = 3
            r10 = -1
            r11 = 0
            r12 = 48
            r13 = 5
            r14 = 2
            r15 = 1
            java.lang.String r5 = ""
            r3 = 0
            switch(r2) {
                case -934396624: goto L_0x0194;
                case -567202649: goto L_0x0171;
                case 59: goto L_0x0145;
                case 123: goto L_0x0120;
                case 3357: goto L_0x00f6;
                case 101577: goto L_0x00ce;
                case 115131: goto L_0x00a3;
                case 116519: goto L_0x007a;
                case 94001407: goto L_0x0047;
                case 113101617: goto L_0x0023;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x01c1
        L_0x0023:
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)
            int r2 = r2 + r13
            int r4 = android.view.KeyEvent.normalizeMetaState(r3)
            int r4 = r4 + 49
            int r8 = android.view.View.getDefaultSize(r3, r3)
            int r8 = r8 + 16969
            char r8 = (char) r8
            java.lang.String r2 = m2812(r2, r4, r8)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            r16 = r9
            goto L_0x01c3
        L_0x0047:
            int r2 = android.text.TextUtils.getOffsetBefore(r5, r3)
            int r2 = r2 + r13
            int r4 = android.text.TextUtils.lastIndexOf(r5, r12)
            int r4 = 59 - r4
            int r8 = android.view.MotionEvent.axisFromString(r5)
            int r8 = -1 - r8
            char r8 = (char) r8
            java.lang.String r2 = m2812(r2, r4, r8)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            int r1 = f1796
            int r1 = r1 + 79
            int r2 = r1 % 128
            f1795 = r2
            int r1 = r1 % r14
            if (r1 == 0) goto L_0x0076
        L_0x0072:
            r16 = 4
            goto L_0x01c3
        L_0x0076:
            r16 = r13
            goto L_0x01c3
        L_0x007a:
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            int r9 = r9 - r2
            int r2 = android.view.View.resolveSizeAndState(r3, r3, r3)
            int r2 = 76 - r2
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r4 = r4 >> r8
            r8 = 58336(0xe3e0, float:8.1746E-41)
            int r8 = r8 - r4
            char r4 = (char) r8
            java.lang.String r2 = m2812(r9, r2, r4)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            r1 = 9
            r16 = r1
            goto L_0x01c3
        L_0x00a3:
            float r2 = android.util.TypedValue.complexToFraction(r3, r11, r11)
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            int r9 = r9 - r2
            int r2 = android.os.Process.getThreadPriority(r3)
            int r2 = r2 + 20
            int r2 = r2 >> r4
            int r2 = r2 + 73
            int r4 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r4 = r4 >> 16
            int r4 = 2581 - r4
            char r4 = (char) r4
            java.lang.String r2 = m2812(r9, r2, r4)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            r16 = r8
            goto L_0x01c3
        L_0x00ce:
            long r8 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            int r2 = r2 + r14
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r4 = r4 >> 16
            int r4 = r4 + 46
            int r8 = android.text.TextUtils.lastIndexOf(r5, r12, r3, r3)
            int r8 = r8 + r15
            char r8 = (char) r8
            java.lang.String r2 = m2812(r2, r4, r8)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            r1 = r1 ^ r15
            if (r1 == r15) goto L_0x01c1
            r16 = r14
            goto L_0x01c3
        L_0x00f6:
            int r2 = android.view.View.MeasureSpec.getMode(r3)
            int r2 = r2 + r14
            int r4 = android.view.View.resolveSize(r3, r3)
            int r4 = 44 - r4
            int r8 = android.text.TextUtils.indexOf(r5, r5)
            char r8 = (char) r8
            java.lang.String r2 = m2812(r2, r4, r8)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            int r1 = f1796
            int r1 = r1 + 11
            int r1 = r1 % 128
            f1795 = r1
            r16 = r15
            goto L_0x01c3
        L_0x0120:
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            int r2 = r2 + r15
            int r4 = android.view.View.MeasureSpec.getMode(r3)
            long r8 = android.os.SystemClock.currentThreadTimeMillis()
            r17 = -1
            int r8 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            int r8 = r8 + r10
            char r8 = (char) r8
            java.lang.String r2 = m2812(r2, r4, r8)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            r16 = 7
            goto L_0x01c3
        L_0x0145:
            long r8 = android.os.SystemClock.uptimeMillis()
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            int r4 = android.view.KeyEvent.normalizeMetaState(r3)
            int r4 = 43 - r4
            int r8 = android.view.ViewConfiguration.getLongPressTimeout()
            int r8 = r8 >> 16
            char r8 = (char) r8
            java.lang.String r2 = m2812(r2, r4, r8)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            int r1 = f1795
            int r1 = r1 + 11
            int r1 = r1 % 128
            f1796 = r1
            r16 = r3
            goto L_0x01c3
        L_0x0171:
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r2 = r2 >> 16
            int r8 = r8 - r2
            int r2 = android.view.Gravity.getAbsoluteGravity(r3, r3)
            int r2 = 65 - r2
            int r9 = android.graphics.Color.green(r3)
            char r9 = (char) r9
            java.lang.String r2 = m2812(r8, r2, r9)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            r16 = r4
            goto L_0x01c3
        L_0x0194:
            int r2 = android.text.TextUtils.indexOf(r5, r12)
            r4 = 7
            int r2 = r2 + r4
            int r4 = android.os.Process.getGidForName(r5)
            int r4 = r4 + 55
            r8 = 40484(0x9e24, float:5.673E-41)
            int r9 = android.text.TextUtils.getOffsetBefore(r5, r3)
            int r9 = r9 + r8
            char r8 = (char) r9
            java.lang.String r2 = m2812(r2, r4, r8)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01c1
            int r1 = f1795
            int r1 = r1 + 101
            int r1 = r1 % 128
            f1796 = r1
            goto L_0x0072
        L_0x01c1:
            r16 = r10
        L_0x01c3:
            switch(r16) {
                case 0: goto L_0x0269;
                case 1: goto L_0x0262;
                case 2: goto L_0x025b;
                case 3: goto L_0x0254;
                case 4: goto L_0x024d;
                case 5: goto L_0x0246;
                case 6: goto L_0x023f;
                case 7: goto L_0x0238;
                case 8: goto L_0x0224;
                case 9: goto L_0x021d;
                default: goto L_0x01c6;
            }
        L_0x01c6:
            int r1 = r0.f1802
            int r1 = r1 - r15
            r0.f1802 = r1
            com.ironsource.adqualitysdk.sdk.i.ee r1 = r19.m2819((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r20)
            float r2 = android.media.AudioTrack.getMaxVolume()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r3 = r3 >> 16
            int r3 = 43 - r3
            long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            int r15 = r15 - r4
            char r4 = (char) r15
            java.lang.String r2 = m2812(r2, r3, r4)
            java.lang.String r2 = r2.intern()
            int r3 = android.text.TextUtils.lastIndexOf(r5, r12)
            int r3 = 30 - r3
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r4 = r4 >> 16
            int r4 = 79 - r4
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r5 = r5 >> 16
            r6 = 48857(0xbed9, float:6.8463E-41)
            int r6 = r6 - r5
            char r5 = (char) r6
            java.lang.String r3 = m2812(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            r4 = r20
            r0.m2818((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r4, (java.lang.String) r2, (java.lang.Object) r1, (java.lang.String) r3)
            com.ironsource.adqualitysdk.sdk.i.fs r2 = new com.ironsource.adqualitysdk.sdk.i.fs
            r2.<init>(r1)
            com.ironsource.adqualitysdk.sdk.i.fq r1 = m2814((com.ironsource.adqualitysdk.sdk.i.fq) r2)
            return r1
        L_0x021d:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r19.m2794(r20)
            return r1
        L_0x0224:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r19.m2793(r20)
            int r2 = f1796
            int r2 = r2 + r13
            int r4 = r2 % 128
            f1795 = r4
            int r2 = r2 % r14
            if (r2 == 0) goto L_0x0237
            r2 = 60
            int r2 = r2 / r3
        L_0x0237:
            return r1
        L_0x0238:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fk r1 = r19.m2789(r20)
            return r1
        L_0x023f:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r19.m2787(r20)
            return r1
        L_0x0246:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r19.m2792(r20)
            return r1
        L_0x024d:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r19.m2791(r20)
            return r1
        L_0x0254:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r19.m2790(r20)
            return r1
        L_0x025b:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r19.m2811((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r20)
            return r1
        L_0x0262:
            r4 = r20
            com.ironsource.adqualitysdk.sdk.i.fq r1 = r19.m2799((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r20)
            return r1
        L_0x0269:
            com.ironsource.adqualitysdk.sdk.i.fs r1 = new com.ironsource.adqualitysdk.sdk.i.fs
            r2 = 0
            r1.<init>(r2)
            com.ironsource.adqualitysdk.sdk.i.fq r1 = m2814((com.ironsource.adqualitysdk.sdk.i.fq) r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2815(java.util.List):com.ironsource.adqualitysdk.sdk.i.fq");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0019, code lost:
        if (m2778(r7).m2860(r8) == false) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0024, code lost:
        if (m2778(r7).m2860(r8) == false) goto L_0x0026;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.ee m2807(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r7, java.lang.String r8) {
        /*
            r6 = this;
            int r0 = f1796
            int r0 = r0 + 23
            int r1 = r0 % 128
            f1795 = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x001c
            com.ironsource.adqualitysdk.sdk.i.dy r0 = r6.m2778(r7)
            boolean r0 = r0.m2860(r8)
            r3 = 37
            int r3 = r3 / r1
            if (r0 != 0) goto L_0x0053
            goto L_0x0026
        L_0x001c:
            com.ironsource.adqualitysdk.sdk.i.dy r0 = r6.m2778(r7)
            boolean r0 = r0.m2860(r8)
            if (r0 != 0) goto L_0x0053
        L_0x0026:
            com.ironsource.adqualitysdk.sdk.i.ee r2 = r6.m2819((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r7)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()
            int r3 = r3 >> 16
            int r3 = r3 + 36
            int r1 = android.view.KeyEvent.normalizeMetaState(r1)
            int r1 = r1 + 274
            java.lang.String r4 = ""
            int r4 = android.view.KeyEvent.keyCodeFromString(r4)
            r5 = 51117(0xc7ad, float:7.163E-41)
            int r5 = r5 - r4
            char r4 = (char) r5
            java.lang.String r1 = m2812(r3, r1, r4)
            java.lang.String r0 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.cWbN6pumKk(r0, r1, r8)
            r6.m2818((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r7, (java.lang.String) r8, (java.lang.Object) r2, (java.lang.String) r0)
        L_0x0053:
            int r7 = f1795
            int r7 = r7 + 105
            int r7 = r7 % 128
            f1796 = r7
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2807(java.util.List, java.lang.String):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003c, code lost:
        if (r10 != 3968) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0058, code lost:
        if (r10 != 3968) goto L_0x00b3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00cb  */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.ironsource.adqualitysdk.sdk.i.ee m2819(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r13) {
        /*
            r12 = this;
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r12.m2785(r13)
            boolean r1 = r12.m2777(r13)
            if (r1 == 0) goto L_0x00d9
            int r1 = f1795
            int r1 = r1 + 35
            int r2 = r1 % 128
            f1796 = r2
            int r1 = r1 % 2
            r2 = 48
            r3 = 3968(0xf80, float:5.56E-42)
            r4 = 1216(0x4c0, float:1.704E-42)
            r5 = 1
            java.lang.String r6 = ""
            r7 = -1
            r8 = 0
            if (r1 != 0) goto L_0x0040
            java.lang.String r1 = r12.f1801
            int r9 = r0.m2891()
            com.ironsource.adqualitysdk.sdk.i.dm r1 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r1, r9)
            com.ironsource.adqualitysdk.sdk.i.dy r9 = r12.m2779(r13)
            java.lang.String r9 = r9.m2864()
            int r10 = r9.hashCode()
            r11 = 37
            int r11 = r11 / r8
            if (r10 == r4) goto L_0x0086
            if (r10 == r3) goto L_0x005b
            goto L_0x00b3
        L_0x0040:
            java.lang.String r1 = r12.f1801
            int r9 = r0.m2891()
            com.ironsource.adqualitysdk.sdk.i.dm r1 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r1, r9)
            com.ironsource.adqualitysdk.sdk.i.dy r9 = r12.m2779(r13)
            java.lang.String r9 = r9.m2864()
            int r10 = r9.hashCode()
            if (r10 == r4) goto L_0x0086
            if (r10 == r3) goto L_0x005b
            goto L_0x00b3
        L_0x005b:
            int r3 = android.view.View.resolveSizeAndState(r8, r8, r8)
            int r3 = r3 + 2
            int r4 = android.view.MotionEvent.axisFromString(r6)
            int r4 = 766 - r4
            int r2 = android.text.TextUtils.indexOf(r6, r2, r8)
            int r2 = -1 - r2
            char r2 = (char) r2
            java.lang.String r2 = m2812(r3, r4, r2)
            java.lang.String r2 = r2.intern()
            boolean r2 = r9.equals(r2)
            if (r2 == 0) goto L_0x00b3
            int r2 = f1796
            int r2 = r2 + 63
            int r2 = r2 % 128
            f1795 = r2
            r7 = r5
            goto L_0x00b3
        L_0x0086:
            int r3 = android.text.TextUtils.indexOf(r6, r6, r8)
            int r3 = r3 + 2
            r4 = 0
            float r10 = android.graphics.PointF.length(r4, r4)
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            int r4 = r4 + 765
            int r2 = android.text.TextUtils.indexOf(r6, r2, r8, r8)
            int r2 = -1 - r2
            char r2 = (char) r2
            java.lang.String r2 = m2812(r3, r4, r2)
            java.lang.String r2 = r2.intern()
            boolean r2 = r9.equals(r2)
            if (r2 == 0) goto L_0x00b3
            int r2 = f1795
            int r2 = r2 + 77
            int r2 = r2 % 128
            f1796 = r2
            r7 = r8
        L_0x00b3:
            if (r7 == 0) goto L_0x00cb
            if (r7 == r5) goto L_0x00bd
            int r13 = r12.f1802
            int r13 = r13 - r5
            r12.f1802 = r13
            return r0
        L_0x00bd:
            com.ironsource.adqualitysdk.sdk.i.fb r2 = new com.ironsource.adqualitysdk.sdk.i.fb
            com.ironsource.adqualitysdk.sdk.i.ee r13 = r12.m2819((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r13)
            r2.<init>(r0, r13, r1)
            com.ironsource.adqualitysdk.sdk.i.ee r13 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r13
        L_0x00cb:
            com.ironsource.adqualitysdk.sdk.i.em r2 = new com.ironsource.adqualitysdk.sdk.i.em
            com.ironsource.adqualitysdk.sdk.i.ee r13 = r12.m2819((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r13)
            r2.<init>(r0, r13, r1)
            com.ironsource.adqualitysdk.sdk.i.ee r13 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r2)
            return r13
        L_0x00d9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2819(java.util.List):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:9|10|11) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x005c, code lost:
        return m2796((com.ironsource.adqualitysdk.sdk.i.ee) new com.ironsource.adqualitysdk.sdk.i.fe(java.lang.Long.valueOf(java.lang.Long.parseLong(r5.m2864())), r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0061, code lost:
        if (r5.m2858() == false) goto L_0x0079;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0078, code lost:
        return m2796((com.ironsource.adqualitysdk.sdk.i.ee) new com.ironsource.adqualitysdk.sdk.i.fh(java.lang.Double.valueOf(java.lang.Double.parseDouble(r5.m2864())), r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x007d, code lost:
        if (r5.m2857() == false) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007f, code lost:
        r5 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) new com.ironsource.adqualitysdk.sdk.i.fi(java.lang.Boolean.valueOf(java.lang.Boolean.parseBoolean(r5.m2864())), r0));
        f1796 = (f1795 + 5) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x009c, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00aa, code lost:
        return m2796((com.ironsource.adqualitysdk.sdk.i.ee) new com.ironsource.adqualitysdk.sdk.i.fl(r5.m2864(), r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001e, code lost:
        if (r5.m2854() != false) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002f, code lost:
        if (r5.m2854() != false) goto L_0x0031;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0047 */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.ee m2810(com.ironsource.adqualitysdk.sdk.i.dy r5) {
        /*
            r4 = this;
            int r0 = f1795
            int r0 = r0 + 75
            int r1 = r0 % 128
            f1796 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0021
            java.lang.String r0 = r4.f1801
            int r1 = r5.m2861()
            com.ironsource.adqualitysdk.sdk.i.dm r0 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r0, r1)
            boolean r1 = r5.m2854()
            r2 = 98
            int r2 = r2 / 0
            if (r1 == 0) goto L_0x005d
            goto L_0x0031
        L_0x0021:
            java.lang.String r0 = r4.f1801
            int r1 = r5.m2861()
            com.ironsource.adqualitysdk.sdk.i.dm r0 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r0, r1)
            boolean r1 = r5.m2854()
            if (r1 == 0) goto L_0x005d
        L_0x0031:
            com.ironsource.adqualitysdk.sdk.i.fg r1 = new com.ironsource.adqualitysdk.sdk.i.fg     // Catch:{ Exception -> 0x0047 }
            java.lang.String r2 = r5.m2864()     // Catch:{ Exception -> 0x0047 }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ Exception -> 0x0047 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x0047 }
            r1.<init>(r2, r0)     // Catch:{ Exception -> 0x0047 }
            com.ironsource.adqualitysdk.sdk.i.ee r5 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r1)     // Catch:{ Exception -> 0x0047 }
            return r5
        L_0x0047:
            com.ironsource.adqualitysdk.sdk.i.fe r1 = new com.ironsource.adqualitysdk.sdk.i.fe     // Catch:{ Exception -> 0x009d }
            java.lang.String r2 = r5.m2864()     // Catch:{ Exception -> 0x009d }
            long r2 = java.lang.Long.parseLong(r2)     // Catch:{ Exception -> 0x009d }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ Exception -> 0x009d }
            r1.<init>(r2, r0)     // Catch:{ Exception -> 0x009d }
            com.ironsource.adqualitysdk.sdk.i.ee r5 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r1)     // Catch:{ Exception -> 0x009d }
            return r5
        L_0x005d:
            boolean r1 = r5.m2858()
            if (r1 == 0) goto L_0x0079
            com.ironsource.adqualitysdk.sdk.i.fh r1 = new com.ironsource.adqualitysdk.sdk.i.fh
            java.lang.String r5 = r5.m2864()
            double r2 = java.lang.Double.parseDouble(r5)
            java.lang.Double r5 = java.lang.Double.valueOf(r2)
            r1.<init>(r5, r0)
            com.ironsource.adqualitysdk.sdk.i.ee r5 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r1)
            return r5
        L_0x0079:
            boolean r1 = r5.m2857()
            if (r1 == 0) goto L_0x009d
            com.ironsource.adqualitysdk.sdk.i.fi r1 = new com.ironsource.adqualitysdk.sdk.i.fi
            java.lang.String r5 = r5.m2864()
            boolean r5 = java.lang.Boolean.parseBoolean(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r1.<init>(r5, r0)
            com.ironsource.adqualitysdk.sdk.i.ee r5 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r1)
            int r0 = f1795
            int r0 = r0 + 5
            int r0 = r0 % 128
            f1796 = r0
            return r5
        L_0x009d:
            com.ironsource.adqualitysdk.sdk.i.fl r1 = new com.ironsource.adqualitysdk.sdk.i.fl
            java.lang.String r5 = r5.m2864()
            r1.<init>(r5, r0)
            com.ironsource.adqualitysdk.sdk.i.ee r5 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2810(com.ironsource.adqualitysdk.sdk.i.dy):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ee m2798(ee eeVar, List<dy> list) {
        f1795 = (f1796 + 11) % 128;
        ee r0 = m2819(list);
        m2818(list, m2812((ViewConfiguration.getJumpTapTimeout() >> 16) + 1, 811 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (10414 - Gravity.getAbsoluteGravity(0, 0))).intern(), (Object) r0, m2812(KeyEvent.getDeadChar(0, 0) + 35, 956 - View.MeasureSpec.getMode(0), (char) (50687 - View.MeasureSpec.getMode(0))).intern());
        dy r1 = m2779(list);
        dm r2 = dm.m2736(this.f1801, r1.m2861());
        if (r1.m2860(m2812(1 - Color.red(0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 790, (char) (54635 - (KeyEvent.getMaxKeyCode() >> 16))).intern())) {
            ee r8 = m2796((ee) new eg(eeVar, r0, m2819(list), r2));
            f1795 = (f1796 + 35) % 128;
            return r8;
        }
        this.f1802--;
        return m2796((ee) new eh(eeVar, r0, r2));
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m2797(String str, String str2, Object obj, String str3) {
        String str4;
        f1795 = (f1796 + 89) % 128;
        String str5 = "";
        if (obj != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(m2812(Color.argb(0, 0, 0, 0) + 7, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1239, (char) (View.combineMeasuredStates(0, 0) + 38707)).intern());
            sb.append(obj);
            str4 = sb.toString();
        } else {
            str4 = str5;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m2812((ViewConfiguration.getEdgeSlop() >> 16) + 9, Color.red(0) + 1246, (char) (19495 - TextUtils.indexOf(str5, '0', 0))).intern());
        sb2.append(str);
        sb2.append(str4);
        sb2.append(m2812(TextUtils.indexOf(str5, str5, 0) + 14, (Process.myPid() >> 22) + 1255, (char) (TextUtils.lastIndexOf(str5, '0', 0, 0) + 1)).intern());
        sb2.append(str2);
        if (str3 != null) {
            str5 = C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m2812(3 - View.getDefaultSize(0, 0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1269, (char) View.getDefaultSize(0, 0)), str3);
        } else {
            f1795 = (f1796 + 93) % 128;
        }
        sb2.append(str5);
        return sb2.toString();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private ee m2806(ee eeVar, List<dy> list) {
        int i = f1795 + 69;
        f1796 = i % 128;
        List<ee> list2 = null;
        if (i % 2 != 0) {
            dy r0 = m2779(list);
            if (!r0.m2852()) {
                StringBuilder sb = new StringBuilder();
                sb.append(m2812(View.MeasureSpec.makeMeasureSpec(0, 0) + 28, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 865, (char) View.MeasureSpec.getSize(0)).intern());
                sb.append(r0);
                m2817(sb.toString(), (Throwable) null);
            }
            String r7 = r0.m2864();
            dy r02 = m2779(list);
            if (!(!r02.m2860(m2812(1 - TextUtils.getOffsetBefore("", 0), 773 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (TextUtils.getTrimmedLength("") + 18785)).intern()))) {
                f1796 = (f1795 + 9) % 128;
                list2 = m2783(list);
                m2818(list, m2812(1 - View.MeasureSpec.getSize(0), 110 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) ExpandableListView.getPackedPositionGroup(0)).intern(), (Object) list2, m2812(Drawable.resolveOpacity(0, 0) + 63, 893 - View.MeasureSpec.getSize(0), (char) View.resolveSizeAndState(0, 0, 0)).intern());
            } else if (!r02.m2860(m2812(1 - View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 110, (char) (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                this.f1802--;
                return m2796((ee) new ea(eeVar, r7, dm.m2736(r7, r02.m2861())));
            }
            return m2796((ee) new ed(eeVar, r7, list2, m2800(list, m2812(1 - (ViewConfiguration.getKeyRepeatDelay() >> 16), ExpandableListView.getPackedPositionType(0) + 151, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 57091)).intern()), dm.m2736(r7, r02.m2861())));
        }
        m2779(list).m2852();
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m2812(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f1797[i2 + i3]) ^ (((long) i3) * f1798)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private List<ee> m2800(List<dy> list, String str) {
        List<ee> r2 = m2801(list, str, new e<ee>() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* synthetic */ Object m2821(List list) {
                return ds.this.m2819((List<dy>) list);
            }
        });
        f1795 = (f1796 + 103) % 128;
        return r2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private <T> List<T> m2801(List<dy> list, String str, e<T> eVar) {
        ArrayList arrayList = new ArrayList();
        if (!m2779(list).m2860(str)) {
            f1796 = (f1795 + 69) % 128;
            this.f1802--;
            arrayList.add(eVar.m2829(list));
            dy r1 = m2779(list);
            while (r1.m2860(m2812(View.getDefaultSize(0, 0) + 1, ImageFormat.getBitsPerPixel(0) + 1121, (char) (7962 - Color.red(0))).intern())) {
                int i = f1796 + 107;
                f1795 = i % 128;
                if (i % 2 == 0) {
                    arrayList.add(eVar.m2829(list));
                    r1 = m2779(list);
                } else {
                    arrayList.add(eVar.m2829(list));
                    m2779(list);
                    throw null;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m2812(22 - (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.getCapsMode("", 0, 0) + 1121, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 17240)).intern());
            sb.append(str);
            m2816(r1, str, (Object) arrayList, C5436HISPj7KHQ7.OooOOOo(sb, m2812(1 - (ViewConfiguration.getJumpTapTimeout() >> 16), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 1142, (char) TextUtils.indexOf("", "", 0, 0))));
            f1796 = (f1795 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        }
        return arrayList;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2818(List<dy> list, String str, Object obj, String str2) {
        f1796 = (f1795 + 47) % 128;
        m2816(m2779(list), str, obj, str2);
        int i = f1796 + 101;
        f1795 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2816(dy dyVar, String str, Object obj, String str2) {
        f1795 = (f1796 + 85) % 128;
        if (!dyVar.m2860(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(m2812((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1, 1143 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 1)).intern());
            sb.append(str);
            String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2812(1 - View.MeasureSpec.makeMeasureSpec(0, 0), 1142 - TextUtils.indexOf("", '0', 0, 0), (char) TextUtils.getCapsMode("", 0, 0)));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m2812(1 - (ViewConfiguration.getLongPressTimeout() >> 16), 1143 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)))).intern());
            sb2.append(dyVar.m2864());
            m2803(m2797(OooOOOo, C5436HISPj7KHQ7.OooOOOo(sb2, m2812(TextUtils.getOffsetBefore("", 0) + 1, TextUtils.indexOf("", "") + 1143, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 1))), obj, str2));
        }
        f1796 = (f1795 + 119) % 128;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00f0  */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.ee m2805(com.ironsource.adqualitysdk.sdk.i.dy r10, java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r11) {
        /*
            r9 = this;
            java.lang.String r0 = r10.m2864()
            int r1 = r0.hashCode()
            r2 = 3392903(0x33c587, float:4.75447E-39)
            r3 = 48
            r4 = 1
            java.lang.String r5 = ""
            r6 = 0
            if (r1 == r2) goto L_0x0047
            r2 = 109801339(0x68b6f7b, float:5.2449795E-35)
            if (r1 == r2) goto L_0x0019
            goto L_0x0073
        L_0x0019:
            int r1 = android.view.Gravity.getAbsoluteGravity(r6, r6)
            int r1 = r1 + 5
            int r2 = android.view.View.MeasureSpec.getMode(r6)
            int r2 = r2 + 995
            r7 = 49964(0xc32c, float:7.0014E-41)
            int r8 = android.text.TextUtils.lastIndexOf(r5, r3, r6, r6)
            int r7 = r7 - r8
            char r7 = (char) r7
            java.lang.String r1 = m2812(r1, r2, r7)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r4
            if (r0 == r4) goto L_0x0073
            int r0 = f1795
            int r0 = r0 + 3
            int r0 = r0 % 128
            f1796 = r0
            r0 = r4
            goto L_0x0074
        L_0x0047:
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r1 = 4 - r1
            int r2 = android.text.TextUtils.indexOf(r5, r5, r6)
            int r2 = r2 + 991
            int r7 = android.view.View.combineMeasuredStates(r6, r6)
            char r7 = (char) r7
            java.lang.String r1 = m2812(r1, r2, r7)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r4
            if (r0 == r4) goto L_0x0073
            int r0 = f1795
            int r0 = r0 + 99
            int r0 = r0 % 128
            f1796 = r0
            r0 = r6
            goto L_0x0074
        L_0x0073:
            r0 = -1
        L_0x0074:
            if (r0 == 0) goto L_0x00f0
            if (r0 == r4) goto L_0x007a
            r10 = 0
            return r10
        L_0x007a:
            long r0 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r7 = 0
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            int r1 = r1 + 788
            r2 = 50139(0xc3db, float:7.026E-41)
            int r3 = android.text.TextUtils.indexOf(r5, r3)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r0 = m2812(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            int r1 = android.view.View.getDefaultSize(r6, r6)
            int r1 = 47 - r1
            int r2 = android.view.KeyEvent.getMaxKeyCode()
            int r2 = r2 >> 16
            int r2 = 1000 - r2
            int r3 = android.text.TextUtils.indexOf(r5, r5)
            char r3 = (char) r3
            java.lang.String r1 = m2812(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            r9.m2818((java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r11, (java.lang.String) r0, (java.lang.Object) r10, (java.lang.String) r1)
            com.ironsource.adqualitysdk.sdk.i.el r0 = new com.ironsource.adqualitysdk.sdk.i.el
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 5
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r7)
            int r2 = 995 - r2
            r3 = 49965(0xc32d, float:7.0016E-41)
            int r4 = android.text.TextUtils.getTrimmedLength(r5)
            int r3 = r3 - r4
            char r3 = (char) r3
            java.lang.String r1 = m2812(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            java.lang.String r2 = r9.f1801
            int r10 = r10.m2861()
            com.ironsource.adqualitysdk.sdk.i.dm r10 = com.ironsource.adqualitysdk.sdk.i.dm.m2736(r2, r10)
            r0.<init>(r1, r10)
            com.ironsource.adqualitysdk.sdk.i.ee r10 = m2796((com.ironsource.adqualitysdk.sdk.i.ee) r0)
            com.ironsource.adqualitysdk.sdk.i.ee r10 = r9.m2806((com.ironsource.adqualitysdk.sdk.i.ee) r10, (java.util.List<com.ironsource.adqualitysdk.sdk.i.dy>) r11)
            return r10
        L_0x00f0:
            com.ironsource.adqualitysdk.sdk.i.fn r10 = com.ironsource.adqualitysdk.sdk.i.fn.m2975()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m2805(com.ironsource.adqualitysdk.sdk.i.dy, java.util.List):com.ironsource.adqualitysdk.sdk.i.ee");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2817(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(m2812((ViewConfiguration.getLongPressTimeout() >> 16) + 7, 1273 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) TextUtils.getTrimmedLength("")).intern());
        sb.append(this.f1803);
        sb.append(m2812((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 1, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 786, (char) (64924 - Color.alpha(0))).intern());
        sb.append(this.f1801);
        cq.m2437(sb.toString(), str, th);
        throw new RuntimeException(m2812(29 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), -16775937 - Color.rgb(0, 0, 0), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 15697)).intern(), th);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2804(List<dy> list, String str, String str2) {
        f1796 = (f1795 + 101) % 128;
        m2818(list, str, (Object) null, str2);
        f1796 = (f1795 + 41) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2802(dy dyVar, dy.e eVar, Object obj, String str) {
        f1795 = (f1796 + 53) % 128;
        if (!dyVar.m2862().equals(eVar)) {
            int i = f1795 + 117;
            f1796 = i % 128;
            int i2 = i % 2;
            m2803(m2797(eVar.toString(), dyVar.m2862().toString(), obj, str));
            if (i2 == 0) {
                int i3 = 16 / 0;
            }
            f1795 = (f1796 + 73) % 128;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2803(String str) {
        int i = f1795 + 69;
        f1796 = i % 128;
        int i2 = i % 2;
        m2817(str, (Throwable) null);
        if (i2 == 0) {
            int i3 = 63 / 0;
        }
    }
}
