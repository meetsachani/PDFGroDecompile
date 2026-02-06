package oOOO0O0O.o000000;

import androidx.compose.runtime.AtomicInt;

/* renamed from: oOOO0O0O.o000000.OooOOoo  reason: case insensitive filesystem */
public abstract class C1075OooOOoo implements C1073OooOOo {
    private final AtomicInt readerKind = new AtomicInt(0);

    public final void OyIbF7L6XB(int i) {
        int i2;
        do {
            i2 = this.readerKind.get();
            if ((i2 & i) == 0) {
            } else {
                return;
            }
        } while (!this.readerKind.compareAndSet(i2, i2 | i));
    }

    public final boolean eyd3OXAZgV(int i) {
        return (i & this.readerKind.get()) != 0;
    }
}
