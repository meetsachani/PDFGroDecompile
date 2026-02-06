package oOOO0O0O.o00O0OoO;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import oOOO0O0O.o00O000.C1866OooO0Oo;
import oOOO0O0O.o00O000.C1883OooOooO;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00OO.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o00O0OoO.OooO0oo  reason: case insensitive filesystem */
public final class C2178OooO0oo implements C2187OooOOo0 {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final C1866OooO0Oo dataReader;
    private byte[] peekBuffer = new byte[65536];
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final byte[] scratchSpace = new byte[4096];
    private final long streamLength;

    static {
        C1883OooOooO.HISPj7KHQ7("media3.extractor");
    }

    public C2178OooO0oo(R7N8DF4OVS r7n8df4ovs, long j, long j2) {
        this.dataReader = r7n8df4ovs;
        this.position = j;
        this.streamLength = j2;
    }

    public final int BsUTWEAMAI(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (!Thread.interrupted()) {
            int read = this.dataReader.read(bArr, i + i3, i2 - i3);
            if (read != -1) {
                return i3 + read;
            }
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedIOException();
    }

    public final void DxDJysLV5r(int i) {
        int i2 = this.peekBufferPosition + i;
        byte[] bArr = this.peekBuffer;
        if (i2 > bArr.length) {
            this.peekBuffer = Arrays.copyOf(this.peekBuffer, C1919OooOo0o.SJowARcXwM(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final int HISPj7KHQ7(int i, int i2, byte[] bArr) {
        int i3;
        DxDJysLV5r(i2);
        int i4 = this.peekBufferLength;
        int i5 = this.peekBufferPosition;
        int i6 = i4 - i5;
        if (i6 == 0) {
            i3 = BsUTWEAMAI(this.peekBuffer, i5, i2, 0, true);
            if (i3 == -1) {
                return -1;
            }
            this.peekBufferLength += i3;
        } else {
            i3 = Math.min(i2, i6);
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition, bArr, i, i3);
        this.peekBufferPosition += i3;
        return i3;
    }

    public final void R7N8DF4OVS(int i) {
        int i2 = this.peekBufferLength - i;
        this.peekBufferLength = i2;
        this.peekBufferPosition = 0;
        byte[] bArr = this.peekBuffer;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[(65536 + i2)] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.peekBuffer = bArr2;
    }

    public final boolean advancePeekPosition(int i, boolean z) {
        DxDJysLV5r(i);
        int i2 = this.peekBufferLength - this.peekBufferPosition;
        while (i2 < i) {
            i2 = BsUTWEAMAI(this.peekBuffer, this.peekBufferPosition, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.peekBufferLength = this.peekBufferPosition + i2;
        }
        this.peekBufferPosition += i;
        return true;
    }

    public final long getLength() {
        return this.streamLength;
    }

    public final long getPeekPosition() {
        return this.position + ((long) this.peekBufferPosition);
    }

    public final long getPosition() {
        return this.position;
    }

    public final boolean peekFully(byte[] bArr, int i, int i2, boolean z) {
        if (!advancePeekPosition(i2, z)) {
            return false;
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - i2, bArr, i, i2);
        return true;
    }

    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.peekBufferLength;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.peekBuffer, 0, bArr, i, min);
            R7N8DF4OVS(min);
            i4 = min;
        }
        if (i4 == 0) {
            i4 = BsUTWEAMAI(bArr, i, i2, 0, true);
        }
        if (i4 != -1) {
            this.position += (long) i4;
        }
        return i4;
    }

    public final void readFully(byte[] bArr, int i, int i2) {
        readFully(bArr, i, i2, false);
    }

    public final void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    public final int skip(int i) {
        int min = Math.min(this.peekBufferLength, i);
        R7N8DF4OVS(min);
        if (min == 0) {
            byte[] bArr = this.scratchSpace;
            min = BsUTWEAMAI(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        if (min != -1) {
            this.position += (long) min;
        }
        return min;
    }

    public final void skipFully(int i) {
        int min = Math.min(this.peekBufferLength, i);
        R7N8DF4OVS(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            i2 = BsUTWEAMAI(this.scratchSpace, -i2, Math.min(i, this.scratchSpace.length + i2), i2, false);
        }
        if (i2 != -1) {
            this.position += (long) i2;
        }
    }

    public final boolean readFully(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        int i4 = this.peekBufferLength;
        if (i4 == 0) {
            i3 = 0;
        } else {
            i3 = Math.min(i4, i2);
            System.arraycopy(this.peekBuffer, 0, bArr, i, i3);
            R7N8DF4OVS(i3);
        }
        int i5 = i3;
        while (i5 < i2 && i5 != -1) {
            i5 = BsUTWEAMAI(bArr, i, i2, i5, z);
        }
        if (i5 != -1) {
            this.position += (long) i5;
        }
        if (i5 != -1) {
            return true;
        }
        return false;
    }

    public final void peekFully(byte[] bArr, int i, int i2) {
        peekFully(bArr, i, i2, false);
    }

    public final void advancePeekPosition(int i) {
        advancePeekPosition(i, false);
    }
}
