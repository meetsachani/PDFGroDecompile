package oOOO0O0O.oOo00Oo0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.oOo00Oo0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9814Wja3o2vx62 extends C9853o000Oooo {
    private int position;
    private final int size;

    public C9814Wja3o2vx62(int i, int i2) {
        C6887OooO0oo.OooOOOO(i2, i);
        this.size = i;
        this.position = i2;
    }

    public abstract Object HISPj7KHQ7(int i);

    public final boolean hasNext() {
        return this.position < this.size;
    }

    public final boolean hasPrevious() {
        return this.position > 0;
    }

    public final Object next() {
        if (hasNext()) {
            int i = this.position;
            this.position = i + 1;
            return HISPj7KHQ7(i);
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.position;
    }

    public final Object previous() {
        if (hasPrevious()) {
            int i = this.position - 1;
            this.position = i;
            return HISPj7KHQ7(i);
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.position - 1;
    }
}
