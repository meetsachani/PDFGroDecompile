package oOOO0O0O.o000ooO;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: oOOO0O0O.o000ooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1798HISPj7KHQ7 extends MediaDataSource {
    public final /* synthetic */ C1801R7N8DF4OVS o0000OO;
    public long o0000OO0;

    public C1798HISPj7KHQ7(C1801R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO = r7n8df4ovs;
    }

    public final void close() {
    }

    public final long getSize() {
        return -1;
    }

    public final int readAt(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j2 = this.o0000OO0;
            int i3 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
            C1801R7N8DF4OVS r7n8df4ovs = this.o0000OO;
            if (i3 != 0) {
                if (j2 >= 0) {
                    if (j >= j2 + ((long) r7n8df4ovs.o0000OO0.available())) {
                        return -1;
                    }
                }
                r7n8df4ovs.seek(j);
                this.o0000OO0 = j;
            }
            if (i2 > r7n8df4ovs.o0000OO0.available()) {
                i2 = r7n8df4ovs.o0000OO0.available();
            }
            int read = r7n8df4ovs.read(bArr, i, i2);
            if (read >= 0) {
                this.o0000OO0 += (long) read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.o0000OO0 = -1;
        return -1;
    }
}
