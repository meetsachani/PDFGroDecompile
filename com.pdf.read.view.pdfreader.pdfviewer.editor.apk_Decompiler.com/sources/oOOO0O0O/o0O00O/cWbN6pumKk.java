package oOOO0O0O.o0O00O;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4725DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;

public final class cWbN6pumKk {
    private static final HISPj7KHQ7 DEFAULT_SERVICE = new Object();
    private static final String TAG = "ThumbStreamOpener";
    private final Wja3o2vx62 byteArrayPool;
    private final ContentResolver contentResolver;
    private final List<C4734eyd3OXAZgV> parsers;
    private final R7N8DF4OVS query;
    private final HISPj7KHQ7 service = DEFAULT_SERVICE;

    public cWbN6pumKk(List list, R7N8DF4OVS r7n8df4ovs, Wja3o2vx62 wja3o2vx62, ContentResolver contentResolver2) {
        this.query = r7n8df4ovs;
        this.byteArrayPool = wja3o2vx62;
        this.contentResolver = contentResolver2;
        this.parsers = list;
    }

    public final int HISPj7KHQ7(Uri uri) {
        InputStream inputStream = null;
        try {
            InputStream openInputStream = this.contentResolver.openInputStream(uri);
            int HISPj7KHQ7 = C4725DxDJysLV5r.HISPj7KHQ7(this.parsers, openInputStream, this.byteArrayPool);
            if (openInputStream != null) {
                try {
                    openInputStream.close();
                } catch (IOException unused) {
                }
            }
            return HISPj7KHQ7;
        } catch (IOException | NullPointerException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to open uri: " + uri, e);
            }
            if (inputStream == null) {
                return -1;
            }
            try {
                inputStream.close();
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        if (r3 != null) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0044, code lost:
        if (r3 == null) goto L_0x0027;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0035 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.InputStream Wja3o2vx62(android.net.Uri r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            java.lang.String r1 = "Failed to query for thumbnail for Uri: "
            r2 = 0
            oOOO0O0O.o0O00O.R7N8DF4OVS r3 = r7.query     // Catch:{ SecurityException -> 0x002c, all -> 0x0029 }
            android.database.Cursor r3 = r3.HISPj7KHQ7(r8)     // Catch:{ SecurityException -> 0x002c, all -> 0x0029 }
            if (r3 == 0) goto L_0x0022
            boolean r4 = r3.moveToFirst()     // Catch:{ SecurityException -> 0x0020 }
            if (r4 == 0) goto L_0x0022
            r4 = 0
            java.lang.String r0 = r3.getString(r4)     // Catch:{ SecurityException -> 0x0020 }
            r3.close()
            goto L_0x0047
        L_0x001c:
            r8 = move-exception
            r2 = r3
            goto L_0x00a1
        L_0x0020:
            r4 = move-exception
            goto L_0x002e
        L_0x0022:
            if (r3 == 0) goto L_0x0027
        L_0x0024:
            r3.close()
        L_0x0027:
            r0 = r2
            goto L_0x0047
        L_0x0029:
            r8 = move-exception
            goto L_0x00a1
        L_0x002c:
            r4 = move-exception
            r3 = r2
        L_0x002e:
            r5 = 3
            boolean r5 = android.util.Log.isLoggable(r0, r5)     // Catch:{ all -> 0x001c }
            if (r5 == 0) goto L_0x0044
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r5.<init>(r1)     // Catch:{ all -> 0x001c }
            r5.append(r8)     // Catch:{ all -> 0x001c }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x001c }
            android.util.Log.d(r0, r1, r4)     // Catch:{ all -> 0x001c }
        L_0x0044:
            if (r3 == 0) goto L_0x0027
            goto L_0x0024
        L_0x0047:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x004e
            return r2
        L_0x004e:
            oOOO0O0O.o0O00O.HISPj7KHQ7 r1 = r7.service
            r1.getClass()
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            oOOO0O0O.o0O00O.HISPj7KHQ7 r0 = r7.service
            r0.getClass()
            boolean r0 = r1.exists()
            if (r0 == 0) goto L_0x00a0
            oOOO0O0O.o0O00O.HISPj7KHQ7 r0 = r7.service
            r0.getClass()
            long r3 = r1.length()
            r5 = 0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a0
            android.net.Uri r0 = android.net.Uri.fromFile(r1)
            android.content.ContentResolver r1 = r7.contentResolver     // Catch:{ NullPointerException -> 0x007d }
            java.io.InputStream r8 = r1.openInputStream(r0)     // Catch:{ NullPointerException -> 0x007d }
            return r8
        L_0x007d:
            r1 = move-exception
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "NPE opening uri: "
            r3.<init>(r4)
            r3.append(r8)
            java.lang.String r8 = " -> "
            r3.append(r8)
            r3.append(r0)
            java.lang.String r8 = r3.toString()
            r2.<init>(r8)
            java.lang.Throwable r8 = r2.initCause(r1)
            java.io.FileNotFoundException r8 = (java.io.FileNotFoundException) r8
            throw r8
        L_0x00a0:
            return r2
        L_0x00a1:
            if (r2 == 0) goto L_0x00a6
            r2.close()
        L_0x00a6:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00O.cWbN6pumKk.Wja3o2vx62(android.net.Uri):java.io.InputStream");
    }
}
