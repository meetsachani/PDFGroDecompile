package oOOO0O0O.o00O00O;

import java.util.NoSuchElementException;

public final class OooOO0O {
    private long[] data;
    private int headIndex;
    private int size;
    private int tailIndex;
    private int wrapAroundMask;

    public OooOO0O() {
        int highestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        this.headIndex = 0;
        this.tailIndex = -1;
        this.size = 0;
        this.data = new long[highestOneBit];
        this.wrapAroundMask = highestOneBit - 1;
    }

    public final long DxDJysLV5r() {
        int i = this.size;
        if (i != 0) {
            long[] jArr = this.data;
            int i2 = this.headIndex;
            long j = jArr[i2];
            this.headIndex = this.wrapAroundMask & (i2 + 1);
            this.size = i - 1;
            return j;
        }
        throw new NoSuchElementException();
    }

    public final void HISPj7KHQ7() {
        this.headIndex = 0;
        this.tailIndex = -1;
        this.size = 0;
    }

    public final long Wja3o2vx62() {
        if (this.size != 0) {
            return this.data[this.headIndex];
        }
        throw new NoSuchElementException();
    }

    public final boolean eyd3OXAZgV() {
        return this.size == 0;
    }
}
