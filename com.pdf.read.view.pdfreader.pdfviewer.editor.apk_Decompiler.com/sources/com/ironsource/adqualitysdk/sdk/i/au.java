package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public final class au {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static int f413 = 0;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static short[] f414 = null;

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static int f415 = 1;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f416 = 91;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static long f417 = -2712609236675154410L;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f418 = -1881330655;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f419 = 419090097;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static byte[] f420 = {51, 61, -59, 59, -61, 39, 20, -21, 21, -18, 49, -59, 20, -23, 19, 45, -15, -49, 51, -63, 59, 55, -64, 63, -59, 114, -13, 49, -59, 52, -55, 51, 13, -9, -56, 58, -124, -118, 114, -116, 116, -112, -93, 92, -94, 89, -122, 114, -93, 94, -92, -102, 70, 120, -124, 118, -116, Byte.MIN_VALUE, 119, -120, 114, -59, 58, -114, -126, -78, 68, -122, 114, -125, 126, -124, -70, 64, Byte.MAX_VALUE, -115, 89, 85, 87, -120, 105, -125, -65, -76, 67, -26, -63, -53, 54, 52, -53, -53, 38, 55, 3, -10, -77, 68, 75, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: ﻐ  reason: contains not printable characters */
    private JSONObject f421;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private JSONObject f422;

    /* renamed from: ｋ  reason: contains not printable characters */
    private final List<String> f423;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final List<String> f424 = new ArrayList();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final List<String> f425 = Arrays.asList(new String[]{m654("衊☳洧ㅦﭹ䲦䀳▆㦑葀㢜﷞膥?됰졅ᖖꤠಝჵ", ViewConfiguration.getWindowTouchSlop() >> 8).intern(), m654("憪쿒朝㭕߹෉刂꧕⾵앍髲텱絠썔ᢸ빏", ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern(), ""});

    public au() {
        List<String> asList = Arrays.asList(new String[]{m652((byte) (TextUtils.indexOf("", '0') + 55), (short) (ViewConfiguration.getScrollBarFadeDuration() >> 16), -16777270 - Color.rgb(0, 0, 0), Gravity.getAbsoluteGravity(0, 0) - 419090097, 1881330754 - TextUtils.getOffsetAfter("", 0)).intern(), m652((byte) (-127 - (ViewConfiguration.getJumpTapTimeout() >> 16)), (short) (ViewConfiguration.getScrollDefaultDelay() >> 16), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 51, Color.alpha(0) - 419090061, (ViewConfiguration.getFadingEdgeLength() >> 16) + 1881330754).intern(), m654("䶈䷡鄖㽯█禊䢜䊮奤浽詧㵟⇌땸㈇擮ﳛ箤겛끭䑯ꍊ푙磀谂ῑ㼧ퟂᒫ䞒蝢Ὢ屟輼俐朇藲㛑ᘢ꺺춯纎?畗", -1 - TextUtils.indexOf("", '0', 0, 0)).intern(), m654("䵁䴨퀌繵᱉䁋莏覽᡾咼䅴㶖惖貹樂搧ꤟ씚낷걒綮桙풐㧚뗃⁛ἤ縺?䝇왿⚺靗迲໗廎仹㘰场靣ڔ繒龇쾾빋ꛠ߆", MotionEvent.axisFromString("") + 1).intern()});
        this.f423 = asList;
        m654("逳遄뛎᢮嶂Ǟ职", View.MeasureSpec.makeMeasureSpec(0, 0)).intern();
        m652((byte) (-88 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (short) View.MeasureSpec.getSize(0), (ViewConfiguration.getPressedStateDuration() >> 16) - 87, Drawable.resolveOpacity(0, 0) - 419090021, View.MeasureSpec.getMode(0) + 1881330774).intern();
        m654("梯棆龩㇜浊ㄖ㊗", TextUtils.indexOf("", "")).intern();
        m652((byte) (121 - KeyEvent.getDeadChar(0, 0)), (short) (ViewConfiguration.getJumpTapTimeout() >> 16), -87 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -419090018 - Color.argb(0, 0, 0, 0), 1881330760 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        m654("꭪ꬌ骋㓩뉩፴", TextUtils.indexOf("", '0', 0) + 1).intern();
        m654("㔚㕿㜾饜?艟쫉", ViewConfiguration.getFadingEdgeLength() >> 16).intern();
        m652((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) - 69), (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (ViewConfiguration.getEdgeSlop() >> 16) - 87, (Process.myPid() >> 22) - 419090015, TextUtils.indexOf("", '0') + 1881330761).intern();
        this.f421 = new JSONObject();
        this.f422 = new JSONObject();
        try {
            for (String put : asList) {
                this.f422.put(put, m652((byte) (View.MeasureSpec.getSize(0) + 28), (short) (-1 - TextUtils.lastIndexOf("", '0', 0, 0)), -90 - TextUtils.lastIndexOf("", '0', 0), -419090012 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1881330769 - Color.green(0)).intern());
            }
        } catch (JSONException unused) {
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m653(au auVar, String str) {
        f413 = (f415 + 41) % 128;
        auVar.m655(str);
        f415 = (f413 + 35) % 128;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L_0x001d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L_0x001d;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m655(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = f415
            int r0 = r0 + 105
            int r1 = r0 % 128
            f413 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0017
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 14
            int r1 = r1 / 0
            if (r0 != 0) goto L_0x0025
            goto L_0x001d
        L_0x0017:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L_0x0025
        L_0x001d:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0025 }
            r0.<init>(r3)     // Catch:{ JSONException -> 0x0025 }
            r2.f421 = r0     // Catch:{ JSONException -> 0x0025 }
            return
        L_0x0025:
            int r3 = f413
            int r3 = r3 + 73
            int r3 = r3 % 128
            f415 = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.au.m655(java.lang.String):void");
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final String m656() {
        f413 = (f415 + 43) % 128;
        String optString = this.f421.optString(m654("胾肚㽋鄩冤෬뷥럓", 1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), m654("ꃳꂒ鬼㕞㴔慔", ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern());
        int i = f413 + 115;
        f415 = i % 128;
        if (i % 2 != 0) {
            return optString;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final int m657() {
        f415 = (f413 + 83) % 128;
        int optInt = this.f421.optInt(m652((byte) (64 - TextUtils.indexOf("", '0', 0, 0)), (short) TextUtils.getOffsetBefore("", 0), -87 - (ViewConfiguration.getKeyRepeatDelay() >> 16), -419090001 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 1881330754 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))).intern(), IronSourceError.ERROR_CAPPING_VALIDATION_FAILED);
        f415 = (f413 + 69) % 128;
        return optInt;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final JSONObject m658() {
        JSONObject optJSONObject = this.f421.optJSONObject(m654("뾲ᇐ祧┭␒⸳", -1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))).intern());
        if (optJSONObject != null) {
            return optJSONObject;
        }
        int i = f413;
        int i2 = i + 105;
        f415 = i2 % 128;
        if (i2 % 2 != 0) {
            JSONObject jSONObject = this.f422;
            f415 = (i + 5) % 128;
            return jSONObject;
        }
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final List<String> m659() {
        List<String> r0 = kc.m3865(this.f421, m654("㔚㕿㜾饜?艟쫉", KeyEvent.keyCodeFromString("")).intern(), (List<String>) new ArrayList());
        int i = f415 + 37;
        f413 = i % 128;
        if (i % 2 == 0) {
            return r0;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m661(ix ixVar) {
        m655(ixVar.m3515(m652((byte) (Gravity.getAbsoluteGravity(0, 0) - 55), (short) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), -82 - (KeyEvent.getMaxKeyCode() >> 16), -419090011 - (Process.myPid() >> 22), 1881330771 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), m652((byte) (1 - Color.blue(0)), (short) (-1 - ExpandableListView.getPackedPositionChild(0)), -88 - TextUtils.getCapsMode("", 0, 0), Color.red(0) - 419090003, 1881330709 - TextUtils.lastIndexOf("", '0', 0)).intern(), new ip() {
            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m666(String str) {
                au.m653(au.this, str);
            }
        }));
        int i = f415 + 111;
        f413 = i % 128;
        if (i % 2 != 0) {
            int i2 = 96 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final List<String> m663() {
        f415 = (f413 + 113) % 128;
        List<String> r0 = kc.m3865(this.f421, m654("梯棆龩㇜浊ㄖ㊗", ViewConfiguration.getTouchSlop() >> 8).intern(), this.f424);
        int i = f415 + 91;
        f413 = i % 128;
        if (i % 2 != 0) {
            int i2 = 56 / 0;
        }
        return r0;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final int m665() {
        f413 = (f415 + 85) % 128;
        int optInt = this.f421.optInt(m652((byte) ((ViewConfiguration.getEdgeSlop() >> 16) - 88), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), TextUtils.indexOf("", '0') - 86, -419090022 - TextUtils.indexOf("", '0', 0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1881330774).intern(), 7);
        f413 = (f415 + 35) % 128;
        return optInt;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final List<String> m662() {
        List<String> r0 = kc.m3865(this.f421, m654("꭪ꬌ骋㓩뉩፴", Color.red(0)).intern(), (List<String>) new ArrayList());
        f415 = (f413 + 25) % 128;
        return r0;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m652(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f416;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f420;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f419 + i2] + i4);
                    } else {
                        i5 = (short) (f414[f419 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f419 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f418);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f420;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f414;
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

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final int m660() {
        f415 = (f413 + 37) % 128;
        int optInt = this.f421.optInt(m652((byte) (121 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), (short) View.MeasureSpec.makeMeasureSpec(0, 0), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 88, (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) - 419090017, ImageFormat.getBitsPerPixel(0) + 1881330761).intern(), 2);
        f415 = (f413 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return optInt;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final List<String> m664() {
        JSONObject jSONObject;
        int maxKeyCode;
        int i = f413 + 79;
        f415 = i % 128;
        if (i % 2 == 0) {
            jSONObject = this.f421;
            maxKeyCode = KeyEvent.getMaxKeyCode() / 99;
        } else {
            jSONObject = this.f421;
            maxKeyCode = KeyEvent.getMaxKeyCode() >> 16;
        }
        List<String> r0 = kc.m3865(jSONObject, m654("逳遄뛎᢮嶂Ǟ职", maxKeyCode).intern(), this.f425);
        int i2 = f415 + 15;
        f413 = i2 % 128;
        if (i2 % 2 == 0) {
            return r0;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m654(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f417     // Catch:{ all -> 0x0034 }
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
            long r7 = f417     // Catch:{ all -> 0x0034 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.au.m654(java.lang.String, int):java.lang.String");
    }
}
