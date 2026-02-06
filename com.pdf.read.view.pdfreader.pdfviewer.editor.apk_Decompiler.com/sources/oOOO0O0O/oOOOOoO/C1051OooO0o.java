package oOOO0O0O.OoooooO;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;

/* renamed from: oOOO0O0O.OoooooO.OooO0o  reason: case insensitive filesystem */
public final class C1051OooO0o implements C1060eyd3OXAZgV {
    private final BsUTWEAMAI intervals = new BsUTWEAMAI(new C1058Wja3o2vx62[16]);
    private C1058Wja3o2vx62 lastInterval;
    private int size;

    public final int DxDJysLV5r() {
        return this.size;
    }

    public final void HISPj7KHQ7(int i) {
        if (i < 0 || i >= this.size) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index ", ", size ");
            OooOO0.append(this.size);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
    }

    public final void Wja3o2vx62(int i, int i2, Function1 function1) {
        HISPj7KHQ7(i);
        HISPj7KHQ7(i2);
        if (i2 >= i) {
            BsUTWEAMAI bsUTWEAMAI = this.intervals;
            int OooO0Oo = bsUTWEAMAI.OooO0Oo() - 1;
            if (OooO0Oo <= 0) {
                C2371HISPj7KHQ7.OooOo00(this.intervals.OooO0OO()[0]);
                throw null;
            }
            C2371HISPj7KHQ7.OooOo00(bsUTWEAMAI.OooO0OO()[OooO0Oo / 2]);
            throw null;
        }
        throw new IllegalArgumentException(("toIndex (" + i2 + ") should be not smaller than fromIndex (" + i + ')').toString());
    }

    public final void eyd3OXAZgV(int i) {
        HISPj7KHQ7(i);
        BsUTWEAMAI bsUTWEAMAI = this.intervals;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo() - 1;
        if (OooO0Oo <= 0) {
            Object obj = bsUTWEAMAI.OooO0OO()[0];
            C2371HISPj7KHQ7.OooOo00(obj);
            C2371HISPj7KHQ7.OooOo00(obj);
            return;
        }
        C2371HISPj7KHQ7.OooOo00(bsUTWEAMAI.OooO0OO()[OooO0Oo / 2]);
        throw null;
    }
}
