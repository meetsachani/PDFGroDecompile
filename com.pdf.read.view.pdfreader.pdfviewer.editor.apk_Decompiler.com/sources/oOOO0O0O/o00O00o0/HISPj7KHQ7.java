package oOOO0O0O.o00O00o0;

import android.util.Pair;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O0OO0.C2119OooooOO;
import oOOO0O0O.o00O0OO0.C2120OooooOo;

public abstract class HISPj7KHQ7 extends C1898OoooOO0 {
    public static final /* synthetic */ int Wja3o2vx62 = 0;
    private final int childCount;
    private final boolean isAtomic = false;
    private final C2120OooooOo shuffleOrder;

    public HISPj7KHQ7(C2120OooooOo oooooOo) {
        this.shuffleOrder = oooooOo;
        this.childCount = ((C2119OooooOO) oooooOo).R7N8DF4OVS();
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
        C1898OoooOO0 OooOOo0 = OooOOo0(OooOO0O);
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
            i = ((C2119OooooOO) this.shuffleOrder).DxDJysLV5r();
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
        C1898OoooOO0 OooOOo0 = OooOOo0(OooOO0O);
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

    public final C1894OoooO OooO0o0(int i, C1894OoooO ooooO, long j) {
        int OooOO0O = OooOO0O(i);
        int OooOOO = OooOOO(OooOO0O);
        int OooOOO0 = OooOOO0(OooOO0O);
        OooOOo0(OooOO0O).OooO0o0(i - OooOOO, ooooO, j);
        Object OooOO0o = OooOO0o(OooOO0O);
        if (!C1894OoooO.OooO0oo.equals(ooooO.HISPj7KHQ7)) {
            OooOO0o = Pair.create(OooOO0o, ooooO.HISPj7KHQ7);
        }
        ooooO.HISPj7KHQ7 = OooOO0o;
        ooooO.OooO0o0 += OooOOO0;
        ooooO.OooO0o += OooOOO0;
        return ooooO;
    }

    public abstract int OooOO0(int i);

    public abstract int OooOO0O(int i);

    public abstract Object OooOO0o(int i);

    public abstract int OooOOO(int i);

    public abstract int OooOOO0(int i);

    public final int OooOOOO(int i, boolean z) {
        if (z) {
            return ((C2119OooooOO) this.shuffleOrder).cWbN6pumKk(i);
        }
        if (i < this.childCount - 1) {
            return i + 1;
        }
        return -1;
    }

    public final int OooOOOo(int i, boolean z) {
        if (z) {
            return ((C2119OooooOO) this.shuffleOrder).SJowARcXwM(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    public abstract C1898OoooOO0 OooOOo0(int i);

    public final C1897OoooO0O SJowARcXwM(Object obj, C1897OoooO0O ooooO0O) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int OooO = OooO(obj2);
        int OooOOO = OooOOO(OooO);
        OooOOo0(OooO).SJowARcXwM(obj3, ooooO0O);
        ooooO0O.eyd3OXAZgV += OooOOO;
        ooooO0O.Wja3o2vx62 = obj;
        return ooooO0O;
    }

    public final int Wja3o2vx62(Object obj) {
        int Wja3o2vx622;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int OooO = OooO(obj2);
        if (OooO == -1 || (Wja3o2vx622 = OooOOo0(OooO).Wja3o2vx62(obj3)) == -1) {
            return -1;
        }
        return OooOOO0(OooO) + Wja3o2vx622;
    }

    public final C1897OoooO0O cWbN6pumKk(int i, C1897OoooO0O ooooO0O, boolean z) {
        int OooOO0 = OooOO0(i);
        int OooOOO = OooOOO(OooOO0);
        OooOOo0(OooOO0).cWbN6pumKk(i - OooOOO0(OooOO0), ooooO0O, z);
        ooooO0O.eyd3OXAZgV += OooOOO;
        if (z) {
            Object OooOO0o = OooOO0o(OooOO0);
            Object obj = ooooO0O.Wja3o2vx62;
            obj.getClass();
            ooooO0O.Wja3o2vx62 = Pair.create(OooOO0o, obj);
        }
        return ooooO0O;
    }

    public final int eyd3OXAZgV(boolean z) {
        int i = this.childCount;
        if (i == 0) {
            return -1;
        }
        if (this.isAtomic) {
            z = false;
        }
        int BsUTWEAMAI = z ? ((C2119OooooOO) this.shuffleOrder).BsUTWEAMAI() : i - 1;
        while (OooOOo0(BsUTWEAMAI).OooO0oo()) {
            BsUTWEAMAI = OooOOOo(BsUTWEAMAI, z);
            if (BsUTWEAMAI == -1) {
                return -1;
            }
        }
        return OooOOo0(BsUTWEAMAI).eyd3OXAZgV(z) + OooOOO(BsUTWEAMAI);
    }
}
