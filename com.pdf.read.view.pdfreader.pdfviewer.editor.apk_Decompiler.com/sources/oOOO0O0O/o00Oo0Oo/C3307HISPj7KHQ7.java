package oOOO0O0O.o00oo0oO;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* renamed from: oOOO0O0O.o00oo0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3307HISPj7KHQ7 implements Closeable {
    private final HttpURLConnection connection;

    public C3307HISPj7KHQ7(HttpURLConnection httpURLConnection) {
        this.connection = httpURLConnection;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0057 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0068 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String DxDJysLV5r() {
        /*
            r4 = this;
            boolean r0 = r4.OyIbF7L6XB()     // Catch:{ IOException -> 0x0063 }
            if (r0 == 0) goto L_0x0008
            r0 = 0
            goto L_0x0062
        L_0x0008:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0063 }
            r0.<init>()     // Catch:{ IOException -> 0x0063 }
            java.lang.String r1 = "Unable to fetch "
            r0.append(r1)     // Catch:{ IOException -> 0x0063 }
            java.net.HttpURLConnection r1 = r4.connection     // Catch:{ IOException -> 0x0063 }
            java.net.URL r1 = r1.getURL()     // Catch:{ IOException -> 0x0063 }
            r0.append(r1)     // Catch:{ IOException -> 0x0063 }
            java.lang.String r1 = ". Failed with "
            r0.append(r1)     // Catch:{ IOException -> 0x0063 }
            java.net.HttpURLConnection r1 = r4.connection     // Catch:{ IOException -> 0x0063 }
            int r1 = r1.getResponseCode()     // Catch:{ IOException -> 0x0063 }
            r0.append(r1)     // Catch:{ IOException -> 0x0063 }
            java.lang.String r1 = "\n"
            r0.append(r1)     // Catch:{ IOException -> 0x0063 }
            java.net.HttpURLConnection r1 = r4.connection     // Catch:{ IOException -> 0x0063 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0063 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0063 }
            java.io.InputStream r1 = r1.getErrorStream()     // Catch:{ IOException -> 0x0063 }
            r3.<init>(r1)     // Catch:{ IOException -> 0x0063 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0063 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0063 }
            r1.<init>()     // Catch:{ IOException -> 0x0063 }
        L_0x0043:
            java.lang.String r3 = r2.readLine()     // Catch:{ all -> 0x0052 }
            if (r3 == 0) goto L_0x0054
            r1.append(r3)     // Catch:{ all -> 0x0052 }
            r3 = 10
            r1.append(r3)     // Catch:{ all -> 0x0052 }
            goto L_0x0043
        L_0x0052:
            r0 = move-exception
            goto L_0x0065
        L_0x0054:
            r2.close()     // Catch:{ Exception -> 0x0057 }
        L_0x0057:
            java.lang.String r1 = r1.toString()     // Catch:{ IOException -> 0x0063 }
            r0.append(r1)     // Catch:{ IOException -> 0x0063 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0063 }
        L_0x0062:
            return r0
        L_0x0063:
            r0 = move-exception
            goto L_0x0069
        L_0x0065:
            r2.close()     // Catch:{ Exception -> 0x0068 }
        L_0x0068:
            throw r0     // Catch:{ IOException -> 0x0063 }
        L_0x0069:
            java.lang.String r1 = "get error failed "
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.DxDJysLV5r(r1, r0)
            java.lang.String r0 = r0.getMessage()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo0oO.C3307HISPj7KHQ7.DxDJysLV5r():java.lang.String");
    }

    public final boolean OyIbF7L6XB() {
        try {
            return this.connection.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    public final InputStream Wja3o2vx62() {
        return this.connection.getInputStream();
    }

    public final void close() {
        this.connection.disconnect();
    }

    public final String eyd3OXAZgV() {
        return this.connection.getContentType();
    }
}
