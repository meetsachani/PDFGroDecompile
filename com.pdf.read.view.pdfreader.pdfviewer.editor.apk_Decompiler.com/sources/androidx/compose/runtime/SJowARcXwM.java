package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOo0.C0778OooO0oO;
import oOOO0O0O.OoooOo0.C0782OooOO0o;
import oOOO0O0O.o000000.C1073OooOOo;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o00oO0o.C3014OooOOo;
import oOOO0O0O.o00oO0o.C3015OooOOo0;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o00oO0o.o0O0O00;
import oOOO0O0O.o00oO0o.oo0o0Oo;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;

public final class SJowARcXwM extends C1075OooOOoo implements o00000O {
    private final Function0<Object> calculation;
    private C3015OooOOo0 first = new C3015OooOOo0();
    private final oo0o0Oo policy = null;

    public SJowARcXwM(Function0 function0) {
        this.calculation = function0;
    }

    public final OooOo00 BsUTWEAMAI() {
        return this.first;
    }

    public final C3015OooOOo0 OooO00o(oOOO0O0O.o000000.SJowARcXwM sJowARcXwM) {
        return OooO0OO((C3015OooOOo0) eyd3OXAZgV.OooOO0o(this.first, sJowARcXwM), sJowARcXwM, false, this.calculation);
    }

