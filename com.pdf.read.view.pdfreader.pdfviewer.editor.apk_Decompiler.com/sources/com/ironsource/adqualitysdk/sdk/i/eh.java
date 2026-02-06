package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public final class eh extends ej {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f1909 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f1910 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1911 = -684344474;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static short[] f1912 = null;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static byte[] f1913 = {37, 79, -100, -93, -109, -99, -85, -112, -97, -107, -80, -30, 73, -84, -101, -28, 73, -95, -92, -108, -84, -115, -82, -118, -97, -16, 86, -106, -94, -110, -80, -119, -90, -88, -120, -82, -30, 75, -96, -102, -99, -54, 36, -55, 46, 27, 24, 37, 16, 108, -39, 28, 14, 31, 32, 28, 29, 24, 31, 34, 22, 114, -49, 28, 108, -32, 31, 88, -40, 15, 27, 114, -50, 24, 113, -42, 22, 34, 13, 36, 27, 113, 3};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1914 = 5;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1915 = -1158122413;

    public eh(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m2899(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f1914;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f1913;
                    i5 = bArr != null ? (byte) (bArr[f1911 + i2] + i4) : (short) (f1912[f1911 + i2] + i4);
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f1911 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f1915);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f1913;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f1912;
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

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2900(dr drVar, cp cpVar) {
        dr drVar2 = drVar;
        cp cpVar2 = cpVar;
        du r4 = m2904().m2890(drVar2, cpVar2);
        try {
            Object r0 = m2905().m2890(drVar2, cpVar2).m2839();
            if (r0 instanceof JSONObject) {
                return new du(((JSONObject) r0).opt((String) r4.m2839()));
            }
            if (r0 instanceof JSONArray) {
                return new du(((JSONArray) r0).opt(r4.m2844().intValue()));
            }
            if (r0 instanceof Map) {
                return new du(((Map) r0).get(r4.m2839()));
            }
            if (r0 instanceof List) {
                return new du(((List) r0).get(r4.m2844().intValue()));
            }
            if (r0.getClass().isArray()) {
                du duVar = new du(((Object[]) r0)[r4.m2844().intValue()]);
                int i = f1910 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                f1909 = i % 128;
                if (i % 2 != 0) {
                    return duVar;
                }
                throw null;
            }
            String r42 = cpVar.m2291();
            StringBuilder sb = new StringBuilder();
            sb.append(m2899((byte) TextUtils.getOffsetBefore("", 0), (short) (99 - View.resolveSizeAndState(0, 0, 0)), -6 - (ViewConfiguration.getEdgeSlop() >> 16), View.resolveSize(0, 0) + 684344474, 1158122482 - ExpandableListView.getPackedPositionGroup(0)).intern());
            sb.append(this);
            sb.append(m2889());
            sb.append(m2899((byte) Color.red(0), (short) ((ViewConfiguration.getFadingEdgeLength() >> 16) - 29), TextUtils.getCapsMode("", 0, 0) - 6, 684344516 - (ViewConfiguration.getTapTimeout() >> 16), 1158122471 - Color.green(0)).intern());
            sb.append(r0);
            cq.m2437(r42, sb.toString(), (Throwable) null);
            du duVar2 = new du((Object) null);
            int i2 = f1909 + 81;
            f1910 = i2 % 128;
            if (i2 % 2 == 0) {
                return duVar2;
            }
            throw null;
        } catch (Exception e) {
            String r2 = cpVar.m2291();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m2899((byte) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (short) (99 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), -5 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 684344474, 1158122483 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))).intern());
            sb2.append(this);
            sb2.append(m2889());
            cq.m2437(r2, sb2.toString(), e);
        }
    }
}
