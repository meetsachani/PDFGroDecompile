package oOOO0O0O.o0OOo0O;

import android.util.Pair;
import oOOO0O0O.o0Oo0.C4543OoooOoo;
import oOOO0O0O.o0Oo0.C4544Ooooo00;

/* renamed from: oOOO0O0O.o0OOo0O.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C4140HISPj7KHQ7 extends C4204o00000oO {
    private final int childCount;
    private final boolean isAtomic = false;
    private final C4544Ooooo00 shuffleOrder;

    public C4140HISPj7KHQ7(C4544Ooooo00 ooooo00) {
        this.shuffleOrder = ooooo00;
        this.childCount = ((C4543OoooOoo) ooooo00).R7N8DF4OVS();
    }

    public final int BsUTWEAMAI(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.isAtomic) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int OooOO0O = OooOO0O(i);
        int OooOOO = OooOOO(OooOO0O);
        C4204o00000oO OooOOo0 = OooOOo0(OooOO0O);
        int i4 = i - OooOOO;
        if (i2 != 2) {
            i3 = i2;
        }
        int BsUTWEAMAI = OooOOo0.BsUTWEAMAI(i4, i3, z);
        if (BsUTWEAMAI != -1) {
            return OooOOO + BsUTWEAMAI;
        }
        int OooOOOO = OooOOOO(OooOO0O, z);
        while (OooOOOO != -1 && OooOOo0(OooOOOO).OooO0oo()) {
            OooOOOO = OooOOOO(OooOOOO, z);
        }
        if (OooOOOO != -1) {
            return OooOOo0(OooOOOO).HISPj7KHQ7(z) + OooOOO(OooOOOO);
        } else if (i2 == 2) {
            return HISPj7KHQ7(z);
        } else {
            return -1;
        }
    }

    public final int HISPj7KHQ7(boolean z) {
        if (this.childCount == 0) {
            return -1;
        }
        int i = 0;
        if (this.isAtomic) {
            z = false;
        }
        if (z) {
            i = ((C4543OoooOoo) this.shuffleOrder).DxDJysLV5r();
        }
        while (OooOOo0(i).OooO0oo()) {
            i = OooOOOO(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return OooOOo0(i).HISPj7KHQ7(z) + OooOOO(i);
    }

    public abstract int OooO(Object obj);

    public final int OooO0OO(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.isAtomic) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int OooOO0O = OooOO0O(i);
        int OooOOO = OooOOO(OooOO0O);
        C4204o00000oO OooOOo0 = OooOOo0(OooOO0O);
        int i4 = i - OooOOO;
        if (i2 != 2) {
            i3 = i2;
        }
        int OooO0OO = OooOOo0.OooO0OO(i4, i3, z);
        if (OooO0OO != -1) {
            return OooOOO + OooO0OO;
        }
        int OooOOOo = OooOOOo(OooOO0O, z);
        while (OooOOOo != -1 && OooOOo0(OooOOOo).OooO0oo()) {
            OooOOOo = OooOOOo(OooOOOo, z);
        }
        if (OooOOOo != -1) {
            return OooOOo0(OooOOOo).eyd3OXAZgV(z) + OooOOO(OooOOOo);
        } else if (i2 == 2) {
            return eyd3OXAZgV(z);
        } else {
            return -1;
        }
    }

    public final Object OooO0Oo(int i) {
        int OooOO0 = OooOO0(i);
        return Pair.create(OooOO0o(OooOO0), OooOOo0(OooOO0).OooO0Oo(i - OooOOO0(OooOO0)));
    }

    public final o0000Ooo OooO0o0(int i, o0000Ooo o0000ooo, long j) {
        int OooOO0O = OooOO0O(i);
        int OooOOO = OooOOO(OooOO0O);
        int OooOOO0 = OooOOO0(OooOO0O);
        OooOOo0(OooOO0O).OooO0o0(i - OooOOO, o0000ooo, j);
        Object OooOO0o = OooOO0o(OooOO0O);
        if (!o0000Ooo.o000O000.equals(o0000ooo.o0000OO0)) {
            OooOO0o = Pair.create(OooOO0o, o0000ooo.o0000OO0);
        }
        o0000ooo.o0000OO0 = OooOO0o;
        o0000ooo.o0000oo0 += OooOOO0;
        o0000ooo.o0000ooO += OooOOO0;
        return o0000ooo;
    }

    public abstract int OooOO0(int i);

    public abstract int OooOO0O(int i);

    public abstract Object OooOO0o(int i);

    public abstract int OooOOO(int i);

    public abstract int OooOOO0(int i);

    public final int OooOOOO(int i, boolean z) {
        if (z) {
            return ((C4543OoooOoo) this.shuffleOrder).cWbN6pumKk(i);
        }
        if (i < this.childCount - 1) {
            return i + 1;
        }
        return -1;
    }

    public final int OooOOOo(int i, boolean z) {
        if (z) {
            return ((C4543OoooOoo) this.shuffleOrder).SJowARcXwM(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    public abstract C4204o00000oO OooOOo0(int i);

    public final C4203o00000o0 SJowARcXwM(Object obj, C4203o00000o0 o00000o0) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int OooO = OooO(obj2);
        int OooOOO = OooOOO(OooO);
        OooOOo0(OooO).SJowARcXwM(obj3, o00000o0);
        o00000o0.o0000OOO += OooOOO;
        o00000o0.o0000OO = obj;
        return o00000o0;
    }

    public final int Wja3o2vx62(Object obj) {
        int Wja3o2vx62;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int OooO = OooO(obj2);
        if (OooO == -1 || (Wja3o2vx62 = OooOOo0(OooO).Wja3o2vx62(obj3)) == -1) {
            return -1;
        }
        return OooOOO0(OooO) + Wja3o2vx62;
    }

    public final C4203o00000o0 cWbN6pumKk(int i, C4203o00000o0 o00000o0, boolean z) {
        int OooOO0 = OooOO0(i);
        int OooOOO = OooOOO(OooOO0);
        OooOOo0(OooOO0).cWbN6pumKk(i - OooOOO0(OooOO0), o00000o0, z);
        o00000o0.o0000OOO += OooOOO;
        if (z) {
            Object OooOO0o = OooOO0o(OooOO0);
            Object obj = o00000o0.o0000OO;
            obj.getClass();
            o00000o0.o0000OO = Pair.create(OooOO0o, obj);
        }
        return o00000o0;
    }

    public final int eyd3OXAZgV(boolean z) {
        int i = this.childCount;
        if (i == 0) {
            return -1;
        }
        if (this.isAtomic) {
            z = false;
        }
        int BsUTWEAMAI = z ? ((C4543OoooOoo) this.shuffleOrder).BsUTWEAMAI() : i - 1;
        while (OooOOo0(BsUTWEAMAI).OooO0oo()) {
            BsUTWEAMAI = OooOOOo(BsUTWEAMAI, z);
            if (BsUTWEAMAI == -1) {
                return -1;
            }
        }
        return OooOOo0(BsUTWEAMAI).eyd3OXAZgV(z) + OooOOO(BsUTWEAMAI);
    }
}
