package oOOO0O0O.o0OOo0Oo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Oooo000;
import com.ironsource.d9;
import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooO0O0  reason: case insensitive filesystem */
public final class C4230OooO0O0 {
    /* access modifiers changed from: private */
    public static final ImmutableMap<Integer, Integer> ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS;
    private static final int DEFAULT_MAX_CHANNEL_COUNT = 8;
    private static final int DEFAULT_SAMPLE_RATE_HZ = 48000;
    private static final C4230OooO0O0 EXTERNAL_SURROUND_SOUND_CAPABILITIES = new C4230OooO0O0(new int[]{2, 5, 6}, 8);
    private static final String EXTERNAL_SURROUND_SOUND_KEY = "external_surround_sound_enabled";
    public static final C4230OooO0O0 HISPj7KHQ7 = new C4230OooO0O0(new int[]{2}, 8);
    private final int maxChannelCount;
    private final int[] supportedEncodings;

    static {
        Oooo000 oooo000 = new Oooo000(4);
        oooo000.R7N8DF4OVS(5, 6);
        oooo000.R7N8DF4OVS(17, 6);
        oooo000.R7N8DF4OVS(7, 6);
        oooo000.R7N8DF4OVS(18, 6);
        oooo000.R7N8DF4OVS(6, 8);
        oooo000.R7N8DF4OVS(8, 8);
        oooo000.R7N8DF4OVS(14, 8);
        ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS = oooo000.HISPj7KHQ7(true);
    }

    public C4230OooO0O0(int[] iArr, int i) {
        if (iArr != null) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.supportedEncodings = copyOf;
            Arrays.sort(copyOf);
        } else {
            this.supportedEncodings = new int[0];
        }
        this.maxChannelCount = i;
    }

    public static C4230OooO0O0 Wja3o2vx62(Context context) {
        Intent OooOo = C4650Oooo0o0.OooOo(context, (BroadcastReceiver) null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        int i = C4650Oooo0o0.HISPj7KHQ7;
        if (i >= 17) {
            String str = C4650Oooo0o0.eyd3OXAZgV;
            if (("Amazon".equals(str) || "Xiaomi".equals(str)) && Settings.Global.getInt(context.getContentResolver(), EXTERNAL_SURROUND_SOUND_KEY, 0) == 1) {
                return EXTERNAL_SURROUND_SOUND_CAPABILITIES;
            }
        }
        return (i < 29 || (!C4650Oooo0o0.OooOOoo(context) && (i < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) ? (OooOo == null || OooOo.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? HISPj7KHQ7 : new C4230OooO0O0(OooOo.getIntArrayExtra("android.media.extra.ENCODINGS"), OooOo.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : new C4230OooO0O0(C4229OooO00o.HISPj7KHQ7(), 8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4230OooO0O0)) {
            return false;
        }
        C4230OooO0O0 oooO0O0 = (C4230OooO0O0) obj;
        return Arrays.equals(this.supportedEncodings, oooO0O0.supportedEncodings) && this.maxChannelCount == oooO0O0.maxChannelCount;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0089, code lost:
        if (r8 != 5) goto L_0x008c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00a5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00a6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair eyd3OXAZgV(oOOO0O0O.o0OOo0O.Oooo000 r10) {
        /*
            r9 = this;
            java.lang.String r0 = r10.o0000oO0
            r0.getClass()
            java.lang.String r1 = r10.o0000o0O
            int r0 = oOOO0O0O.o0Oo0Oo.OooOo00.HISPj7KHQ7(r0, r1)
            com.google.common.collect.ImmutableMap<java.lang.Integer, java.lang.Integer> r1 = ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            boolean r2 = r1.containsKey(r2)
            r3 = 0
            if (r2 != 0) goto L_0x0019
            return r3
        L_0x0019:
            r2 = 7
            r4 = 6
            r5 = 8
            r6 = 18
            if (r0 != r6) goto L_0x002c
            int[] r7 = r9.supportedEncodings
            int r7 = java.util.Arrays.binarySearch(r7, r6)
            if (r7 < 0) goto L_0x002a
            goto L_0x002c
        L_0x002a:
            r0 = r4
            goto L_0x0038
        L_0x002c:
            if (r0 != r5) goto L_0x0038
            int[] r7 = r9.supportedEncodings
            int r7 = java.util.Arrays.binarySearch(r7, r5)
            if (r7 < 0) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r0 = r2
        L_0x0038:
            int[] r7 = r9.supportedEncodings
            int r7 = java.util.Arrays.binarySearch(r7, r0)
            if (r7 < 0) goto L_0x00b3
            r7 = -1
            int r8 = r10.o000O00O
            if (r8 == r7) goto L_0x004d
            if (r0 != r6) goto L_0x0048
            goto L_0x004d
        L_0x0048:
            int r10 = r9.maxChannelCount
            if (r8 <= r10) goto L_0x0078
            return r3
        L_0x004d:
            int r10 = r10.o000O0
            if (r10 == r7) goto L_0x0052
            goto L_0x0055
        L_0x0052:
            r10 = 48000(0xbb80, float:6.7262E-41)
        L_0x0055:
            int r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r7 = 29
            if (r6 < r7) goto L_0x0061
            int r10 = oOOO0O0O.o0OOo0Oo.C4229OooO00o.Wja3o2vx62(r0, r10)
        L_0x005f:
            r8 = r10
            goto L_0x0078
        L_0x0061:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            r6 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r10 = r1.getOrDefault(r10, r6)
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r10 = r10.intValue()
            goto L_0x005f
        L_0x0078:
            int r10 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r1 = 28
            if (r10 > r1) goto L_0x008c
            if (r8 != r2) goto L_0x0082
            r4 = r5
            goto L_0x008d
        L_0x0082:
            r1 = 3
            if (r8 == r1) goto L_0x008d
            r1 = 4
            if (r8 == r1) goto L_0x008d
            r1 = 5
            if (r8 != r1) goto L_0x008c
            goto L_0x008d
        L_0x008c:
            r4 = r8
        L_0x008d:
            r1 = 26
            if (r10 > r1) goto L_0x009f
            java.lang.String r10 = "fugu"
            java.lang.String r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62
            boolean r10 = r10.equals(r1)
            if (r10 == 0) goto L_0x009f
            r10 = 1
            if (r4 != r10) goto L_0x009f
            r4 = 2
        L_0x009f:
            int r10 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooO0o0(r4)
            if (r10 != 0) goto L_0x00a6
            return r3
        L_0x00a6:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            android.util.Pair r10 = android.util.Pair.create(r0, r10)
            return r10
        L_0x00b3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0Oo.C4230OooO0O0.eyd3OXAZgV(oOOO0O0O.o0OOo0O.Oooo000):android.util.Pair");
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.supportedEncodings) * 31) + this.maxChannelCount;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.maxChannelCount + ", supportedEncodings=" + Arrays.toString(this.supportedEncodings) + d9.i.e;
    }
}
