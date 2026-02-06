package oOOO0O0O.oO0oooOo;

/* renamed from: oOOO0O0O.oO0oooOo.OoooOoO  reason: case insensitive filesystem */
public final class C8862OoooOoO extends C8827OooOOOo {
    private int contentsLength;

    public C8862OoooOoO() {
        this.contentsLength = -1;
    }

    public final C8825OooOOO0 OooO() {
        return this;
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO0Oo(48, z);
        C8860OoooOOo HISPj7KHQ7 = oooOO0o.HISPj7KHQ7();
        int length = this.o0000OO0.length;
        int i = 0;
        if (this.contentsLength >= 0 || length > 16) {
            oooOO0o.SJowARcXwM(OooOo0O());
            while (i < length) {
                this.o0000OO0[i].BsUTWEAMAI().OooO().OooO0O0(HISPj7KHQ7, true);
                i++;
            }
            return;
        }
        C8825OooOOO0[] oooOOO0Arr = new C8825OooOOO0[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            C8825OooOOO0 OooO = this.o0000OO0[i3].BsUTWEAMAI().OooO();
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
        return C8823OooOO0o.DxDJysLV5r(OooOo0O(), z);
    }

    public final C8825OooOOO0 OooOO0() {
        return this;
    }

    public final C8852Oooo0oO OooOOo() {
        return new C8852Oooo0oO(this, 0);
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
                i += BsUTWEAMAI.BsUTWEAMAI().OooO().OooO0o0(true);
            }
            this.contentsLength = i;
        }
        return this.contentsLength;
    }

    public C8862OoooOoO(C8877cWbN6pumKk cwbn6pumkk) {
        super(cwbn6pumkk);
        this.contentsLength = -1;
    }

    public C8862OoooOoO(C8875SJowARcXwM sJowARcXwM) {
        super(sJowARcXwM);
        this.contentsLength = -1;
    }

    public C8862OoooOoO(C8877cWbN6pumKk[] cwbn6pumkkArr) {
        if (cwbn6pumkkArr != null) {
            int length = cwbn6pumkkArr.length;
            int i = 0;
            while (i < length) {
                if (cwbn6pumkkArr[i] != null) {
                    i++;
                }
            }
            this.o0000OO0 = cwbn6pumkkArr.length < 1 ? C8875SJowARcXwM.HISPj7KHQ7 : (C8877cWbN6pumKk[]) cwbn6pumkkArr.clone();
            this.contentsLength = -1;
            return;
        }
        throw new NullPointerException("'elements' cannot be null, or contain null");
    }

    public C8862OoooOoO(C8877cWbN6pumKk[] cwbn6pumkkArr, int i) {
        super(cwbn6pumkkArr);
        this.contentsLength = -1;
    }
}
