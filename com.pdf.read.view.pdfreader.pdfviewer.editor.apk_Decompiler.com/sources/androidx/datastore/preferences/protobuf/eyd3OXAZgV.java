package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ByteString;
import java.io.OutputStream;
import java.util.ArrayList;

public final class eyd3OXAZgV extends OutputStream {
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private byte[] buffer;
    private int bufferPos;
    private final ArrayList<ByteString> flushedBuffers;
    private int flushedBuffersTotalBytes;
    private final int initialCapacity;

    public eyd3OXAZgV(int i) {
        if (i >= 0) {
            this.initialCapacity = i;
            this.flushedBuffers = new ArrayList<>();
            this.buffer = new byte[i];
            return;
        }
        throw new IllegalArgumentException("Buffer size < 0");
    }

    public final void Wja3o2vx62(int i) {
        this.flushedBuffers.add(new ByteString.LiteralByteString(this.buffer));
        int length = this.flushedBuffersTotalBytes + this.buffer.length;
        this.flushedBuffersTotalBytes = length;
        this.buffer = new byte[Math.max(this.initialCapacity, Math.max(i, length >>> 1))];
        this.bufferPos = 0;
    }

    public final String toString() {
        int i;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i = this.flushedBuffersTotalBytes + this.bufferPos;
        }
        return String.format("<ByteString.Output@%s size=%d>", new Object[]{hexString, Integer.valueOf(i)});
    }

    public final synchronized void write(int i) {
        try {
            if (this.bufferPos == this.buffer.length) {
                Wja3o2vx62(1);
            }
            byte[] bArr = this.buffer;
            int i2 = this.bufferPos;
            this.bufferPos = i2 + 1;
            bArr[i2] = (byte) i;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void write(byte[] bArr, int i, int i2) {
        try {
            byte[] bArr2 = this.buffer;
            int length = bArr2.length;
            int i3 = this.bufferPos;
            if (i2 <= length - i3) {
                System.arraycopy(bArr, i, bArr2, i3, i2);
                this.bufferPos += i2;
            } else {
                int length2 = bArr2.length - i3;
                System.arraycopy(bArr, i, bArr2, i3, length2);
                int i4 = i2 - length2;
                Wja3o2vx62(i4);
                System.arraycopy(bArr, i + length2, this.buffer, 0, i4);
                this.bufferPos = i4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
