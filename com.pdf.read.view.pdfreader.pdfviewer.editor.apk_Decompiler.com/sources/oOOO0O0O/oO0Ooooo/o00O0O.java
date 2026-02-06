package oOOO0O0O.oO0oooOo;

public final class o00O0O extends C8827OooOOOo {
    private int contentsLength = -1;

    public o00O0O() {
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO0Oo(48, z);
        C8884ooOO Wja3o2vx62 = oooOO0o.Wja3o2vx62();
        int length = this.o0000OO0.length;
        int i = 0;
        if (this.contentsLength >= 0 || length > 16) {
            oooOO0o.SJowARcXwM(OooOo0O());
            while (i < length) {
                Wja3o2vx62.OooO0o(this.o0000OO0[i].BsUTWEAMAI());
                i++;
            }
            return;
        }
        C8825OooOOO0[] oooOOO0Arr = new C8825OooOOO0[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            C8825OooOOO0 OooOO0 = this.o0000OO0[i3].BsUTWEAMAI().OooOO0();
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
        return C8823OooOO0o.DxDJysLV5r(OooOo0O(), z);
    }

    public final C8825OooOOO0 OooOO0() {
        return this;
    }

    public final C8852Oooo0oO OooOOo() {
        return new C8852Oooo0oO(this, 1);
    }

    public final C8878eyd3OXAZgV OooOOo0() {
        return new C8878eyd3OXAZgV(false, C8837OooOoO0.OooOOOO(OooOO0O()));
    }

    public final C8829OooOOo0 OooOo0() {
        return new o00Ooo(false, this.o0000OO0);
    }

    public final C8821OooOO0 OooOo00() {
        return new C8821OooOO0(C8840OooOoo0.OooOOO0(OooOO0o()));
    }

    public final int OooOo0O() {
        if (this.contentsLength < 0) {
            int i = 0;
            for (C8877cWbN6pumKk BsUTWEAMAI : this.o0000OO0) {
                i += BsUTWEAMAI.BsUTWEAMAI().OooOO0().OooO0o0(true);
            }
            this.contentsLength = i;
        }
        return this.contentsLength;
    }

    public o00O0O(C8877cWbN6pumKk cwbn6pumkk) {
        super(cwbn6pumkk);
    }

    public o00O0O(C8875SJowARcXwM sJowARcXwM) {
        super(sJowARcXwM);
    }

    public o00O0O(C8877cWbN6pumKk[] cwbn6pumkkArr) {
        super(cwbn6pumkkArr);
    }
}