    public final C3015OooOOo0 OooO0OO(C3015OooOOo0 oooOOo0, oOOO0O0O.o000000.SJowARcXwM sJowARcXwM, boolean z, Function0 function0) {
        int i;
        oo0o0Oo oo0o0oo;
        int i2;
        int i3;
        C3015OooOOo0 oooOOo02 = oooOOo0;
        int i4 = 1;
        if (oooOOo02.OooO0O0(this, sJowARcXwM)) {
            if (z) {
                BsUTWEAMAI Wja3o2vx62 = o0O0O00.Wja3o2vx62();
                int OooO0Oo = Wja3o2vx62.OooO0Oo();
                if (OooO0Oo > 0) {
                    Object[] OooO0OO = Wja3o2vx62.OooO0OO();
                    int i5 = 0;
                    do {
                        ((C3014OooOOo) OooO0OO[i5]).start();
                        i5++;
                    } while (i5 < OooO0Oo);
                }
                try {
                    C0782OooOO0o OyIbF7L6XB = oooOOo0.OyIbF7L6XB();
                    oOOO0O0O.o0O0O00.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.o0O0O00.eyd3OXAZgV) o0O0O00.calculationBlockNestedLevel.HISPj7KHQ7();
                    if (eyd3oxazgv == null) {
                        eyd3oxazgv = new oOOO0O0O.o0O0O00.eyd3OXAZgV(0);
                        o0O0O00.calculationBlockNestedLevel.Wja3o2vx62(eyd3oxazgv);
                    }
                    int HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
                    Object[] objArr = OyIbF7L6XB.Wja3o2vx62;
                    int[] iArr = OyIbF7L6XB.eyd3OXAZgV;
                    long[] jArr = OyIbF7L6XB.HISPj7KHQ7;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr[i6];
                            long[] jArr2 = jArr;
                            if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                int i9 = 0;
                                while (i9 < i8) {
                                    if ((j & 255) < 128) {
                                        int i10 = (i6 << 3) + i9;
                                        C1073OooOOo oooOOo = (C1073OooOOo) objArr[i10];
                                        eyd3oxazgv.Wja3o2vx62(HISPj7KHQ7 + iArr[i10]);
                                        Function1 SJowARcXwM = sJowARcXwM.SJowARcXwM();
                                        if (SJowARcXwM != null) {
                                            SJowARcXwM.invoke(oooOOo);
                                        }
                                        i3 = 8;
                                    } else {
                                        i3 = i7;
                                    }
                                    j >>= i3;
                                    i9++;
                                    i7 = i3;
                                    i4 = 1;
                                }
                                int i11 = i7;
                                i2 = i4;
                                if (i8 != i11) {
                                    break;
                                }
                            } else {
                                i2 = i4;
                            }
                            if (i6 == length) {
                                break;
                            }
                            i6 += i2;
                            i4 = i2;
                            jArr = jArr2;
                        }
                    }
                    eyd3oxazgv.Wja3o2vx62(HISPj7KHQ7);
                    Unit unit = Unit.INSTANCE;
                    int OooO0Oo2 = Wja3o2vx62.OooO0Oo();
                    if (OooO0Oo2 > 0) {
                        Object[] OooO0OO2 = Wja3o2vx62.OooO0OO();
                        int i12 = 0;
                        do {
                            ((C3014OooOOo) OooO0OO2[i12]).done();
                            i12++;
                        } while (i12 < OooO0Oo2);
                    }
                } catch (Throwable th) {
                    int OooO0Oo3 = Wja3o2vx62.OooO0Oo();
                    if (OooO0Oo3 > 0) {
                        Object[] OooO0OO3 = Wja3o2vx62.OooO0OO();
                        int i13 = 0;
                        do {
                            ((C3014OooOOo) OooO0OO3[i13]).done();
                            i13++;
                        } while (i13 < OooO0Oo3);
                    }
                    throw th;
                }
            }
            return oooOOo02;
        }
        C0778OooO0oO oooO0oO = new C0778OooO0oO();
        oOOO0O0O.o0O0O00.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.o0O0O00.eyd3OXAZgV) o0O0O00.calculationBlockNestedLevel.HISPj7KHQ7();
        if (eyd3oxazgv2 == null) {
            i = 0;
            eyd3oxazgv2 = new oOOO0O0O.o0O0O00.eyd3OXAZgV(0);
            o0O0O00.calculationBlockNestedLevel.Wja3o2vx62(eyd3oxazgv2);
        } else {
            i = 0;
        }
        int HISPj7KHQ72 = eyd3oxazgv2.HISPj7KHQ7();
        BsUTWEAMAI Wja3o2vx622 = o0O0O00.Wja3o2vx62();
        int OooO0Oo4 = Wja3o2vx622.OooO0Oo();
        if (OooO0Oo4 > 0) {
            Object[] OooO0OO4 = Wja3o2vx622.OooO0OO();
            int i14 = i;
            while (true) {
                ((C3014OooOOo) OooO0OO4[i14]).start();
                int i15 = i14 + 1;
                if (i15 >= OooO0Oo4) {
                    break;
                }
                i14 = i15;
            }
        }
        try {
            eyd3oxazgv2.Wja3o2vx62(HISPj7KHQ72 + 1);
            Object Oooo = C4651Wja3o2vx62.Oooo(function0, new DerivedSnapshotState$currentRecord$result$1$1$result$1(this, eyd3oxazgv2, oooO0oO, HISPj7KHQ72));
            eyd3oxazgv2.Wja3o2vx62(HISPj7KHQ72);
            int OooO0Oo5 = Wja3o2vx622.OooO0Oo();
            if (OooO0Oo5 > 0) {
                Object[] OooO0OO5 = Wja3o2vx622.OooO0OO();
                do {
                    ((C3014OooOOo) OooO0OO5[i]).done();
                    i++;
                } while (i < OooO0Oo5);
            }
            synchronized (eyd3OXAZgV.OooOOO()) {
                try {
                    oOOO0O0O.o000000.SJowARcXwM OooOOO0 = eyd3OXAZgV.OooOOO0();
                    if (oooOOo0.OooO00o() == C3015OooOOo0.Unset || (oo0o0oo = this.policy) == null || !oo0o0oo.HISPj7KHQ7(Oooo, oooOOo0.OooO00o())) {
                        oooOOo02 = (C3015OooOOo0) eyd3OXAZgV.OooOOo0(this.first, this, OooOOO0);
                        oooOOo02.OooO0Oo(oooO0oO);
                        oooOOo02.OooO0o(oooOOo02.OooO0OO(this, OooOOO0));
                        oooOOo02.OooO0o0(Oooo);
                    } else {
                        oooOOo02.OooO0Oo(oooO0oO);
                        oooOOo02.OooO0o(oooOOo02.OooO0OO(this, OooOOO0));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            oOOO0O0O.o0O0O00.eyd3OXAZgV eyd3oxazgv3 = (oOOO0O0O.o0O0O00.eyd3OXAZgV) o0O0O00.calculationBlockNestedLevel.HISPj7KHQ7();
            if (eyd3oxazgv3 != null && eyd3oxazgv3.HISPj7KHQ7() == 0) {
                eyd3OXAZgV.OooOOO0().OooO0o();
                synchronized (eyd3OXAZgV.OooOOO()) {
                    oOOO0O0O.o000000.SJowARcXwM OooOOO02 = eyd3OXAZgV.OooOOO0();
                    oooOOo02.OooO0oO(OooOOO02.R7N8DF4OVS());
                    oooOOo02.OooO0oo(OooOOO02.OooO00o());
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            return oooOOo02;
        } catch (Throwable th3) {
            int OooO0Oo6 = Wja3o2vx622.OooO0Oo();
            if (OooO0Oo6 > 0) {
                Object[] OooO0OO6 = Wja3o2vx622.OooO0OO();
                int i16 = i;
                do {
                    ((C3014OooOOo) OooO0OO6[i16]).done();
                    i16++;
                } while (i16 < OooO0Oo6);
            }
            throw th3;
        }
    }

    public final C3015OooOOo0 OooO0Oo() {
        oOOO0O0O.o000000.SJowARcXwM OooOOO0 = eyd3OXAZgV.OooOOO0();
        return OooO0OO((C3015OooOOo0) eyd3OXAZgV.OooOO0o(this.first, OooOOO0), OooOOO0, false, this.calculation);
    }

    public final void R7N8DF4OVS(OooOo00 oooOo00) {
        this.first = (C3015OooOOo0) oooOo00;
    }

    public final oo0o0Oo SJowARcXwM() {
        return this.policy;
    }

    public final Object getValue() {
        Function1 SJowARcXwM = eyd3OXAZgV.OooOOO0().SJowARcXwM();
        if (SJowARcXwM != null) {
            SJowARcXwM.invoke(this);
        }
        oOOO0O0O.o000000.SJowARcXwM OooOOO0 = eyd3OXAZgV.OooOOO0();
        return OooO0OO((C3015OooOOo0) eyd3OXAZgV.OooOO0o(this.first, OooOOO0), OooOOO0, true, this.calculation).OooO00o();
    }

    public final String toString() {
        C3015OooOOo0 oooOOo0 = (C3015OooOOo0) eyd3OXAZgV.OooOO0O(this.first);
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        C3015OooOOo0 oooOOo02 = (C3015OooOOo0) eyd3OXAZgV.OooOO0O(this.first);
        sb.append(oooOOo02.OooO0O0(this, eyd3OXAZgV.OooOOO0()) ? String.valueOf(oooOOo02.OooO00o()) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
