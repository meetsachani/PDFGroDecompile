package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class dk extends cz implements ck {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static int f1714 = 0;

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static int f1715 = 1;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static char f1716 = 0;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static char[] f1717 = {'f', 53865, 42068, 30264, 18435, 6895, 60634, 48801, 36997, 25234, '.', 17597, 38563, 57494, 13005, 3269, 24120, 43036, 64123, 54361, 9810, 29101, 17308, 40388, 61399, 14655, 2843, 's', 53881, 42060, 30233, 18453, 6888, 60609, 48805, 37012, 25241, 13692, 1914, 55605, 43800, 32255, 20427, 8626, 62391, 50614, 39029, 27229, 15401, 28972, 41778, 54535, 1874, 14686, 27555, 40330, 53230, 57823, 5074, 17463, 30257, 43134, 55891, 3252, 16000, 20729, 33532, 46333, 59710, 6934, 19810, 37087, 17109, 13536, 59065, 55480, 35442, 31841, 11806, ')', 62014, 42433, 38909, 30172, 42946, 53751, 942, 15791, 28517, 39286, 51977, 58686, 5929, 16598, 29418, 21727, 34517, 61664, 8872, 7344, 20033, 47207, 59917, 50209, 13877, 25050, 21484, 36277, 65444, 'g', 53881, 42060, 30212, 18460, 6893, 60619, 48801, 37005, 25241, 13686, 1856, 55577, 43784, 's', 53881, 42060, 30237, 18435, 6863, 60637, 48823, 37012, 25235, 13685, 'g', 53881, 42060, 30237, 18435, 6863, 60637, 48823, 37012, 25235, 13685, 'g', 53881, 42060, 30230, 18434, 6883, 60617, 48800, 36995, 25245, 13675, 1856, 55573, 43802, 32237, 20426, 8628, 62354, 50585, 39033, 27221, 't', 53875, 42098, 30247, 18463, 6882};

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f1718 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static long f1719 = -4450221366886739428L;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static long f1720 = -920228695133017383L;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private boolean f1721 = false;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean f1722;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String f1723 = "";

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f1724;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f1725;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private double f1726 = -1.0d;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private boolean m2713() {
        int i = f1714 + 77;
        int i2 = i % 128;
        f1715 = i2;
        if (i % 2 != 0) {
            boolean z = this.f1722;
            int i3 = i2 + 21;
            f1714 = i3 % 128;
            if (i3 % 2 == 0) {
                return z;
            }
            throw null;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private String m2714() {
        String str;
        f1714 = (f1715 + 33) % 128;
        if (m2713()) {
            f1714 = (f1715 + 65) % 128;
            str = m2723(10 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), ViewConfiguration.getLongPressTimeout() >> 16, (char) (Process.myPid() >> 22)).intern();
        } else {
            str = m2722((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 1, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 13623), "ぽ㢽㜂팵", "ƫ婣ꈭꉓ礈", "꫙驹냠").intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m2722(ViewConfiguration.getDoubleTapTimeout() >> 16, (char) TextUtils.getOffsetAfter("", 0), "쁡ᣳ嘵ி", "坍ᡧ鸆?뼶昵㠘䗯Țם", "꫙驹냠").intern());
        sb.append(this.f1723);
        return C5436HISPj7KHQ7.cWbN6pumKk(sb, m2723((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 10, (char) TextUtils.indexOf("", "")), str);
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private String m2715() {
        int i = f1715;
        String str = this.f1725;
        int i2 = i + 77;
        f1714 = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String m2716() {
        int i = (f1715 + 63) % 128;
        f1714 = i;
        String str = this.f1724;
        int i2 = i + 59;
        f1715 = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m2719(String str) {
        int i = f1715 + 97;
        int i2 = i % 128;
        f1714 = i2;
        int i3 = i % 2;
        this.f1723 = str;
        if (i3 == 0) {
            int i4 = i2 + 103;
            f1715 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Double m2721() {
        f1715 = (f1714 + 95) % 128;
        Double valueOf = Double.valueOf(this.f1726);
        f1714 = (f1715 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return valueOf;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m2726(Double d) {
        f1714 = (f1715 + 79) % 128;
        this.f1726 = d.doubleValue();
        int i = f1714 + 3;
        f1715 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m2727(String str) {
        int i = f1715 + 101;
        f1714 = i % 128;
        int i2 = i % 2;
        this.f1724 = str;
        if (i2 != 0) {
            int i3 = 65 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private String m2717() {
        int i = (f1715 + 101) % 128;
        f1714 = i;
        String str = this.f1723;
        f1715 = (i + 115) % 128;
        return str;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m2723(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f1717[i2 + i3]) ^ (((long) i3) * f1719)) ^ ((long) c)));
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

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m2724(String str) {
        int i = f1714 + 3;
        f1715 = i % 128;
        int i2 = i % 2;
        this.f1725 = str;
        if (i2 == 0) {
            throw null;
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0039 */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003f A[Catch:{ JSONException -> 0x0069 }] */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject m2725() {
        /*
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.i.ik.f2494     // Catch:{ JSONException -> 0x0039 }
            java.lang.String r3 = r6.f1724     // Catch:{ JSONException -> 0x0039 }
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x0039 }
            double r2 = r6.f1726     // Catch:{ JSONException -> 0x0039 }
            r4 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x0032
            int r4 = f1714
            int r4 = r4 + 53
            int r5 = r4 % 128
            f1715 = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L_0x002b
            java.lang.String r4 = com.ironsource.adqualitysdk.sdk.i.ik.f2441     // Catch:{ JSONException -> 0x0039 }
            r1.put(r4, r2)     // Catch:{ JSONException -> 0x0039 }
            goto L_0x0032
        L_0x002b:
            java.lang.String r4 = com.ironsource.adqualitysdk.sdk.i.ik.f2441     // Catch:{ JSONException -> 0x0039 }
            r1.put(r4, r2)     // Catch:{ JSONException -> 0x0039 }
            r0 = 0
            throw r0
        L_0x0032:
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.i.ik.f2444     // Catch:{ JSONException -> 0x0039 }
            java.lang.String r3 = r6.f1725     // Catch:{ JSONException -> 0x0039 }
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x0039 }
        L_0x0039:
            int r2 = r1.length()     // Catch:{ JSONException -> 0x0069 }
            if (r2 <= 0) goto L_0x0061
            boolean r2 = r6.f1721     // Catch:{ JSONException -> 0x0069 }
            if (r2 == 0) goto L_0x005c
            int r2 = f1714
            int r2 = r2 + 51
            int r3 = r2 % 128
            f1715 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L_0x0056
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.i.ik.f2445     // Catch:{ JSONException -> 0x0069 }
            r3 = 0
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x0069 }
            goto L_0x005c
        L_0x0056:
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.i.ik.f2445     // Catch:{ JSONException -> 0x0069 }
            r3 = 1
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x0069 }
        L_0x005c:
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.i.ik.f2443     // Catch:{ JSONException -> 0x0069 }
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x0069 }
        L_0x0061:
            int r1 = f1714
            int r1 = r1 + 53
            int r1 = r1 % 128
            f1715 = r1
        L_0x0069:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dk.m2725():org.json.JSONObject");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m2729(boolean z) {
        int i = f1714;
        this.f1721 = z;
        f1715 = (i + 27) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2718(boolean z) {
        int i = f1715;
        this.f1722 = z;
        int i2 = i + 83;
        f1714 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private boolean m2720() {
        int i = f1714 + 79;
        int i2 = i % 128;
        f1715 = i2;
        if (i % 2 != 0) {
            boolean z = this.f1721;
            int i3 = i2 + 71;
            f1714 = i3 % 128;
            if (i3 % 2 == 0) {
                return z;
            }
            throw null;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m2728(java.lang.String r18, java.util.List<java.lang.Object> r19, com.ironsource.adqualitysdk.sdk.i.ch r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            int r3 = f1715
            int r3 = r3 + 29
            int r4 = r3 % 128
            f1714 = r4
            r4 = 2
            int r3 = r3 % r4
            if (r3 != 0) goto L_0x0305
            int r3 = r18.hashCode()
            r9 = 8
            r10 = 7
            r11 = 13
            java.lang.String r13 = "꫙驹냠"
            r14 = 1
            r15 = 11
            r5 = 48
            r8 = 0
            java.lang.String r12 = ""
            r16 = -1
            r6 = 0
            switch(r3) {
                case -2010356102: goto L_0x0256;
                case -1679773410: goto L_0x0229;
                case -1457409854: goto L_0x01f6;
                case -1033133001: goto L_0x01bf;
                case -869156349: goto L_0x0198;
                case -303276684: goto L_0x0172;
                case 91962794: goto L_0x0147;
                case 701278346: goto L_0x011d;
                case 1006114614: goto L_0x00fb;
                case 1009851624: goto L_0x00d0;
                case 1314266045: goto L_0x00ab;
                case 1402845873: goto L_0x0087;
                case 1641431166: goto L_0x0052;
                case 1712841667: goto L_0x002f;
                default: goto L_0x002b;
            }
        L_0x002b:
            r4 = r16
            goto L_0x027d
        L_0x002f:
            int r3 = android.text.TextUtils.indexOf(r12, r5, r6)
            int r3 = r3 + r11
            int r4 = android.view.Gravity.getAbsoluteGravity(r6, r6)
            int r4 = 83 - r4
            int r5 = android.view.MotionEvent.axisFromString(r12)
            int r5 = 30138 - r5
            char r5 = (char) r5
            java.lang.String r3 = m2723(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            r4 = 5
            goto L_0x027d
        L_0x0052:
            r3 = -1406217278(0xffffffffac2ed3c2, float:-2.4844436E-12)
            int r5 = android.text.TextUtils.indexOf(r12, r5)
            int r5 = r5 + r3
            r3 = -16735361(0xffffffffff00a37f, float:-1.709901E38)
            int r7 = android.graphics.Color.rgb(r6, r6, r6)
            int r3 = r3 - r7
            char r3 = (char) r3
            java.lang.String r7 = "셯⻓羬蚣"
            java.lang.String r8 = "Ⓢ῝⮷⇣߲﫠䤙ᅻ龵摴紌颏츧῰蹁"
            java.lang.String r3 = m2722(r5, r3, r7, r8, r13)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            int r1 = f1715
            int r1 = r1 + 109
            int r3 = r1 % 128
            f1714 = r3
            int r1 = r1 % r4
            if (r1 == 0) goto L_0x0084
            r4 = 105(0x69, float:1.47E-43)
            goto L_0x027d
        L_0x0084:
            r4 = r10
            goto L_0x027d
        L_0x0087:
            int r3 = android.view.View.MeasureSpec.getMode(r6)
            int r3 = 11 - r3
            int r4 = android.view.KeyEvent.keyCodeFromString(r12)
            int r4 = r4 + 134
            float r5 = android.graphics.PointF.length(r8, r8)
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            char r5 = (char) r5
            java.lang.String r3 = m2723(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            r4 = r15
            goto L_0x027d
        L_0x00ab:
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r3 = r3 >> 16
            int r15 = r15 - r3
            int r3 = android.text.TextUtils.lastIndexOf(r12, r5)
            int r3 = r3 + 124
            int r4 = android.text.TextUtils.lastIndexOf(r12, r5, r6)
            int r4 = r4 + r14
            char r4 = (char) r4
            java.lang.String r3 = m2723(r15, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            r4 = 10
            goto L_0x027d
        L_0x00d0:
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r6)
            int r3 = 21 - r3
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r5 = r5 >> 16
            int r5 = r5 + 27
            int r7 = android.view.ViewConfiguration.getScrollBarSize()
            int r7 = r7 >> r9
            char r7 = (char) r7
            java.lang.String r3 = m2723(r3, r5, r7)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            int r1 = f1715
            int r1 = r1 + r15
            int r1 = r1 % 128
            f1714 = r1
            goto L_0x027d
        L_0x00fb:
            int r3 = android.view.View.resolveSizeAndState(r6, r6, r6)
            r4 = 48987(0xbf5b, float:6.8645E-41)
            int r5 = android.text.TextUtils.getOffsetAfter(r12, r6)
            int r5 = r5 + r4
            char r4 = (char) r5
            java.lang.String r5 = "分ᗨ寎县"
            java.lang.String r7 = "䟒Ჴ唤씣ꦬꎕ䛃ꈆ売浒編㜁猳"
            java.lang.String r3 = m2722(r3, r4, r5, r7, r13)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            r4 = r6
            goto L_0x027d
        L_0x011d:
            float r3 = android.graphics.PointF.length(r8, r8)
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            r4 = 2127396303(0x7ecd7dcf, float:1.3657249E38)
            int r4 = r4 - r3
            int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r3 = r3 >> 16
            r5 = 46433(0xb561, float:6.5066E-41)
            int r5 = r5 - r3
            char r3 = (char) r5
            java.lang.String r5 = "쾓쵽慾﮵"
            java.lang.String r7 = "쉦짜要弦퍻玡᱖핦ꣃ鹜캼ሟ獚䱵"
            java.lang.String r3 = m2722(r4, r3, r5, r7, r13)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            r4 = 6
            goto L_0x027d
        L_0x0147:
            int r3 = android.view.View.getDefaultSize(r6, r6)
            int r3 = r3 + 14
            int r4 = android.text.TextUtils.lastIndexOf(r12, r5, r6, r6)
            int r4 = r4 + 110
            int r5 = android.view.View.resolveSizeAndState(r6, r6, r6)
            char r5 = (char) r5
            java.lang.String r3 = m2723(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            int r1 = f1714
            int r1 = r1 + 101
            int r1 = r1 % 128
            f1715 = r1
            r4 = 9
            goto L_0x027d
        L_0x0172:
            int r3 = android.view.View.combineMeasuredStates(r6, r6)
            int r3 = r3 + 22
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r4 = r4 >> 16
            int r4 = 49 - r4
            int r5 = android.graphics.Color.green(r6)
            int r5 = r5 + 29003
            char r5 = (char) r5
            java.lang.String r3 = m2723(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            r4 = 3
            goto L_0x027d
        L_0x0198:
            float r3 = android.view.ViewConfiguration.getScrollFriction()
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            int r10 = r10 - r3
            long r3 = android.widget.ExpandableListView.getPackedPositionForChild(r6, r6)
            r7 = 0
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            int r3 = r3 + 167
            int r4 = android.graphics.Color.blue(r6)
            char r4 = (char) r4
            java.lang.String r3 = m2723(r10, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            r4 = r11
            goto L_0x027d
        L_0x01bf:
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r3 >> 16
            r4 = 12
            int r3 = r3 + r4
            int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r4 = r4 >> 24
            int r4 = 71 - r4
            int r5 = android.os.Process.getThreadPriority(r6)
            int r5 = r5 + 20
            r7 = 6
            int r5 = r5 >> r7
            r7 = 37036(0x90ac, float:5.1898E-41)
            int r5 = r5 + r7
            char r5 = (char) r5
            java.lang.String r3 = m2723(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            int r1 = f1714
            int r1 = r1 + 107
            int r1 = r1 % 128
            f1715 = r1
            r4 = 4
            goto L_0x027d
        L_0x01f6:
            int r3 = android.view.KeyEvent.normalizeMetaState(r6)
            int r3 = 16 - r3
            int r5 = android.text.TextUtils.indexOf(r12, r5)
            r7 = 12
            int r5 = r5 + r7
            int r7 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)
            int r7 = r7 + 17626
            char r7 = (char) r7
            java.lang.String r3 = m2723(r3, r5, r7)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            int r1 = f1714
            int r1 = r1 + 39
            int r3 = r1 % 128
            f1715 = r3
            int r1 = r1 % r4
            if (r1 != 0) goto L_0x0225
            r1 = r14
            goto L_0x0226
        L_0x0225:
            r1 = r6
        L_0x0226:
            r4 = r1 ^ 1
            goto L_0x027d
        L_0x0229:
            int r3 = android.text.TextUtils.indexOf(r12, r12, r6, r6)
            int r3 = 14 - r3
            float r4 = android.view.ViewConfiguration.getScrollFriction()
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            int r4 = 96 - r4
            int r5 = android.view.KeyEvent.normalizeMetaState(r6)
            int r5 = r5 + 21676
            char r5 = (char) r5
            java.lang.String r3 = m2723(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002b
            int r1 = f1715
            int r1 = r1 + 119
            int r1 = r1 % 128
            f1714 = r1
            r4 = r9
            goto L_0x027d
        L_0x0256:
            r7 = 12
            int r3 = android.text.TextUtils.indexOf(r12, r5)
            int r3 = r3 + 22
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r4 = (byte) r4
            int r4 = 144 - r4
            r8 = 0
            int r5 = android.widget.ExpandableListView.getPackedPositionType(r8)
            char r5 = (char) r5
            java.lang.String r3 = m2723(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == r14) goto L_0x027c
            goto L_0x002b
        L_0x027c:
            r4 = r7
        L_0x027d:
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            switch(r4) {
                case 0: goto L_0x02fa;
                case 1: goto L_0x02f5;
                case 2: goto L_0x02e3;
                case 3: goto L_0x02de;
                case 4: goto L_0x02d2;
                case 5: goto L_0x02cd;
                case 6: goto L_0x02bf;
                case 7: goto L_0x02b6;
                case 8: goto L_0x02ac;
                case 9: goto L_0x02a7;
                case 10: goto L_0x0291;
                case 11: goto L_0x029e;
                case 12: goto L_0x028c;
                case 13: goto L_0x0287;
                default: goto L_0x0284;
            }
        L_0x0284:
            r2 = 0
            goto L_0x0304
        L_0x0287:
            org.json.JSONObject r1 = r17.m2725()
            return r1
        L_0x028c:
            java.lang.String r1 = r17.m2714()
            return r1
        L_0x0291:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r6, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.m2729((boolean) r1)
        L_0x029e:
            boolean r1 = r17.m2720()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L_0x02a7:
            java.lang.String r1 = r17.m2715()
            return r1
        L_0x02ac:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r6, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2724(r1)
            goto L_0x0284
        L_0x02b6:
            boolean r1 = r17.m2713()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L_0x02bf:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r6, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.m2718((boolean) r1)
            goto L_0x0284
        L_0x02cd:
            java.lang.Double r1 = r17.m2721()
            return r1
        L_0x02d2:
            java.lang.Class<java.lang.Double> r1 = java.lang.Double.class
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r6, r1)
            java.lang.Double r1 = (java.lang.Double) r1
            r0.m2726(r1)
            goto L_0x0284
        L_0x02de:
            java.lang.String r1 = r17.m2717()
            return r1
        L_0x02e3:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r6, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2719((java.lang.String) r1)
            int r1 = f1715
            int r1 = r1 + 73
            int r1 = r1 % 128
            f1714 = r1
            goto L_0x0284
        L_0x02f5:
            java.lang.String r1 = r17.m2716()
            return r1
        L_0x02fa:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r6, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2727((java.lang.String) r1)
            goto L_0x0284
        L_0x0304:
            return r2
        L_0x0305:
            r2 = 0
            r18.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dk.m2728(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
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
    private static java.lang.String m2722(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
            long r5 = f1720     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f1718     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f1716     // Catch:{ all -> 0x007c }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dk.m2722(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
