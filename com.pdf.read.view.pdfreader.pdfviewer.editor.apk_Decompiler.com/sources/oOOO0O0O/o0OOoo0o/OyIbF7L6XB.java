package oOOO0O0O.o0OOoo0O;

import java.util.NoSuchElementException;

public final class OyIbF7L6XB {
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private int[] data;
    private int headIndex = 0;
    private int size = 0;
    private int tailIndex = -1;
    private int wrapAroundMask;

    public OyIbF7L6XB() {
        int[] iArr = new int[16];
        this.data = iArr;
        this.wrapAroundMask = iArr.length - 1;
    }

    public final int DxDJysLV5r() {
        int i = this.size;
        if (i != 0) {
            int[] iArr = this.data;
            int i2 = this.headIndex;
            int i3 = iArr[i2];
            this.headIndex = (i2 + 1) & this.wrapAroundMask;
            this.size = i - 1;
            return i3;
        }
        throw new NoSuchElementException();
    }

    public final void HISPj7KHQ7(int i) {
        int i2 = this.size;
        int[] iArr = this.data;
        if (i2 == iArr.length) {
            int length = iArr.length << 1;
            if (length >= 0) {
                int[] iArr2 = new int[length];
                int length2 = iArr.length;
                int i3 = this.headIndex;
                int i4 = length2 - i3;
                System.arraycopy(iArr, i3, iArr2, 0, i4);
                System.arraycopy(this.data, 0, iArr2, i4, i3);
                this.headIndex = 0;
                this.tailIndex = this.size - 1;
                this.data = iArr2;
                this.wrapAroundMask = length - 1;
            } else {
                throw new IllegalStateException();
            }
        }
        int i5 = (this.tailIndex + 1) & this.wrapAroundMask;
        this.tailIndex = i5;
        this.data[i5] = i;
        this.size++;
    }

    public final void Wja3o2vx62() {
        this.headIndex = 0;
        this.tailIndex = -1;
        this.size = 0;
    }

    public final boolean eyd3OXAZgV() {
        return this.size == 0;
    }
}
