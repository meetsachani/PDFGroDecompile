package oOOO0O0O.o0Oo0Oo0;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: oOOO0O0O.o0Oo0Oo0.Oooo00O  reason: case insensitive filesystem */
public final class C4675Oooo00O implements C4656OooO0Oo {
    private long bytesRead;
    private final C4656OooO0Oo dataSource;
    private Uri lastOpenedUri = Uri.EMPTY;
    private Map<String, List<String>> lastResponseHeaders = Collections.emptyMap();

    public C4675Oooo00O(C4656OooO0Oo oooO0Oo) {
        oooO0Oo.getClass();
        this.dataSource = oooO0Oo;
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

    public final void Wja3o2vx62(C4676Oooo00o oooo00o) {
        oooo00o.getClass();
        this.dataSource.Wja3o2vx62(oooo00o);
    }

    public final void close() {
        this.dataSource.close();
    }

    public final long eyd3OXAZgV(C4658OooO0oO oooO0oO) {
        this.lastOpenedUri = oooO0oO.HISPj7KHQ7;
        this.lastResponseHeaders = Collections.emptyMap();
        long eyd3OXAZgV = this.dataSource.eyd3OXAZgV(oooO0oO);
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
