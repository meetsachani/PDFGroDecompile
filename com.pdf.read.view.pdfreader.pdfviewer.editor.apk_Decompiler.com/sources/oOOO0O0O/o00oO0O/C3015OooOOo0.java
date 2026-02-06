package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.SJowARcXwM;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import oOOO0O0O.OoooOo0.C0778OooO0oO;
import oOOO0O0O.OoooOo0.C0782OooOO0o;
import oOOO0O0O.OoooOo0.C0784OooOOO0;
import oOOO0O0O.o000000.C1073OooOOo;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.OooOOo0  reason: case insensitive filesystem */
public final class C3015OooOOo0 extends OooOo00 {
    /* access modifiers changed from: private */
    public static final Object Unset = new Object();
    private C0782OooOO0o dependencies = C0784OooOOO0.HISPj7KHQ7();
    private Object result = Unset;
    private int resultHash;
    private int validSnapshotId;
    private int validSnapshotWriteCount;

    public final void HISPj7KHQ7(OooOo00 oooOo00) {
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        C3015OooOOo0 oooOOo0 = (C3015OooOOo0) oooOo00;
        this.dependencies = oooOOo0.dependencies;
        this.result = oooOOo0.result;
        this.resultHash = oooOOo0.resultHash;
    }

    public final Object OooO00o() {
        return this.result;
    }

    public final boolean OooO0O0(SJowARcXwM sJowARcXwM, oOOO0O0O.o000000.SJowARcXwM sJowARcXwM2) {
        boolean z;
        boolean z2;
        synchronized (eyd3OXAZgV.OooOOO()) {
            z = true;
            z2 = (this.validSnapshotId == sJowARcXwM2.R7N8DF4OVS() && this.validSnapshotWriteCount == sJowARcXwM2.OooO00o()) ? false : true;
        }
        if (this.result == Unset || (z2 && this.resultHash != OooO0OO(sJowARcXwM, sJowARcXwM2))) {
            z = false;
        }
        if (z && z2) {
            synchronized (eyd3OXAZgV.OooOOO()) {
                this.validSnapshotId = sJowARcXwM2.R7N8DF4OVS();
                this.validSnapshotWriteCount = sJowARcXwM2.OooO00o();
                Unit unit = Unit.INSTANCE;
            }
        }
        return z;
    }

    /* JADX INFO: finally extract failed */
    public final int OooO0OO(SJowARcXwM sJowARcXwM, oOOO0O0O.o000000.SJowARcXwM sJowARcXwM2) {
        C0782OooOO0o oooOO0o;
        int i;
        int i2;
        oOOO0O0O.o000000.SJowARcXwM sJowARcXwM3 = sJowARcXwM2;
        synchronized (eyd3OXAZgV.OooOOO()) {
            try {
                oooOO0o = this.dependencies;
            } catch (Throwable th) {
                throw th;
            }
        }
        char c = 7;
        if (oooOO0o.BsUTWEAMAI == 0) {
            return 7;
        }
        BsUTWEAMAI Wja3o2vx62 = o0O0O00.Wja3o2vx62();
        int OooO0Oo = Wja3o2vx62.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = Wja3o2vx62.OooO0OO();
            int i3 = 0;
            do {
                ((C3014OooOOo) OooO0OO[i3]).start();
                i3++;
            } while (i3 < OooO0Oo);
        }
        try {
            Object[] objArr = oooOO0o.Wja3o2vx62;
            int[] iArr = oooOO0o.eyd3OXAZgV;
            long[] jArr = oooOO0o.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 7;
                int i5 = 0;
                while (true) {
                    long j = jArr[i5];
                    if ((((~j) << c) & j & -9187201950435737472L) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j & 255) < 128) {
                                int i9 = (i5 << 3) + i8;
                                C1073OooOOo oooOOo = (C1073OooOOo) objArr[i9];
                                if (iArr[i9] == 1) {
                                    OooOo00 OooO00o = oooOOo instanceof SJowARcXwM ? ((SJowARcXwM) oooOOo).OooO00o(sJowARcXwM3) : eyd3OXAZgV.OooOO0o(oooOOo.BsUTWEAMAI(), sJowARcXwM3);
                                    i4 = (((i4 * 31) + System.identityHashCode(OooO00o)) * 31) + OooO00o.DxDJysLV5r();
                                }
                                i2 = 8;
                            } else {
                                i2 = i6;
                            }
                            j >>= i2;
                            i8++;
                            i6 = i2;
                        }
                        if (i7 != i6) {
                            break;
                        }
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    c = 7;
                }
                i = i4;
            } else {
                i = 7;
            }
            Unit unit = Unit.INSTANCE;
            int OooO0Oo2 = Wja3o2vx62.OooO0Oo();
            if (OooO0Oo2 <= 0) {
                return i;
            }
            Object[] OooO0OO2 = Wja3o2vx62.OooO0OO();
            int i10 = 0;
            do {
                ((C3014OooOOo) OooO0OO2[i10]).done();
                i10++;
            } while (i10 < OooO0Oo2);
            return i;
        } catch (Throwable th2) {
            int OooO0Oo3 = Wja3o2vx62.OooO0Oo();
            if (OooO0Oo3 > 0) {
                Object[] OooO0OO3 = Wja3o2vx62.OooO0OO();
                int i11 = 0;
                do {
                    ((C3014OooOOo) OooO0OO3[i11]).done();
                    i11++;
                } while (i11 < OooO0Oo3);
            }
            throw th2;
        }
    }

    public final void OooO0Oo(C0778OooO0oO oooO0oO) {
        this.dependencies = oooO0oO;
    }

    public final void OooO0o(int i) {
        this.resultHash = i;
    }

    public final void OooO0o0(Object obj) {
        this.result = obj;
    }

    public final void OooO0oO(int i) {
        this.validSnapshotId = i;
    }

    public final void OooO0oo(int i) {
        this.validSnapshotWriteCount = i;
    }

    public final C0782OooOO0o OyIbF7L6XB() {
        return this.dependencies;
    }

    public final Object SJowARcXwM() {
        return this.result;
    }

    public final OooOo00 Wja3o2vx62() {
        return new C3015OooOOo0();
    }
}
