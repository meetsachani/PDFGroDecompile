package oOOO0O0O.o0O00o0o;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* renamed from: oOOO0O0O.o0O00o0o.Oooo00O  reason: case insensitive filesystem */
public final class C3745Oooo00O extends MediaDataSource {
    public final /* synthetic */ ByteBuffer o0000OO0;

    public C3745Oooo00O(ByteBuffer byteBuffer) {
        this.o0000OO0 = byteBuffer;
    }

    public final void close() {
    }

    public final long getSize() {
        return (long) this.o0000OO0.limit();
    }

    public final int readAt(long j, byte[] bArr, int i, int i2) {
        ByteBuffer byteBuffer = this.o0000OO0;
        if (j >= ((long) byteBuffer.limit())) {
            return -1;
        }
        byteBuffer.position((int) j);
        int min = Math.min(i2, byteBuffer.remaining());
        byteBuffer.get(bArr, i, min);
        return min;
    }
}
