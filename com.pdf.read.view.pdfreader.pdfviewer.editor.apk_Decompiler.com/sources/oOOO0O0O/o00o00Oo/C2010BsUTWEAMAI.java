package oOOO0O0O.o00O00oO;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Oooo000;
import com.ironsource.d9;
import java.util.Objects;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o00O00oO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2010BsUTWEAMAI {
    private static final ImmutableList<Integer> EXTERNAL_SURROUND_SOUND_ENCODINGS = ImmutableList.of(2, 5, 6);
    private static final String EXTERNAL_SURROUND_SOUND_KEY = "external_surround_sound_enabled";
    private static final String FORCE_EXTERNAL_SURROUND_SOUND_KEY = "use_external_surround_sound_flag";
    public static final C2010BsUTWEAMAI HISPj7KHQ7 = new C2010BsUTWEAMAI(ImmutableList.of(C2011DxDJysLV5r.eyd3OXAZgV));
    public static final ImmutableMap Wja3o2vx62;
    private final SparseArray<C2011DxDJysLV5r> encodingToAudioProfile = new SparseArray<>();
    private final int maxChannelCount;

    static {
        Oooo000 oooo000 = new Oooo000(4);
        oooo000.R7N8DF4OVS(5, 6);
        oooo000.R7N8DF4OVS(17, 6);
        oooo000.R7N8DF4OVS(7, 6);
        oooo000.R7N8DF4OVS(30, 10);
        oooo000.R7N8DF4OVS(18, 6);
        oooo000.R7N8DF4OVS(6, 8);
        oooo000.R7N8DF4OVS(8, 8);
        oooo000.R7N8DF4OVS(14, 8);
        Wja3o2vx62 = oooo000.HISPj7KHQ7(true);
    }

    public C2010BsUTWEAMAI(ImmutableList immutableList) {
        for (int i = 0; i < immutableList.size(); i++) {
            C2011DxDJysLV5r dxDJysLV5r = (C2011DxDJysLV5r) immutableList.get(i);
            this.encodingToAudioProfile.put(dxDJysLV5r.HISPj7KHQ7, dxDJysLV5r);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.encodingToAudioProfile.size(); i3++) {
            i2 = Math.max(i2, this.encodingToAudioProfile.valueAt(i3).Wja3o2vx62);
        }
        this.maxChannelCount = i2;
    }

    public static ImmutableList HISPj7KHQ7(int i, int[] iArr) {
        o00O0O builder = ImmutableList.builder();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int dxDJysLV5r : iArr) {
            builder.Ooooo0o(new C2011DxDJysLV5r(dxDJysLV5r, i));
        }
        return builder.OoooooO();
    }

    /* JADX WARNING: type inference failed for: r8v2, types: [com.google.common.collect.OoooO00, oOOO0O0O.o0Ooo.Ooooooo] */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a6, code lost:
        if ("Xiaomi".equals(r3) == false) goto L_0x00b5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00O00oO.C2010BsUTWEAMAI Wja3o2vx62(android.content.Context r5, android.content.Intent r6, oOOO0O0O.o00O000.SJowARcXwM r7, oOOO0O0O.o00O00oO.C2015OooO0O0 r8) {
        /*
            java.lang.String r0 = "audio"
            java.lang.Object r0 = r5.getSystemService(r0)
            r0.getClass()
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            r1 = 33
            if (r8 == 0) goto L_0x0010
            goto L_0x001a
        L_0x0010:
            int r8 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r8 < r1) goto L_0x0019
            oOOO0O0O.o00O00oO.OooO0O0 r8 = oOOO0O0O.o00O00oO.C2060eyd3OXAZgV.Wja3o2vx62(r0, r7)
            goto L_0x001a
        L_0x0019:
            r8 = 0
        L_0x001a:
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.lang.String r3 = "android.hardware.type.automotive"
            r4 = 23
            if (r2 < r1) goto L_0x0039
            boolean r1 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOo0(r5)
            if (r1 != 0) goto L_0x0034
            if (r2 < r4) goto L_0x0039
            android.content.pm.PackageManager r1 = r5.getPackageManager()
            boolean r1 = r1.hasSystemFeature(r3)
            if (r1 == 0) goto L_0x0039
        L_0x0034:
            oOOO0O0O.o00O00oO.BsUTWEAMAI r5 = oOOO0O0O.o00O00oO.C2060eyd3OXAZgV.HISPj7KHQ7(r0, r7)
            return r5
        L_0x0039:
            if (r2 < r4) goto L_0x0044
            boolean r8 = oOOO0O0O.o00O00oO.C2012HISPj7KHQ7.Wja3o2vx62(r0, r8)
            if (r8 == 0) goto L_0x0044
            oOOO0O0O.o00O00oO.BsUTWEAMAI r5 = HISPj7KHQ7
            return r5
        L_0x0044:
            com.google.common.collect.OoooO00 r8 = new com.google.common.collect.OoooO00
            r0 = 4
            r8.<init>(r0)
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.OooO00o(r0)
            r0 = 29
            r1 = 10
            if (r2 < r0) goto L_0x0083
            boolean r0 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOo0(r5)
            if (r0 != 0) goto L_0x006a
            if (r2 < r4) goto L_0x0083
            android.content.pm.PackageManager r0 = r5.getPackageManager()
            boolean r0 = r0.hasSystemFeature(r3)
            if (r0 == 0) goto L_0x0083
        L_0x006a:
            com.google.common.collect.ImmutableList r5 = oOOO0O0O.o00O00oO.C2058Wja3o2vx62.HISPj7KHQ7(r7)
            r8.o0OoOo0(r5)
            oOOO0O0O.o00O00oO.BsUTWEAMAI r5 = new oOOO0O0O.o00O00oO.BsUTWEAMAI
            com.google.common.collect.ImmutableSet r6 = r8.ooOO()
            int[] r6 = com.google.common.primitives.HISPj7KHQ7.BsUTWEAMAI(r6)
            com.google.common.collect.ImmutableList r6 = HISPj7KHQ7(r1, r6)
            r5.<init>(r6)
            return r5
        L_0x0083:
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.lang.String r7 = "use_external_surround_sound_flag"
            r0 = 0
            int r7 = android.provider.Settings.Global.getInt(r5, r7, r0)
            r2 = 1
            if (r7 != r2) goto L_0x0093
            r7 = r2
            goto L_0x0094
        L_0x0093:
            r7 = r0
        L_0x0094:
            if (r7 != 0) goto L_0x00a8
            java.lang.String r3 = oOOO0O0O.o00O00O.C1919OooOo0o.eyd3OXAZgV
            java.lang.String r4 = "Amazon"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L_0x00a8
            java.lang.String r4 = "Xiaomi"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x00b5
        L_0x00a8:
            java.lang.String r3 = "external_surround_sound_enabled"
            int r5 = android.provider.Settings.Global.getInt(r5, r3, r0)
            if (r5 != r2) goto L_0x00b5
            com.google.common.collect.ImmutableList<java.lang.Integer> r5 = EXTERNAL_SURROUND_SOUND_ENCODINGS
            r8.o0OoOo0(r5)
        L_0x00b5:
            if (r6 == 0) goto L_0x00e8
            if (r7 != 0) goto L_0x00e8
            java.lang.String r5 = "android.media.extra.AUDIO_PLUG_STATE"
            int r5 = r6.getIntExtra(r5, r0)
            if (r5 != r2) goto L_0x00e8
            java.lang.String r5 = "android.media.extra.ENCODINGS"
            int[] r5 = r6.getIntArrayExtra(r5)
            if (r5 == 0) goto L_0x00d0
            java.util.List r5 = com.google.common.primitives.HISPj7KHQ7.HISPj7KHQ7(r5)
            r8.o0OoOo0(r5)
        L_0x00d0:
            oOOO0O0O.o00O00oO.BsUTWEAMAI r5 = new oOOO0O0O.o00O00oO.BsUTWEAMAI
            com.google.common.collect.ImmutableSet r7 = r8.ooOO()
            int[] r7 = com.google.common.primitives.HISPj7KHQ7.BsUTWEAMAI(r7)
            java.lang.String r8 = "android.media.extra.MAX_CHANNEL_COUNT"
            int r6 = r6.getIntExtra(r8, r1)
            com.google.common.collect.ImmutableList r6 = HISPj7KHQ7(r6, r7)
            r5.<init>(r6)
            return r5
        L_0x00e8:
            oOOO0O0O.o00O00oO.BsUTWEAMAI r5 = new oOOO0O0O.o00O00oO.BsUTWEAMAI
            com.google.common.collect.ImmutableSet r6 = r8.ooOO()
            int[] r6 = com.google.common.primitives.HISPj7KHQ7.BsUTWEAMAI(r6)
            com.google.common.collect.ImmutableList r6 = HISPj7KHQ7(r1, r6)
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2010BsUTWEAMAI.Wja3o2vx62(android.content.Context, android.content.Intent, oOOO0O0O.o00O000.SJowARcXwM, oOOO0O0O.o00O00oO.OooO0O0):oOOO0O0O.o00O00oO.BsUTWEAMAI");
    }

    public static C2010BsUTWEAMAI eyd3OXAZgV(Context context, SJowARcXwM sJowARcXwM, C2015OooO0O0 oooO0O0) {
        return Wja3o2vx62(context, context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), sJowARcXwM, oooO0O0);
    }

    public final boolean BsUTWEAMAI(int i) {
        SparseArray<C2011DxDJysLV5r> sparseArray = this.encodingToAudioProfile;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        return sparseArray.indexOfKey(i) >= 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x008f, code lost:
        if (r8 != 5) goto L_0x0092;
     */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ab A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ac  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair DxDJysLV5r(androidx.media3.common.Wja3o2vx62 r10, oOOO0O0O.o00O000.SJowARcXwM r11) {
        /*
            r9 = this;
            java.lang.String r0 = r10.OooO0o0
            r0.getClass()
            java.lang.String r1 = r10.OooO00o
            int r0 = oOOO0O0O.o00O000.C1886Oooo00O.HISPj7KHQ7(r0, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.google.common.collect.ImmutableMap r2 = Wja3o2vx62
            boolean r1 = r2.containsKey(r1)
            r2 = 0
            if (r1 != 0) goto L_0x0019
            return r2
        L_0x0019:
            r1 = 7
            r3 = 6
            r4 = 8
            r5 = 18
            if (r0 != r5) goto L_0x0029
            boolean r6 = r9.BsUTWEAMAI(r5)
            if (r6 != 0) goto L_0x0029
            r0 = r3
            goto L_0x003c
        L_0x0029:
            if (r0 != r4) goto L_0x0031
            boolean r6 = r9.BsUTWEAMAI(r4)
            if (r6 == 0) goto L_0x003b
        L_0x0031:
            r6 = 30
            if (r0 != r6) goto L_0x003c
            boolean r6 = r9.BsUTWEAMAI(r6)
            if (r6 != 0) goto L_0x003c
        L_0x003b:
            r0 = r1
        L_0x003c:
            boolean r6 = r9.BsUTWEAMAI(r0)
            if (r6 != 0) goto L_0x0043
            return r2
        L_0x0043:
            android.util.SparseArray<oOOO0O0O.o00O00oO.DxDJysLV5r> r6 = r9.encodingToAudioProfile
            java.lang.Object r6 = r6.get(r0)
            oOOO0O0O.o00O00oO.DxDJysLV5r r6 = (oOOO0O0O.o00O00oO.C2011DxDJysLV5r) r6
            r6.getClass()
            r7 = -1
            int r8 = r10.OooOOoo
            if (r8 == r7) goto L_0x0072
            if (r0 != r5) goto L_0x0056
            goto L_0x0072
        L_0x0056:
            java.lang.String r10 = r10.OooO0o0
            java.lang.String r11 = "audio/vnd.dts.uhd;profile=p2"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x006b
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r11 = 33
            if (r10 >= r11) goto L_0x006b
            r10 = 10
            if (r8 <= r10) goto L_0x007e
            return r2
        L_0x006b:
            boolean r10 = r6.Wja3o2vx62(r8)
            if (r10 != 0) goto L_0x007e
            return r2
        L_0x0072:
            int r10 = r10.OooOo00
            if (r10 == r7) goto L_0x0077
            goto L_0x007a
        L_0x0077:
            r10 = 48000(0xbb80, float:6.7262E-41)
        L_0x007a:
            int r8 = r6.HISPj7KHQ7(r10, r11)
        L_0x007e:
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r11 = 28
            if (r10 > r11) goto L_0x0092
            if (r8 != r1) goto L_0x0088
            r3 = r4
            goto L_0x0093
        L_0x0088:
            r11 = 3
            if (r8 == r11) goto L_0x0093
            r11 = 4
            if (r8 == r11) goto L_0x0093
            r11 = 5
            if (r8 != r11) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r3 = r8
        L_0x0093:
            r11 = 26
            if (r10 > r11) goto L_0x00a5
            java.lang.String r10 = "fugu"
            java.lang.String r11 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00a5
            r10 = 1
            if (r3 != r10) goto L_0x00a5
            r3 = 2
        L_0x00a5:
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.OooO0oo(r3)
            if (r10 != 0) goto L_0x00ac
            return r2
        L_0x00ac:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            android.util.Pair r10 = android.util.Pair.create(r11, r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2010BsUTWEAMAI.DxDJysLV5r(androidx.media3.common.Wja3o2vx62, oOOO0O0O.o00O000.SJowARcXwM):android.util.Pair");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0049, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        if (r3 == null) goto L_0x0049;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r9 instanceof oOOO0O0O.o00O00oO.C2010BsUTWEAMAI
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            oOOO0O0O.o00O00oO.BsUTWEAMAI r9 = (oOOO0O0O.o00O00oO.C2010BsUTWEAMAI) r9
            android.util.SparseArray<oOOO0O0O.o00O00oO.DxDJysLV5r> r1 = r8.encodingToAudioProfile
            android.util.SparseArray<oOOO0O0O.o00O00oO.DxDJysLV5r> r3 = r9.encodingToAudioProfile
            int r4 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r1 != 0) goto L_0x0017
            if (r3 != 0) goto L_0x0019
            goto L_0x0049
        L_0x0017:
            if (r3 != 0) goto L_0x001b
        L_0x0019:
            r1 = r2
            goto L_0x004a
        L_0x001b:
            int r4 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r5 = 31
            if (r4 < r5) goto L_0x0026
            boolean r1 = r1.contentEquals(r3)
            goto L_0x004a
        L_0x0026:
            int r4 = r1.size()
            int r5 = r3.size()
            if (r4 == r5) goto L_0x0031
            goto L_0x0019
        L_0x0031:
            r5 = r2
        L_0x0032:
            if (r5 >= r4) goto L_0x0049
            int r6 = r1.keyAt(r5)
            java.lang.Object r7 = r1.valueAt(r5)
            java.lang.Object r6 = r3.get(r6)
            boolean r6 = java.util.Objects.equals(r7, r6)
            if (r6 != 0) goto L_0x0047
            goto L_0x0019
        L_0x0047:
            int r5 = r5 + r0
            goto L_0x0032
        L_0x0049:
            r1 = r0
        L_0x004a:
            if (r1 == 0) goto L_0x0053
            int r1 = r8.maxChannelCount
            int r9 = r9.maxChannelCount
            if (r1 != r9) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r0 = r2
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2010BsUTWEAMAI.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i;
        int i2 = this.maxChannelCount;
        SparseArray<C2011DxDJysLV5r> sparseArray = this.encodingToAudioProfile;
        if (C1919OooOo0o.HISPj7KHQ7 >= 31) {
            i = sparseArray.contentHashCode();
        } else {
            int i3 = 17;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                int keyAt = sparseArray.keyAt(i4);
                i3 = Objects.hashCode(sparseArray.valueAt(i4)) + ((keyAt + (i3 * 31)) * 31);
            }
            i = i3;
        }
        return (i * 31) + i2;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.maxChannelCount + ", audioProfiles=" + this.encodingToAudioProfile + d9.i.e;
    }
}
