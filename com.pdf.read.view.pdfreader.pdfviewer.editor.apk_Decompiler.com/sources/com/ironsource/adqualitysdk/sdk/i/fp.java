package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class fp extends fq {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2023 = -157868112;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static byte[] f2024 = {-31, -102, 76, -113, -34, -34, -34, -31, -69, -48, -48};

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2025 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f2026 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static short[] f2027 = null;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2028 = -523179864;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2029 = 35;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private fq f2030;

    /* renamed from: ｋ  reason: contains not printable characters */
    private fq f2031;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private ee f2032;

    public fp(ee eeVar, fq fqVar, fq fqVar2) {
        this.f2032 = eeVar;
        this.f2031 = fqVar;
        this.f2030 = fqVar2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m2980(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f2029;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f2024;
                    i5 = bArr != null ? (byte) (bArr[f2028 + i2] + i4) : (short) (f2027[f2028 + i2] + i4);
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f2028 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f2023);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f2024;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f2027;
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

    public final boolean equals(Object obj) {
        int i = f2025;
        f2026 = (i + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        if (this == obj) {
            f2026 = (i + 33) % 128;
            return true;
        }
        if (obj != null) {
            f2026 = (i + 37) % 128;
            if (fp.class == obj.getClass()) {
                fp fpVar = (fp) obj;
                ee eeVar = this.f2032;
                if (eeVar == null ? fpVar.f2032 != null : !eeVar.equals(fpVar.f2032)) {
                    return false;
                }
                fq fqVar = this.f2031;
                if (fqVar == null ? fpVar.f2031 != null : !fqVar.equals(fpVar.f2031)) {
                    return false;
                }
                fq fqVar2 = this.f2030;
                if (fqVar2 != null) {
                    f2025 = (f2026 + 55) % 128;
                    return fqVar2.equals(fpVar.f2030);
                } else if (fpVar.f2030 == null) {
                    int i2 = f2026 + 39;
                    f2025 = i2 % 128;
                    return i2 % 2 != 0;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        ee eeVar = this.f2032;
        int i3 = 0;
        if (eeVar != null) {
            f2025 = (f2026 + 5) % 128;
            i = eeVar.hashCode();
            f2025 = (f2026 + 51) % 128;
        } else {
            i = 0;
        }
        int i4 = i * 31;
        fq fqVar = this.f2031;
        int hashCode = (i4 + (fqVar != null ? fqVar.hashCode() : 0)) * 31;
        fq fqVar2 = this.f2030;
        if (fqVar2 != null) {
            f2026 = (f2025 + 85) % 128;
            i3 = fqVar2.hashCode();
            i2 = f2025 + 53;
        } else {
            i2 = f2025 + 89;
        }
        f2026 = i2 % 128;
        return hashCode + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m2980((byte) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 109), ((Process.getThreadPriority(0) + 20) >> 6) - 36, 523179864 - (ViewConfiguration.getScrollBarSize() >> 8), 157868217 - KeyEvent.normalizeMetaState(0)).intern());
        sb.append(this.f2032);
        sb.append(m2980((byte) View.MeasureSpec.getMode(0), (short) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 16), -36 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), TextUtils.indexOf("", '0', 0, 0) + 523179869, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 157868152).intern());
        if (this.f2031 instanceof fk) {
            sb.append(m2980((byte) (ViewConfiguration.getScrollBarSize() >> 8), (short) ((Process.myPid() >> 22) - 57), -35 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), ExpandableListView.getPackedPositionChild(0) + 523179870, 157868143 - TextUtils.indexOf("", '0', 0, 0)).intern());
            f2026 = (f2025 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        } else {
            sb.append(m2980((byte) (ViewConfiguration.getTouchSlop() >> 8), (short) ((ViewConfiguration.getTouchSlop() >> 8) - 29), View.resolveSizeAndState(0, 0, 0) - 36, TextUtils.indexOf("", "") + 523179870, 157868122 - View.resolveSizeAndState(0, 0, 0)).intern());
        }
        sb.append(this.f2031);
        fq fqVar = this.f2030;
        if (fqVar != null) {
            int i = f2026;
            int i2 = i + 117;
            f2025 = i2 % 128;
            if (i2 % 2 != 0) {
                if (fqVar instanceof fk) {
                    f2025 = (i + 93) % 128;
                    sb.append(m2980((byte) TextUtils.getTrimmedLength(""), (short) (ExpandableListView.getPackedPositionChild(0) - 56), -36 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 523179869 - (ViewConfiguration.getJumpTapTimeout() >> 16), 157868144 - KeyEvent.normalizeMetaState(0)).intern());
                } else {
                    sb.append(m2980((byte) KeyEvent.keyCodeFromString(""), (short) ((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 30), -16777252 - Color.rgb(0, 0, 0), 523179870 - TextUtils.getOffsetBefore("", 0), 157868122 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern());
                }
                sb.append(m2980((byte) (TextUtils.indexOf("", '0', 0, 0) + 1), (short) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 55), -35 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 523179871 - TextUtils.indexOf("", "", 0, 0), 157868212 - TextUtils.indexOf("", '0', 0, 0)).intern());
                if (this.f2030 instanceof fk) {
                    sb.append(m2980((byte) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (short) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) - 57), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 36, 523179869 - View.getDefaultSize(0, 0), 157868144 - View.combineMeasuredStates(0, 0)).intern());
                } else {
                    sb.append(m2980((byte) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (short) (-29 - (ViewConfiguration.getWindowTouchSlop() >> 8)), Color.blue(0) - 36, 523179871 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), TextUtils.getOffsetBefore("", 0) + 157868122).intern());
                }
                sb.append(this.f2030);
            } else {
                boolean z = fqVar instanceof fk;
                throw null;
            }
        }
        return sb.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0038, code lost:
        return r0.m2982(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0039, code lost:
        r3 = new com.ironsource.adqualitysdk.sdk.i.du(java.lang.Boolean.FALSE);
        f2025 = (f2026 + 89) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0048, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001a, code lost:
        if (r2.f2032.m2890(r3, r4).m2843() != false) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0027, code lost:
        if (r2.f2032.m2890(r3, r4).m2843() != false) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0030, code lost:
        r0 = r2.f2030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0032, code lost:
        if (r0 == null) goto L_0x0039;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.ironsource.adqualitysdk.sdk.i.du m2981(com.ironsource.adqualitysdk.sdk.i.dr r3, com.ironsource.adqualitysdk.sdk.i.cp r4) {
        /*
            r2 = this;
            int r0 = f2025
            int r0 = r0 + 19
            int r1 = r0 % 128
            f2026 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x001d
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r2.f2032
            com.ironsource.adqualitysdk.sdk.i.du r0 = r0.m2890(r3, r4)
            boolean r0 = r0.m2843()
            r1 = 34
            int r1 = r1 / 0
            if (r0 == 0) goto L_0x0030
            goto L_0x0029
        L_0x001d:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r2.f2032
            com.ironsource.adqualitysdk.sdk.i.du r0 = r0.m2890(r3, r4)
            boolean r0 = r0.m2843()
            if (r0 == 0) goto L_0x0030
        L_0x0029:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = r2.f2031
            com.ironsource.adqualitysdk.sdk.i.du r3 = r0.m2982(r3, r4)
            return r3
        L_0x0030:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = r2.f2030
            if (r0 == 0) goto L_0x0039
            com.ironsource.adqualitysdk.sdk.i.du r3 = r0.m2982(r3, r4)
            return r3
        L_0x0039:
            com.ironsource.adqualitysdk.sdk.i.du r3 = new com.ironsource.adqualitysdk.sdk.i.du
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.<init>(r4)
            int r4 = f2026
            int r4 = r4 + 89
            int r4 = r4 % 128
            f2025 = r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fp.m2981(com.ironsource.adqualitysdk.sdk.i.dr, com.ironsource.adqualitysdk.sdk.i.cp):com.ironsource.adqualitysdk.sdk.i.du");
    }
}
