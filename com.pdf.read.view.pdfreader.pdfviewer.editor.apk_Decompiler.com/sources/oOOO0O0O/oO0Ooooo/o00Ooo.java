package oOOO0O0O.oO0oooOo;

public final class o00Ooo extends C8829OooOOo0 {
    private int contentsLength = -1;

    public o00Ooo() {
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO0Oo(49, z);
        C8884ooOO Wja3o2vx62 = oooOO0o.Wja3o2vx62();
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.o0000OO0;
        int length = cwbn6pumkkArr.length;
        int i = 0;
        if (this.contentsLength >= 0 || length > 16) {
            oooOO0o.SJowARcXwM(OooOOOO());
            while (i < length) {
                Wja3o2vx62.OooO0o(cwbn6pumkkArr[i].BsUTWEAMAI());
                i++;
            }
            return;
        }
        C8825OooOOO0[] oooOOO0Arr = new C8825OooOOO0[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            C8825OooOOO0 OooOO0 = cwbn6pumkkArr[i3].BsUTWEAMAI().OooOO0();
            oooOOO0Arr[i3] = OooOO0;
            i2 += OooOO0.OooO0o0(true);
        }
        this.contentsLength = i2;
        oooOO0o.SJowARcXwM(i2);
        while (i < length) {
            Wja3o2vx62.OooO0o(oooOOO0Arr[i]);
            i++;
        }
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(OooOOOO(), z);
    }

    public final C8825OooOOO0 OooOO0() {
        return this;
    }

    public final int OooOOOO() {
        if (this.contentsLength < 0) {
            int i = 0;
            for (C8877cWbN6pumKk BsUTWEAMAI : this.o0000OO0) {
                i += BsUTWEAMAI.BsUTWEAMAI().OooOO0().OooO0o0(true);
            }
            this.contentsLength = i;
        }
        return this.contentsLength;
    }

    public o00Ooo(C8875SJowARcXwM sJowARcXwM) {
        super(sJowARcXwM, false);
    }

    public o00Ooo(boolean z, C8877cWbN6pumKk[] cwbn6pumkkArr) {
        super(z, cwbn6pumkkArr);
    }
}
