package com.pgl.ssdk;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class k {
    /* JADX WARNING: Can't wrap try/catch for region: R(5:36|37|38|39|65) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x001b */
    /* JADX WARNING: Missing exception handler attribute for start block: B:38:0x0087 */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001b A[LOOP:0: B:12:0x001b->B:67:0x001b, LOOP_START, SYNTHETIC, Splitter:B:12:0x001b] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0097 A[SYNTHETIC, Splitter:B:47:0x0097] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x009c A[SYNTHETIC, Splitter:B:51:0x009c] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00a3 A[SYNTHETIC, Splitter:B:59:0x00a3] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00a8 A[SYNTHETIC, Splitter:B:63:0x00a8] */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.pgl.ssdk.e> a(java.io.File r8) {
        /*
            r0 = 0
            java.lang.String r1 = "X.509"
            java.security.cert.CertificateFactory r1 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch:{ CertificateException -> 0x0008 }
            goto L_0x0009
        L_0x0008:
            r1 = r0
        L_0x0009:
            if (r1 != 0) goto L_0x000c
            return r0
        L_0x000c:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ IOException -> 0x00a0, all -> 0x0093 }
            r3.<init>(r8)     // Catch:{ IOException -> 0x00a0, all -> 0x0093 }
            java.util.zip.ZipInputStream r8 = new java.util.zip.ZipInputStream     // Catch:{ IOException -> 0x00a1, all -> 0x0091 }
            r8.<init>(r3)     // Catch:{ IOException -> 0x00a1, all -> 0x0091 }
        L_0x001b:
            java.util.zip.ZipEntry r0 = r8.getNextEntry()     // Catch:{ IOException -> 0x008f, all -> 0x0049 }
            if (r0 == 0) goto L_0x0084
            java.lang.String r0 = r0.getName()     // Catch:{ IOException -> 0x008f, all -> 0x0049 }
            java.lang.String r4 = "META-INF/"
            boolean r4 = r0.startsWith(r4)     // Catch:{ IOException -> 0x008f, all -> 0x0049 }
            if (r4 == 0) goto L_0x001b
            java.lang.String r4 = ".RSA"
            boolean r4 = r0.endsWith(r4)     // Catch:{ IOException -> 0x008f, all -> 0x0049 }
            if (r4 != 0) goto L_0x004b
            java.lang.String r4 = ".DSA"
            boolean r4 = r0.endsWith(r4)     // Catch:{ IOException -> 0x008f, all -> 0x0049 }
            if (r4 != 0) goto L_0x004b
            java.lang.String r4 = ".EC"
            boolean r0 = r0.endsWith(r4)     // Catch:{ IOException -> 0x008f, all -> 0x0049 }
            if (r0 != 0) goto L_0x004b
            r8.closeEntry()     // Catch:{ IOException -> 0x008f, all -> 0x0049 }
            goto L_0x001b
        L_0x0049:
            r0 = move-exception
            goto L_0x008b
        L_0x004b:
            byte[] r0 = a((java.io.InputStream) r8)     // Catch:{ IOException -> 0x008f, all -> 0x0049 }
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch:{ CertificateException -> 0x001b }
            r4.<init>(r0)     // Catch:{ CertificateException -> 0x001b }
            java.util.Collection r0 = r1.generateCertificates(r4)     // Catch:{ CertificateException -> 0x001b }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ CertificateException -> 0x001b }
        L_0x005c:
            boolean r4 = r0.hasNext()     // Catch:{ CertificateException -> 0x001b }
            if (r4 == 0) goto L_0x001b
            java.lang.Object r4 = r0.next()     // Catch:{ CertificateException -> 0x001b }
            java.security.cert.Certificate r4 = (java.security.cert.Certificate) r4     // Catch:{ CertificateException -> 0x001b }
            boolean r5 = r4 instanceof java.security.cert.X509Certificate
            if (r5 == 0) goto L_0x005c
            com.pgl.ssdk.e r5 = new com.pgl.ssdk.e     // Catch:{ CertificateException -> 0x001b }
            r6 = r4
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6     // Catch:{ CertificateException -> 0x001b }
            java.security.Principal r6 = r6.getSubjectDN()     // Catch:{ CertificateException -> 0x001b }
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ CertificateException -> 0x001b }
            byte[] r4 = r4.getEncoded()     // Catch:{ CertificateException -> 0x001b }
            r5.<init>(r6, r4)     // Catch:{ CertificateException -> 0x001b }
            r2.add(r5)     // Catch:{ CertificateException -> 0x001b }
            goto L_0x005c
        L_0x0084:
            r8.close()     // Catch:{ IOException -> 0x0087 }
        L_0x0087:
            r3.close()     // Catch:{ IOException -> 0x00ab }
            goto L_0x00ab
        L_0x008b:
            r7 = r0
            r0 = r8
            r8 = r7
            goto L_0x0095
        L_0x008f:
            r0 = r8
            goto L_0x00a1
        L_0x0091:
            r8 = move-exception
            goto L_0x0095
        L_0x0093:
            r8 = move-exception
            r3 = r0
        L_0x0095:
            if (r0 == 0) goto L_0x009a
            r0.close()     // Catch:{ IOException -> 0x009a }
        L_0x009a:
            if (r3 == 0) goto L_0x009f
            r3.close()     // Catch:{ IOException -> 0x009f }
        L_0x009f:
            throw r8
        L_0x00a0:
            r3 = r0
        L_0x00a1:
            if (r0 == 0) goto L_0x00a6
            r0.close()     // Catch:{ IOException -> 0x00a6 }
        L_0x00a6:
            if (r3 == 0) goto L_0x00ab
            r3.close()     // Catch:{ IOException -> 0x00ab }
        L_0x00ab:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.k.a(java.io.File):java.util.List");
    }

    private static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }
}
