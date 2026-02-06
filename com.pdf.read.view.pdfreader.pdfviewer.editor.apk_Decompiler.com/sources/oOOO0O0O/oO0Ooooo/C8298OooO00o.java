package oOOO0O0O.oO0oOOoO;

import java.util.NoSuchElementException;
import oOOO0O0O.oO0oO0.C8187OooOo0O;

/* renamed from: oOOO0O0O.oO0oOOoO.OooO00o  reason: case insensitive filesystem */
public final class C8298OooO00o extends C8187OooOo0O {
    private final long finalElement;
    private boolean hasNext;
    private long next;
    private final long step;

    public C8298OooO00o(long j, long j2, long j3) {
        this.step = j3;
        this.finalElement = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.hasNext = z;
        this.next = !z ? j2 : j;
    }

    public final long HISPj7KHQ7() {
        long j = this.next;
        if (j != this.finalElement) {
            this.next = this.step + j;
        } else if (this.hasNext) {
            this.hasNext = false;
        } else {
            throw new NoSuchElementException();
        }
        return j;
    }

    public final boolean hasNext() {
        return this.hasNext;
    }
}
