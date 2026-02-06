package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.OoooOo0.C0771OooO;
import oOOO0O0O.OoooOo0.C0777OooO0o0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3023OooOoO0;
import oOOO0O0O.o00oO0o.C3028OooOooo;
import oOOO0O0O.o00oO0o.C3034Oooo0o;
import oOOO0O0O.o00oO0o.Oooo000;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final class OooO0OO {
    private int groupIndex;
    private final C0777OooO0o0 groupInfos;
    private final List<Oooo000> keyInfos;
    private final C8218SJowARcXwM keyMap$delegate;
    private final int startIndex;
    private final List<Oooo000> usedKeys;

    public OooO0OO(int i, ArrayList arrayList) {
        this.keyInfos = arrayList;
        this.startIndex = i;
        if (i >= 0) {
            this.usedKeys = new ArrayList();
            C0777OooO0o0 oooO0o0 = new C0777OooO0o0();
            int size = arrayList.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Oooo000 oooo000 = this.keyInfos.get(i3);
                oooO0o0.DxDJysLV5r(oooo000.Wja3o2vx62(), new C3023OooOoO0(i3, i2, oooo000.eyd3OXAZgV()));
                i2 += oooo000.eyd3OXAZgV();
            }
            this.groupInfos = oooO0o0;
            this.keyMap$delegate = HISPj7KHQ7.Wja3o2vx62(new Pending$keyMap$2(this));
            return;
        }
        SJowARcXwM.Oooo00O("Invalid start index");
        throw null;
    }

    public final List BsUTWEAMAI() {
        return this.usedKeys;
    }

    public final int DxDJysLV5r() {
        return this.startIndex;
    }

    public final int HISPj7KHQ7() {
        return this.groupIndex;
    }

    public final void OooO00o(int i, int i2) {
        int i3 = i;
        int i4 = i2;
        char c = 7;
        long j = -9187201950435737472L;
        if (i3 > i4) {
            C0777OooO0o0 oooO0o0 = this.groupInfos;
            Object[] objArr = oooO0o0.eyd3OXAZgV;
            long[] jArr = oooO0o0.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j2 = jArr[i5];
                    if ((((~j2) << 7) & j2 & j) != j) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((j2 & 255) < 128) {
                                C3023OooOoO0 oooOoO0 = (C3023OooOoO0) objArr[(i5 << 3) + i7];
                                int eyd3OXAZgV = oooOoO0.eyd3OXAZgV();
                                if (eyd3OXAZgV == i3) {
                                    oooOoO0.R7N8DF4OVS(i4);
                                } else if (i4 <= eyd3OXAZgV && eyd3OXAZgV < i3) {
                                    oooOoO0.R7N8DF4OVS(eyd3OXAZgV + 1);
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i6 != 8) {
                            return;
                        }
                    }
                    if (i5 != length) {
                        i5++;
                        j = -9187201950435737472L;
                    } else {
                        return;
                    }
                }
            }
        } else if (i4 > i3) {
            C0777OooO0o0 oooO0o02 = this.groupInfos;
            Object[] objArr2 = oooO0o02.eyd3OXAZgV;
            long[] jArr2 = oooO0o02.HISPj7KHQ7;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i8 = 0;
                while (true) {
                    long j3 = jArr2[i8];
                    if ((((~j3) << c) & j3 & -9187201950435737472L) != -9187201950435737472L) {
                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                        for (int i10 = 0; i10 < i9; i10++) {
                            if ((j3 & 255) < 128) {
                                C3023OooOoO0 oooOoO02 = (C3023OooOoO0) objArr2[(i8 << 3) + i10];
                                int eyd3OXAZgV2 = oooOoO02.eyd3OXAZgV();
                                if (eyd3OXAZgV2 == i3) {
                                    oooOoO02.R7N8DF4OVS(i4);
                                } else if (i3 + 1 <= eyd3OXAZgV2 && eyd3OXAZgV2 < i4) {
                                    oooOoO02.R7N8DF4OVS(eyd3OXAZgV2 - 1);
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i9 != 8) {
                            return;
                        }
                    }
                    if (i8 != length2) {
                        i8++;
                        c = 7;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void OooO0O0(int i) {
        this.groupIndex = i;
    }

    public final int OooO0OO(Oooo000 oooo000) {
        C3023OooOoO0 oooOoO0 = (C3023OooOoO0) this.groupInfos.Wja3o2vx62(oooo000.Wja3o2vx62());
        if (oooOoO0 != null) {
            return oooOoO0.eyd3OXAZgV();
        }
        return -1;
    }

    public final boolean OooO0Oo(int i, int i2) {
        int Wja3o2vx62;
        int i3 = i2;
        C3023OooOoO0 oooOoO0 = (C3023OooOoO0) this.groupInfos.Wja3o2vx62(i);
        if (oooOoO0 == null) {
            return false;
        }
        int Wja3o2vx622 = oooOoO0.Wja3o2vx62();
        int HISPj7KHQ7 = i3 - oooOoO0.HISPj7KHQ7();
        oooOoO0.DxDJysLV5r(i3);
        if (HISPj7KHQ7 == 0) {
            return true;
        }
        C0777OooO0o0 oooO0o0 = this.groupInfos;
        Object[] objArr = oooO0o0.eyd3OXAZgV;
        long[] jArr = oooO0o0.HISPj7KHQ7;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        while (true) {
            long j = jArr[i4];
            if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j) < 128) {
                        C3023OooOoO0 oooOoO02 = (C3023OooOoO0) objArr[(i4 << 3) + i6];
                        if (oooOoO02.Wja3o2vx62() >= Wja3o2vx622 && !oooOoO02.equals(oooOoO0) && (Wja3o2vx62 = oooOoO02.Wja3o2vx62() + HISPj7KHQ7) >= 0) {
                            oooOoO02.BsUTWEAMAI(Wja3o2vx62);
                        }
                    }
                    j >>= 8;
                }
                if (i5 != 8) {
                    return true;
                }
            }
            if (i4 == length) {
                return true;
            }
            i4++;
        }
    }

    public final int OooO0o0(Oooo000 oooo000) {
        C3023OooOoO0 oooOoO0 = (C3023OooOoO0) this.groupInfos.Wja3o2vx62(oooo000.Wja3o2vx62());
        return oooOoO0 != null ? oooOoO0.HISPj7KHQ7() : oooo000.eyd3OXAZgV();
    }

    public final void OyIbF7L6XB(int i, int i2, int i3) {
        int i4 = i;
        int i5 = i2;
        char c = 7;
        long j = -9187201950435737472L;
        if (i4 > i5) {
            C0777OooO0o0 oooO0o0 = this.groupInfos;
            Object[] objArr = oooO0o0.eyd3OXAZgV;
            long[] jArr = oooO0o0.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j2 = jArr[i6];
                    if ((((~j2) << 7) & j2 & j) != j) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((j2 & 255) < 128) {
                                C3023OooOoO0 oooOoO0 = (C3023OooOoO0) objArr[(i6 << 3) + i8];
                                int Wja3o2vx62 = oooOoO0.Wja3o2vx62();
                                if (i4 <= Wja3o2vx62 && Wja3o2vx62 < i4 + i3) {
                                    oooOoO0.BsUTWEAMAI((Wja3o2vx62 - i4) + i5);
                                } else if (i5 <= Wja3o2vx62 && Wja3o2vx62 < i4) {
                                    oooOoO0.BsUTWEAMAI(Wja3o2vx62 + i3);
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i7 != 8) {
                            return;
                        }
                    }
                    if (i6 != length) {
                        i6++;
                        j = -9187201950435737472L;
                    } else {
                        return;
                    }
                }
            }
        } else if (i5 > i4) {
            C0777OooO0o0 oooO0o02 = this.groupInfos;
            Object[] objArr2 = oooO0o02.eyd3OXAZgV;
            long[] jArr2 = oooO0o02.HISPj7KHQ7;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i9 = 0;
                while (true) {
                    long j3 = jArr2[i9];
                    if ((((~j3) << c) & j3 & -9187201950435737472L) != -9187201950435737472L) {
                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                        for (int i11 = 0; i11 < i10; i11++) {
                            if ((j3 & 255) < 128) {
                                C3023OooOoO0 oooOoO02 = (C3023OooOoO0) objArr2[(i9 << 3) + i11];
                                int Wja3o2vx622 = oooOoO02.Wja3o2vx62();
                                if (i4 <= Wja3o2vx622 && Wja3o2vx622 < i4 + i3) {
                                    oooOoO02.BsUTWEAMAI((Wja3o2vx622 - i4) + i5);
                                } else if (i4 + 1 <= Wja3o2vx622 && Wja3o2vx622 < i5) {
                                    oooOoO02.BsUTWEAMAI(Wja3o2vx622 - i3);
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i10 != 8) {
                            return;
                        }
                    }
                    if (i9 != length2) {
                        i9++;
                        c = 7;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final int R7N8DF4OVS(Oooo000 oooo000) {
        C3023OooOoO0 oooOoO0 = (C3023OooOoO0) this.groupInfos.Wja3o2vx62(oooo000.Wja3o2vx62());
        if (oooOoO0 != null) {
            return oooOoO0.Wja3o2vx62();
        }
        return -1;
    }

    public final void SJowARcXwM(Oooo000 oooo000, int i) {
        this.groupInfos.DxDJysLV5r(oooo000.Wja3o2vx62(), new C3023OooOoO0(-1, i, 0));
    }

    public final List Wja3o2vx62() {
        return this.keyInfos;
    }

    public final void cWbN6pumKk(Oooo000 oooo000) {
        this.usedKeys.add(oooo000);
    }

    public final Oooo000 eyd3OXAZgV(int i, Object obj) {
        Object oooOooo = obj != null ? new C3028OooOooo(Integer.valueOf(i), obj) : Integer.valueOf(i);
        C0771OooO HISPj7KHQ7 = ((C3034Oooo0o) this.keyMap$delegate.getValue()).HISPj7KHQ7();
        Oooo000 Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(oooOooo);
        if (Wja3o2vx62 != null) {
            if (C8259OooOO0O.OoooO0(Wja3o2vx62)) {
                List OooO00o = C8259OooOO0O.OooO00o(Wja3o2vx62);
                Object remove = OooO00o.remove(0);
                if (OooO00o.isEmpty()) {
                    HISPj7KHQ7.cWbN6pumKk(oooOooo);
                }
                Wja3o2vx62 = remove;
            } else {
                HISPj7KHQ7.cWbN6pumKk(oooOooo);
            }
            C8255OooO0o0.OooOO0O(Wja3o2vx62, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
        } else {
            Wja3o2vx62 = null;
        }
        return Wja3o2vx62;
    }
}
