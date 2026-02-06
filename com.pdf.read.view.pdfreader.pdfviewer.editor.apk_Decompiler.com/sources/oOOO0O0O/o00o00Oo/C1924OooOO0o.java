package oOOO0O0O.o00O00OO;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: oOOO0O0O.o00O00OO.OooOO0o  reason: case insensitive filesystem */
public final class C1924OooOO0o implements R7N8DF4OVS {
    private long bytesRead;
    private final R7N8DF4OVS dataSource;
    private Uri lastOpenedUri = Uri.EMPTY;
    private Map<String, List<String>> lastResponseHeaders = Collections.emptyMap();

    public C1924OooOO0o(R7N8DF4OVS r7n8df4ovs) {
        r7n8df4ovs.getClass();
        this.dataSource = r7n8df4ovs;
    }

    public final Uri BsUTWEAMAI() {
        return this.lastOpenedUri;
    }

    public final long DxDJysLV5r() {
        return this.bytesRead;
    }

    public final void R7N8DF4OVS() {
        this.bytesRead = 0;
    }

    public final void Wja3o2vx62(OooOOO0 oooOOO0) {
        oooOOO0.getClass();
        this.dataSource.Wja3o2vx62(oooOOO0);
    }

    public final void close() {
        this.dataSource.close();
    }

    public final long eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB) {
        this.lastOpenedUri = oyIbF7L6XB.HISPj7KHQ7;
        this.lastResponseHeaders = Collections.emptyMap();
        long eyd3OXAZgV = this.dataSource.eyd3OXAZgV(oyIbF7L6XB);
        Uri uri = this.dataSource.getUri();
        uri.getClass();
        this.lastOpenedUri = uri;
        this.lastResponseHeaders = this.dataSource.getResponseHeaders();
        return eyd3OXAZgV;
    }

    public final Map getResponseHeaders() {
        return this.dataSource.getResponseHeaders();
    }

    public final Uri getUri() {
        return this.dataSource.getUri();
    }

    public final int read(byte[] bArr, int i, int i2) {
        int read = this.dataSource.read(bArr, i, i2);
        if (read != -1) {
            this.bytesRead += (long) read;
        }
        return read;
    }
}
