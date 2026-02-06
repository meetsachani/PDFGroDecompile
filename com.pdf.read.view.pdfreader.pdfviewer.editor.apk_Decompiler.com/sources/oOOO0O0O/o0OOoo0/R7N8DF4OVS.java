package oOOO0O0O.o0ooOO0;

import oOOO0O0O.OoooOo0.C0771OooO;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.OoooOo0.C0786OooOOOo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    private final C0771OooO map = new C0771OooO();

    public R7N8DF4OVS() {
        long[] jArr = C0786OooOOOo.HISPj7KHQ7;
    }

    public final int BsUTWEAMAI() {
        return this.map.BsUTWEAMAI;
    }

    public final C0771OooO DxDJysLV5r() {
        return this.map;
    }

    public final void HISPj7KHQ7(Object obj, Object obj2) {
        C0771OooO oooO = this.map;
        int BsUTWEAMAI = oooO.BsUTWEAMAI(obj);
        boolean z = BsUTWEAMAI < 0;
        Object obj3 = z ? null : oooO.eyd3OXAZgV[BsUTWEAMAI];
        if (obj3 != null) {
            if (obj3 instanceof C0781OooOO0O) {
                ((C0781OooOO0O) obj3).DxDJysLV5r(obj2);
            } else if (obj3 != obj2) {
                C0781OooOO0O oooOO0O = new C0781OooOO0O();
                oooOO0O.DxDJysLV5r(obj3);
                oooOO0O.DxDJysLV5r(obj2);
                obj2 = oooOO0O;
            }
            obj2 = obj3;
        }
        if (z) {
            int i = ~BsUTWEAMAI;
            oooO.Wja3o2vx62[i] = obj;
            oooO.eyd3OXAZgV[i] = obj2;
            return;
        }
        oooO.eyd3OXAZgV[BsUTWEAMAI] = obj2;
    }

    public final boolean R7N8DF4OVS(Object obj, Object obj2) {
        Object Wja3o2vx62 = this.map.Wja3o2vx62(obj);
        if (Wja3o2vx62 == null) {
            return false;
        }
        if (Wja3o2vx62 instanceof C0781OooOO0O) {
            C0781OooOO0O oooOO0O = (C0781OooOO0O) Wja3o2vx62;
            boolean OooO00o = oooOO0O.OooO00o(obj2);
            if (OooO00o && oooOO0O.Wja3o2vx62()) {
                this.map.cWbN6pumKk(obj);
            }
            return OooO00o;
        } else if (!Wja3o2vx62.equals(obj2)) {
            return false;
        } else {
            this.map.cWbN6pumKk(obj);
            return true;
        }
    }

    public final void SJowARcXwM(Object obj) {
        this.map.OooO00o(obj, C3031Oooo00o.o0000Oo0);
    }

    public final void Wja3o2vx62() {
        this.map.eyd3OXAZgV();
    }

    public final void cWbN6pumKk(Object obj) {
        boolean z;
        C0771OooO oooO = this.map;
        long[] jArr = oooO.HISPj7KHQ7;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = oooO.Wja3o2vx62[i4];
                            Object obj3 = oooO.eyd3OXAZgV[i4];
                            if (obj3 instanceof C0781OooOO0O) {
                                C8255OooO0o0.OooOO0O(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                                C0781OooOO0O oooOO0O = (C0781OooOO0O) obj3;
                                oooOO0O.OooO00o(obj);
                                z = oooOO0O.Wja3o2vx62();
                            } else {
                                z = obj3 == obj;
                            }
                            if (z) {
                                oooO.SJowARcXwM(i4);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i != length) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean eyd3OXAZgV(Object obj) {
        return this.map.HISPj7KHQ7(obj);
    }
}
