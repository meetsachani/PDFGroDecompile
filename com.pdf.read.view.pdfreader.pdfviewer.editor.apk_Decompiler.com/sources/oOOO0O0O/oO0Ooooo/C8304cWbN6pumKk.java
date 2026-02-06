package oOOO0O0O.oO0oOOoO;

import java.util.NoSuchElementException;
import oOOO0O0O.oO0oO0.C8186OooOo0;

/* renamed from: oOOO0O0O.oO0oOOoO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8304cWbN6pumKk extends C8186OooOo0 {
    private final int finalElement;
    private boolean hasNext;
    private int next;
    private final int step;

    public C8304cWbN6pumKk(int i, int i2, int i3) {
        this.step = i3;
        this.finalElement = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.hasNext = z;
        this.next = !z ? i2 : i;
    }

    public final int HISPj7KHQ7() {
        int i = this.next;
        if (i != this.finalElement) {
            this.next = this.step + i;
        } else if (this.hasNext) {
            this.hasNext = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }

    public final boolean hasNext() {
        return this.hasNext;
    }
}
