package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class fy extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f2069 = {'c', 61908, 58139, 54559, 50821, 47317, 43533, 40051, 36267, 32764, 28987, 25467, 21671, 17946, 14356, 10644, 7124, 3354, 65363, 61568, 58096, 54334, 50790, 47028, 43515, 39719, 35989, 32407, 28679, 25163, 21377, 17803, 14121, 10601, 6841, 3327, 65055, 61544, 57783, 54031, 50523, 46742, 43247, 39437, 35957, 32170, 28667, 24889, 21369, 17599, 14079, 17900, 46162, 42634, 37071, 33545, 64843, 61341, 55797, 51249, 14964, 13488};

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2070 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2071;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f2072 = -6121103182133792325L;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3006() {
        f2071 = (f2070 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        String intern = m3005((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 51, Color.green(0), (char) (-1 - ImageFormat.getBitsPerPixel(0))).intern();
        f2070 = (f2071 + 65) % 128;
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3007() {
        f2070 = (f2071 + 101) % 128;
        String intern = m3005(TextUtils.indexOf("", '0', 0, 0) + 12, 50 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 17804)).intern();
        f2070 = (f2071 + 81) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3008() {
        int i = f2070 + 25;
        f2071 = i % 128;
        Class<IronSourceAdQuality> cls = IronSourceAdQuality.class;
        if (i % 2 != 0) {
            int i2 = 45 / 0;
        }
        return cls;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3009() {
        be beVar = new be(m3007());
        int i = f2070 + 45;
        f2071 = i % 128;
        if (i % 2 != 0) {
            int i2 = 88 / 0;
        }
        return beVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m3005(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f2069[i2 + i3]) ^ (((long) i3) * f2072)) ^ ((long) c)));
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
}
