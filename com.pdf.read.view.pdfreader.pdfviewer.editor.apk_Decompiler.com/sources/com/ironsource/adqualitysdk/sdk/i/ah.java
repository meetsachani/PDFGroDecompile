package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.json.JSONException;
import org.json.JSONObject;

final class ah {

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static int f178 = 1;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static char f179 = '\u0005';

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f180;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static long f181 = -5009144474268521418L;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static char[] f182 = {'T', 'i', 'm', 'e', 's', 't', 'a', 'p', 'S', 'y', 'n', 'c', 'h', 'r', 'o', 'z', 'E', ' ', 'g', 'v', 'd', 'u', 'U', 'V', 'W'};

    /* renamed from: ﱡ  reason: contains not printable characters */
    private int f183;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private long f184;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private Boolean f185 = null;

    /* renamed from: ｋ  reason: contains not printable characters */
    private long f186;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private long f187;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private long f188;

    public ah(int i) {
        this.f183 = i;
        as.m541().m569((at) new at() {

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int f189 = 0;

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static long f190 = 2545255649113166131L;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static char[] f191 = {3172, 23914, 44603, 65484, 18575, 39355, 60259, 13368, 34264, 54952, 10167, 29039, 49719, 5071, 31880, 52642, 8046, 26682, 47580, 2716, 23486, 'E', 20801, 41492, 62454, 17598, 38367, 59227, 14347, 35256, 55980, 11163, 32069, 52752, 8190, 28836, 49562, 4880, 25616, 46579, 1723, 22410, 43338, 64016, 19381, 40124, 60818, 16195, 36868, 57831, 12979, 33691, 54592, 9744};

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f192 = 1;

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static String m376(int i, int i2, char c) {
                String str;
                synchronized (a.f90) {
                    try {
                        char[] cArr = new char[i];
                        a.f91 = 0;
                        while (true) {
                            int i3 = a.f91;
                            if (i3 < i) {
                                cArr[i3] = (char) ((int) ((((long) f191[i2 + i3]) ^ (((long) i3) * f190)) ^ ((long) c)));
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

            /* JADX WARNING: Code restructure failed: missing block: B:3:0x001c, code lost:
                if (r1 == 1) goto L_0x0031;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:5:0x002f, code lost:
                if (r1 == 0) goto L_0x0031;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:7:0x0085, code lost:
                com.ironsource.adqualitysdk.sdk.i.ah.m366(r8.f193, java.lang.Boolean.TRUE);
             */
            /* renamed from: ﾒ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void m377() {
                /*
                    r8 = this;
                    int r0 = f189
                    int r0 = r0 + 75
                    int r1 = r0 % 128
                    f192 = r1
                    int r0 = r0 % 2
                    if (r0 != 0) goto L_0x001f
                    com.ironsource.adqualitysdk.sdk.i.as r0 = com.ironsource.adqualitysdk.sdk.i.as.m541()
                    com.ironsource.adqualitysdk.sdk.i.ar r0 = r0.m555()
                    long r1 = r0.m532()
                    r3 = 1
                    int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r3 != 0) goto L_0x0085
                    goto L_0x0031
                L_0x001f:
                    com.ironsource.adqualitysdk.sdk.i.as r0 = com.ironsource.adqualitysdk.sdk.i.as.m541()
                    com.ironsource.adqualitysdk.sdk.i.ar r0 = r0.m555()
                    long r1 = r0.m532()
                    r3 = 0
                    int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r3 != 0) goto L_0x0085
                L_0x0031:
                    int r1 = f189
                    int r1 = r1 + 7
                    int r1 = r1 % 128
                    f192 = r1
                    com.ironsource.adqualitysdk.sdk.i.ah r1 = com.ironsource.adqualitysdk.sdk.i.ah.this
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    com.ironsource.adqualitysdk.sdk.i.ah.m366((com.ironsource.adqualitysdk.sdk.i.ah) r1, (java.lang.Boolean) r2)
                    long r1 = r0.m534()
                    r3 = 0
                    r4 = 0
                    float r5 = android.util.TypedValue.complexToFraction(r3, r4, r4)
                    int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
                    int r5 = 21 - r5
                    int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
                    int r7 = android.view.View.MeasureSpec.getMode(r3)
                    int r7 = r7 + 3120
                    char r7 = (char) r7
                    java.lang.String r5 = m376(r5, r6, r7)
                    java.lang.String r5 = r5.intern()
                    int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                    int r6 = r6 >> 16
                    int r6 = r6 + 33
                    float r7 = android.graphics.PointF.length(r4, r4)
                    int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                    int r4 = 21 - r4
                    int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()
                    int r7 = r7 >> 16
                    char r7 = (char) r7
                    java.lang.String r4 = m376(r6, r4, r7)
                    java.lang.String r4 = r4.intern()
                    r6 = 0
                    com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r5, (java.lang.String) r4, (java.lang.Throwable) r6, (boolean) r3)
                    goto L_0x008c
                L_0x0085:
                    com.ironsource.adqualitysdk.sdk.i.ah r3 = com.ironsource.adqualitysdk.sdk.i.ah.this
                    java.lang.Boolean r4 = java.lang.Boolean.TRUE
                    com.ironsource.adqualitysdk.sdk.i.ah.m366((com.ironsource.adqualitysdk.sdk.i.ah) r3, (java.lang.Boolean) r4)
                L_0x008c:
                    com.ironsource.adqualitysdk.sdk.i.ah r3 = com.ironsource.adqualitysdk.sdk.i.ah.this
                    long r4 = r0.m531()
                    com.ironsource.adqualitysdk.sdk.i.ah.m363(r3, r4)
                    com.ironsource.adqualitysdk.sdk.i.ah r3 = com.ironsource.adqualitysdk.sdk.i.ah.this
                    long r4 = r0.m534()
                    com.ironsource.adqualitysdk.sdk.i.ah.m372((com.ironsource.adqualitysdk.sdk.i.ah) r3, (long) r4)
                    com.ironsource.adqualitysdk.sdk.i.ah r0 = com.ironsource.adqualitysdk.sdk.i.ah.this
                    long r3 = com.ironsource.adqualitysdk.sdk.i.ah.m367((com.ironsource.adqualitysdk.sdk.i.ah) r0)
                    long r3 = r1 - r3
                    com.ironsource.adqualitysdk.sdk.i.ah.m368((com.ironsource.adqualitysdk.sdk.i.ah) r0, (long) r3)
                    com.ironsource.adqualitysdk.sdk.i.ah r0 = com.ironsource.adqualitysdk.sdk.i.ah.this
                    long r3 = com.ironsource.adqualitysdk.sdk.i.ah.m371((com.ironsource.adqualitysdk.sdk.i.ah) r0)
                    long r1 = r1 - r3
                    com.ironsource.adqualitysdk.sdk.i.ah.m365((com.ironsource.adqualitysdk.sdk.i.ah) r0, (long) r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ah.AnonymousClass5.m377():void");
            }
        });
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean m362(JSONObject jSONObject) {
        if (!jSONObject.has(m369("욉웼藙ꦛ䄌ᤏㅎ", TextUtils.indexOf("", '0') + 1).intern())) {
            f178 = (f180 + 31) % 128;
            if (!jSONObject.has(m369("ꙍ꘹ﬁ흄⁪硩ᠧ", View.MeasureSpec.getMode(0)).intern())) {
                f180 = (f178 + 1) % 128;
                return false;
            }
        }
        return true;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ long m363(ah ahVar, long j) {
        int i = (f180 + 37) % 128;
        f178 = i;
        ahVar.f188 = j;
        int i2 = i + 71;
        f180 = i2 % 128;
        if (i2 % 2 == 0) {
            return j;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ long m365(ah ahVar, long j) {
        int i = f180;
        f178 = (i + 33) % 128;
        ahVar.f187 = j;
        f178 = (i + 9) % 128;
        return j;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ long m367(ah ahVar) {
        int i = (f180 + 45) % 128;
        f178 = i;
        long j = ahVar.f188;
        int i2 = i + 59;
        f180 = i2 % 128;
        if (i2 % 2 == 0) {
            return j;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ long m371(ah ahVar) {
        int i = (f180 + 31) % 128;
        f178 = i;
        long j = ahVar.f186;
        f180 = (i + 97) % 128;
        return j;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m364(JSONObject jSONObject) {
        boolean z;
        long j;
        f178 = (f180 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        try {
            if (jSONObject.optInt(m361((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 58), "\u0000\u0002", (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 2).intern(), 1) == this.f183 || m374(jSONObject)) {
                long optLong = jSONObject.optLong(m361((byte) (27 - ExpandableListView.getPackedPositionType(0)), "\u0014\u0006", View.getDefaultSize(0, 0) + 2).intern()) + this.f184;
                jSONObject.put(m369("욉웼藙ꦛ䄌ᤏㅎ", View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), this.f184);
                z = true;
                j = optLong;
            } else {
                j = jSONObject.optLong(m361((byte) (ExpandableListView.getPackedPositionGroup(0) + 32), "\u0000\n", 4 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern()) + this.f187;
                jSONObject.put(m369("ꙍ꘹ﬁ흄⁪硩ᠧ", ViewConfiguration.getMaximumFlingVelocity() >> 16).intern(), this.f187);
                z = false;
            }
            jSONObject.put(ik.f2487, j);
            if (!this.f185.booleanValue()) {
                f180 = (f178 + 69) % 128;
                jSONObject.put(m361((byte) (47 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), "\t\u0000¡", 3 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), false);
            }
            m373(jSONObject, z);
            m370(jSONObject, z);
        } catch (JSONException unused) {
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ Boolean m366(ah ahVar, Boolean bool) {
        int i = f178;
        f180 = (i + 85) % 128;
        ahVar.f185 = bool;
        f180 = (i + 119) % 128;
        return bool;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ long m368(ah ahVar, long j) {
        int i = f178;
        f180 = (i + 23) % 128;
        ahVar.f184 = j;
        f180 = (i + 109) % 128;
        return j;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ long m372(ah ahVar, long j) {
        int i = f180 + 49;
        f178 = i % 128;
        int i2 = i % 2;
        ahVar.f186 = j;
        if (i2 != 0) {
            return j;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m373(JSONObject jSONObject, boolean z) {
        long j;
        long optLong;
        long j2;
        f180 = (f178 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        if (jSONObject.has(m361((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 106), "\u0000\tÝ", KeyEvent.keyCodeFromString("") + 3).intern())) {
            if (z) {
                int i = f178 + 37;
                f180 = i % 128;
                if (i % 2 != 0) {
                    j = jSONObject.optLong(m369("溜滯훶蝹쌇鬟뻅", Color.alpha(1)).intern()) % this.f184;
                    jSONObject.put(m361((byte) (106 - (ViewConfiguration.getScrollBarSize() >> 8)), "\u0000\tÝ", Color.red(0) + 3).intern(), j);
                }
                optLong = jSONObject.optLong(m369("溜滯훶蝹쌇鬟뻅", Color.alpha(0)).intern());
                j2 = this.f184;
            } else {
                optLong = jSONObject.optLong(m361((byte) (View.resolveSize(0, 0) + 106), "\u0000\tÝ", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 3).intern());
                j2 = this.f187;
            }
            j = optLong + j2;
            try {
                jSONObject.put(m361((byte) (106 - (ViewConfiguration.getScrollBarSize() >> 8)), "\u0000\tÝ", Color.red(0) + 3).intern(), j);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0021, code lost:
        if (r5.f185 != null) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0026, code lost:
        if (r5.f185 != null) goto L_0x0028;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m375(org.json.JSONObject r6) {
        /*
            r5 = this;
            int r0 = f180
            int r0 = r0 + 13
            int r0 = r0 % 128
            f178 = r0
            boolean r0 = m362(r6)
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L_0x0076
            int r0 = f180
            int r0 = r0 + 81
            int r3 = r0 % 128
            f178 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0024
            java.lang.Boolean r0 = r5.f185
            r3 = 44
            int r3 = r3 / r2
            if (r0 == 0) goto L_0x0076
            goto L_0x0028
        L_0x0024:
            java.lang.Boolean r0 = r5.f185
            if (r0 == 0) goto L_0x0076
        L_0x0028:
            r5.m364(r6)     // Catch:{ Exception -> 0x003b }
            int r6 = f178
            int r6 = r6 + 53
            int r0 = r6 % 128
            f180 = r0
            int r6 = r6 % 2
            if (r6 == 0) goto L_0x003a
            r6 = 95
            int r6 = r6 / r2
        L_0x003a:
            return r1
        L_0x003b:
            r6 = move-exception
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            int r0 = 33 - r0
            byte r0 = (byte) r0
            float r3 = android.media.AudioTrack.getMinVolume()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            int r1 = r1 + 21
            java.lang.String r3 = "\u0001\u0002\u0003\u0004\u0000\t\u0007\u0001\b\t\u0005\u000e\f\r\u000e\n\u000b\u0000\u0012\u0000"
            java.lang.String r0 = m361(r0, r3, r1)
            java.lang.String r0 = r0.intern()
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r1 = r1 + 116
            byte r1 = (byte) r1
            java.lang.String r3 = ""
            int r3 = android.view.KeyEvent.keyCodeFromString(r3)
            int r3 = 25 - r3
            java.lang.String r4 = "\u0012\u000b\u000e\n\f\u0012\t\u000e\u000b\f\r\u000e\n\u000b\u0000\u0010\u0000\u000b\u0013\u0012\u0004\u0012\u0000\rè"
            java.lang.String r1 = m361(r1, r4, r3)
            java.lang.String r1 = r1.intern()
            com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r0, (java.lang.String) r1, (java.lang.Throwable) r6, (boolean) r2)
        L_0x0076:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ah.m375(org.json.JSONObject):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m361(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f182     // Catch:{ all -> 0x001e }
            char r2 = f179     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ah.m361(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean m374(JSONObject jSONObject) {
        f180 = (f178 + 99) % 128;
        if (Math.abs((this.f186 - this.f188) - (jSONObject.optLong(m361((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 32), "\u0000\n", TextUtils.indexOf("", '0', 0, 0) + 4).intern()) - jSONObject.optLong(m361((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 27), "\u0014\u0006", TextUtils.indexOf("", '0') + 3).intern()))) > 10) {
            return false;
        }
        int i = f178 + 55;
        f180 = i % 128;
        if (i % 2 != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m370(JSONObject jSONObject, boolean z) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject(m369("ἶ὚⃰ಧꯞ沋꾺퇆ꋯ妒绮", ViewConfiguration.getJumpTapTimeout() >> 16).intern());
            if (optJSONObject != null) {
                Long l = null;
                if (z) {
                    long optLong = optJSONObject.optLong(m361((byte) (16 - KeyEvent.getDeadChar(0, 0)), "", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern());
                    if (optLong > 0) {
                        l = Long.valueOf(optLong + this.f184);
                    }
                } else {
                    long optLong2 = optJSONObject.optLong(m369("嶛巯梠夣跡", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
                    if (optLong2 > 0) {
                        int i = f178 + 75;
                        f180 = i % 128;
                        l = i % 2 != 0 ? Long.valueOf(optLong2 / this.f187) : Long.valueOf(optLong2 + this.f187);
                    }
                }
                if (l != null) {
                    int i2 = f178 + 93;
                    f180 = i2 % 128;
                    optJSONObject.put((i2 % 2 != 0 ? m369("嶛巯梠夣跡", ViewConfiguration.getScrollBarSize() << 59) : m369("嶛巯梠夣跡", ViewConfiguration.getScrollBarSize() >> 8)).intern(), l);
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m369(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f181     // Catch:{ all -> 0x0034 }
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
            long r7 = f181     // Catch:{ all -> 0x0034 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ah.m369(java.lang.String, int):java.lang.String");
    }
}
