package oOOO0O0O.o0ooOoO;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.Wja3o2vx62;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.o0ooOoO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3479R7N8DF4OVS extends C3478HISPj7KHQ7 {
    private final Wja3o2vx62 builder;
    private int expectedModCount;
    private int lastIteratedIndex = -1;
    private OyIbF7L6XB trieIterator;

    public C3479R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, int i) {
        super(i, wja3o2vx62.size());
        this.builder = wja3o2vx62;
        this.expectedModCount = wja3o2vx62.BsUTWEAMAI();
        SJowARcXwM();
    }

    public final void SJowARcXwM() {
        Object[] R7N8DF4OVS = this.builder.R7N8DF4OVS();
        if (R7N8DF4OVS == null) {
            this.trieIterator = null;
            return;
        }
        int size = (this.builder.size() - 1) & -32;
        int HISPj7KHQ7 = HISPj7KHQ7();
        if (HISPj7KHQ7 > size) {
            HISPj7KHQ7 = size;
        }
        int cWbN6pumKk = (this.builder.cWbN6pumKk() / 5) + 1;
        OyIbF7L6XB oyIbF7L6XB = this.trieIterator;
        if (oyIbF7L6XB == null) {
            this.trieIterator = new OyIbF7L6XB(R7N8DF4OVS, HISPj7KHQ7, size, cWbN6pumKk);
        } else {
            oyIbF7L6XB.OooO0O0(R7N8DF4OVS, HISPj7KHQ7, size, cWbN6pumKk);
        }
    }

    public final void add(Object obj) {
        cWbN6pumKk();
        this.builder.add(HISPj7KHQ7(), obj);
        BsUTWEAMAI(HISPj7KHQ7() + 1);
        R7N8DF4OVS(this.builder.size());
        this.expectedModCount = this.builder.BsUTWEAMAI();
        this.lastIteratedIndex = -1;
        SJowARcXwM();
    }

    public final void cWbN6pumKk() {
        if (this.expectedModCount != this.builder.BsUTWEAMAI()) {
            throw new ConcurrentModificationException();
        }
    }

    public final Object next() {
        cWbN6pumKk();
        if (hasNext()) {
            this.lastIteratedIndex = HISPj7KHQ7();
            OyIbF7L6XB oyIbF7L6XB = this.trieIterator;
            if (oyIbF7L6XB == null) {
                Object[] SJowARcXwM = this.builder.SJowARcXwM();
                int HISPj7KHQ7 = HISPj7KHQ7();
                BsUTWEAMAI(HISPj7KHQ7 + 1);
                return SJowARcXwM[HISPj7KHQ7];
            } else if (oyIbF7L6XB.hasNext()) {
                BsUTWEAMAI(HISPj7KHQ7() + 1);
                return oyIbF7L6XB.next();
            } else {
                Object[] SJowARcXwM2 = this.builder.SJowARcXwM();
                int HISPj7KHQ72 = HISPj7KHQ7();
                BsUTWEAMAI(HISPj7KHQ72 + 1);
                return SJowARcXwM2[HISPj7KHQ72 - oyIbF7L6XB.DxDJysLV5r()];
            }
        } else {
            throw new NoSuchElementException();
        }
    }

    public final Object previous() {
        cWbN6pumKk();
        if (hasPrevious()) {
            this.lastIteratedIndex = HISPj7KHQ7() - 1;
            OyIbF7L6XB oyIbF7L6XB = this.trieIterator;
            if (oyIbF7L6XB == null) {
                Object[] SJowARcXwM = this.builder.SJowARcXwM();
                BsUTWEAMAI(HISPj7KHQ7() - 1);
                return SJowARcXwM[HISPj7KHQ7()];
            } else if (HISPj7KHQ7() > oyIbF7L6XB.DxDJysLV5r()) {
                Object[] SJowARcXwM2 = this.builder.SJowARcXwM();
                BsUTWEAMAI(HISPj7KHQ7() - 1);
                return SJowARcXwM2[HISPj7KHQ7() - oyIbF7L6XB.DxDJysLV5r()];
            } else {
                BsUTWEAMAI(HISPj7KHQ7() - 1);
                return oyIbF7L6XB.previous();
            }
        } else {
            throw new NoSuchElementException();
        }
    }

    public final void remove() {
        cWbN6pumKk();
        int i = this.lastIteratedIndex;
        if (i != -1) {
            this.builder.remove(i);
            if (this.lastIteratedIndex < HISPj7KHQ7()) {
                BsUTWEAMAI(this.lastIteratedIndex);
            }
            R7N8DF4OVS(this.builder.size());
            this.expectedModCount = this.builder.BsUTWEAMAI();
            this.lastIteratedIndex = -1;
            SJowARcXwM();
            return;
        }
        throw new IllegalStateException();
    }

    public final void set(Object obj) {
        cWbN6pumKk();
        int i = this.lastIteratedIndex;
        if (i != -1) {
            this.builder.set(i, obj);
            this.expectedModCount = this.builder.BsUTWEAMAI();
            SJowARcXwM();
            return;
        }
        throw new IllegalStateException();
    }
}
