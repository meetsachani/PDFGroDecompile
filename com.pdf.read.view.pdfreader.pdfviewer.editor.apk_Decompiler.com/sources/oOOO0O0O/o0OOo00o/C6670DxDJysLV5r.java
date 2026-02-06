package oOOO0O0O.o0ooO00o;

import java.io.IOException;
import java.nio.channels.FileChannel;

/* renamed from: oOOO0O0O.o0ooO00o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6670DxDJysLV5r implements C6675OooO0Oo {
    private final FileChannel channel;
    private final C6680OyIbF7L6XB source;

    public C6670DxDJysLV5r(FileChannel fileChannel) {
        this.channel = fileChannel;
        if (fileChannel.size() != 0) {
            C6680OyIbF7L6XB oyIbF7L6XB = new C6680OyIbF7L6XB(fileChannel, 0, fileChannel.size());
            this.source = oyIbF7L6XB;
            oyIbF7L6XB.eyd3OXAZgV();
            return;
        }
        throw new IOException("File size is 0 bytes");
    }

    public final int HISPj7KHQ7(long j, byte[] bArr, int i, int i2) {
        return this.source.HISPj7KHQ7(j, bArr, i, i2);
    }

    public final int Wja3o2vx62(long j) {
        return this.source.Wja3o2vx62(j);
    }

    public final void close() {
        this.source.close();
        this.channel.close();
    }

    public final long length() {
        return this.source.length();
    }
}
