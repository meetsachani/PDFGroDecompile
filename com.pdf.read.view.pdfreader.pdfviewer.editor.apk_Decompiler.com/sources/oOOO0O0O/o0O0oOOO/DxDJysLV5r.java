package oOOO0O0O.o0O0oOOO;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;

public final class DxDJysLV5r implements Closeable {

    /* renamed from: b  reason: collision with root package name */
    private final String f4127b;
    private final long c;
    private final InputStream[] d;
    private final long[] e;

    public DxDJysLV5r(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
        this.f4127b = str;
        this.c = j;
        this.d = inputStreamArr;
        this.e = jArr;
    }

    public final InputStream Wja3o2vx62() {
        return this.d[0];
    }

    public final void close() {
        for (InputStream inputStream : this.d) {
            Charset charset = cWbN6pumKk.HISPj7KHQ7;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception unused) {
                }
            }
        }
    }

    public final long eyd3OXAZgV() {
        return this.e[0];
    }
}
