package oOOO0O0O.oO0oooOo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oooOo.Oooo0oO  reason: case insensitive filesystem */
public final class C8852Oooo0oO extends C8825OooOOO0 {
    public C8816OooO0Oo o0000OO;
    public C8812OooO o0000OO0;
    public C8825OooOOO0 o0000OOO;
    public int o0000OOo;
    public final /* synthetic */ int o0000Oo;
    public C8825OooOOO0 o0000Oo0;

    static {
        new C8876Wja3o2vx62(C8852Oooo0oO.class, 4);
    }

    public /* synthetic */ C8852Oooo0oO() {
        this.o0000Oo = 0;
    }

    public static C8825OooOOO0 OooOO0o(C8827OooOOOo oooOOOo, int i) {
        if (oooOOOo.size() > i) {
            return oooOOOo.OooOOOO(i).BsUTWEAMAI();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }

    public C8825OooOOO0 OooO() {
        switch (this.o0000Oo) {
            case 0:
                return this;
            default:
                return OooOOO0();
        }
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (this == oooOOO0) {
            return true;
        }
        if (!(oooOOO0 instanceof C8852Oooo0oO)) {
            return false;
        }
        C8852Oooo0oO oooo0oO = (C8852Oooo0oO) oooOOO0;
        return C3595DxDJysLV5r.OooO(this.o0000OO0, oooo0oO.o0000OO0) && C3595DxDJysLV5r.OooO(this.o0000OO, oooo0oO.o0000OO) && C3595DxDJysLV5r.OooO(this.o0000OOO, oooo0oO.o0000OOO) && this.o0000OOo == oooo0oO.o0000OOo && this.o0000Oo0.OooO0oO(oooo0oO.o0000Oo0);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO0Oo(40, z);
        OooOO0O().OooO0O0(oooOO0o, false);
    }

    public final boolean OooO0OO() {
        return true;
    }

    public final int OooO0o0(boolean z) {
        return OooOO0O().OooO0o0(z);
    }

    public final C8825OooOOO0 OooOO0() {
        int i = this.o0000Oo;
        return this;
    }

    public final C8827OooOOOo OooOO0O() {
        switch (this.o0000Oo) {
            case 0:
                C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(4);
                C8812OooO oooO = this.o0000OO0;
                if (oooO != null) {
                    sJowARcXwM.HISPj7KHQ7(oooO);
                }
                C8816OooO0Oo oooO0Oo = this.o0000OO;
                if (oooO0Oo != null) {
                    sJowARcXwM.HISPj7KHQ7(oooO0Oo);
                }
                C8825OooOOO0 oooOOO0 = this.o0000OOO;
                if (oooOOO0 != null) {
                    sJowARcXwM.HISPj7KHQ7(oooOOO0.OooO());
                }
                int i = this.o0000OOo;
                sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(i == 0, i, this.o0000Oo0));
                return new C8862OoooOoO(sJowARcXwM);
            default:
                C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM(4);
                C8812OooO oooO2 = this.o0000OO0;
                if (oooO2 != null) {
                    sJowARcXwM2.HISPj7KHQ7(oooO2);
                }
                C8816OooO0Oo oooO0Oo2 = this.o0000OO;
                if (oooO0Oo2 != null) {
                    sJowARcXwM2.HISPj7KHQ7(oooO0Oo2);
                }
                C8825OooOOO0 oooOOO02 = this.o0000OOO;
                if (oooOOO02 != null) {
                    sJowARcXwM2.HISPj7KHQ7(oooOOO02.OooOO0());
                }
                int i2 = this.o0000OOo;
                sJowARcXwM2.HISPj7KHQ7(new C8833OooOo00(i2 == 0, i2, this.o0000Oo0));
                return new o00O0O(sJowARcXwM2);
        }
    }

