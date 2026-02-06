package oOOO0O0O.oO00OoOo;

import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00OoOo.OooO00o  reason: case insensitive filesystem */
public final class C7366OooO00o implements Iterator {
    private long currentEnd = 0;
    private long currentNumber = 0;
    private int currentRange = 0;
    private final long[] end;
    private long maxValue = 0;
    private final long[] start;

    public C7366OooO00o(C9557HISPj7KHQ7 hISPj7KHQ7) {
        int size = hISPj7KHQ7.size() / 2;
        this.start = new long[size];
        this.end = new long[size];
        Iterator it2 = hISPj7KHQ7.iterator();
        int i = 0;
        while (it2.hasNext()) {
            C9574Wja3o2vx62 wja3o2vx62 = (C9574Wja3o2vx62) it2.next();
            if (wja3o2vx62 instanceof C9571OyIbF7L6XB) {
                long Oooo000 = ((C9571OyIbF7L6XB) wja3o2vx62).Oooo000();
                if (!it2.hasNext()) {
                    break;
                }
                C9574Wja3o2vx62 wja3o2vx622 = (C9574Wja3o2vx62) it2.next();
                if (wja3o2vx622 instanceof C9571OyIbF7L6XB) {
                    long Oooo0002 = ((C9571OyIbF7L6XB) wja3o2vx622).Oooo000();
                    this.start[i] = Oooo000;
                    this.end[i] = Oooo000 + Oooo0002;
                    i++;
                } else {
                    throw new IOException("Xref stream must have integer in /Index array");
                }
            } else {
                throw new IOException("Xref stream must have integer in /Index array");
            }
        }
        this.currentNumber = this.start[0];
        long[] jArr = this.end;
        this.currentEnd = jArr[0];
        this.maxValue = jArr[i - 1];
    }

    /* renamed from: HISPj7KHQ7 */
    public final Long next() {
        long j = this.currentNumber;
        if (j >= this.maxValue) {
            throw new NoSuchElementException();
        } else if (j < this.currentEnd) {
            this.currentNumber = 1 + j;
            return Long.valueOf(j);
        } else {
            long[] jArr = this.start;
            int i = this.currentRange + 1;
            this.currentRange = i;
            long j2 = jArr[i];
            this.currentNumber = j2;
            this.currentEnd = this.end[i];
            this.currentNumber = 1 + j2;
            return Long.valueOf(j2);
        }
    }

    public final boolean hasNext() {
        return this.currentNumber < this.maxValue;
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
