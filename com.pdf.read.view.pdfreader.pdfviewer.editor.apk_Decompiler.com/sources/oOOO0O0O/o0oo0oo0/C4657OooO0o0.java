package oOOO0O0O.o0Oo0Oo0;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooO0o0  reason: case insensitive filesystem */
public final class C4657OooO0o0 extends InputStream {
    private boolean closed = false;
    private final C4656OooO0Oo dataSource;
    private final C4658OooO0oO dataSpec;
    private boolean opened = false;
    private final byte[] singleByteArray;
    private long totalBytesRead;

    public C4657OooO0o0(C4675Oooo00O oooo00O, C4658OooO0oO oooO0oO) {
        this.dataSource = oooo00O;
        this.dataSpec = oooO0oO;
        this.singleByteArray = new byte[1];
    }

    public final void close() {
        if (!this.closed) {
            this.dataSource.close();
            this.closed = true;
        }
    }

    public final int read() {
        byte[] bArr = this.singleByteArray;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return this.singleByteArray[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final int read(byte[] bArr, int i, int i2) {
        C3607eyd3OXAZgV.OooO0Oo(!this.closed);
        if (!this.opened) {
            this.dataSource.eyd3OXAZgV(this.dataSpec);
            this.opened = true;
        }
        int read = this.dataSource.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        this.totalBytesRead += (long) read;
        return read;
    }
}
