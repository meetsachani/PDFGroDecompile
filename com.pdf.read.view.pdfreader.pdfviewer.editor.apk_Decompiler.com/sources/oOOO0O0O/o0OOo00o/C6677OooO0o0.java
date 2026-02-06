package oOOO0O0O.o0ooO00o;

import com.itextpdf.text.io.MapFailedException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

/* renamed from: oOOO0O0O.o0ooO00o.OooO0o0  reason: case insensitive filesystem */
public final class C6677OooO0o0 {
    private boolean exclusivelyLockFile = false;
    private boolean forceRead = false;
    private boolean usePlainRandomAccess = false;

    public final void DxDJysLV5r() {
        this.usePlainRandomAccess = false;
    }

    public final C6675OooO0Oo HISPj7KHQ7(RandomAccessFile randomAccessFile) {
        if (this.usePlainRandomAccess) {
            return new C6674OooO0OO(randomAccessFile);
        }
        if (randomAccessFile.length() <= 0) {
            return new C6674OooO0OO(randomAccessFile);
        }
        try {
            FileChannel channel = randomAccessFile.getChannel();
            return channel.size() <= 67108864 ? new C6669BsUTWEAMAI(new C6670DxDJysLV5r(channel)) : new C6669BsUTWEAMAI(new C6673OooO0O0(channel));
        } catch (MapFailedException unused) {
            return new C6674OooO0OO(randomAccessFile);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:36|37|38|(2:39|(1:100)(2:50|51))|41|42|43|45|46|47) */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:49|52|53|54|55) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00ac */
    /* JADX WARNING: Missing exception handler attribute for start block: B:54:0x00b9 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0ooO00o.C6675OooO0Oo Wja3o2vx62(java.lang.String r7) {
        /*
            r6 = this;
            java.io.File r0 = new java.io.File
            r0.<init>(r7)
            boolean r1 = r0.canRead()
            r2 = 0
            r3 = 1
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r1 != 0) goto L_0x00be
            java.lang.String r0 = "file:/"
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto L_0x0084
            java.lang.String r0 = "http://"
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto L_0x0084
            java.lang.String r0 = "https://"
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto L_0x0084
            java.lang.String r0 = "jar:"
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto L_0x0084
            java.lang.String r0 = "wsjar:"
            boolean r1 = r7.startsWith(r0)
            if (r1 != 0) goto L_0x0084
            boolean r0 = r7.startsWith(r0)
            if (r0 != 0) goto L_0x0084
            java.lang.String r0 = "vfszip:"
            boolean r0 = r7.startsWith(r0)
            if (r0 == 0) goto L_0x0046
            goto L_0x0084
        L_0x0046:
            r0 = 0
            java.io.InputStream r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.o00oO0O(r0, r7)
            if (r0 == 0) goto L_0x0074
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r7 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7     // Catch:{ all -> 0x006a }
            byte[] r1 = new byte[r4]     // Catch:{ all -> 0x006a }
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x006a }
            r4.<init>()     // Catch:{ all -> 0x006a }
        L_0x0056:
            int r5 = r0.read(r1)     // Catch:{ all -> 0x006a }
            if (r5 >= r3) goto L_0x006c
            r4.close()     // Catch:{ all -> 0x006a }
            byte[] r1 = r4.toByteArray()     // Catch:{ all -> 0x006a }
            r7.<init>(r1)     // Catch:{ all -> 0x006a }
            r0.close()     // Catch:{ IOException -> 0x0069 }
        L_0x0069:
            return r7
        L_0x006a:
            r7 = move-exception
            goto L_0x0070
        L_0x006c:
            r4.write(r1, r2, r5)     // Catch:{ all -> 0x006a }
            goto L_0x0056
        L_0x0070:
            r0.close()     // Catch:{ IOException -> 0x0073 }
        L_0x0073:
            throw r7
        L_0x0074:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "1.not.found.as.file.or.resource"
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r7 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r1, r7)
            r0.<init>(r7)
            throw r0
        L_0x0084:
            java.net.URL r0 = new java.net.URL
            r0.<init>(r7)
            java.io.InputStream r7 = r0.openStream()
            byte[] r0 = new byte[r4]     // Catch:{ all -> 0x00b0 }
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x00b0 }
            r1.<init>()     // Catch:{ all -> 0x00b0 }
        L_0x0094:
            int r4 = r7.read(r0)     // Catch:{ all -> 0x00b0 }
            if (r4 >= r3) goto L_0x00b2
            r1.close()     // Catch:{ all -> 0x00b0 }
            byte[] r0 = r1.toByteArray()     // Catch:{ all -> 0x00b0 }
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r1 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7     // Catch:{ all -> 0x00b0 }
            r1.<init>(r0)     // Catch:{ all -> 0x00b0 }
            r7.close()     // Catch:{ IOException -> 0x00ac }
            goto L_0x00ac
        L_0x00aa:
            r0 = move-exception
            goto L_0x00ba
        L_0x00ac:
            r7.close()     // Catch:{ IOException -> 0x00af }
        L_0x00af:
            return r1
        L_0x00b0:
            r0 = move-exception
            goto L_0x00b6
        L_0x00b2:
            r1.write(r0, r2, r4)     // Catch:{ all -> 0x00b0 }
            goto L_0x0094
        L_0x00b6:
            r7.close()     // Catch:{ IOException -> 0x00b9 }
        L_0x00b9:
            throw r0     // Catch:{ all -> 0x00aa }
        L_0x00ba:
            r7.close()     // Catch:{ IOException -> 0x00bd }
        L_0x00bd:
            throw r0
        L_0x00be:
            boolean r1 = r6.forceRead
            if (r1 == 0) goto L_0x00ee
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r7)
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r7 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7     // Catch:{ all -> 0x00e4 }
            byte[] r1 = new byte[r4]     // Catch:{ all -> 0x00e4 }
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x00e4 }
            r4.<init>()     // Catch:{ all -> 0x00e4 }
        L_0x00d0:
            int r5 = r0.read(r1)     // Catch:{ all -> 0x00e4 }
            if (r5 >= r3) goto L_0x00e6
            r4.close()     // Catch:{ all -> 0x00e4 }
            byte[] r1 = r4.toByteArray()     // Catch:{ all -> 0x00e4 }
            r7.<init>(r1)     // Catch:{ all -> 0x00e4 }
            r0.close()     // Catch:{ IOException -> 0x00e3 }
        L_0x00e3:
            return r7
        L_0x00e4:
            r7 = move-exception
            goto L_0x00ea
        L_0x00e6:
            r4.write(r1, r2, r5)     // Catch:{ all -> 0x00e4 }
            goto L_0x00d0
        L_0x00ea:
            r0.close()     // Catch:{ IOException -> 0x00ed }
        L_0x00ed:
            throw r7
        L_0x00ee:
            boolean r7 = r6.exclusivelyLockFile
            if (r7 == 0) goto L_0x00f5
            java.lang.String r7 = "rw"
            goto L_0x00f7
        L_0x00f5:
            java.lang.String r7 = "r"
        L_0x00f7:
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile
            r1.<init>(r0, r7)
            boolean r7 = r6.exclusivelyLockFile
            if (r7 == 0) goto L_0x0107
            java.nio.channels.FileChannel r7 = r1.getChannel()
            r7.lock()
        L_0x0107:
            oOOO0O0O.o0ooO00o.OooO0Oo r7 = r6.HISPj7KHQ7(r1)     // Catch:{ IOException -> 0x0111, RuntimeException -> 0x010c }
            return r7
        L_0x010c:
            r7 = move-exception
            r1.close()     // Catch:{ IOException -> 0x0110 }
        L_0x0110:
            throw r7
        L_0x0111:
            r7 = move-exception
            r1.close()     // Catch:{ IOException -> 0x0115 }
        L_0x0115:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO00o.C6677OooO0o0.Wja3o2vx62(java.lang.String):oOOO0O0O.o0ooO00o.OooO0Oo");
    }

    public final void eyd3OXAZgV(boolean z) {
        this.forceRead = z;
    }
}
