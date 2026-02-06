package oOOO0O0O.o0ooO00o;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.security.AccessController;

/* renamed from: oOOO0O0O.o0ooO00o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6685eyd3OXAZgV implements C6675OooO0Oo {
    private final ByteBuffer byteBuffer;

    public C6685eyd3OXAZgV(MappedByteBuffer mappedByteBuffer) {
        this.byteBuffer = mappedByteBuffer;
    }

    public final int HISPj7KHQ7(long j, byte[] bArr, int i, int i2) {
        if (j > 2147483647L) {
            throw new IllegalArgumentException("Position must be less than Integer.MAX_VALUE");
        } else if (j >= ((long) this.byteBuffer.limit())) {
            return -1;
        } else {
            this.byteBuffer.position((int) j);
            int min = Math.min(i2, this.byteBuffer.remaining());
            this.byteBuffer.get(bArr, i, min);
            return min;
        }
    }

    public final int Wja3o2vx62(long j) {
        if (j <= 2147483647L) {
            try {
                if (j >= ((long) this.byteBuffer.limit())) {
                    return -1;
                }
                return this.byteBuffer.get((int) j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            } catch (BufferUnderflowException unused) {
                return -1;
            }
        } else {
            throw new IllegalArgumentException("Position must be less than Integer.MAX_VALUE");
        }
    }

    public final void close() {
        ByteBuffer byteBuffer2 = this.byteBuffer;
        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
            ((Boolean) AccessController.doPrivileged(new C6683Wja3o2vx62(byteBuffer2, 0))).booleanValue();
        }
    }

    public final long length() {
        return (long) this.byteBuffer.limit();
    }
}
