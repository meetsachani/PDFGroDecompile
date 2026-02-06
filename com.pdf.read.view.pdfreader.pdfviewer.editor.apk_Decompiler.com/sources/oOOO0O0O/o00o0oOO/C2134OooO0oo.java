package oOOO0O0O.o00O0OOo;

import com.google.common.collect.o0Oo0oo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo.C5193Oooo00o;

/* renamed from: oOOO0O0O.o00O0OOo.OooO0oo  reason: case insensitive filesystem */
public final class C2134OooO0oo extends C2133OooO0oO {
    private static final float MIN_REASONABLE_FRAME_RATE = 10.0f;
    private final boolean allowMixedMimeTypes;
    private final int bitrate;
    private final int codecPreferenceScore;
    private final boolean hasMainOrNoRoleFlag;
    private final boolean hasReasonableFrameRate;
    private final boolean isWithinMaxConstraints;
    private final boolean isWithinMinConstraints;
    private final boolean isWithinRendererCapabilities;
    private final OooO0O0 parameters;
    private final int pixelCount;
    private final int preferredMimeTypeMatchIndex;
    private final int preferredRoleFlagsScore;
    private final int selectionEligibility;
    private final boolean usesHardwareAcceleration;
    private final boolean usesPrimaryDecoder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0189, code lost:
        if ((r8 & r12) != 0) goto L_0x018d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x00d9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0101  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C2134OooO0oo(int r8, oOOO0O0O.o00O000.o000oOoO r9, int r10, oOOO0O0O.o00O0OOo.OooO0O0 r11, int r12, int r13, boolean r14) {
        /*
            r7 = this;
            r0 = 4
            r1 = 3
            r2 = -1
            r3 = 2
            r4 = 0
            r5 = 1
            r7.<init>(r8, r9, r10)
            r7.parameters = r11
            boolean r8 = r11.OooOo0O
            if (r8 == 0) goto L_0x0012
            r8 = 24
            goto L_0x0014
        L_0x0012:
            r8 = 16
        L_0x0014:
            boolean r9 = r11.OooOo0
            if (r9 == 0) goto L_0x001e
            r9 = r13 & r8
            if (r9 == 0) goto L_0x001e
            r9 = r5
            goto L_0x001f
        L_0x001e:
            r9 = r4
        L_0x001f:
            r7.allowMixedMimeTypes = r9
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r14 == 0) goto L_0x004e
            androidx.media3.common.Wja3o2vx62 r10 = r7.o0000OOo
            int r13 = r10.OooOO0O
            if (r13 == r2) goto L_0x002f
            int r6 = r11.HISPj7KHQ7
            if (r13 > r6) goto L_0x004e
        L_0x002f:
            int r13 = r10.OooOO0o
            if (r13 == r2) goto L_0x0037
            int r6 = r11.Wja3o2vx62
            if (r13 > r6) goto L_0x004e
        L_0x0037:
            float r13 = r10.OooOOO0
            int r6 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x0044
            int r6 = r11.eyd3OXAZgV
            float r6 = (float) r6
            int r13 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r13 > 0) goto L_0x004e
        L_0x0044:
            int r10 = r10.OyIbF7L6XB
            if (r10 == r2) goto L_0x004c
            int r13 = r11.DxDJysLV5r
            if (r10 > r13) goto L_0x004e
        L_0x004c:
            r10 = r5
            goto L_0x004f
        L_0x004e:
            r10 = r4
        L_0x004f:
            r7.isWithinMaxConstraints = r10
            if (r14 == 0) goto L_0x007c
            androidx.media3.common.Wja3o2vx62 r10 = r7.o0000OOo
            int r13 = r10.OooOO0O
            if (r13 == r2) goto L_0x005d
            int r14 = r11.BsUTWEAMAI
            if (r13 < r14) goto L_0x007c
        L_0x005d:
            int r13 = r10.OooOO0o
            if (r13 == r2) goto L_0x0065
            int r14 = r11.R7N8DF4OVS
            if (r13 < r14) goto L_0x007c
        L_0x0065:
            float r13 = r10.OooOOO0
            int r14 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r14 == 0) goto L_0x0072
            int r14 = r11.cWbN6pumKk
            float r14 = (float) r14
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r13 < 0) goto L_0x007c
        L_0x0072:
            int r10 = r10.OyIbF7L6XB
            if (r10 == r2) goto L_0x007a
            int r13 = r11.SJowARcXwM
            if (r10 < r13) goto L_0x007c
        L_0x007a:
            r10 = r5
            goto L_0x007d
        L_0x007c:
            r10 = r4
        L_0x007d:
            r7.isWithinMinConstraints = r10
            boolean r10 = oOOO0O0O.o00O00o0.o00O0O.cWbN6pumKk(r12, r4)
            r7.isWithinRendererCapabilities = r10
            androidx.media3.common.Wja3o2vx62 r10 = r7.o0000OOo
            float r13 = r10.OooOOO0
            int r9 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r9 == 0) goto L_0x0095
            r9 = 1092616192(0x41200000, float:10.0)
            int r9 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r9 < 0) goto L_0x0095
            r9 = r5
            goto L_0x0096
        L_0x0095:
            r9 = r4
        L_0x0096:
            r7.hasReasonableFrameRate = r9
            int r9 = r10.OyIbF7L6XB
            r7.bitrate = r9
            int r9 = r10.Wja3o2vx62()
            r7.pixelCount = r9
            androidx.media3.common.Wja3o2vx62 r9 = r7.o0000OOo
            int r9 = r9.R7N8DF4OVS
            int r10 = r11.OooO0Oo
            int r9 = oOOO0O0O.o00O0OOo.OooO.OooO00o(r9, r10)
            r7.preferredRoleFlagsScore = r9
            androidx.media3.common.Wja3o2vx62 r9 = r7.o0000OOo
            int r9 = r9.R7N8DF4OVS
            if (r9 == 0) goto L_0x00ba
            r9 = r9 & r5
            if (r9 == 0) goto L_0x00b8
            goto L_0x00ba
        L_0x00b8:
            r9 = r4
            goto L_0x00bb
        L_0x00ba:
            r9 = r5
        L_0x00bb:
            r7.hasMainOrNoRoleFlag = r9
            r9 = r4
        L_0x00be:
            com.google.common.collect.ImmutableList r10 = r11.OooO0OO
            int r13 = r10.size()
            if (r9 >= r13) goto L_0x00d9
            androidx.media3.common.Wja3o2vx62 r13 = r7.o0000OOo
            java.lang.String r13 = r13.OooO0o0
            if (r13 == 0) goto L_0x00d7
            java.lang.Object r10 = r10.get(r9)
            boolean r10 = r13.equals(r10)
            if (r10 == 0) goto L_0x00d7
            goto L_0x00dc
        L_0x00d7:
            int r9 = r9 + r5
            goto L_0x00be
        L_0x00d9:
            r9 = 2147483647(0x7fffffff, float:NaN)
        L_0x00dc:
            r7.preferredMimeTypeMatchIndex = r9
            int r9 = oOOO0O0O.o00O00o0.o00O0O.HISPj7KHQ7(r12)
            r10 = 128(0x80, float:1.794E-43)
            if (r9 != r10) goto L_0x00e8
            r9 = r5
            goto L_0x00e9
        L_0x00e8:
            r9 = r4
        L_0x00e9:
            r7.usesPrimaryDecoder = r9
            int r9 = oOOO0O0O.o00O00o0.o00O0O.R7N8DF4OVS(r12)
            r10 = 64
            if (r9 != r10) goto L_0x00f5
            r9 = r5
            goto L_0x00f6
        L_0x00f5:
            r9 = r4
        L_0x00f6:
            r7.usesHardwareAcceleration = r9
            androidx.media3.common.Wja3o2vx62 r9 = r7.o0000OOo
            java.lang.String r9 = r9.OooO0o0
            if (r9 != 0) goto L_0x0101
        L_0x00fe:
            r0 = r4
            goto L_0x014b
        L_0x0101:
            int r10 = r9.hashCode()
            switch(r10) {
                case -1851077871: goto L_0x0136;
                case -1662735862: goto L_0x012b;
                case -1662541442: goto L_0x0120;
                case 1331836730: goto L_0x0115;
                case 1599127257: goto L_0x010a;
                default: goto L_0x0108;
            }
        L_0x0108:
            r9 = r2
            goto L_0x0140
        L_0x010a:
            java.lang.String r10 = "video/x-vnd.on2.vp9"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0113
            goto L_0x0108
        L_0x0113:
            r9 = r0
            goto L_0x0140
        L_0x0115:
            java.lang.String r10 = "video/avc"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x011e
            goto L_0x0108
        L_0x011e:
            r9 = r1
            goto L_0x0140
        L_0x0120:
            java.lang.String r10 = "video/hevc"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0129
            goto L_0x0108
        L_0x0129:
            r9 = r3
            goto L_0x0140
        L_0x012b:
            java.lang.String r10 = "video/av01"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0134
            goto L_0x0108
        L_0x0134:
            r9 = r5
            goto L_0x0140
        L_0x0136:
            java.lang.String r10 = "video/dolby-vision"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x013f
            goto L_0x0108
        L_0x013f:
            r9 = r4
        L_0x0140:
            switch(r9) {
                case 0: goto L_0x014a;
                case 1: goto L_0x014b;
                case 2: goto L_0x0148;
                case 3: goto L_0x0146;
                case 4: goto L_0x0144;
                default: goto L_0x0143;
            }
        L_0x0143:
            goto L_0x00fe
        L_0x0144:
            r0 = r3
            goto L_0x014b
        L_0x0146:
            r0 = r5
            goto L_0x014b
        L_0x0148:
            r0 = r1
            goto L_0x014b
        L_0x014a:
            r0 = 5
        L_0x014b:
            r7.codecPreferenceScore = r0
            androidx.media3.common.Wja3o2vx62 r9 = r7.o0000OOo
            int r10 = r9.R7N8DF4OVS
            r10 = r10 & 16384(0x4000, float:2.2959E-41)
            if (r10 == 0) goto L_0x0156
            goto L_0x018e
        L_0x0156:
            oOOO0O0O.o00O0OOo.OooO0O0 r10 = r7.parameters
            boolean r10 = r10.OooOooo
            boolean r10 = oOOO0O0O.o00O00o0.o00O0O.cWbN6pumKk(r12, r10)
            if (r10 != 0) goto L_0x0161
            goto L_0x018e
        L_0x0161:
            boolean r10 = r7.isWithinMaxConstraints
            if (r10 != 0) goto L_0x016c
            oOOO0O0O.o00O0OOo.OooO0O0 r10 = r7.parameters
            boolean r10 = r10.OooOo00
            if (r10 != 0) goto L_0x016c
            goto L_0x018e
        L_0x016c:
            boolean r10 = oOOO0O0O.o00O00o0.o00O0O.cWbN6pumKk(r12, r4)
            if (r10 == 0) goto L_0x018c
            boolean r10 = r7.isWithinMinConstraints
            if (r10 == 0) goto L_0x018c
            boolean r10 = r7.isWithinMaxConstraints
            if (r10 == 0) goto L_0x018c
            int r9 = r9.OyIbF7L6XB
            if (r9 == r2) goto L_0x018c
            oOOO0O0O.o00O0OOo.OooO0O0 r9 = r7.parameters
            boolean r10 = r9.OooOOo0
            if (r10 != 0) goto L_0x018c
            boolean r9 = r9.OooOOOo
            if (r9 != 0) goto L_0x018c
            r8 = r8 & r12
            if (r8 == 0) goto L_0x018c
            goto L_0x018d
        L_0x018c:
            r3 = r5
        L_0x018d:
            r4 = r3
        L_0x018e:
            r7.selectionEligibility = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OOo.C2134OooO0oo.<init>(int, oOOO0O0O.o00O000.o000oOoO, int, oOOO0O0O.o00O0OOo.OooO0O0, int, int, boolean):void");
    }

    public static int DxDJysLV5r(C2134OooO0oo oooO0oo, C2134OooO0oo oooO0oo2) {
        C5193Oooo00o cWbN6pumKk = C5193Oooo00o.OooO00o().cWbN6pumKk(oooO0oo.isWithinRendererCapabilities, oooO0oo2.isWithinRendererCapabilities).DxDJysLV5r(oooO0oo.preferredRoleFlagsScore, oooO0oo2.preferredRoleFlagsScore).cWbN6pumKk(oooO0oo.hasMainOrNoRoleFlag, oooO0oo2.hasMainOrNoRoleFlag).cWbN6pumKk(oooO0oo.hasReasonableFrameRate, oooO0oo2.hasReasonableFrameRate).cWbN6pumKk(oooO0oo.isWithinMaxConstraints, oooO0oo2.isWithinMaxConstraints).cWbN6pumKk(oooO0oo.isWithinMinConstraints, oooO0oo2.isWithinMinConstraints).R7N8DF4OVS(Integer.valueOf(oooO0oo.preferredMimeTypeMatchIndex), Integer.valueOf(oooO0oo2.preferredMimeTypeMatchIndex), o0Oo0oo.natural().reverse()).cWbN6pumKk(oooO0oo.usesPrimaryDecoder, oooO0oo2.usesPrimaryDecoder).cWbN6pumKk(oooO0oo.usesHardwareAcceleration, oooO0oo2.usesHardwareAcceleration);
        if (oooO0oo.usesPrimaryDecoder && oooO0oo.usesHardwareAcceleration) {
            cWbN6pumKk = cWbN6pumKk.DxDJysLV5r(oooO0oo.codecPreferenceScore, oooO0oo2.codecPreferenceScore);
        }
        return cWbN6pumKk.OyIbF7L6XB();
    }

    public static int eyd3OXAZgV(C2134OooO0oo oooO0oo, C2134OooO0oo oooO0oo2) {
        o0Oo0oo reverse = (!oooO0oo.isWithinMaxConstraints || !oooO0oo.isWithinRendererCapabilities) ? OooO.FORMAT_VALUE_ORDERING.reverse() : OooO.FORMAT_VALUE_ORDERING;
        C5193Oooo00o OooO00o = C5193Oooo00o.OooO00o();
        if (oooO0oo.parameters.OooOOOo) {
            OooO00o = OooO00o.R7N8DF4OVS(Integer.valueOf(oooO0oo.bitrate), Integer.valueOf(oooO0oo2.bitrate), OooO.FORMAT_VALUE_ORDERING.reverse());
        }
        return OooO00o.R7N8DF4OVS(Integer.valueOf(oooO0oo.pixelCount), Integer.valueOf(oooO0oo2.pixelCount), reverse).R7N8DF4OVS(Integer.valueOf(oooO0oo.bitrate), Integer.valueOf(oooO0oo2.bitrate), reverse).OyIbF7L6XB();
    }

    public final int HISPj7KHQ7() {
        return this.selectionEligibility;
    }

    public final boolean Wja3o2vx62(C2133OooO0oO oooO0oO) {
        C2134OooO0oo oooO0oo = (C2134OooO0oo) oooO0oO;
        return (this.allowMixedMimeTypes || C1919OooOo0o.HISPj7KHQ7(this.o0000OOo.OooO0o0, oooO0oo.o0000OOo.OooO0o0)) && (this.parameters.OooOo0o || (this.usesPrimaryDecoder == oooO0oo.usesPrimaryDecoder && this.usesHardwareAcceleration == oooO0oo.usesHardwareAcceleration));
    }
}
