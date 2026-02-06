package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executors;

public class ju {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2806 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2807 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2808 = -1197894392;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2809 = 38;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2810 = -1116802513;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static byte[] f2811 = {-21, -17, 25, -13, 48, -23, -25, 17, -25, 0, -56, 1, -49, 84, -66, 65, -8, 17, 89, 89, -86, -66, -19, 21, 85, -87, 89, 83, -66, 82, 65, -65, -23, 2, -81, 81, -84, -127, 35, -33, -33, -38, -39, -53, -63, 56, -54, 34, 33, -5, 54, -37, 37, -50, 6, -44, -34, 5, -4, -7, -11, 9, -3, -34, 22, -3, 3, -22, 38, -14, -8, 17, -9, -5, -16, -3, -1, 18, 10, -15, -16, 13, 11, -7, 8, -9, 14, -18, -1, 14, 33, -44, 56, 45, 32, -17, 19, -31, -24, 23, 69, -81, -17, 19, -29, 18, -31, 17, 25, -24, 23, 82, -72, 21, -21, 22, 59, 110, -99, 109, 39, -54, 98, -111, 97, 105, -104, 103, 34, -33, -97, 99, -109, 117, -102, -107, 105, 37, -56, 101, -101, 102, 75, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static short[] f2812;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3765(it itVar) {
        int i = f2807 + 77;
        f2806 = i % 128;
        if (i % 2 != 0) {
            try {
                Executors.newSingleThreadExecutor().execute(itVar);
                f2806 = (f2807 + 59) % 128;
            } catch (Throwable th) {
                kb.m3855(m3769((byte) (Color.alpha(0) - 20), (short) Color.red(0), TextUtils.indexOf("", '0', 0) - 23, TextUtils.indexOf("", '0', 0) + 1197894393, 1116802578 - View.MeasureSpec.getSize(0)).intern(), m3769((byte) (-85 - ImageFormat.getBitsPerPixel(0)), (short) (ViewConfiguration.getKeyRepeatDelay() >> 16), -13 - TextUtils.lastIndexOf("", '0', 0, 0), 1197894405 - TextUtils.getCapsMode("", 0, 0), 1116802581 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))).intern(), th, false);
            }
        } else {
            Executors.newSingleThreadExecutor().execute(itVar);
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static long m3767() {
        f2806 = (f2807 + 93) % 128;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        f2806 = (f2807 + 95) % 128;
        return elapsedRealtime;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static long m3768() {
        f2806 = (f2807 + 59) % 128;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        f2807 = (f2806 + 111) % 128;
        return timeInMillis;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static List m3771(List list, List list2) {
        HashSet hashSet = new HashSet(list);
        if (list2 != null) {
            f2807 = (f2806 + 77) % 128;
            hashSet.addAll(list2);
            f2807 = (f2806 + 35) % 128;
        }
        return new ArrayList(hashSet);
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x01d6 */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x01c4 A[SYNTHETIC, Splitter:B:17:0x01c4] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0250 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0251  */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String m3770(java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) {
        /*
            java.lang.String r1 = ""
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r5 = 1116802578(0x42910e12, float:72.52748)
            r7 = 48
            r8 = 0
            r10 = 16
            r11 = 0
            byte[] r0 = r20.getBytes()     // Catch:{ all -> 0x01d7 }
            byte[] r0 = android.util.Base64.decode(r0, r11)     // Catch:{ all -> 0x01d7 }
            int r12 = r0.length     // Catch:{ all -> 0x01d7 }
            byte[] r0 = java.util.Arrays.copyOfRange(r0, r10, r12)     // Catch:{ all -> 0x01d7 }
            byte[] r12 = m3766((java.lang.String) r22)     // Catch:{ all -> 0x0161 }
            byte[] r13 = m3766((java.lang.String) r23)     // Catch:{ all -> 0x0161 }
            int r14 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0161 }
            int r14 = r14 >> r10
            int r14 = r14 + -38
            byte r14 = (byte) r14     // Catch:{ all -> 0x0161 }
            long r15 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0161 }
            int r15 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            int r15 = r15 + -1
            short r15 = (short) r15     // Catch:{ all -> 0x0161 }
            int r16 = android.text.TextUtils.getTrimmedLength(r1)     // Catch:{ all -> 0x0161 }
            int r6 = r16 + -18
            int r16 = android.text.TextUtils.lastIndexOf(r1, r7)     // Catch:{ all -> 0x0161 }
            r17 = 1197894431(0x47666b1f, float:58987.12)
            int r3 = r16 + r17
            int r16 = android.graphics.Color.rgb(r11, r11, r11)     // Catch:{ all -> 0x0161 }
            r17 = 1133579794(0x43910e12, float:290.10992)
            int r4 = r16 + r17
            java.lang.String r3 = m3769(r14, r15, r6, r3, r4)     // Catch:{ all -> 0x0161 }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x0161 }
            javax.crypto.Cipher r3 = javax.crypto.Cipher.getInstance(r3)     // Catch:{ all -> 0x0161 }
            javax.crypto.spec.PBEKeySpec r4 = new javax.crypto.spec.PBEKeySpec     // Catch:{ all -> 0x0161 }
            char[] r6 = r21.toCharArray()     // Catch:{ all -> 0x0161 }
            r14 = 1
            r15 = 256(0x100, float:3.59E-43)
            r4.<init>(r6, r13, r14, r15)     // Catch:{ all -> 0x0161 }
            int r6 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0161 }
            int r6 = r6 >> r10
            int r6 = r6 + -4
            byte r6 = (byte) r6     // Catch:{ all -> 0x0161 }
            int r13 = android.view.KeyEvent.getDeadChar(r11, r11)     // Catch:{ all -> 0x0161 }
            short r13 = (short) r13     // Catch:{ all -> 0x0161 }
            int r14 = android.text.TextUtils.indexOf(r1, r7)     // Catch:{ all -> 0x0161 }
            int r14 = r14 + -3
            int r15 = android.text.TextUtils.indexOf(r1, r7, r11, r11)     // Catch:{ all -> 0x0161 }
            r16 = 1197894450(0x47666b32, float:58987.195)
            int r15 = r15 + r16
            int r16 = android.graphics.Color.green(r11)     // Catch:{ all -> 0x0161 }
            r17 = 1116802593(0x42910e21, float:72.527596)
            int r10 = r17 - r16
            java.lang.String r6 = m3769(r6, r13, r14, r15, r10)     // Catch:{ all -> 0x0161 }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x0161 }
            int r10 = android.view.View.MeasureSpec.getSize(r11)     // Catch:{ all -> 0x0161 }
            int r10 = 32 - r10
            byte r10 = (byte) r10     // Catch:{ all -> 0x0161 }
            int r13 = android.text.TextUtils.indexOf(r1, r1)     // Catch:{ all -> 0x0161 }
            short r13 = (short) r13     // Catch:{ all -> 0x0161 }
            int r14 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0161 }
            int r14 = r14 >> 8
            int r14 = -36 - r14
            int r15 = android.text.TextUtils.lastIndexOf(r1, r7, r11, r11)     // Catch:{ all -> 0x0161 }
            r16 = 1197894481(0x47666b51, float:58987.316)
            int r15 = r16 - r15
            long r18 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0161 }
            int r16 = (r18 > r8 ? 1 : (r18 == r8 ? 0 : -1))
            int r7 = r16 + r5
            java.lang.String r7 = m3769(r10, r13, r14, r15, r7)     // Catch:{ all -> 0x0161 }
            java.lang.String r7 = r7.intern()     // Catch:{ all -> 0x0161 }
            javax.crypto.SecretKeyFactory r6 = javax.crypto.SecretKeyFactory.getInstance(r6, r7)     // Catch:{ all -> 0x0161 }
            javax.crypto.SecretKey r4 = r6.generateSecret(r4)     // Catch:{ all -> 0x0161 }
            javax.crypto.spec.IvParameterSpec r6 = new javax.crypto.spec.IvParameterSpec     // Catch:{ all -> 0x0161 }
            int r7 = r3.getBlockSize()     // Catch:{ all -> 0x0161 }
            r6.<init>(r12, r11, r7)     // Catch:{ all -> 0x0161 }
            r7 = 2
            r3.init(r7, r4, r6)     // Catch:{ all -> 0x0161 }
            javax.crypto.CipherInputStream r4 = new javax.crypto.CipherInputStream     // Catch:{ all -> 0x0161 }
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0161 }
            r6.<init>(r0)     // Catch:{ all -> 0x0161 }
            r4.<init>(r6, r3)     // Catch:{ all -> 0x0161 }
            int r0 = android.graphics.Color.rgb(r11, r11, r11)     // Catch:{ all -> 0x015a }
            r3 = -16777249(0xfffffffffeffffdf, float:-1.7014085E38)
            int r3 = r3 - r0
            byte r0 = (byte) r3     // Catch:{ all -> 0x015a }
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x015a }
            r6 = 16
            int r3 = r3 >> r6
            short r3 = (short) r3     // Catch:{ all -> 0x015a }
            int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x015a }
            int r7 = r7 >> r6
            int r7 = -33 - r7
            int r10 = android.graphics.Color.rgb(r11, r11, r11)     // Catch:{ all -> 0x015a }
            r12 = 1214671699(0x48666b53, float:235949.3)
            int r10 = r10 + r12
            int r12 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x015a }
            int r12 = r12 >> r6
            r6 = 1116802598(0x42910e26, float:72.52763)
            int r12 = r12 + r6
            java.lang.String r0 = m3769(r0, r3, r7, r10, r12)     // Catch:{ all -> 0x015a }
            r0.intern()     // Catch:{ all -> 0x015a }
            r0 = 8192(0x2000, float:1.14794E-41)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x015a }
            int r3 = r4.read(r0)     // Catch:{ all -> 0x015a }
        L_0x0118:
            if (r3 < 0) goto L_0x015c
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x015a }
            int r7 = android.text.TextUtils.getTrimmedLength(r1)     // Catch:{ all -> 0x015a }
            int r7 = -33 - r7
            byte r7 = (byte) r7     // Catch:{ all -> 0x015a }
            int r10 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x015a }
            r12 = 16
            int r10 = r10 >> r12
            short r10 = (short) r10     // Catch:{ all -> 0x015a }
            long r12 = android.widget.ExpandableListView.getPackedPositionForChild(r11, r11)     // Catch:{ all -> 0x015a }
            int r12 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            int r12 = r12 + -32
            r13 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r1, r13)     // Catch:{ all -> 0x015a }
            r13 = 1197894484(0x47666b54, float:58987.33)
            int r14 = r14 + r13
            long r15 = android.widget.ExpandableListView.getPackedPositionForChild(r11, r11)     // Catch:{ all -> 0x015a }
            int r13 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            r15 = 1116802597(0x42910e25, float:72.527626)
            int r15 = r15 - r13
            java.lang.String r7 = m3769(r7, r10, r12, r14, r15)     // Catch:{ all -> 0x015a }
            java.lang.String r7 = r7.intern()     // Catch:{ all -> 0x015a }
            r6.<init>(r0, r11, r3, r7)     // Catch:{ all -> 0x015a }
            r2.append(r6)     // Catch:{ all -> 0x015a }
            int r3 = r4.read(r0)     // Catch:{ all -> 0x015a }
            goto L_0x0118
        L_0x015a:
            r0 = move-exception
            goto L_0x0163
        L_0x015c:
            r4.close()     // Catch:{ all -> 0x0240 }
            goto L_0x0240
        L_0x0161:
            r0 = move-exception
            r4 = 0
        L_0x0163:
            int r3 = android.widget.ExpandableListView.getPackedPositionChild(r8)     // Catch:{ all -> 0x01d0 }
            int r3 = -21 - r3
            byte r3 = (byte) r3     // Catch:{ all -> 0x01d0 }
            int r6 = android.view.View.getDefaultSize(r11, r11)     // Catch:{ all -> 0x01d0 }
            short r6 = (short) r6     // Catch:{ all -> 0x01d0 }
            long r12 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x01d0 }
            int r7 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            int r7 = -23 - r7
            r10 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r1, r10)     // Catch:{ all -> 0x01d0 }
            r10 = 1197894393(0x47666af9, float:58986.973)
            int r12 = r12 + r10
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x01d0 }
            int r10 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            r13 = 1116802579(0x42910e13, float:72.52749)
            int r13 = r13 - r10
            java.lang.String r3 = m3769(r3, r6, r7, r12, r13)     // Catch:{ all -> 0x01d0 }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x01d0 }
            int r6 = android.graphics.drawable.Drawable.resolveOpacity(r11, r11)     // Catch:{ all -> 0x01d0 }
            int r6 = 22 - r6
            byte r6 = (byte) r6     // Catch:{ all -> 0x01d0 }
            int r7 = android.view.KeyEvent.getDeadChar(r11, r11)     // Catch:{ all -> 0x01d0 }
            short r7 = (short) r7     // Catch:{ all -> 0x01d0 }
            int r10 = android.view.View.getDefaultSize(r11, r11)     // Catch:{ all -> 0x01d0 }
            int r10 = r10 + -15
            long r12 = android.widget.ExpandableListView.getPackedPositionForGroup(r11)     // Catch:{ all -> 0x01d0 }
            int r12 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            r13 = 1197894487(0x47666b57, float:58987.34)
            int r12 = r12 + r13
            int r13 = android.text.TextUtils.getTrimmedLength(r1)     // Catch:{ all -> 0x01d0 }
            r14 = 1116802582(0x42910e16, float:72.52751)
            int r13 = r13 + r14
            java.lang.String r6 = m3769(r6, r7, r10, r12, r13)     // Catch:{ all -> 0x01d0 }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x01d0 }
            com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r3, (java.lang.String) r6, (java.lang.Throwable) r0, (boolean) r11)     // Catch:{ all -> 0x01d0 }
            if (r4 == 0) goto L_0x0240
            r4.close()     // Catch:{ all -> 0x0240 }
            int r0 = f2806
            int r0 = r0 + 109
            int r0 = r0 % 128
            f2807 = r0
            goto L_0x0240
        L_0x01d0:
            r0 = move-exception
            if (r4 == 0) goto L_0x01d6
            r4.close()     // Catch:{ all -> 0x01d6 }
        L_0x01d6:
            throw r0     // Catch:{ all -> 0x01d7 }
        L_0x01d7:
            r0 = move-exception
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r11)
            int r3 = r3 + -19
            byte r3 = (byte) r3
            r4 = 48
            int r6 = android.text.TextUtils.indexOf(r1, r4)
            int r4 = -1 - r6
            short r4 = (short) r4
            int r6 = android.view.ViewConfiguration.getScrollDefaultDelay()
            r7 = 16
            int r6 = r6 >> r7
            int r6 = r6 + -24
            r10 = 1197894392(0x47666af8, float:58986.97)
            int r12 = android.view.KeyEvent.keyCodeFromString(r1)
            int r10 = r10 - r12
            int r12 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r12 = r12 >> r7
            int r12 = r12 + r5
            java.lang.String r3 = m3769(r3, r4, r6, r10, r12)
            java.lang.String r3 = r3.intern()
            int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r4 = r4 >> r7
            int r4 = r4 + 102
            byte r4 = (byte) r4
            long r5 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            int r5 = r5 + -1
            short r5 = (short) r5
            int r6 = android.view.ViewConfiguration.getTouchSlop()
            int r6 = r6 >> 8
            int r6 = -11 - r6
            r7 = 1197894510(0x47666b6e, float:58987.43)
            r8 = 48
            int r1 = android.text.TextUtils.indexOf(r1, r8, r11, r11)
            int r1 = r1 + r7
            float r7 = android.util.TypedValue.complexToFloat(r11)
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            r8 = 1116802582(0x42910e16, float:72.52751)
            int r7 = r7 + r8
            java.lang.String r1 = m3769(r4, r5, r6, r1, r7)
            java.lang.String r1 = r1.intern()
            com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r3, (java.lang.String) r1, (java.lang.Throwable) r0, (boolean) r11)
        L_0x0240:
            java.lang.String r0 = r2.toString()
            int r1 = f2807
            int r1 = r1 + 115
            int r2 = r1 % 128
            f2806 = r2
            r2 = 2
            int r1 = r1 % r2
            if (r1 == 0) goto L_0x0251
            return r0
        L_0x0251:
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ju.m3770(java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static byte[] m3766(String str) {
        f2806 = (f2807 + 67) % 128;
        int length = str.length();
        byte[] bArr = new byte[(length / 2)];
        int i = 0;
        while (i < length) {
            f2806 = (f2807 + 77) % 128;
            bArr[i / 2] = (byte) (Character.digit(str.charAt(i + 1), 16) + (Character.digit(str.charAt(i), 16) << 4));
            i += 2;
            f2806 = (f2807 + 15) % 128;
        }
        return bArr;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m3769(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f2809;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f2811;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f2808 + i2] + i4);
                    } else {
                        i5 = (short) (f2812[f2808 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f2808 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f2810);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f2811;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f2812;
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
