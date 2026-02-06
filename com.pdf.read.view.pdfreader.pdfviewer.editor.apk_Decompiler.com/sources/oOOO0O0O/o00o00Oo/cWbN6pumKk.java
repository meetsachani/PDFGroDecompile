package oOOO0O0O.o00O00OO;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class cWbN6pumKk extends InputStream {
    private boolean closed = false;
    private final R7N8DF4OVS dataSource;
    private final OyIbF7L6XB dataSpec;
    private boolean opened = false;
    private final byte[] singleByteArray;
    private long totalBytesRead;

    public cWbN6pumKk(C1924OooOO0o oooOO0o, OyIbF7L6XB oyIbF7L6XB) {
        this.dataSource = oooOO0o;
        this.dataSpec = oyIbF7L6XB;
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
        C8253OooO0Oo.OooOOO0(!this.closed);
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
