package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.media3.common.PlaybackException;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.json.JSONException;
import org.json.JSONObject;

public final class jy {

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static int f2833 = 1;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2834;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static short[] f2835;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2836;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static byte[] f2837;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2838;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static JSONObject f2839 = null;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f2840;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static JSONObject f2841;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f2842;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2843;

    static {
        m3801();
        int i = f2833 + 9;
        f2838 = i % 128;
        if (i % 2 != 0) {
            int i2 = 62 / 0;
        }
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static synchronized JSONObject m3795() {
        JSONObject jSONObject;
        synchronized (jy.class) {
            try {
                f2833 = (f2838 + 107) % 128;
                if (f2839 == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    f2839 = jSONObject2;
                    try {
                        jSONObject2.put(m3813((byte) (-113 - TextUtils.getTrimmedLength("")), (short) (153 - AndroidCharacter.getMirror('0')), AndroidCharacter.getMirror('0') - 144, -322500771 - TextUtils.indexOf("", '0', 0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) - 76068208).intern(), -1);
                        f2839.put(m3812((byte) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 8), CampaignEx.JSON_KEY_AD_Q, TextUtils.getOffsetAfter("", 0) + 1).intern(), -1);
                        f2833 = (f2838 + 5) % 128;
                    } catch (JSONException unused) {
                    }
                }
                jSONObject = f2839;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static JSONObject m3796() {
        int i = f2833 + 29;
        f2838 = i % 128;
        if (i % 2 == 0) {
            JSONObject r0 = kc.m3870(m3797());
            int i2 = f2833 + 113;
            f2838 = i2 % 128;
            if (i2 % 2 == 0) {
                return r0;
            }
            throw null;
        }
        kc.m3870(m3797());
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static synchronized JSONObject m3797() {
        JSONObject jSONObject;
        synchronized (jy.class) {
            int i = (f2838 + 67) % 128;
            f2833 = i;
            jSONObject = f2841;
            int i2 = i + 101;
            f2838 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }
        return jSONObject;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3800(JSONObject jSONObject) {
        f2838 = (f2833 + 85) % 128;
        try {
            jSONObject.put(m3812((byte) (8 - ExpandableListView.getPackedPositionType(0)), "\u0001\u0002\u0003\u0004", TextUtils.getOffsetAfter("", 0) + 4).intern(), m3814());
            int i = f2833 + 7;
            f2838 = i % 128;
            if (i % 2 != 0) {
                int i2 = 60 / 0;
            }
        } catch (JSONException unused) {
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3801() {
        f2842 = 6;
        f2840 = new char[]{'s', 'i', 'z', 'e', 'h', 'w', 'n', 'd', 'o', 'D', 'v', 'c', 'U', 't', 'l', 'E', 'r', ' ', 'g', 'p', 'a', 'y', 'M', 'f', 'm', 'x', 'b', 'j', ':', 'u', '{', '|', '}', '~', 127, 128};
        f2843 = 322500770;
        f2836 = 95;
        f2834 = 76068327;
        f2837 = new byte[]{-94, -47, 24, -23, -28, 24, -1, -63, 19, 22, -31, 16, -35, 66, -98, -23, -24, 23, 81, -72, -5, -27, -30, -23, 26, 3, -63, 19, 22, -31, 16, -35, 66, -92, -28, 16, -32, 11, 26, -23, 82, -99, 16, 84, -71, 14, -24, 11, 56, -87, -32, -42, 110, -40, 112, -52, -33, -91, -103, -6, -122, -91, 52, -127, -120, -91, -126, -119, -126, -67, 36, -15, 28, -60, 44, 28, 113, 99, -61, -65, -64, -58, 22, -119, 85, 21, -63, 17, -66, -53, 28, -125, 108, -65, 25, -66, -23, -60, -123, -35, 117, -123, 42, 74, 126, -40, Byte.MAX_VALUE, -40, -44, -116, 21, 67, -115, -46, 22, 48, -38, -46, 24, 62, 126, -38, -118, -41, -44, -123, 28, 53, -40, -126, -41, -78, -91, -66, -82, 82, -91, 102, 4, 93, -90, 5, 1, -99, -7, -91, 102, -118, 110, -91, 4, 18, -6, -91, 92, -78, 78, -62, 3, 4, -22, 12, 64, -84, -10, 81, -84, 4, -11, 0, 68, -74, -12, -2, 2, -18, -1, 72, -76, -12, 0, 0, -3, -2, 60, -85, -2, -8, -3, 40, -59, 108, 10, -120, 28, 111, 13, 26, 120, 105, 115, 39, 27, 37, 25, 27, 25, 10, 91, 118, 29, 109, 27, 33, 119, 114, 40, 112, -39, 97, 114, 113, 120, 37, 109, 40, -91, 72, 10, 25, -91, 74, 70, 100, -91, -16, -11, -110, -88, -124, -123, 31, -111, 22, -125, -91, -31, -31, 119, -90, -24, -106, -21, -15};
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        if (r4 >= 0) goto L_0x0017;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        if (r4 >= 0) goto L_0x0017;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean m3808(int r3, int r4) {
        /*
            r0 = 0
            if (r3 < 0) goto L_0x002d
            int r1 = f2833
            int r1 = r1 + 33
            int r2 = r1 % 128
            f2838 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0015
            r1 = 76
            int r1 = r1 / r0
            if (r4 < 0) goto L_0x002d
            goto L_0x0017
        L_0x0015:
            if (r4 < 0) goto L_0x002d
        L_0x0017:
            int r1 = m3804()
            if (r3 > r1) goto L_0x002d
            int r3 = f2833
            int r3 = r3 + 91
            int r3 = r3 % 128
            f2838 = r3
            int r3 = m3798()
            if (r4 > r3) goto L_0x002d
            r3 = 1
            return r3
        L_0x002d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jy.m3808(int, int):boolean");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static String m3809() {
        f2838 = (f2833 + 111) % 128;
        String str = Build.VERSION.RELEASE;
        f2833 = (f2838 + 51) % 128;
        return str;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static JSONObject m3814() {
        int i = f2833 + 39;
        f2838 = i % 128;
        if (i % 2 == 0) {
            JSONObject r0 = kc.m3870(m3795());
            int i2 = f2838 + 71;
            f2833 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 80 / 0;
            }
            return r0;
        }
        kc.m3870(m3795());
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static synchronized void m3802(Activity activity) {
        synchronized (jy.class) {
            try {
                f2838 = (f2833 + 17) % 128;
                if (activity != null) {
                    m3810(activity.getApplicationContext());
                }
                int i = f2833 + 67;
                f2838 = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int m3804() {
        f2838 = (f2833 + 45) % 128;
        int optInt = m3814().optInt(m3813((byte) (TextUtils.lastIndexOf("", '0', 0, 0) - 112), (short) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 105), -95 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), -322500771 - MotionEvent.axisFromString(""), -76068208 - Color.argb(0, 0, 0, 0)).intern());
        int i = f2833 + 103;
        f2838 = i % 128;
        if (i % 2 == 0) {
            return optInt;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0051, code lost:
        if (android.os.Build.VERSION.SDK_INT >= 30) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d8, code lost:
        return;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized void m3810(android.content.Context r12) {
        /*
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.jy> r0 = com.ironsource.adqualitysdk.sdk.i.jy.class
            monitor-enter(r0)
            int r1 = f2833     // Catch:{ all -> 0x0075 }
            int r1 = r1 + 93
            int r2 = r1 % 128
            f2838 = r2     // Catch:{ all -> 0x0075 }
            int r1 = r1 % 2
            r2 = 0
            r4 = 0
            if (r1 != 0) goto L_0x00d9
            if (r12 == 0) goto L_0x00d7
            java.lang.String r1 = ""
            int r1 = android.text.TextUtils.getOffsetBefore(r1, r4)     // Catch:{ all -> 0x004a }
            int r1 = 95 - r1
            byte r1 = (byte) r1     // Catch:{ all -> 0x004a }
            java.lang.String r5 = "\u0000\u0002\u0007\b\u000b\u0002"
            long r6 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)     // Catch:{ all -> 0x004a }
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            int r6 = r6 + 7
            java.lang.String r1 = m3812(r1, r5, r6)     // Catch:{ all -> 0x004a }
            java.lang.String r1 = r1.intern()     // Catch:{ all -> 0x004a }
            java.lang.Object r1 = r12.getSystemService(r1)     // Catch:{ all -> 0x004a }
            android.view.WindowManager r1 = (android.view.WindowManager) r1     // Catch:{ all -> 0x004a }
            if (r1 == 0) goto L_0x00ca
            int r5 = f2833     // Catch:{ all -> 0x0075 }
            int r5 = r5 + 121
            int r6 = r5 % 128
            f2838 = r6     // Catch:{ all -> 0x0075 }
            int r5 = r5 % 2
            if (r5 == 0) goto L_0x004d
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x004a }
            r6 = 43
            if (r5 < r6) goto L_0x00ca
            goto L_0x0053
        L_0x004a:
            r12 = move-exception
            goto L_0x00db
        L_0x004d:
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x004a }
            r6 = 30
            if (r5 < r6) goto L_0x00ca
        L_0x0053:
            android.view.WindowMetrics r1 = r1.getCurrentWindowMetrics()     // Catch:{ all -> 0x006a }
            android.graphics.Rect r1 = r1.getBounds()     // Catch:{ all -> 0x006a }
            if (r1 == 0) goto L_0x006c
            int r5 = r1.height()     // Catch:{ all -> 0x006a }
            int r1 = r1.width()     // Catch:{ all -> 0x006a }
            m3815((int) r5, (int) r1)     // Catch:{ all -> 0x006a }
            monitor-exit(r0)
            return
        L_0x006a:
            r1 = move-exception
            goto L_0x0078
        L_0x006c:
            int r1 = f2838     // Catch:{ all -> 0x0075 }
            int r1 = r1 + 105
            int r1 = r1 % 128
            f2833 = r1     // Catch:{ all -> 0x0075 }
            goto L_0x00ca
        L_0x0075:
            r12 = move-exception
            goto L_0x0112
        L_0x0078:
            int r5 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x004a }
            int r5 = r5 >> 16
            int r5 = r5 + 41
            byte r5 = (byte) r5     // Catch:{ all -> 0x004a }
            java.lang.String r6 = "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r"
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)     // Catch:{ all -> 0x004a }
            int r7 = r7 + 11
            java.lang.String r5 = m3812(r5, r6, r7)     // Catch:{ all -> 0x004a }
            java.lang.String r5 = r5.intern()     // Catch:{ all -> 0x004a }
            int r6 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x004a }
            int r6 = r6 >> 16
            int r6 = r6 + 16
            byte r6 = (byte) r6     // Catch:{ all -> 0x004a }
            java.lang.String r7 = ""
            int r7 = android.view.MotionEvent.axisFromString(r7)     // Catch:{ all -> 0x004a }
            int r7 = r7 + 6
            short r7 = (short) r7     // Catch:{ all -> 0x004a }
            java.lang.String r8 = ""
            r9 = 48
            int r8 = android.text.TextUtils.indexOf(r8, r9, r4, r4)     // Catch:{ all -> 0x004a }
            int r8 = -97 - r8
            char r10 = android.text.AndroidCharacter.getMirror(r9)     // Catch:{ all -> 0x004a }
            r11 = -322500721(0xffffffffecc7078f, float:-1.9248955E27)
            int r11 = r11 - r10
            java.lang.String r10 = ""
            int r9 = android.text.TextUtils.indexOf(r10, r9, r4, r4)     // Catch:{ all -> 0x004a }
            r10 = -76068257(0xfffffffffb774a5f, float:-1.28400575E36)
            int r9 = r9 + r10
            java.lang.String r6 = m3813(r6, r7, r8, r11, r9)     // Catch:{ all -> 0x004a }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x004a }
            com.ironsource.adqualitysdk.sdk.i.n.m3958(r5, r6, r1)     // Catch:{ all -> 0x004a }
        L_0x00ca:
            android.content.res.Resources r12 = r12.getResources()     // Catch:{ all -> 0x004a }
            if (r12 == 0) goto L_0x00d7
            android.util.DisplayMetrics r12 = r12.getDisplayMetrics()     // Catch:{ all -> 0x004a }
            m3806((android.util.DisplayMetrics) r12)     // Catch:{ all -> 0x004a }
        L_0x00d7:
            monitor-exit(r0)
            return
        L_0x00d9:
            r12 = 0
            throw r12     // Catch:{ all -> 0x004a }
        L_0x00db:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)     // Catch:{ all -> 0x0075 }
            int r1 = 41 - r1
            byte r1 = (byte) r1     // Catch:{ all -> 0x0075 }
            java.lang.String r5 = "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r"
            int r6 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x0075 }
            int r6 = r6 + 11
            java.lang.String r1 = m3812(r1, r5, r6)     // Catch:{ all -> 0x0075 }
            java.lang.String r1 = r1.intern()     // Catch:{ all -> 0x0075 }
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0075 }
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            int r2 = 22 - r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x0075 }
            java.lang.String r3 = "\u0010\u0011\u000e\n\u0011\f\u0000\u0007\f\u0017\u0001\u000f\u0013\u0007\f\u0018\u000f\u000b\u0002\u0001\u0014\r\u0015\u0016\u0015\u0004\u000e\u0011\u0005\u0007\u0005\f\u0016\u0011\u0006\u001a\u0017\u0011\t\u0007\u000f\u0001\u001f\u0013"
            int r4 = android.graphics.Color.rgb(r4, r4, r4)     // Catch:{ all -> 0x0075 }
            r5 = -16777172(0xffffffffff00002c, float:-1.7014208E38)
            int r5 = r5 - r4
            java.lang.String r2 = m3812(r2, r3, r5)     // Catch:{ all -> 0x0075 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x0075 }
            com.ironsource.adqualitysdk.sdk.i.n.m3958(r1, r2, r12)     // Catch:{ all -> 0x0075 }
            monitor-exit(r0)
            return
        L_0x0112:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jy.m3810(android.content.Context):void");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m3815(int i, int i2) {
        if (i > 0 && i2 > 0) {
            f2833 = (f2838 + 11) % 128;
            try {
                JSONObject r0 = m3795();
                r0.put(m3813((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) - 113), (short) (KeyEvent.keyCodeFromString("") + 105), (ViewConfiguration.getTouchSlop() >> 8) - 96, -322500770 - (ViewConfiguration.getEdgeSlop() >> 16), -76068208 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), i2);
                r0.put(m3812((byte) (9 - (ViewConfiguration.getTouchSlop() >> 8)), CampaignEx.JSON_KEY_AD_Q, View.combineMeasuredStates(0, 0) + 1).intern(), i);
                f2833 = (f2838 + 115) % 128;
            } catch (Throwable th) {
                n.m3958(m3812((byte) (41 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r", 12 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))).intern(), m3812((byte) (69 - (Process.myPid() >> 22)), "\u0010\u0011\u000e\n\u0011\f\u0001\u0004¹¹\u0000\u0007\u0017\f\u0005\u0006\u000f\u0004\u0000\t\f\u0005\u0002\u0003ª", 24 - ExpandableListView.getPackedPositionChild(0)).intern(), th);
            }
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3803(Context context, JSONObject jSONObject) {
        String intern;
        boolean z;
        JSONObject jSONObject2 = jSONObject;
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService(m3813((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 57), (short) (Color.red(0) + 92), View.resolveSizeAndState(0, 0, 0) - 96, TextUtils.getTrimmedLength("") - 322500721, -76068230 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())).getMemoryInfo(memoryInfo);
            jSONObject2.put(m3813((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) - 63), (short) (59 - (ViewConfiguration.getScrollBarSize() >> 8)), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 96, Drawable.resolveOpacity(0, 0) - 322500713, ExpandableListView.getPackedPositionChild(0) - 76068217).intern(), memoryInfo.availMem / 1048576);
            jSONObject2.put(m3813((byte) (-88 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))), (short) (MotionEvent.axisFromString("") + 32), -96 - ((Process.getThreadPriority(0) + 20) >> 6), Color.alpha(0) - 322500709, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 76068218).intern(), memoryInfo.threshold / 1048576);
            if (memoryInfo.lowMemory) {
                int i = f2833 + 41;
                f2838 = i % 128;
                if (i % 2 != 0) {
                    intern = m3812((byte) (20 >> (PointF.length(0.0f, 1.0f) > 2.0f ? 1 : (PointF.length(0.0f, 1.0f) == 2.0f ? 0 : -1))), "¿¿\u0011\u0002", 5 / (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))).intern();
                    z = memoryInfo.lowMemory;
                } else {
                    intern = m3812((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 82), "¿¿\u0011\u0002", (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 3).intern();
                    z = memoryInfo.lowMemory;
                }
                jSONObject2.put(intern, z);
            }
            jSONObject2.put(m3813((byte) (ImageFormat.getBitsPerPixel(0) - 63), (short) (62 - View.MeasureSpec.getSize(0)), -96 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 322500705, ExpandableListView.getPackedPositionChild(0) - 76068217).intern(), memoryInfo.totalMem / 1048576);
            f2838 = (f2833 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        } catch (Throwable th) {
            String intern2 = m3812((byte) (TextUtils.getCapsMode("", 0, 0) + 41), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r", TextUtils.lastIndexOf("", '0', 0, 0) + 12).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3813((byte) (-47 - Color.red(0)), (short) (19 - Drawable.resolveOpacity(0, 0)), -96 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), -322500701 - TextUtils.indexOf("", "", 0, 0), -76068259 - TextUtils.indexOf("", '0', 0)).intern());
            sb.append(th.getLocalizedMessage());
            n.m3961(intern2, sb.toString());
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int m3798() {
        f2838 = (f2833 + 9) % 128;
        int optInt = m3814().optInt(m3812((byte) (8 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))), CampaignEx.JSON_KEY_AD_Q, (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))).intern());
        int i = f2838 + 19;
        f2833 = i % 128;
        if (i % 2 == 0) {
            int i2 = 40 / 0;
        }
        return optInt;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m3805(Application application) {
        int i = f2838;
        int i2 = i + 107;
        f2833 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 59 / 0;
            if (application == null) {
                return;
            }
        } else if (application == null) {
            return;
        }
        f2833 = (i + 37) % 128;
        m3810(application.getApplicationContext());
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3799(Context context, JSONObject jSONObject, boolean z) {
        f2838 = (f2833 + 15) % 128;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m3812((byte) (120 - Color.red(0)), "\u0016\u0001\t\u0007Ý", TextUtils.getTrimmedLength("") + 5).intern());
            NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService(m3812((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 74), "\u0006\t¸¸\u0005\t\u0013\u0007\u0007\u0004\u000f\u0013", (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 11).intern())).getNetworkInfo(0);
            if (networkInfo != null) {
                f2833 = (f2838 + 71) % 128;
                jSONObject.put(m3813((byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 49), (short) (114 - ((Process.getThreadPriority(0) + 20) >> 6)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 96, -322500638 - Color.green(0), -76068219 - ImageFormat.getBitsPerPixel(0)).intern(), networkInfo.getState());
                if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    f2833 = (f2838 + 21) % 128;
                    jSONObject.put(m3812((byte) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) - 1), "\u0019\u001b\u0013\u0019i", 5 - KeyEvent.normalizeMetaState(0)).intern(), networkInfo.getType());
                    jSONObject.put(m3813((byte) (69 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (short) (83 - Color.green(0)), -96 - KeyEvent.getDeadChar(0, 0), ((Process.getThreadPriority(0) + 20) >> 6) - 322500634, -76068218 - TextUtils.getCapsMode("", 0, 0)).intern(), networkInfo.getTypeName());
                    jSONObject.put(m3813((byte) (TextUtils.indexOf("", "", 0, 0) + 68), (short) (-72 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), View.resolveSize(0, 0) - 96, (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 322500630, -76068218 - (Process.myPid() >> 22)).intern(), networkInfo.getSubtype());
                    jSONObject.put(m3813((byte) (TextUtils.lastIndexOf("", '0') + PlaybackException.ERROR_CODE_AUTHENTICATION_EXPIRED), (short) (-2 - (ViewConfiguration.getPressedStateDuration() >> 16)), -96 - (ViewConfiguration.getScrollBarSize() >> 8), -322500625 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getTapTimeout() >> 16) - 76068218).intern(), networkInfo.getSubtypeName());
                    jSONObject.put(m3812((byte) (120 - ExpandableListView.getPackedPositionType(0)), "\u0019\u001b\u0007\t", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 4).intern(), telephonyManager.getNetworkOperator());
                    jSONObject.put(m3813((byte) (5 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (short) (KeyEvent.keyCodeFromString("") - 10), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 96, ((Process.getThreadPriority(0) + 20) >> 6) - 322500621, -76068218 - TextUtils.getOffsetBefore("", 0)).intern(), telephonyManager.getNetworkOperatorName());
                    jSONObject.put(m3812((byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1), "\u0019\u001bdd", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 4).intern(), telephonyManager.getNetworkCountryIso());
                    if (z) {
                        f2833 = (f2838 + 113) % 128;
                        jSONObject.put(m3812((byte) (View.combineMeasuredStates(0, 0) + 77), "\u0019\u001b\u0002\u0006", (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 5).intern(), telephonyManager.getSimOperator());
                        jSONObject.put(m3813((byte) (36 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), (short) ((KeyEvent.getMaxKeyCode() >> 16) - 125), ((byte) KeyEvent.getModifierMetaStateMask()) - 95, TextUtils.getOffsetBefore("", 0) - 322500617, (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) - 76068217).intern(), telephonyManager.getSimOperatorName());
                    }
                }
            }
        } catch (Throwable th) {
            n.m3958(m3812((byte) (41 - View.resolveSize(0, 0)), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r", 11 - Color.blue(0)).intern(), m3813((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 127), (short) (TextUtils.indexOf("", '0', 0) - 123), -96 - ((Process.getThreadPriority(0) + 20) >> 6), -322500613 - Color.red(0), (KeyEvent.getMaxKeyCode() >> 16) - 76068258).intern(), th);
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m3816(Context context, JSONObject jSONObject) {
        f2833 = (f2838 + 113) % 128;
        try {
            if (jw.m3776(context, m3813((byte) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 47), (short) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) - 73), -96 - (ViewConfiguration.getFadingEdgeLength() >> 16), -322500580 - (Process.myPid() >> 22), Color.red(0) - 76068230).intern())) {
                f2833 = (f2838 + 113) % 128;
                WifiInfo connectionInfo = ((WifiManager) context.getSystemService(m3813((byte) (29 - ((Process.getThreadPriority(0) + 20) >> 6)), (short) (-43 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 96, (Process.myPid() >> 22) - 322500544, -76068208 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())).getConnectionInfo();
                jSONObject.put(m3813((byte) (TextUtils.indexOf("", '0', 0) - 5), (short) (TextUtils.indexOf("", "", 0) - 79), -95 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 322500540, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 76068208).intern(), connectionInfo.getSupplicantState());
                if (connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
                    f2838 = (f2833 + 105) % 128;
                    jSONObject.put(m3813((byte) (ImageFormat.getBitsPerPixel(0) + 56), (short) (70 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 96, -322500536 - Color.blue(0), -92845424 - Color.rgb(0, 0, 0)).intern(), connectionInfo.getRssi());
                    jSONObject.put(m3812((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 85), "\u000b\u001d\u0001\u0012", (KeyEvent.getMaxKeyCode() >> 16) + 4).intern(), connectionInfo.getLinkSpeed());
                }
            }
        } catch (Throwable th) {
            n.m3958(m3812((byte) (41 - (ViewConfiguration.getPressedStateDuration() >> 16)), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r", (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 10).intern(), m3812((byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 81), "\u0010\u0011\u000e\n\u0011\f\u0013\b\r\u0007\f\u0018\u0017\u000b\u0005\u0013\u0005\r\u0000\u0007\u0014\u000b\f\u000e\u000b\u000e\u0004\t\u0000\tÅ", 31 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), th);
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m3806(DisplayMetrics displayMetrics) {
        int i = f2833 + 67;
        f2838 = i % 128;
        if (i % 2 != 0) {
            int i2 = 88 / 0;
            if (displayMetrics == null) {
                return;
            }
        } else if (displayMetrics == null) {
            return;
        }
        m3815(displayMetrics.heightPixels, displayMetrics.widthPixels);
        f2838 = (f2833 + 85) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m3807(JSONObject jSONObject) {
        int i = f2833 + 117;
        f2838 = i % 128;
        if (i % 2 == 0) {
            try {
                long totalRxBytes = TrafficStats.getTotalRxBytes();
                long currentTimeMillis = System.currentTimeMillis();
                long currentTimeMillis2 = System.currentTimeMillis();
                if (totalRxBytes != -1) {
                    long totalRxBytes2 = TrafficStats.getTotalRxBytes();
                    jSONObject.put(m3812((byte) (87 - View.resolveSize(0, 0)), "\u000b\u0000\u0001\u0012", 5 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), Math.round((1000.0f / ((float) (currentTimeMillis2 - currentTimeMillis))) * ((float) (totalRxBytes2 - totalRxBytes))));
                    jSONObject.put(m3812((byte) (117 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))), "\u000b\u0000\r\u001c", TextUtils.indexOf("", '0', 0) + 5).intern(), totalRxBytes2);
                }
                f2838 = (f2833 + 27) % 128;
            } catch (Throwable th) {
                n.m3958(m3812((byte) (Gravity.getAbsoluteGravity(0, 0) + 41), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r", (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 10).intern(), m3813((byte) (-87 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (short) (-45 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 96, TextUtils.getOffsetBefore("", 0) - 322500673, (ViewConfiguration.getScrollDefaultDelay() >> 16) - 76068258).intern(), th);
            }
        } else {
            TrafficStats.getTotalRxBytes();
            System.currentTimeMillis();
            System.currentTimeMillis();
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m3811(JSONObject jSONObject) {
        int i = f2833 + 9;
        f2838 = i % 128;
        if (i % 2 == 0) {
            JSONObject r0 = m3796();
            if (r0 != null) {
                kc.m3862(jSONObject, r0);
            }
            int i2 = f2833 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f2838 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        m3796();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m3817(Intent intent) {
        int i;
        int i2;
        Intent intent2 = intent;
        JSONObject jSONObject = new JSONObject();
        if (intent2 != null) {
            try {
                int i3 = -1;
                if (intent2.hasExtra(m3813((byte) ((Process.myPid() >> 22) + 77), (short) (TextUtils.getTrimmedLength("") + 46), View.resolveSize(0, 0) - 96, -322500532 - Color.blue(0), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 76068216).intern())) {
                    i = intent2.getIntExtra(m3813((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 77), (short) (46 - Gravity.getAbsoluteGravity(0, 0)), View.MeasureSpec.getSize(0) - 96, -322500532 - TextUtils.getOffsetAfter("", 0), TextUtils.indexOf("", '0') - 76068214).intern(), -1);
                    f2833 = (f2838 + 89) % 128;
                } else {
                    i = -1;
                }
                jSONObject.put(m3813((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 65), (short) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 37), -96 - Color.green(0), -322500524 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), -76068228 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))).intern(), i);
                if (!intent2.hasExtra(m3812((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 41), "\u000f\u0002\t\u0004", 5 - (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                    i2 = -1;
                } else {
                    f2838 = (f2833 + 15) % 128;
                    i2 = intent2.getIntExtra(m3812((byte) (View.getDefaultSize(0, 0) + 41), "\u000f\u0002\t\u0004", TextUtils.indexOf("", "") + 5).intern(), -1);
                }
                if (intent2.hasExtra(m3813((byte) (91 - TextUtils.indexOf("", "", 0)), (short) (-70 - (ViewConfiguration.getTouchSlop() >> 8)), View.MeasureSpec.makeMeasureSpec(0, 0) - 96, KeyEvent.keyCodeFromString("") - 322500521, TextUtils.indexOf("", "") - 76068212).intern())) {
                    i3 = intent2.getIntExtra(m3813((byte) (91 - Color.red(0)), (short) (-70 - Color.green(0)), -96 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getScrollBarSize() >> 8) - 322500521, -76068213 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))).intern(), -1);
                }
                jSONObject.put(m3812((byte) (8 - ImageFormat.getBitsPerPixel(0)), "\u0019\u000e\u0010\b", Drawable.resolveOpacity(0, 0) + 4).intern(), Math.round((((float) i2) * 100.0f) / ((float) i3)));
            } catch (Throwable th) {
                String intern = m3812((byte) (TextUtils.indexOf("", "") + 41), "\u000f\t\u0007\u0004\t\u0005\r\u000e\u0002\r", AndroidCharacter.getMirror('0') - '%').intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m3812((byte) (107 - TextUtils.lastIndexOf("", '0')), "\u0010\u0011\u000e\n\u0011\f\u0013\b\r\u0007\f\u0018\u000e\u001d\u0013\u000e\u000f\u0001\u000f\u0016\f\u000f\u0004\t\u0002\u000f\u0005\f\u000e\u0007\u000f\u001d\u0002\u0006\n\u0018", 37 - Color.blue(0)).intern());
                sb.append(th.getLocalizedMessage());
                n.m3961(intern, sb.toString());
            }
        }
        m3818(jSONObject);
        f2838 = (f2833 + 115) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static synchronized void m3818(JSONObject jSONObject) {
        synchronized (jy.class) {
            int i = f2833;
            f2841 = jSONObject;
            int i2 = i + 79;
            f2838 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 72 / 0;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3812(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f2840     // Catch:{ all -> 0x001e }
            char r2 = f2842     // Catch:{ all -> 0x001e }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jy.m3812(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m3813(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f2836;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f2837;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f2843 + i2] + i4);
                    } else {
                        i5 = (short) (f2835[f2843 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f2843 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f2834);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f2837;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f2835;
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
}
