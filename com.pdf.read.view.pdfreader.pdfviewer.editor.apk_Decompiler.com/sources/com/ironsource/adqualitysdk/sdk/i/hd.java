package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.ViewConfiguration;

public final class hd extends gy<MediaPlayer.OnInfoListener> implements MediaPlayer.OnInfoListener {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int[] f2227 = {1260408040, 1699075126, 1632814538, 2069126387, -544002379, -755987528, -1610226379, -1252824617, 1498879879, 1126469655, 1688257541, 739692328, 167538209, -764167520, -634473638, -495941216, -1708373931, 1000449791};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2228 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2229 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private e f2230;

    public interface e {
        /* renamed from: ﻛ  reason: contains not printable characters */
        boolean m3180(hd hdVar, MediaPlayer mediaPlayer, int i, int i2);
    }

    public hd(MediaPlayer.OnInfoListener onInfoListener, e eVar) {
        super(onInfoListener);
        this.f2230 = eVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m3179(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2227.clone();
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

    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            this.f2230.m3180(this, mediaPlayer, i, i2);
            f2229 = (f2228 + 79) % 128;
        } catch (Throwable th) {
            kb.m3855(m3179(new int[]{80066108, 207298318, -1549697645, 1463085415, 1600108361, 1088065656, -859895970, -1615364345, 381713224, -1800873089, 1548957156, -1093168547}, 23 - TextUtils.indexOf("", "", 0)).intern(), m3179(new int[]{-681051340, 1754331367, -448412854, -337925248, 1062563970, 1504136524, 1569156958, -594432613, 1990793783, 2125621103, 134399651, 2066719541, -550159074, 727555531}, 28 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))).intern(), th, false);
        }
        if (m3150() == null) {
            return false;
        }
        int i3 = f2228 + 63;
        f2229 = i3 % 128;
        if (i3 % 2 != 0) {
            return ((MediaPlayer.OnInfoListener) m3150()).onInfo(mediaPlayer, i, i2);
        }
        boolean onInfo = ((MediaPlayer.OnInfoListener) m3150()).onInfo(mediaPlayer, i, i2);
        int i4 = 75 / 0;
        return onInfo;
    }
}
