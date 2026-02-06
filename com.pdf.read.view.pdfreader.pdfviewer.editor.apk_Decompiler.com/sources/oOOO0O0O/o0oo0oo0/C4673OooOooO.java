package oOOO0O0O.o0Oo0Oo0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooOooO  reason: case insensitive filesystem */
public final class C4673OooOooO extends SJowARcXwM {
    @Nullable
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    @Nullable
    private InputStream inputStream;
    private boolean opened;
    private final String packageName;
    private final Resources resources;
    @Nullable
    private Uri uri;

    public C4673OooOooO(Context context) {
        super(false);
        this.resources = context.getResources();
        this.packageName = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    public final void close() {
        this.uri = null;
        try {
            InputStream inputStream2 = this.inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            this.inputStream = null;
            try {
                AssetFileDescriptor assetFileDescriptor2 = this.assetFileDescriptor;
                if (assetFileDescriptor2 != null) {
                    assetFileDescriptor2.close();
                }
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
            } catch (IOException e) {
                throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e, 2000);
            } catch (Throwable th) {
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
                throw th;
            }
        } catch (IOException e2) {
            throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e2, 2000);
        } catch (Throwable th2) {
            this.inputStream = null;
            try {
                AssetFileDescriptor assetFileDescriptor3 = this.assetFileDescriptor;
                if (assetFileDescriptor3 != null) {
                    assetFileDescriptor3.close();
                }
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
                throw th2;
            } catch (IOException e3) {
                throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e3, 2000);
            } catch (Throwable th3) {
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
                throw th3;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003d, code lost:
        if (r3.matches("\\d+") != false) goto L_0x0096;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x014f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long eyd3OXAZgV(oOOO0O0O.o0Oo0Oo0.C4658OooO0oO r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            android.net.Uri r2 = r0.HISPj7KHQ7
            r1.uri = r2
            java.lang.String r3 = r2.getScheme()
            java.lang.String r4 = "rawresource"
            boolean r3 = android.text.TextUtils.equals(r4, r3)
            r4 = 1004(0x3ec, float:1.407E-42)
            r5 = 2005(0x7d5, float:2.81E-42)
            r6 = 1
            r7 = 0
            if (r3 != 0) goto L_0x0096
            java.lang.String r3 = r2.getScheme()
            java.lang.String r8 = "android.resource"
            boolean r3 = android.text.TextUtils.equals(r8, r3)
            if (r3 == 0) goto L_0x0040
            java.util.List r3 = r2.getPathSegments()
            int r3 = r3.size()
            if (r3 != r6) goto L_0x0040
            java.lang.String r3 = r2.getLastPathSegment()
            r3.getClass()
            java.lang.String r9 = "\\d+"
            boolean r3 = r3.matches(r9)
            if (r3 == 0) goto L_0x0040
            goto L_0x0096
        L_0x0040:
            java.lang.String r3 = r2.getScheme()
            boolean r3 = android.text.TextUtils.equals(r8, r3)
            if (r3 == 0) goto L_0x008e
            java.lang.String r3 = r2.getPath()
            r3.getClass()
            java.lang.String r4 = "/"
            boolean r4 = r3.startsWith(r4)
            if (r4 == 0) goto L_0x005d
            java.lang.String r3 = r3.substring(r6)
        L_0x005d:
            java.lang.String r4 = r2.getHost()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            boolean r9 = android.text.TextUtils.isEmpty(r4)
            if (r9 == 0) goto L_0x006f
            java.lang.String r4 = ""
            goto L_0x0075
        L_0x006f:
            java.lang.String r9 = ":"
            java.lang.String r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r4, r9)
        L_0x0075:
            java.lang.String r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r8, r4, r3)
            android.content.res.Resources r4 = r1.resources
            java.lang.String r8 = "raw"
            java.lang.String r9 = r1.packageName
            int r3 = r4.getIdentifier(r3, r8, r9)
            if (r3 == 0) goto L_0x0086
            goto L_0x00a1
        L_0x0086:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r0 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
            java.lang.String r2 = "Resource not found."
            r0.<init>(r2, r7, r5)
            throw r0
        L_0x008e:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r0 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
            java.lang.String r2 = "URI must either use scheme rawresource or android.resource"
            r0.<init>(r2, r7, r4)
            throw r0
        L_0x0096:
            java.lang.String r3 = r2.getLastPathSegment()     // Catch:{ NumberFormatException -> 0x016c }
            r3.getClass()     // Catch:{ NumberFormatException -> 0x016c }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x016c }
        L_0x00a1:
            r17.R7N8DF4OVS()
            android.content.res.Resources r4 = r1.resources     // Catch:{ NotFoundException -> 0x0164 }
            android.content.res.AssetFileDescriptor r3 = r4.openRawResourceFd(r3)     // Catch:{ NotFoundException -> 0x0164 }
            r1.assetFileDescriptor = r3
            r4 = 2000(0x7d0, float:2.803E-42)
            if (r3 == 0) goto L_0x014f
            long r8 = r3.getLength()
            java.io.FileInputStream r2 = new java.io.FileInputStream
            java.io.FileDescriptor r5 = r3.getFileDescriptor()
            r2.<init>(r5)
            r1.inputStream = r2
            r10 = -1
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r12 = 2008(0x7d8, float:2.814E-42)
            long r13 = r0.R7N8DF4OVS
            if (r5 == 0) goto L_0x00da
            int r15 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r15 > 0) goto L_0x00ce
            goto L_0x00da
        L_0x00ce:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r0 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            r0.<init>(r7, r7, r12)     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            throw r0     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
        L_0x00d4:
            r0 = move-exception
            goto L_0x0147
        L_0x00d7:
            r0 = move-exception
            goto L_0x014e
        L_0x00da:
            long r15 = r3.getStartOffset()     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            long r6 = r15 + r13
            long r6 = r2.skip(r6)     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            long r6 = r6 - r15
            int r13 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r13 != 0) goto L_0x0140
            r13 = 0
            if (r5 != 0) goto L_0x0113
            java.nio.channels.FileChannel r2 = r2.getChannel()     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            long r5 = r2.size()     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r5 != 0) goto L_0x00fc
            r1.bytesRemaining = r10     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            goto L_0x011a
        L_0x00fc:
            long r5 = r2.size()     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            long r7 = r2.position()     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            long r5 = r5 - r7
            r1.bytesRemaining = r5     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            int r2 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r2 < 0) goto L_0x010c
            goto L_0x011a
        L_0x010c:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r0 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            r2 = 0
            r0.<init>(r2, r2, r12)     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            throw r0     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
        L_0x0113:
            long r8 = r8 - r6
            r1.bytesRemaining = r8     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            int r2 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r2 < 0) goto L_0x013a
        L_0x011a:
            long r2 = r0.cWbN6pumKk
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 == 0) goto L_0x012e
            long r5 = r1.bytesRemaining
            int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r7 != 0) goto L_0x0128
            r5 = r2
            goto L_0x012c
        L_0x0128:
            long r5 = java.lang.Math.min(r5, r2)
        L_0x012c:
            r1.bytesRemaining = r5
        L_0x012e:
            r5 = 1
            r1.opened = r5
            r17.cWbN6pumKk(r18)
            if (r4 == 0) goto L_0x0137
            goto L_0x0139
        L_0x0137:
            long r2 = r1.bytesRemaining
        L_0x0139:
            return r2
        L_0x013a:
            com.google.android.exoplayer2.upstream.DataSourceException r0 = new com.google.android.exoplayer2.upstream.DataSourceException     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            r0.<init>(r12)     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            throw r0     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
        L_0x0140:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r0 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            r2 = 0
            r0.<init>(r2, r2, r12)     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
            throw r0     // Catch:{ RawResourceDataSource$RawResourceDataSourceException -> 0x00d7, IOException -> 0x00d4 }
        L_0x0147:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r2 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
            r3 = 0
            r2.<init>(r3, r0, r4)
            throw r2
        L_0x014e:
            throw r0
        L_0x014f:
            r3 = r7
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r0 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Resource is compressed: "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r0.<init>(r2, r3, r4)
            throw r0
        L_0x0164:
            r0 = move-exception
            r3 = r7
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r2 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
            r2.<init>(r3, r0, r5)
            throw r2
        L_0x016c:
            r3 = r7
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r0 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
            java.lang.String r2 = "Resource identifier must be an integer."
            r0.<init>(r2, r3, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo0.C4673OooOooO.eyd3OXAZgV(oOOO0O0O.o0Oo0Oo0.OooO0oO):long");
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.bytesRemaining;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, (long) i2);
            } catch (IOException e) {
                throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e, 2000);
            }
        }
        InputStream inputStream2 = this.inputStream;
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
        int read = inputStream2.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.bytesRemaining;
            if (j2 != -1) {
                this.bytesRemaining = j2 - ((long) read);
            }
            DxDJysLV5r(read);
            return read;
        } else if (this.bytesRemaining == -1) {
            return -1;
        } else {
            throw new RawResourceDataSource$RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
    }
}
