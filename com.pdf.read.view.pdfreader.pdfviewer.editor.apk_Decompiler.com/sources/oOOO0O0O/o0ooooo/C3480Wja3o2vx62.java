package oOOO0O0O.o0ooOoO;

import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.o0ooOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3480Wja3o2vx62 extends C3478HISPj7KHQ7 {
    private final Object[] buffer;

    public C3480Wja3o2vx62(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.buffer = objArr;
    }

    public final Object next() {
        if (hasNext()) {
            Object[] objArr = this.buffer;
            int HISPj7KHQ7 = HISPj7KHQ7();
            BsUTWEAMAI(HISPj7KHQ7 + 1);
            return objArr[HISPj7KHQ7];
        }
        throw new NoSuchElementException();
    }

    public final Object previous() {
        if (hasPrevious()) {
            Object[] objArr = this.buffer;
            BsUTWEAMAI(HISPj7KHQ7() - 1);
            return objArr[HISPj7KHQ7()];
        }
        throw new NoSuchElementException();
    }
}
