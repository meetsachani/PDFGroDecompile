package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.media3.common.PlaybackException;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class ae extends jr {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f138 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static char[] f139 = {'0', 'j', 'q', 'p', 'Y', 'W', 'g', 'f', 'r', 'v', 'n', 'f', 'k', '\\', ']', 'm', 'i', 'q', ']', 'V', 'i', 'i', 'k', 'h', 208, 208, 127, 254, 247, 'w', 239, 234, 225, 'R', 168, 175, 171, '7', 'G', 'B', 'm', 'm', 'i', 'q', 'l', 'k', 'r', 'p', 'p', 'I', '@', 'b', 'd', 'f', 'k', 'j', 'C', 'F', 'f', 'j', 's', 'q', 'r', 'l', 'e', 'D', 'J'};

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f140 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int[] f141 = {-1775547570, 1813934593, 1637258599, -904922357, 84575895, -302187843, 281493292, -1462392017, 401982253, 1694198887, 172949857, -1996040061, -658238262, -685119123, 235142022, 1371329026, 203992488, 14372833};

    /* renamed from: ﻐ  reason: contains not printable characters */
    private int f142 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private int f143;

    /* renamed from: ｋ  reason: contains not printable characters */
    private int f144 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Handler f145;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f146;

    public interface b {
        void onEventGenerated(JSONObject jSONObject);
    }

    public ae(Context context, ao aoVar, int i, String str, long j) {
        super(context, aoVar, j);
        this.f143 = i;
        this.f146 = str;
        HandlerThread handlerThread = new HandlerThread(m334(false, new int[]{0, 23, 0, 4}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern());
        handlerThread.start();
        this.f145 = new Handler(handlerThread.getLooper());
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ int m332(ae aeVar) {
        int i;
        int i2;
        int i3 = f138;
        int i4 = i3 + 27;
        f140 = i4 % 128;
        if (i4 % 2 == 0) {
            i = aeVar.f142;
            i2 = i % 0;
        } else {
            i = aeVar.f142;
            i2 = i + 1;
        }
        aeVar.f142 = i2;
        int i5 = i3 + 103;
        f140 = i5 % 128;
        if (i5 % 2 != 0) {
            return i;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private int m333() {
        int i = this.f142;
        if (i != 0) {
            return i;
        }
        f140 = (f138 + 27) % 128;
        return 1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ int m335(ae aeVar) {
        int i = (f138 + 77) % 128;
        f140 = i;
        int i2 = aeVar.f144;
        f138 = (i + 69) % 128;
        return i2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ int m337(ae aeVar) {
        int i = f140 + 7;
        f138 = i % 128;
        if (i % 2 != 0) {
            int i2 = aeVar.f144;
            aeVar.f144 = i2;
            return i2;
        }
        int i3 = aeVar.f144;
        aeVar.f144 = i3 + 1;
        return i3;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m338(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f141.clone();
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

    /* renamed from: ｋ  reason: contains not printable characters */
    public final synchronized void m341(String str, JSONObject jSONObject, JSONObject jSONObject2, boolean z, b bVar) {
        final String str2 = str;
        final JSONObject jSONObject3 = jSONObject;
        final JSONObject jSONObject4 = jSONObject2;
        final boolean z2 = z;
        final b bVar2 = bVar;
        this.f145.post(new it() {

            /* renamed from: ﭖ  reason: contains not printable characters */
            private static short[] f147 = null;

            /* renamed from: ﭸ  reason: contains not printable characters */
            private static int f148 = 1;

            /* renamed from: ﮉ  reason: contains not printable characters */
            private static int f149 = 0;

            /* renamed from: ﮐ  reason: contains not printable characters */
            private static int f150 = 119;

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static int f151 = 1481966248;

            /* renamed from: ﱡ  reason: contains not printable characters */
            private static int f152 = -272795983;

            /* renamed from: ﺙ  reason: contains not printable characters */
            private static byte[] f153 = {66, 81, -83, 65, 84, -84, 64, 78, -78, 84, -81, -68, 111, -101, 100, -113, 104, 98, -97, -99, 98, 98, -113, -98, -114, -122, 120, -118, 122, -124, -117, 110, 125, 0, 0, 0, 0, 0, 0};

            /* renamed from: ｋ  reason: contains not printable characters */
            private static String m342(byte b2, short s, int i, int i2, int i3) {
                String obj;
                synchronized (k.f2855) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int i4 = f150;
                        int i5 = i + i4;
                        int i6 = 0;
                        if (i5 == -1) {
                            i6 = 1;
                        }
                        if (i6 != 0) {
                            byte[] bArr = f153;
                            i5 = bArr != null ? (byte) (bArr[f152 + i2] + i4) : (short) (f147[f152 + i2] + i4);
                        }
                        if (i5 > 0) {
                            k.f2858 = ((i2 + i5) - 2) + f152 + i6;
                            k.f2856 = b2;
                            char c = (char) (i3 + f151);
                            k.f2859 = c;
                            sb.append(c);
                            k.f2857 = k.f2859;
                            k.f2860 = 1;
                            while (k.f2860 < i5) {
                                byte[] bArr2 = f153;
                                if (bArr2 != null) {
                                    int i7 = k.f2858;
                                    k.f2858 = i7 - 1;
                                    k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                                } else {
                                    short[] sArr = f147;
                                    int i8 = k.f2858;
                                    k.f2858 = i8 - 1;
                                    k.f2859 = (char) (k.f2857 + (((short) (sArr[i8] + s)) ^ k.f2856));
                                }
                                sb.append(k.f2859);
                                k.f2857 = k.f2859;
                                k.f2860++;
                            }
                        }
                        obj = sb.toString();
                    } finally {
                    }
                }
                return obj;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m343() throws Exception {
                f149 = (f148 + 5) % 128;
                if (str2.equals(m342((byte) (64 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (short) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1), KeyEvent.normalizeMetaState(0) + PlaybackException.ERROR_CODE_NOT_AVAILABLE_IN_REGION, TextUtils.lastIndexOf("", '0') + 272795984, -1481966133 - MotionEvent.axisFromString("")).intern())) {
                    ae.m332(ae.this);
                }
                int r0 = ae.m335(ae.this);
                ae.m337(ae.this);
                JSONObject r2 = kc.m3870(jSONObject3);
                r2.put(m342((byte) (ImageFormat.getBitsPerPixel(0) + PlaybackException.ERROR_CODE_CONCURRENT_STREAM_LIMIT), (short) View.resolveSizeAndState(0, 0, 0), -115 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 272795995 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), Gravity.getAbsoluteGravity(0, 0) - 1481966138).intern(), str2);
                r2.put(m342((byte) ((KeyEvent.getMaxKeyCode() >> 16) - 122), (short) (-1 - MotionEvent.axisFromString("")), View.resolveSize(0, 0) - 117, 272795998 - Color.blue(0), TextUtils.indexOf("", "", 0, 0) - 1481966147).intern(), r0);
                String intern = m342((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 96), (short) (ViewConfiguration.getDoubleTapTimeout() >> 16), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 111, 272795998 - ExpandableListView.getPackedPositionChild(0), -1498743348 - Color.rgb(0, 0, 0)).intern();
                JSONObject jSONObject = jSONObject4;
                if (jSONObject != null) {
                    f148 = (f149 + 89) % 128;
                    intern = jSONObject.optString(ik.f2493);
                    String str = ik.f2448;
                    r2.put(str, jSONObject4.optString(str, (String) null));
                }
                if (TextUtils.isEmpty(intern)) {
                    intern = m342((byte) (TextUtils.getOffsetAfter("", 0) + Sdk$SDKError.Reason.TPAT_ERROR_VALUE), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), TextUtils.getOffsetAfter("", 0) - 115, 272796007 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.lastIndexOf("", '0', 0, 0) - 1481966137).intern();
                }
                r2.put(ik.f2494, intern);
                if (!r2.has(ik.f2495)) {
                    r2.put(ik.f2495, intern);
                    f148 = (f149 + 93) % 128;
                }
                final JSONObject r02 = ae.this.m339(r2, z2, true, str2.equals(m342((byte) (-127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), (short) ((Process.getThreadPriority(0) + 20) >> 6), -112 - TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 272796009, -1481966132 - KeyEvent.getDeadChar(0, 0)).intern()));
                s.m4065(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m344() {
                        bVar2.onEventGenerated(r02);
                    }
                });
            }
        });
        f140 = (f138 + 89) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private synchronized void m336(JSONObject jSONObject) {
        f138 = (f140 + 79) % 128;
        ig r0 = jg.m3643().m3656();
        try {
            jSONObject.put(m338(new int[]{1881426697, -1246825777, 1152286980, -2120030735, 1584954684, 1092498528}, 9 - KeyEvent.keyCodeFromString("")).intern(), kc.m3869(r0.m3427(), r0.m3424(), r0.m3426(), r0.m3425()));
            f140 = (f138 + 79) % 128;
        } catch (JSONException e) {
            n.m3958(m334(false, new int[]{0, 23, 0, 4}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern(), m334(false, new int[]{37, 30, 0, 7}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000").intern(), e);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m340(final JSONArray jSONArray, final boolean z, final b bVar) {
        this.f145.post(new it() {

            /* renamed from: ﮐ  reason: contains not printable characters */
            private static int f162 = 1;

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static boolean f163 = true;

            /* renamed from: ﱡ  reason: contains not printable characters */
            private static int f164 = 248;

            /* renamed from: ﺙ  reason: contains not printable characters */
            private static boolean f165 = true;

            /* renamed from: ﻏ  reason: contains not printable characters */
            private static int f166;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static char[] f167 = {349, 366, 358, 364, 363, 313, 345, 356, 369, 353, 347, 317, 319, 362, 359, 280, 351, 325};

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m346() throws Exception {
                f166 = (f162 + 33) % 128;
                final JSONObject r0 = ae.this.m339((JSONObject) null, z, false, false);
                try {
                    r0.put(m345((String) null, (int[]) null, 128 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), "").intern(), jSONArray);
                } catch (JSONException e) {
                    n.m3958(m345((String) null, (int[]) null, 127 - KeyEvent.keyCodeFromString(""), "").intern(), m345((String) null, (int[]) null, Color.argb(0, 0, 0, 0) + 127, "").intern(), e);
                }
                s.m4065(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m347() {
                        bVar.onEventGenerated(r0);
                    }
                });
                f162 = (f166 + 119) % 128;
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
            private static java.lang.String m345(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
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
                    char[] r1 = f167     // Catch:{ all -> 0x0042 }
                    int r2 = f164     // Catch:{ all -> 0x0042 }
                    boolean r3 = f165     // Catch:{ all -> 0x0042 }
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
                    boolean r8 = f163     // Catch:{ all -> 0x0042 }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ae.AnonymousClass5.m345(java.lang.String, int[], int, java.lang.String):java.lang.String");
            }
        });
        int i = f140 + 101;
        f138 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final JSONObject m339(JSONObject jSONObject, boolean z, boolean z2, boolean z3) throws JSONException {
        long r2;
        long r4;
        synchronized (this) {
            r2 = ju.m3768();
            r4 = ju.m3767();
        }
        JSONObject r6 = super.m3753(jSONObject, z, z2, z3);
        try {
            long optLong = r6.optLong(ik.f2487);
            r6.remove(ik.f2487);
            if (optLong != 0) {
                r6.put(m334(true, new int[]{23, 3, 93, 0}, "\u0000\u0001\u0001").intern(), r2);
                r6.put(m338(new int[]{-688261995, -2133399678}, 3 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), r4);
                r2 = optLong;
                r4 -= r2 - optLong;
            }
            r6.put(m334(true, new int[]{26, 3, 139, 3}, "\u0000\u0001\u0000").intern(), r2);
            r6.put(m338(new int[]{-453316355, -1513630756}, TextUtils.lastIndexOf("", '0', 0) + 3).intern(), r4);
            r6.put(m334(false, new int[]{29, 4, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 0}, "\u0000\u0000\u0000\u0001").intern(), this.f146);
            r6.put(m338(new int[]{780141435, -1976720724}, 2 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), this.f143);
            r6.put(m338(new int[]{1092876006, 914032371}, 3 - TextUtils.indexOf("", "", 0)).intern(), m333());
            if (as.m541().m543()) {
                r6.put(m334(true, new int[]{33, 4, 64, 0}, "\u0000\u0000\u0001\u0000").intern(), true);
            }
            ap r0 = as.m541().m553();
            if (r0 != null) {
                String r02 = r0.m526();
                if (!TextUtils.isEmpty(r02)) {
                    r6.put(m338(new int[]{-416082115, -1912498526}, 2 - TextUtils.lastIndexOf("", '0', 0)).intern(), r02);
                }
            }
            if (z2) {
                m336(r6);
            }
        } catch (JSONException e) {
            n.m3958(m334(false, new int[]{0, 23, 0, 4}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern(), m338(new int[]{-1048044710, -315042332, 1867122777, -1528357297, -2052038045, -991913034, -1752676282, -1434972918, -1506674057, -588642044, -1623435471, 1955719307}, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 24).intern(), e);
        }
        return r6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m334(boolean r12, int[] r13, java.lang.String r14) {
        /*
            if (r14 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r14 = r14.getBytes(r0)
        L_0x0008:
            byte[] r14 = (byte[]) r14
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x0038 }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x0038 }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x0038 }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x0038 }
            char[] r8 = f139     // Catch:{ all -> 0x0038 }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
            if (r14 == 0) goto L_0x0049
            char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            r8 = r1
        L_0x0027:
            int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r10 >= r4) goto L_0x0048
            byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
            if (r11 != r3) goto L_0x003a
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
            goto L_0x0041
        L_0x0038:
            r12 = move-exception
            goto L_0x008b
        L_0x003a:
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
        L_0x0041:
            char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
            int r10 = r10 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
            goto L_0x0027
        L_0x0048:
            r9 = r2
        L_0x0049:
            if (r7 <= 0) goto L_0x0058
            char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
        L_0x0058:
            if (r12 == 0) goto L_0x006f
            char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x005e:
            int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r14 >= r4) goto L_0x006e
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
            r12[r14] = r2     // Catch:{ all -> 0x0038 }
            int r14 = r14 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
            goto L_0x005e
        L_0x006e:
            r9 = r12
        L_0x006f:
            if (r6 <= 0) goto L_0x0084
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x0073:
            int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r12 >= r4) goto L_0x0084
            char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
            r1 = r13[r5]     // Catch:{ all -> 0x0038 }
            int r14 = r14 - r1
            char r14 = (char) r14     // Catch:{ all -> 0x0038 }
            r9[r12] = r14     // Catch:{ all -> 0x0038 }
            int r12 = r12 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
            goto L_0x0073
        L_0x0084:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
            r12.<init>(r9)     // Catch:{ all -> 0x0038 }
            monitor-exit(r0)     // Catch:{ all -> 0x0038 }
            return r12
        L_0x008b:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ae.m334(boolean, int[], java.lang.String):java.lang.String");
    }
}
