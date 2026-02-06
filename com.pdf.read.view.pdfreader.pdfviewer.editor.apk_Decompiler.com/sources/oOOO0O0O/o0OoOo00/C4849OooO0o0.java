package oOOO0O0O.o0oOoo00;

import com.google.common.collect.o0Oo0oo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo.C5193Oooo00o;

/* renamed from: oOOO0O0O.o0oOoo00.OooO0o0  reason: case insensitive filesystem */
public final class C4849OooO0o0 extends C4848OooO0Oo {
    private final boolean allowMixedMimeTypes;
    private final int bitrate;
    private final int codecPreferenceScore;
    private final boolean hasMainOrNoRoleFlag;
    private final boolean isWithinMaxConstraints;
    private final boolean isWithinMinConstraints;
    private final boolean isWithinRendererCapabilities;
    private final C4858SJowARcXwM parameters;
    private final int pixelCount;
    private final int preferredMimeTypeMatchIndex;
    private final int preferredRoleFlagsScore;
    private final int selectionEligibility;
    private final boolean usesHardwareAcceleration;
    private final boolean usesPrimaryDecoder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0178, code lost:
        if ((r8 & r12) != 0) goto L_0x017c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x00c8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00f0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C4849OooO0o0(int r8, oOOO0O0O.o0Oo0.C4552Ooooooo r9, int r10, oOOO0O0O.o0oOoo00.C4858SJowARcXwM r11, int r12, int r13, boolean r14) {
        /*
            r7 = this;
            r0 = 4
            r1 = 3
            r2 = -1
            r3 = 2
            r4 = 0
            r5 = 1
            r7.<init>(r8, r10, r9)
            r7.parameters = r11
            boolean r8 = r11.o000O0O0
            if (r8 == 0) goto L_0x0012
            r8 = 24
            goto L_0x0014
        L_0x0012:
            r8 = 16
        L_0x0014:
            boolean r9 = r11.o000OO0O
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
            oOOO0O0O.o0OOo0O.Oooo000 r10 = r7.o0000OOo
            int r13 = r10.o000
            if (r13 == r2) goto L_0x002f
            int r6 = r11.o0000OO0
            if (r13 > r6) goto L_0x004e
        L_0x002f:
            int r13 = r10.o000O000
            if (r13 == r2) goto L_0x0037
            int r6 = r11.o0000OO
            if (r13 > r6) goto L_0x004e
        L_0x0037:
            float r13 = r10.o000OoO
            int r6 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x0044
            int r6 = r11.o0000OOO
            float r6 = (float) r6
            int r13 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r13 > 0) goto L_0x004e
        L_0x0044:
            int r10 = r10.o0000o0
            if (r10 == r2) goto L_0x004c
            int r13 = r11.o0000OOo
            if (r10 > r13) goto L_0x004e
        L_0x004c:
            r10 = r5
            goto L_0x004f
        L_0x004e:
            r10 = r4
        L_0x004f:
            r7.isWithinMaxConstraints = r10
            if (r14 == 0) goto L_0x007c
            oOOO0O0O.o0OOo0O.Oooo000 r10 = r7.o0000OOo
            int r13 = r10.o000
            if (r13 == r2) goto L_0x005d
            int r14 = r11.o0000Oo0
            if (r13 < r14) goto L_0x007c
        L_0x005d:
            int r13 = r10.o000O000
            if (r13 == r2) goto L_0x0065
            int r14 = r11.o0000Oo
            if (r13 < r14) goto L_0x007c
        L_0x0065:
            float r13 = r10.o000OoO
            int r9 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r9 == 0) goto L_0x0072
            int r9 = r11.o0000OoO
            float r9 = (float) r9
            int r9 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r9 < 0) goto L_0x007c
        L_0x0072:
            int r9 = r10.o0000o0
            if (r9 == r2) goto L_0x007a
            int r10 = r11.o0000o0
            if (r9 < r10) goto L_0x007c
        L_0x007a:
            r9 = r5
            goto L_0x007d
        L_0x007c:
            r9 = r4
        L_0x007d:
            r7.isWithinMinConstraints = r9
            boolean r9 = oOOO0O0O.o0oOoo00.OooO0o.OooO0o(r12, r4)
            r7.isWithinRendererCapabilities = r9
            oOOO0O0O.o0OOo0O.Oooo000 r9 = r7.o0000OOo
            int r10 = r9.o0000o0
            r7.bitrate = r10
            int r9 = r9.Wja3o2vx62()
            r7.pixelCount = r9
            oOOO0O0O.o0OOo0O.Oooo000 r9 = r7.o0000OOo
            int r9 = r9.o0000Oo0
            int r10 = r11.o0000oOO
            int r9 = oOOO0O0O.o0oOoo00.OooO0o.OyIbF7L6XB(r9, r10)
            r7.preferredRoleFlagsScore = r9
            oOOO0O0O.o0OOo0O.Oooo000 r9 = r7.o0000OOo
            int r9 = r9.o0000Oo0
            if (r9 == 0) goto L_0x00a9
            r9 = r9 & r5
            if (r9 == 0) goto L_0x00a7
            goto L_0x00a9
        L_0x00a7:
            r9 = r4
            goto L_0x00aa
        L_0x00a9:
            r9 = r5
        L_0x00aa:
            r7.hasMainOrNoRoleFlag = r9
            r9 = r4
        L_0x00ad:
            com.google.common.collect.ImmutableList r10 = r11.o0000oO0
            int r13 = r10.size()
            if (r9 >= r13) goto L_0x00c8
            oOOO0O0O.o0OOo0O.Oooo000 r13 = r7.o0000OOo
            java.lang.String r13 = r13.o0000oO0
            if (r13 == 0) goto L_0x00c6
            java.lang.Object r10 = r10.get(r9)
            boolean r10 = r13.equals(r10)
            if (r10 == 0) goto L_0x00c6
            goto L_0x00cb
        L_0x00c6:
            int r9 = r9 + r5
            goto L_0x00ad
        L_0x00c8:
            r9 = 2147483647(0x7fffffff, float:NaN)
        L_0x00cb:
            r7.preferredMimeTypeMatchIndex = r9
            int r9 = oOOO0O0O.o0OOo0O.o000OOo.HISPj7KHQ7(r12)
            r10 = 128(0x80, float:1.794E-43)
            if (r9 != r10) goto L_0x00d7
            r9 = r5
            goto L_0x00d8
        L_0x00d7:
            r9 = r4
        L_0x00d8:
            r7.usesPrimaryDecoder = r9
            int r9 = oOOO0O0O.o0OOo0O.o000OOo.R7N8DF4OVS(r12)
            r10 = 64
            if (r9 != r10) goto L_0x00e4
            r9 = r5
            goto L_0x00e5
        L_0x00e4:
            r9 = r4
        L_0x00e5:
            r7.usesHardwareAcceleration = r9
            oOOO0O0O.o0OOo0O.Oooo000 r9 = r7.o0000OOo
            java.lang.String r9 = r9.o0000oO0
            if (r9 != 0) goto L_0x00f0
        L_0x00ed:
            r0 = r4
            goto L_0x013a
        L_0x00f0:
            int r10 = r9.hashCode()
            switch(r10) {
                case -1851077871: goto L_0x0125;
                case -1662735862: goto L_0x011a;
                case -1662541442: goto L_0x010f;
                case 1331836730: goto L_0x0104;
                case 1599127257: goto L_0x00f9;
                default: goto L_0x00f7;
            }
        L_0x00f7:
            r9 = r2
            goto L_0x012f
        L_0x00f9:
            java.lang.String r10 = "video/x-vnd.on2.vp9"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0102
            goto L_0x00f7
        L_0x0102:
            r9 = r0
            goto L_0x012f
        L_0x0104:
            java.lang.String r10 = "video/avc"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x010d
            goto L_0x00f7
        L_0x010d:
            r9 = r1
            goto L_0x012f
        L_0x010f:
            java.lang.String r10 = "video/hevc"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0118
            goto L_0x00f7
        L_0x0118:
            r9 = r3
            goto L_0x012f
        L_0x011a:
            java.lang.String r10 = "video/av01"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0123
            goto L_0x00f7
        L_0x0123:
            r9 = r5
            goto L_0x012f
        L_0x0125:
            java.lang.String r10 = "video/dolby-vision"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x012e
            goto L_0x00f7
        L_0x012e:
            r9 = r4
        L_0x012f:
            switch(r9) {
                case 0: goto L_0x0139;
                case 1: goto L_0x013a;
                case 2: goto L_0x0137;
                case 3: goto L_0x0135;
                case 4: goto L_0x0133;
                default: goto L_0x0132;
            }
        L_0x0132:
            goto L_0x00ed
        L_0x0133:
            r0 = r3
            goto L_0x013a
        L_0x0135:
            r0 = r5
            goto L_0x013a
        L_0x0137:
            r0 = r1
            goto L_0x013a
        L_0x0139:
            r0 = 5
        L_0x013a:
            r7.codecPreferenceScore = r0
            oOOO0O0O.o0OOo0O.Oooo000 r9 = r7.o0000OOo
            int r10 = r9.o0000Oo0
            r10 = r10 & 16384(0x4000, float:2.2959E-41)
            if (r10 == 0) goto L_0x0145
            goto L_0x017d
        L_0x0145:
            oOOO0O0O.o0oOoo00.SJowARcXwM r10 = r7.parameters
            boolean r10 = r10.o000OOO
            boolean r10 = oOOO0O0O.o0oOoo00.OooO0o.OooO0o(r12, r10)
            if (r10 != 0) goto L_0x0150
            goto L_0x017d
        L_0x0150:
            boolean r10 = r7.isWithinMaxConstraints
            if (r10 != 0) goto L_0x015b
            oOOO0O0O.o0oOoo00.SJowARcXwM r10 = r7.parameters
            boolean r10 = r10.o000O0Oo
            if (r10 != 0) goto L_0x015b
            goto L_0x017d
        L_0x015b:
            boolean r10 = oOOO0O0O.o0oOoo00.OooO0o.OooO0o(r12, r4)
            if (r10 == 0) goto L_0x017b
            boolean r10 = r7.isWithinMinConstraints
            if (r10 == 0) goto L_0x017b
            boolean r10 = r7.isWithinMaxConstraints
            if (r10 == 0) goto L_0x017b
            int r9 = r9.o0000o0
            if (r9 == r2) goto L_0x017b
            oOOO0O0O.o0oOoo00.SJowARcXwM r9 = r7.parameters
            boolean r10 = r9.o000O00
            if (r10 != 0) goto L_0x017b
            boolean r9 = r9.o000Oo0
            if (r9 != 0) goto L_0x017b
            r8 = r8 & r12
            if (r8 == 0) goto L_0x017b
            goto L_0x017c
        L_0x017b:
            r3 = r5
        L_0x017c:
            r4 = r3
        L_0x017d:
            r7.selectionEligibility = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo00.C4849OooO0o0.<init>(int, oOOO0O0O.o0Oo0.Ooooooo, int, oOOO0O0O.o0oOoo00.SJowARcXwM, int, int, boolean):void");
    }

    public static int DxDJysLV5r(C4849OooO0o0 oooO0o0, C4849OooO0o0 oooO0o02) {
        C5193Oooo00o cWbN6pumKk = C5193Oooo00o.OooO00o().cWbN6pumKk(oooO0o0.isWithinRendererCapabilities, oooO0o02.isWithinRendererCapabilities).DxDJysLV5r(oooO0o0.preferredRoleFlagsScore, oooO0o02.preferredRoleFlagsScore).cWbN6pumKk(oooO0o0.hasMainOrNoRoleFlag, oooO0o02.hasMainOrNoRoleFlag).cWbN6pumKk(oooO0o0.isWithinMaxConstraints, oooO0o02.isWithinMaxConstraints).cWbN6pumKk(oooO0o0.isWithinMinConstraints, oooO0o02.isWithinMinConstraints).R7N8DF4OVS(Integer.valueOf(oooO0o0.preferredMimeTypeMatchIndex), Integer.valueOf(oooO0o02.preferredMimeTypeMatchIndex), o0Oo0oo.natural().reverse()).cWbN6pumKk(oooO0o0.usesPrimaryDecoder, oooO0o02.usesPrimaryDecoder).cWbN6pumKk(oooO0o0.usesHardwareAcceleration, oooO0o02.usesHardwareAcceleration);
        if (oooO0o0.usesPrimaryDecoder && oooO0o0.usesHardwareAcceleration) {
            cWbN6pumKk = cWbN6pumKk.DxDJysLV5r(oooO0o0.codecPreferenceScore, oooO0o02.codecPreferenceScore);
        }
        return cWbN6pumKk.OyIbF7L6XB();
    }

    public static int eyd3OXAZgV(C4849OooO0o0 oooO0o0, C4849OooO0o0 oooO0o02) {
        o0Oo0oo reverse = (!oooO0o0.isWithinMaxConstraints || !oooO0o0.isWithinRendererCapabilities) ? OooO0o.FORMAT_VALUE_ORDERING.reverse() : OooO0o.FORMAT_VALUE_ORDERING;
        return C5193Oooo00o.OooO00o().R7N8DF4OVS(Integer.valueOf(oooO0o0.bitrate), Integer.valueOf(oooO0o02.bitrate), oooO0o0.parameters.o000Oo0 ? OooO0o.FORMAT_VALUE_ORDERING.reverse() : OooO0o.NO_ORDER).R7N8DF4OVS(Integer.valueOf(oooO0o0.pixelCount), Integer.valueOf(oooO0o02.pixelCount), reverse).R7N8DF4OVS(Integer.valueOf(oooO0o0.bitrate), Integer.valueOf(oooO0o02.bitrate), reverse).OyIbF7L6XB();
    }

    public final int HISPj7KHQ7() {
        return this.selectionEligibility;
    }

    public final boolean Wja3o2vx62(C4848OooO0Oo oooO0Oo) {
        C4849OooO0o0 oooO0o0 = (C4849OooO0o0) oooO0Oo;
        return (this.allowMixedMimeTypes || C4650Oooo0o0.HISPj7KHQ7(this.o0000OOo.o0000oO0, oooO0o0.o0000OOo.o0000oO0)) && (this.parameters.o000O0o0 || (this.usesPrimaryDecoder == oooO0o0.usesPrimaryDecoder && this.usesHardwareAcceleration == oooO0o0.usesHardwareAcceleration));
    }
}