    public final C8825OooOOO0 OooOOO0() {
        C8852Oooo0oO oooo0oO = new C8852Oooo0oO();
        oooo0oO.o0000OO0 = this.o0000OO0;
        oooo0oO.o0000OO = this.o0000OO;
        oooo0oO.o0000OOO = this.o0000OOO;
        int i = this.o0000OOo;
        if (i < 0 || i > 2) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "invalid encoding value: "));
        }
        oooo0oO.o0000OOo = i;
        C8825OooOOO0 oooOOO0 = this.o0000Oo0;
        if (i != 1) {
            if (i == 2 && !C8878eyd3OXAZgV.class.isInstance(oooOOO0)) {
                throw new IllegalStateException("unexpected object: ".concat(oooOOO0.getClass().getName()));
            }
        } else if (!C8821OooOO0.class.isInstance(oooOOO0)) {
            throw new IllegalStateException("unexpected object: ".concat(oooOOO0.getClass().getName()));
        }
        oooo0oO.o0000Oo0 = oooOOO0;
        return oooo0oO;
    }

    public final int hashCode() {
        C8812OooO oooO = this.o0000OO0;
        int i = 0;
        int hashCode = oooO == null ? 0 : oooO.hashCode();
        C8816OooO0Oo oooO0Oo = this.o0000OO;
        int hashCode2 = hashCode ^ (oooO0Oo == null ? 0 : oooO0Oo.hashCode());
        C8825OooOOO0 oooOOO0 = this.o0000OOO;
        if (oooOOO0 != null) {
            i = oooOOO0.hashCode();
        }
        return ((hashCode2 ^ i) ^ this.o0000OOo) ^ this.o0000Oo0.hashCode();
    }

    public C8852Oooo0oO(C8827OooOOOo oooOOOo, int i) {
        int i2;
        C8825OooOOO0 oooOOO0;
        this.o0000Oo = i;
        C8825OooOOO0 OooOO0o = OooOO0o(oooOOOo, 0);
        if (OooOO0o instanceof C8812OooO) {
            this.o0000OO0 = (C8812OooO) OooOO0o;
            OooOO0o = OooOO0o(oooOOOo, 1);
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (OooOO0o instanceof C8816OooO0Oo) {
            this.o0000OO = (C8816OooO0Oo) OooOO0o;
            i2++;
            OooOO0o = OooOO0o(oooOOOo, i2);
        }
        if (!(OooOO0o instanceof C8833OooOo00)) {
            this.o0000OOO = OooOO0o;
            i2++;
            OooOO0o = OooOO0o(oooOOOo, i2);
        }
        if (oooOOOo.size() != i2 + 1) {
            throw new IllegalArgumentException("input sequence too large");
        } else if (OooOO0o instanceof C8833OooOo00) {
            C8833OooOo00 oooOo00 = (C8833OooOo00) OooOO0o;
            int i3 = oooOo00.o0000OOO;
            if (i3 < 0 || i3 > 2) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i3, "invalid encoding value: "));
            }
            this.o0000OOo = i3;
            int i4 = oooOo00.o0000OO;
            if (128 == i4) {
                if (i3 != 0) {
                    if (i3 == 1) {
                        oooOOO0 = (C8821OooOO0) C8821OooOO0.o0000OO.OooO0oo(oooOo00, false);
                    } else if (i3 == 2) {
                        oooOOO0 = (C8878eyd3OXAZgV) C8878eyd3OXAZgV.o0000OO.OooO0oo(oooOo00, false);
                    } else {
                        throw new IllegalArgumentException("invalid tag: " + C3607eyd3OXAZgV.OooOo(i4, i3));
                    }
                } else if (oooOo00.OooOOOo()) {
                    C8877cWbN6pumKk cwbn6pumkk = oooOo00.o0000OOo;
                    oooOOO0 = (cwbn6pumkk instanceof C8817OooO0o ? (C8817OooO0o) cwbn6pumkk : cwbn6pumkk.BsUTWEAMAI()).BsUTWEAMAI();
                } else {
                    throw new IllegalStateException("object implicit - explicit expected.");
                }
                this.o0000Oo0 = oooOOO0;
                return;
            }
            throw new IllegalArgumentException("invalid tag: " + C3607eyd3OXAZgV.OooOo(i4, i3));
        } else {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
    }
}
