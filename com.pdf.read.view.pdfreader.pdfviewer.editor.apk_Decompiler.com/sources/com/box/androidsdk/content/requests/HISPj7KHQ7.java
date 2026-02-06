package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxDownload;
import java.io.FileOutputStream;
import java.io.OutputStream;
import oOOO0O0O.o0O000o0.Wja3o2vx62;

public final class HISPj7KHQ7 extends Wja3o2vx62 {
    public int DxDJysLV5r = 1000;
    public int eyd3OXAZgV = 0;

    public HISPj7KHQ7(BoxRequestDownload boxRequestDownload) {
        super(boxRequestDownload);
    }

    public final OutputStream BsUTWEAMAI(BoxDownload boxDownload) {
        OutputStream outputStream = ((BoxRequestDownload) this.HISPj7KHQ7).mFileOutputStream;
        if (outputStream != null) {
            return outputStream;
        }
        if (!boxDownload.b().exists()) {
            boxDownload.b().createNewFile();
        }
        return new FileOutputStream(boxDownload.b());
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x0135 */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0153 A[SYNTHETIC, Splitter:B:81:0x0153] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.box.androidsdk.content.models.BoxObject Wja3o2vx62(java.lang.Class r23, oOOO0O0O.o0O000o0.BsUTWEAMAI r24) {
        /*
            r22 = this;
            r10 = r22
            r11 = r24
            java.lang.String r6 = r11.eyd3OXAZgV
            java.net.HttpURLConnection r0 = r11.HISPj7KHQ7
            java.lang.String r12 = r0.getContentEncoding()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            boolean r1 = r1.isInterrupted()
            if (r1 != 0) goto L_0x015b
            int r1 = r11.Wja3o2vx62
            r2 = 429(0x1ad, float:6.01E-43)
            if (r1 != r2) goto L_0x0024
            com.box.androidsdk.content.models.BoxObject r0 = r10.DxDJysLV5r(r11)
            com.box.androidsdk.content.models.BoxDownload r0 = (com.box.androidsdk.content.models.BoxDownload) r0
            goto L_0x011b
        L_0x0024:
            com.box.androidsdk.content.requests.BoxRequest r13 = r10.HISPj7KHQ7
            r2 = 202(0xca, float:2.83E-43)
            if (r1 != r2) goto L_0x0078
            int r0 = r10.eyd3OXAZgV     // Catch:{ InterruptedException -> 0x0038 }
            r1 = 2
            if (r0 >= r1) goto L_0x003a
            r1 = 1
            int r0 = r0 + r1
            r10.eyd3OXAZgV = r0     // Catch:{ InterruptedException -> 0x0038 }
            int r0 = oOOO0O0O.o0O000o0.Wja3o2vx62.HISPj7KHQ7(r11, r1)     // Catch:{ InterruptedException -> 0x0038 }
            goto L_0x0054
        L_0x0038:
            r0 = move-exception
            goto L_0x006e
        L_0x003a:
            int r0 = r10.DxDJysLV5r     // Catch:{ InterruptedException -> 0x0038 }
            r1 = 90000(0x15f90, float:1.26117E-40)
            if (r0 >= r1) goto L_0x0064
            double r0 = (double) r0     // Catch:{ InterruptedException -> 0x0038 }
            double r2 = java.lang.Math.random()     // Catch:{ InterruptedException -> 0x0038 }
            java.lang.Double.isNaN(r0)
            java.lang.Double.isNaN(r0)
            java.lang.Double.isNaN(r0)
            r4 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            double r2 = r2 + r4
            double r2 = r2 * r0
            int r0 = (int) r2
        L_0x0054:
            r10.DxDJysLV5r = r0     // Catch:{ InterruptedException -> 0x0038 }
            long r0 = (long) r0     // Catch:{ InterruptedException -> 0x0038 }
            java.lang.Thread.sleep(r0)     // Catch:{ InterruptedException -> 0x0038 }
            com.box.androidsdk.content.requests.BoxRequestDownload r13 = (com.box.androidsdk.content.requests.BoxRequestDownload) r13     // Catch:{ InterruptedException -> 0x0038 }
            com.box.androidsdk.content.models.BoxObject r0 = r13.f()     // Catch:{ InterruptedException -> 0x0038 }
            com.box.androidsdk.content.models.BoxDownload r0 = (com.box.androidsdk.content.models.BoxDownload) r0     // Catch:{ InterruptedException -> 0x0038 }
            goto L_0x011b
        L_0x0064:
            com.box.androidsdk.content.BoxException$MaxAttemptsExceeded r0 = new com.box.androidsdk.content.BoxException$MaxAttemptsExceeded     // Catch:{ InterruptedException -> 0x0038 }
            java.lang.String r1 = "Max wait time exceeded."
            int r2 = r10.eyd3OXAZgV     // Catch:{ InterruptedException -> 0x0038 }
            r0.<init>(r1, r2)     // Catch:{ InterruptedException -> 0x0038 }
            throw r0     // Catch:{ InterruptedException -> 0x0038 }
        L_0x006e:
            com.box.androidsdk.content.BoxException r1 = new com.box.androidsdk.content.BoxException
            java.lang.String r0 = r0.getMessage()
            r1.<init>((java.lang.String) r0, (oOOO0O0O.o0O000o0.BsUTWEAMAI) r11)
            throw r1
        L_0x0078:
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 == r2) goto L_0x0094
            r2 = 206(0xce, float:2.89E-43)
            if (r1 != r2) goto L_0x0081
            goto L_0x0094
        L_0x0081:
            com.box.androidsdk.content.models.BoxDownload r0 = new com.box.androidsdk.content.models.BoxDownload
            r20 = 0
            r21 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r14 = r0
            r14.<init>(r15, r16, r18, r19, r20, r21)
            goto L_0x011b
        L_0x0094:
            java.lang.String r1 = "Content-Length"
            java.lang.String r1 = r0.getHeaderField(r1)
            java.lang.String r2 = "Content-Disposition"
            java.lang.String r3 = r0.getHeaderField(r2)
            long r1 = java.lang.Long.parseLong(r1)     // Catch:{ Exception -> 0x00a6 }
        L_0x00a4:
            r14 = r1
            goto L_0x00a9
        L_0x00a6:
            r1 = -1
            goto L_0x00a4
        L_0x00a9:
            com.box.androidsdk.content.requests.BoxRequestDownload$DownloadRequestHandler$1 r9 = new com.box.androidsdk.content.requests.BoxRequestDownload$DownloadRequestHandler$1
            java.lang.String r1 = "Content-Range"
            java.lang.String r7 = r0.getHeaderField(r1)
            java.lang.String r1 = "Date"
            java.lang.String r8 = r0.getHeaderField(r1)
            java.lang.String r1 = "Expiration"
            java.lang.String r0 = r0.getHeaderField(r1)
            r1 = r9
            r2 = r22
            r4 = r14
            r11 = r9
            r9 = r0
            r1.<init>(r2, r3, r4, r6, r7, r8, r9)
            r1 = r13
            com.box.androidsdk.content.requests.BoxRequestDownload r1 = (com.box.androidsdk.content.requests.BoxRequestDownload) r1
            r1.getClass()
            r2 = 0
            r0 = r13
            com.box.androidsdk.content.requests.BoxRequestDownload r0 = (com.box.androidsdk.content.requests.BoxRequestDownload) r0     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            oOOO0O0O.o0OoOoOo.Wja3o2vx62 r0 = r0.a     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            if (r0 == 0) goto L_0x00f6
            oOOO0O0O.o0O000o.OooOO0 r3 = new oOOO0O0O.o0O000o.OooOO0     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            java.io.OutputStream r0 = r10.BsUTWEAMAI(r11)     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            r4 = r13
            com.box.androidsdk.content.requests.BoxRequestDownload r4 = (com.box.androidsdk.content.requests.BoxRequestDownload) r4     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            oOOO0O0O.o0OoOoOo.Wja3o2vx62 r4 = r4.a     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            r3.<init>(r0, r4, r14)     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            r0 = r13
            com.box.androidsdk.content.requests.BoxRequestDownload r0 = (com.box.androidsdk.content.requests.BoxRequestDownload) r0     // Catch:{ Exception -> 0x00f0 }
            oOOO0O0O.o0OoOoOo.Wja3o2vx62 r0 = r0.a     // Catch:{ Exception -> 0x00f0 }
            r4 = 0
            r0.a(r4, r14)     // Catch:{ Exception -> 0x00f0 }
            r2 = r3
            goto L_0x00fb
        L_0x00ee:
            r0 = move-exception
            goto L_0x0142
        L_0x00f0:
            r0 = move-exception
            goto L_0x011f
        L_0x00f2:
            r0 = move-exception
            goto L_0x011c
        L_0x00f4:
            r0 = move-exception
            goto L_0x011e
        L_0x00f6:
            java.io.OutputStream r0 = r10.BsUTWEAMAI(r11)     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            r2 = r0
        L_0x00fb:
            java.io.InputStream r0 = r24.eyd3OXAZgV()     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            com.box.androidsdk.content.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r2)     // Catch:{ Exception -> 0x00f4, all -> 0x00f2 }
            java.io.InputStream r0 = r24.eyd3OXAZgV()     // Catch:{ IOException -> 0x010a }
            r0.close()     // Catch:{ IOException -> 0x010a }
            goto L_0x010d
        L_0x010a:
            oOOO0O0O.o0O000o.C3585OooO0oO.DxDJysLV5r()
        L_0x010d:
            java.io.OutputStream r0 = r1.m()
            if (r0 != 0) goto L_0x011a
            r2.close()     // Catch:{ IOException -> 0x0117 }
            goto L_0x011a
        L_0x0117:
            oOOO0O0O.o0O000o.C3585OooO0oO.DxDJysLV5r()
        L_0x011a:
            r0 = r11
        L_0x011b:
            return r0
        L_0x011c:
            r3 = r2
            goto L_0x0142
        L_0x011e:
            r3 = r2
        L_0x011f:
            com.box.androidsdk.content.requests.BoxRequestDownload r13 = (com.box.androidsdk.content.requests.BoxRequestDownload) r13     // Catch:{ all -> 0x00ee }
            java.net.Socket r2 = r13.l()     // Catch:{ all -> 0x00ee }
            if (r2 == 0) goto L_0x0138
            if (r12 == 0) goto L_0x0138
            java.lang.String r4 = "gzip"
            boolean r4 = r12.equalsIgnoreCase(r4)     // Catch:{ all -> 0x00ee }
            if (r4 == 0) goto L_0x0138
            r2.close()     // Catch:{ Exception -> 0x0135 }
            goto L_0x0138
        L_0x0135:
            oOOO0O0O.o0O000o.C3585OooO0oO.DxDJysLV5r()     // Catch:{ all -> 0x00ee }
        L_0x0138:
            com.box.androidsdk.content.BoxException r2 = new com.box.androidsdk.content.BoxException     // Catch:{ all -> 0x00ee }
            java.lang.String r4 = r0.getMessage()     // Catch:{ all -> 0x00ee }
            r2.<init>((java.lang.String) r4, (java.lang.Throwable) r0)     // Catch:{ all -> 0x00ee }
            throw r2     // Catch:{ all -> 0x00ee }
        L_0x0142:
            java.io.InputStream r2 = r24.eyd3OXAZgV()     // Catch:{ IOException -> 0x014a }
            r2.close()     // Catch:{ IOException -> 0x014a }
            goto L_0x014d
        L_0x014a:
            oOOO0O0O.o0O000o.C3585OooO0oO.DxDJysLV5r()
        L_0x014d:
            java.io.OutputStream r1 = r1.m()
            if (r1 != 0) goto L_0x015a
            r3.close()     // Catch:{ IOException -> 0x0157 }
            goto L_0x015a
        L_0x0157:
            oOOO0O0O.o0O000o.C3585OooO0oO.DxDJysLV5r()
        L_0x015a:
            throw r0
        L_0x015b:
            r0.disconnect()     // Catch:{ Exception -> 0x015f }
            goto L_0x0162
        L_0x015f:
            oOOO0O0O.o0O000o.C3585OooO0oO.DxDJysLV5r()
        L_0x0162:
            com.box.androidsdk.content.BoxException r0 = new com.box.androidsdk.content.BoxException
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            java.lang.String r2 = "Thread interrupted request cancelled "
            r0.<init>((java.lang.String) r2, (java.lang.Throwable) r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.requests.HISPj7KHQ7.Wja3o2vx62(java.lang.Class, oOOO0O0O.o0O000o0.BsUTWEAMAI):com.box.androidsdk.content.models.BoxObject");
    }
}
