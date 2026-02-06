package oOOO0O0O.o00O00o;

import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;

/* renamed from: oOOO0O0O.o00O00o.OooO0o  reason: case insensitive filesystem */
public final class C1943OooO0o {
    public final /* synthetic */ C1945OooO0oO HISPj7KHQ7;
    /* access modifiers changed from: private */
    public C2091OooOoO0 adMediaPeriodId;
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

    public C1943OooO0o(C1945OooO0oO oooO0oO, String str, int i, C2091OooOoO0 oooOoO0) {
        this.HISPj7KHQ7 = oooO0oO;
        this.sessionId = str;
        this.windowIndex = i;
        this.windowSequenceNumber = oooOoO0 == null ? -1 : oooOoO0.DxDJysLV5r;
        if (oooOoO0 != null && oooOoO0.Wja3o2vx62()) {
            this.adMediaPeriodId = oooOoO0;
        }
    }

    public final boolean OooO00o(C1957Wja3o2vx62 wja3o2vx62) {
        C2091OooOoO0 oooOoO0 = wja3o2vx62.DxDJysLV5r;
        if (oooOoO0 == null) {
            return this.windowIndex != wja3o2vx62.eyd3OXAZgV;
        }
        long j = this.windowSequenceNumber;
        if (j == -1) {
            return false;
        }
        if (oooOoO0.DxDJysLV5r > j) {
            return true;
        }
        if (this.adMediaPeriodId == null) {
            return false;
        }
        C1898OoooOO0 ooooOO0 = wja3o2vx62.Wja3o2vx62;
        int Wja3o2vx62 = ooooOO0.Wja3o2vx62(oooOoO0.HISPj7KHQ7);
        int Wja3o2vx622 = ooooOO0.Wja3o2vx62(this.adMediaPeriodId.HISPj7KHQ7);
        if (oooOoO0.DxDJysLV5r < this.adMediaPeriodId.DxDJysLV5r || Wja3o2vx62 < Wja3o2vx622) {
            return false;
        }
        if (Wja3o2vx62 > Wja3o2vx622) {
            return true;
        }
        if (oooOoO0.Wja3o2vx62()) {
            C2091OooOoO0 oooOoO02 = this.adMediaPeriodId;
            int i = oooOoO02.Wja3o2vx62;
            int i2 = oooOoO0.Wja3o2vx62;
            if (i2 <= i) {
                return i2 == i && oooOoO0.eyd3OXAZgV > oooOoO02.eyd3OXAZgV;
            }
            return true;
        }
        int i3 = oooOoO0.BsUTWEAMAI;
        return i3 == -1 || i3 > this.adMediaPeriodId.Wja3o2vx62;
    }

    public final void OooO0O0(int i, C2091OooOoO0 oooOoO0) {
        if (this.windowSequenceNumber == -1 && i == this.windowIndex && oooOoO0 != null) {
            long cWbN6pumKk = this.HISPj7KHQ7.cWbN6pumKk();
            long j = oooOoO0.DxDJysLV5r;
            if (j >= cWbN6pumKk) {
                this.windowSequenceNumber = j;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000e, code lost:
        if (r0 < r7.OooO0oO()) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0OO(oOOO0O0O.o00O000.C1898OoooOO0 r6, oOOO0O0O.o00O000.C1898OoooOO0 r7) {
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
            oOOO0O0O.o00O00o.OooO0oO r1 = r5.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO r4 = r1.window
            r6.OooO0o(r0, r4)
            oOOO0O0O.o00O000.OoooO r0 = r1.window
            int r0 = r0.OooO0o0
        L_0x0020:
            oOOO0O0O.o00O000.OoooO r4 = r1.window
            int r4 = r4.OooO0o
            if (r0 > r4) goto L_0x0040
            java.lang.Object r4 = r6.OooO0Oo(r0)
            int r4 = r7.Wja3o2vx62(r4)
            if (r4 == r3) goto L_0x003d
            oOOO0O0O.o00O000.OoooO0O r6 = r1.period
            oOOO0O0O.o00O000.OoooO0O r6 = r7.cWbN6pumKk(r4, r6, r2)
            int r0 = r6.eyd3OXAZgV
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
            oOOO0O0O.o00O0OO0.OooOoO0 r6 = r5.adMediaPeriodId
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o.C1943OooO0o.OooO0OO(oOOO0O0O.o00O000.OoooOO0, oOOO0O0O.o00O000.OoooOO0):boolean");
    }

    public final boolean OyIbF7L6XB(int i, C2091OooOoO0 oooOoO0) {
        if (oooOoO0 == null) {
            return i == this.windowIndex;
        }
        C2091OooOoO0 oooOoO02 = this.adMediaPeriodId;
        long j = oooOoO0.DxDJysLV5r;
        return oooOoO02 == null ? !oooOoO0.Wja3o2vx62() && j == this.windowSequenceNumber : j == oooOoO02.DxDJysLV5r && oooOoO0.Wja3o2vx62 == oooOoO02.Wja3o2vx62 && oooOoO0.eyd3OXAZgV == oooOoO02.eyd3OXAZgV;
    }
}
