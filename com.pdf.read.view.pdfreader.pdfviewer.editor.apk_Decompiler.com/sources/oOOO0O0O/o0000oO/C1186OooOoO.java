package oOOO0O0O.o0000OO;

import androidx.compose.ui.layout.SJowARcXwM;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o0000OO.OooOoO  reason: case insensitive filesystem */
public abstract class C1186OooOoO {
    private int height;
    /* access modifiers changed from: private */
    public long measuredSize = C9591OooOO0o.eyd3OXAZgV(0, 0);
    private long measurementConstraints = SJowARcXwM.DefaultConstraints;
    private int width;

    public abstract int OooO00o(HISPj7KHQ7 hISPj7KHQ7);

    public final long OooO0OO() {
        int i = this.width;
        long j = this.measuredSize;
        return Wja3o2vx62.HISPj7KHQ7((i - ((int) (j >> 32))) / 2, (this.height - ((int) (j & 4294967295L))) / 2);
    }

    public final int OooO0oO() {
        return this.height;
    }

    public int OooO0oo() {
        return (int) (this.measuredSize & 4294967295L);
    }

    public final long OooOO0O() {
        return this.measuredSize;
    }

    public int OooOO0o() {
        return (int) (this.measuredSize >> 32);
    }

    public final long OooOOO() {
        return this.measurementConstraints;
    }

    public final int OooOoOO() {
        return this.width;
    }

    public abstract void Oooo00O(long j, float f, Function1 function1);

    public final void Oooo0OO() {
        this.width = C6676OooO0o.OoooO00((int) (this.measuredSize >> 32), C1483HISPj7KHQ7.OooO0O0(this.measurementConstraints), C1483HISPj7KHQ7.OyIbF7L6XB(this.measurementConstraints));
        this.height = C6676OooO0o.OoooO00((int) (this.measuredSize & 4294967295L), C1483HISPj7KHQ7.OooO00o(this.measurementConstraints), C1483HISPj7KHQ7.SJowARcXwM(this.measurementConstraints));
    }

    public final void OoooO0O(long j) {
        if (!C1488OyIbF7L6XB.Wja3o2vx62(this.measuredSize, j)) {
            this.measuredSize = j;
            Oooo0OO();
        }
    }

    public final void OoooOO0(long j) {
        if (!C1483HISPj7KHQ7.eyd3OXAZgV(this.measurementConstraints, j)) {
            this.measurementConstraints = j;
            Oooo0OO();
        }
    }
}
