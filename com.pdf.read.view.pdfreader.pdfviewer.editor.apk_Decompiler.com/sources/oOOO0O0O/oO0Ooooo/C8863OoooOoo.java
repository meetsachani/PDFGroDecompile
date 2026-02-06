package oOOO0O0O.oO0oooOo;

/* renamed from: oOOO0O0O.oO0oooOo.OoooOoo  reason: case insensitive filesystem */
public final class C8863OoooOoo extends C8829OooOOo0 {
    private int contentsLength = -1;

    public C8863OoooOoo() {
    }

    public final C8825OooOOO0 OooO() {
        return this.o0000OO ? this : super.OooO();
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO0Oo(49, z);
        C8860OoooOOo HISPj7KHQ7 = oooOO0o.HISPj7KHQ7();
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.o0000OO0;
        int length = cwbn6pumkkArr.length;
        int i = 0;
        if (this.contentsLength >= 0 || length > 16) {
            oooOO0o.SJowARcXwM(OooOOOO());
            while (i < length) {
                cwbn6pumkkArr[i].BsUTWEAMAI().OooO().OooO0O0(HISPj7KHQ7, true);
                i++;
            }
            return;
        }
        C8825OooOOO0[] oooOOO0Arr = new C8825OooOOO0[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            C8825OooOOO0 OooO = cwbn6pumkkArr[i3].BsUTWEAMAI().OooO();
            oooOOO0Arr[i3] = OooO;
            i2 += OooO.OooO0o0(true);
        }
        this.contentsLength = i2;
        oooOO0o.SJowARcXwM(i2);
        while (i < length) {
            oooOOO0Arr[i].OooO0O0(HISPj7KHQ7, true);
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
                i += BsUTWEAMAI.BsUTWEAMAI().OooO().OooO0o0(true);
            }
            this.contentsLength = i;
        }
        return this.contentsLength;
    }

    public C8863OoooOoo(C8875SJowARcXwM sJowARcXwM) {
        super(sJowARcXwM, true);
    }

    public C8863OoooOoo(C8877cWbN6pumKk[] cwbn6pumkkArr) {
        super(true, cwbn6pumkkArr);
    }
}
