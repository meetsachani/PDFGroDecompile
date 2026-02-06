package oOOO0O0O.o0O0OO0O;

import java.io.FilterInputStream;

public final class OooO0OO extends FilterInputStream {
    private static final int END_OF_STREAM = -1;
    private static final int UNSET = Integer.MIN_VALUE;
    private int availableBytes = Integer.MIN_VALUE;

    public OooO0OO(BsUTWEAMAI bsUTWEAMAI) {
        super(bsUTWEAMAI);
    }

    public final long Wja3o2vx62(long j) {
        int i = this.availableBytes;
        if (i == 0) {
            return -1;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : (long) i;
    }

    public final int available() {
        int i = this.availableBytes;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    public final void eyd3OXAZgV(long j) {
        int i = this.availableBytes;
        if (i != Integer.MIN_VALUE && j != -1) {
            this.availableBytes = (int) (((long) i) - j);
        }
    }

    public final synchronized void mark(int i) {
        super.mark(i);
        this.availableBytes = i;
    }

    public final int read() {
        if (Wja3o2vx62(1) == -1) {
            return -1;
        }
        int read = super.read();
        eyd3OXAZgV(1);
        return read;
    }

    public final synchronized void reset() {
        super.reset();
        this.availableBytes = Integer.MIN_VALUE;
    }

    public final long skip(long j) {
        long Wja3o2vx62 = Wja3o2vx62(j);
        if (Wja3o2vx62 == -1) {
            return 0;
        }
        long skip = super.skip(Wja3o2vx62);
        eyd3OXAZgV(skip);
        return skip;
    }

    public final int read(byte[] bArr, int i, int i2) {
        int Wja3o2vx62 = (int) Wja3o2vx62((long) i2);
        if (Wja3o2vx62 == -1) {
            return -1;
        }
        int read = super.read(bArr, i, Wja3o2vx62);
        eyd3OXAZgV((long) read);
        return read;
    }
}
