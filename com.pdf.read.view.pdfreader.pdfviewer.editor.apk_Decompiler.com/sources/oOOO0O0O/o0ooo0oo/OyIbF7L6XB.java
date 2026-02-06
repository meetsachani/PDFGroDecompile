package oOOO0O0O.o0OOo0OO;

import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0Oo0.OooOo00;

public final class OyIbF7L6XB {
    public final /* synthetic */ OooO00o HISPj7KHQ7;
    /* access modifiers changed from: private */
    public OooOo00 adMediaPeriodId;
    /* access modifiers changed from: private */
    public boolean isActive;
    /* access modifiers changed from: private */
    public boolean isCreated;
    /* access modifiers changed from: private */
    public final String sessionId;
    /* access modifiers changed from: private */
    public int windowIndex;
    /* access modifiers changed from: private */
    public long windowSequenceNumber;

    public OyIbF7L6XB(OooO00o oooO00o, String str, int i, OooOo00 oooOo00) {
        this.HISPj7KHQ7 = oooO00o;
        this.sessionId = str;
        this.windowIndex = i;
        this.windowSequenceNumber = oooOo00 == null ? -1 : oooOo00.DxDJysLV5r;
        if (oooOo00 != null && oooOo00.HISPj7KHQ7()) {
            this.adMediaPeriodId = oooOo00;
        }
    }

    public final boolean OooO00o(C4224Wja3o2vx62 wja3o2vx62) {
        OooOo00 oooOo00 = wja3o2vx62.DxDJysLV5r;
        if (oooOo00 == null) {
            return this.windowIndex != wja3o2vx62.eyd3OXAZgV;
        }
        long j = this.windowSequenceNumber;
        if (j == -1) {
            return false;
        }
        if (oooOo00.DxDJysLV5r > j) {
            return true;
        }
        if (this.adMediaPeriodId == null) {
            return false;
        }
        C4204o00000oO o00000oo = wja3o2vx62.Wja3o2vx62;
        int Wja3o2vx62 = o00000oo.Wja3o2vx62(oooOo00.HISPj7KHQ7);
        int Wja3o2vx622 = o00000oo.Wja3o2vx62(this.adMediaPeriodId.HISPj7KHQ7);
        if (oooOo00.DxDJysLV5r < this.adMediaPeriodId.DxDJysLV5r || Wja3o2vx62 < Wja3o2vx622) {
            return false;
        }
        if (Wja3o2vx62 > Wja3o2vx622) {
            return true;
        }
        if (oooOo00.HISPj7KHQ7()) {
            OooOo00 oooOo002 = this.adMediaPeriodId;
            int i = oooOo002.Wja3o2vx62;
            int i2 = oooOo00.Wja3o2vx62;
            if (i2 <= i) {
                return i2 == i && oooOo00.eyd3OXAZgV > oooOo002.eyd3OXAZgV;
            }
            return true;
        }
        int i3 = oooOo00.BsUTWEAMAI;
        return i3 == -1 || i3 > this.adMediaPeriodId.Wja3o2vx62;
    }

    public final void OooO0O0(int i, OooOo00 oooOo00) {
        if (this.windowSequenceNumber == -1 && i == this.windowIndex && oooOo00 != null) {
            this.windowSequenceNumber = oooOo00.DxDJysLV5r;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000e, code lost:
        if (r0 < r7.OooO0oO()) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0OO(oOOO0O0O.o0OOo0O.C4204o00000oO r6, oOOO0O0O.o0OOo0O.C4204o00000oO r7) {
        /*
            r5 = this;
            int r0 = r5.windowIndex
            int r1 = r6.OooO0oO()
            r2 = 0
            r3 = -1
            if (r0 < r1) goto L_0x0011
            int r6 = r7.OooO0oO()
            if (r0 >= r6) goto L_0x0040
            goto L_0x0041
        L_0x0011:
            oOOO0O0O.o0OOo0OO.OooO00o r1 = r5.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o0000Ooo r4 = r1.window
            r6.OooO0o(r0, r4)
            oOOO0O0O.o0OOo0O.o0000Ooo r0 = r1.window
            int r0 = r0.o0000oo0
        L_0x0020:
            oOOO0O0O.o0OOo0O.o0000Ooo r4 = r1.window
            int r4 = r4.o0000ooO
            if (r0 > r4) goto L_0x0040
            java.lang.Object r4 = r6.OooO0Oo(r0)
            int r4 = r7.Wja3o2vx62(r4)
            if (r4 == r3) goto L_0x003d
            oOOO0O0O.o0OOo0O.o00000o0 r6 = r1.period
            oOOO0O0O.o0OOo0O.o00000o0 r6 = r7.cWbN6pumKk(r4, r6, r2)
            int r0 = r6.o0000OOO
            goto L_0x0041
        L_0x003d:
            int r0 = r0 + 1
            goto L_0x0020
        L_0x0040:
            r0 = r3
        L_0x0041:
            r5.windowIndex = r0
            if (r0 != r3) goto L_0x0046
            return r2
        L_0x0046:
            oOOO0O0O.o0Oo0.OooOo00 r6 = r5.adMediaPeriodId
            r0 = 1
            if (r6 != 0) goto L_0x004c
            return r0
        L_0x004c:
            java.lang.Object r6 = r6.HISPj7KHQ7
            int r6 = r7.Wja3o2vx62(r6)
            if (r6 == r3) goto L_0x0055
            r2 = r0
        L_0x0055:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0OO.OyIbF7L6XB.OooO0OO(oOOO0O0O.o0OOo0O.o00000oO, oOOO0O0O.o0OOo0O.o00000oO):boolean");
    }

    public final boolean OyIbF7L6XB(int i, OooOo00 oooOo00) {
        if (oooOo00 == null) {
            return i == this.windowIndex;
        }
        OooOo00 oooOo002 = this.adMediaPeriodId;
        long j = oooOo00.DxDJysLV5r;
        return oooOo002 == null ? !oooOo00.HISPj7KHQ7() && j == this.windowSequenceNumber : j == oooOo002.DxDJysLV5r && oooOo00.Wja3o2vx62 == oooOo002.Wja3o2vx62 && oooOo00.eyd3OXAZgV == oooOo002.eyd3OXAZgV;
    }
}
