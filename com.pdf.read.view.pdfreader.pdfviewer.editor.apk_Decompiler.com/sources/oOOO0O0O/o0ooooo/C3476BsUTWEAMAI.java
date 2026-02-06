package oOOO0O0O.o0ooOoO;

import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.o0ooOoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3476BsUTWEAMAI extends C3478HISPj7KHQ7 {
    private final Object[] tail;
    private final OyIbF7L6XB trieIterator;

    public C3476BsUTWEAMAI(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        super(i, i2);
        this.tail = objArr2;
        int i4 = (i2 - 1) & -32;
        this.trieIterator = new OyIbF7L6XB(objArr, i > i4 ? i4 : i, i4, i3);
    }

    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        } else if (this.trieIterator.hasNext()) {
            BsUTWEAMAI(HISPj7KHQ7() + 1);
            return this.trieIterator.next();
        } else {
            Object[] objArr = this.tail;
            int HISPj7KHQ7 = HISPj7KHQ7();
            BsUTWEAMAI(HISPj7KHQ7 + 1);
            return objArr[HISPj7KHQ7 - this.trieIterator.DxDJysLV5r()];
        }
    }

    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        } else if (HISPj7KHQ7() > this.trieIterator.DxDJysLV5r()) {
            Object[] objArr = this.tail;
            BsUTWEAMAI(HISPj7KHQ7() - 1);
            return objArr[HISPj7KHQ7() - this.trieIterator.DxDJysLV5r()];
        } else {
            BsUTWEAMAI(HISPj7KHQ7() - 1);
            return this.trieIterator.previous();
        }
    }
}
