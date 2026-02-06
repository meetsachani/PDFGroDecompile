package oOOO0O0O.o00OoO;

/* renamed from: oOOO0O0O.o00OoO.OooO00o  reason: case insensitive filesystem */
public final class C2379OooO00o implements C2422OoooO00 {
    private static final int TYPE_ADD = 1;
    private static final int TYPE_CHANGE = 3;
    private static final int TYPE_NONE = 0;
    private static final int TYPE_REMOVE = 2;
    public Object BsUTWEAMAI = null;
    public int DxDJysLV5r = -1;
    public final C2422OoooO00 HISPj7KHQ7;
    public int Wja3o2vx62 = 0;
    public int eyd3OXAZgV = -1;

    public C2379OooO00o(C2422OoooO00 ooooO00) {
        this.HISPj7KHQ7 = ooooO00;
    }

    public final void BsUTWEAMAI() {
        int i = this.Wja3o2vx62;
        if (i != 0) {
            C2422OoooO00 ooooO00 = this.HISPj7KHQ7;
            if (i == 1) {
                ooooO00.HISPj7KHQ7(this.eyd3OXAZgV, this.DxDJysLV5r);
            } else if (i == 2) {
                ooooO00.Wja3o2vx62(this.eyd3OXAZgV, this.DxDJysLV5r);
            } else if (i == 3) {
                ooooO00.eyd3OXAZgV(this.eyd3OXAZgV, this.DxDJysLV5r);
            }
            this.BsUTWEAMAI = null;
            this.Wja3o2vx62 = 0;
        }
    }

    public final void DxDJysLV5r(int i, int i2) {
        BsUTWEAMAI();
        this.HISPj7KHQ7.DxDJysLV5r(i, i2);
    }

    public final void HISPj7KHQ7(int i, int i2) {
        int i3;
        if (this.Wja3o2vx62 == 1 && i >= (i3 = this.eyd3OXAZgV)) {
            int i4 = this.DxDJysLV5r;
            if (i <= i3 + i4) {
                this.DxDJysLV5r = i4 + i2;
                this.eyd3OXAZgV = Math.min(i, i3);
                return;
            }
        }
        BsUTWEAMAI();
        this.eyd3OXAZgV = i;
        this.DxDJysLV5r = i2;
        this.Wja3o2vx62 = 1;
    }

    public final void Wja3o2vx62(int i, int i2) {
        int i3;
        if (this.Wja3o2vx62 != 2 || (i3 = this.eyd3OXAZgV) < i || i3 > i + i2) {
            BsUTWEAMAI();
            this.eyd3OXAZgV = i;
            this.DxDJysLV5r = i2;
            this.Wja3o2vx62 = 2;
            return;
        }
        this.DxDJysLV5r += i2;
        this.eyd3OXAZgV = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r5.eyd3OXAZgV;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.Wja3o2vx62
            r1 = 3
            if (r0 != r1) goto L_0x0024
            int r0 = r5.eyd3OXAZgV
            int r2 = r5.DxDJysLV5r
            int r2 = r2 + r0
            if (r6 > r2) goto L_0x0024
            int r3 = r6 + r7
            if (r3 < r0) goto L_0x0024
            java.lang.Object r4 = r5.BsUTWEAMAI
            if (r4 != 0) goto L_0x0024
            int r6 = java.lang.Math.min(r6, r0)
            r5.eyd3OXAZgV = r6
            int r6 = java.lang.Math.max(r2, r3)
            int r7 = r5.eyd3OXAZgV
            int r6 = r6 - r7
            r5.DxDJysLV5r = r6
            return
        L_0x0024:
            r5.BsUTWEAMAI()
            r5.eyd3OXAZgV = r6
            r5.DxDJysLV5r = r7
            r6 = 0
            r5.BsUTWEAMAI = r6
            r5.Wja3o2vx62 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO.C2379OooO00o.eyd3OXAZgV(int, int):void");
    }
}
