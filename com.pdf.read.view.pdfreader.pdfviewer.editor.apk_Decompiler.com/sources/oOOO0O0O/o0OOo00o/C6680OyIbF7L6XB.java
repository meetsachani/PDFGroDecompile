package oOOO0O0O.o0ooO00o;

import com.itextpdf.text.io.MapFailedException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO00o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C6680OyIbF7L6XB implements C6675OooO0Oo {
    private final FileChannel channel;
    private final long length;
    private final long offset;
    private C6685eyd3OXAZgV source;

    public C6680OyIbF7L6XB(FileChannel fileChannel, long j, long j2) {
        if (j < 0) {
            throw new IllegalArgumentException(j + " is negative");
        } else if (j2 > 0) {
            this.channel = fileChannel;
            this.offset = j;
            this.length = j2;
            this.source = null;
        } else {
            throw new IllegalArgumentException(j2 + " is zero or negative");
        }
    }

    public final int HISPj7KHQ7(long j, byte[] bArr, int i, int i2) {
        C6685eyd3OXAZgV eyd3oxazgv = this.source;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv.HISPj7KHQ7(j, bArr, i, i2);
        }
        throw new IOException("RandomAccessSource not opened");
    }

    public final int Wja3o2vx62(long j) {
        C6685eyd3OXAZgV eyd3oxazgv = this.source;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv.Wja3o2vx62(j);
        }
        throw new IOException("RandomAccessSource not opened");
    }

    public final void close() {
        C6685eyd3OXAZgV eyd3oxazgv = this.source;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.close();
            this.source = null;
        }
    }

    public final void eyd3OXAZgV() {
        if (this.source == null) {
            if (this.channel.isOpen()) {
                try {
                    this.source = new C6685eyd3OXAZgV(this.channel.map(FileChannel.MapMode.READ_ONLY, this.offset, this.length));
                } catch (IOException e) {
                    if (e.getMessage() == null || e.getMessage().indexOf("Map failed") < 0) {
                        throw e;
                    }
                    throw new MapFailedException(e);
                }
            } else {
                throw new IllegalStateException("Channel is closed");
            }
        }
    }

    public final long length() {
        return this.length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        C0810OooO0o.OooOOo0(C6680OyIbF7L6XB.class, sb, " (");
        sb.append(this.offset);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0o(sb, this.length, ")");
    }
}
