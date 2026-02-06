package com.bytedance.sdk.component.bTR.vDE;

import android.text.TextUtils;
import com.bytedance.sdk.component.vDE.Is.Eq;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.component.vDE.Is.vDE;
import com.inmobi.unification.sdk.InitializationStatus;
import com.mbridge.msdk.foundation.download.Command;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Is extends Eq {
    public File Is;
    /* access modifiers changed from: private */
    public volatile boolean nO;
    public File vDE;

    public Is(PLq pLq) {
        super(pLq);
    }

    /* access modifiers changed from: private */
    public static boolean bTR(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    /* access modifiers changed from: private */
    public static boolean eV(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        if (str == null || !str.startsWith("bytes")) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static long rJU(Map<String, String> map) {
        String str = map.containsKey("content-length") ? map.get("content-length") : map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        if (TextUtils.isEmpty(str) || str == null) {
            return 0;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public void Is(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.Is = new File(str, str2);
        this.vDE = new File(str, C2371HISPj7KHQ7.OyIbF7L6XB(str2, ".temp"));
    }

    public void vDE() {
        this.nO = true;
        super.vDE();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:2:0x0005 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void eV() {
        /*
            r1 = this;
            java.io.File r0 = r1.Is     // Catch:{ all -> 0x0005 }
            r0.delete()     // Catch:{ all -> 0x0005 }
        L_0x0005:
            java.io.File r0 = r1.vDE     // Catch:{ all -> 0x000a }
            r0.delete()     // Catch:{ all -> 0x000a }
        L_0x000a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTR.vDE.Is.eV():void");
    }

    public void Is(final com.bytedance.sdk.component.bTR.Is.Is is) {
        File file = this.Is;
        if (file != null && this.vDE != null) {
            final long j = 0;
            if (!file.exists() || this.Is.length() == 0 || is == null) {
                long length = this.vDE.length();
                if (length >= 0) {
                    j = length;
                }
                eAq.Is is2 = new eAq.Is();
                is2.Is((Object) Eq());
                vDE(Command.HTTP_HEADER_RANGE, "bytes=" + j + "-");
                if (TextUtils.isEmpty(this.Da)) {
                    is.Is((Eq) this, new IOException("Url is Empty"));
                    return;
                }
                try {
                    is2.vDE(this.Da);
                    if (!TextUtils.isEmpty(this.eV)) {
                        is2.Is(this.eV);
                    }
                    int i = this.rJU;
                    if (i > 0) {
                        is2.Is(i);
                    }
                    Is(is2);
                    vDE Is2 = this.Eq.Is(is2.Is().vDE());
                    if (Is2 == null) {
                        is.Is((Eq) this, new IOException("new call error"));
                    } else {
                        Is2.Is(new Eq() {
                            public void Is(vDE vde, IOException iOException) {
                                com.bytedance.sdk.component.bTR.Is.Is is = is;
                                if (is != null) {
                                    is.Is((Eq) Is.this, iOException);
                                }
                                Is.this.eV();
                            }

                            /* JADX WARNING: Can't wrap try/catch for region: R(11:122|74|(1:76)(1:77)|(1:79)|80|(3:90|(1:92)(1:93)|94)(2:86|(1:88)(1:89))|95|96|97|98|124) */
                            /* JADX WARNING: Code restructure failed: missing block: B:125:?, code lost:
                                return;
                             */
                            /* JADX WARNING: Failed to process nested try/catch */
                            /* JADX WARNING: Missing exception handler attribute for start block: B:110:0x0233 */
                            /* JADX WARNING: Missing exception handler attribute for start block: B:116:0x023c */
                            /* JADX WARNING: Missing exception handler attribute for start block: B:97:0x020d */
                            /* JADX WARNING: Removed duplicated region for block: B:105:0x0226 A[Catch:{ all -> 0x022c, all -> 0x023c, all -> 0x023f }] */
                            /* JADX WARNING: Removed duplicated region for block: B:108:0x0230 A[SYNTHETIC, Splitter:B:108:0x0230] */
                            /* JADX WARNING: Removed duplicated region for block: B:122:0x0188 A[SYNTHETIC] */
                            /* JADX WARNING: Removed duplicated region for block: B:123:0x0180 A[SYNTHETIC] */
                            /* JADX WARNING: Removed duplicated region for block: B:59:0x014e  */
                            /* JADX WARNING: Removed duplicated region for block: B:71:0x017c A[Catch:{ all -> 0x0165 }, LOOP:1: B:57:0x0146->B:71:0x017c, LOOP_END] */
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            public void Is(com.bytedance.sdk.component.vDE.Is.vDE r19, com.bytedance.sdk.component.vDE.Is.Bm r20) throws java.io.IOException {
                                /*
                                    r18 = this;
                                    r1 = r18
                                    com.bytedance.sdk.component.bTR.Is.Is r0 = r14
                                    if (r0 == 0) goto L_0x0247
                                    java.util.HashMap r0 = new java.util.HashMap
                                    r0.<init>()
                                    if (r20 == 0) goto L_0x0247
                                    com.bytedance.sdk.component.vDE.Is.rJU r2 = r20.bTR()
                                    if (r2 == 0) goto L_0x0028
                                    r3 = 0
                                L_0x0014:
                                    int r4 = r2.Is()
                                    if (r3 >= r4) goto L_0x0028
                                    java.lang.String r4 = r2.Is(r3)
                                    java.lang.String r5 = r2.vDE(r3)
                                    r0.put(r4, r5)
                                    int r3 = r3 + 1
                                    goto L_0x0014
                                L_0x0028:
                                    com.bytedance.sdk.component.bTR.vDE r13 = new com.bytedance.sdk.component.bTR.vDE
                                    boolean r3 = r20.EM()
                                    int r4 = r20.Eq()
                                    java.lang.String r5 = r20.eV()
                                    long r8 = r20.vDE()
                                    long r10 = r20.Is()
                                    r7 = 0
                                    r2 = r13
                                    r6 = r0
                                    r2.<init>(r3, r4, r5, r6, r7, r8, r10)
                                    boolean r2 = r20.EM()
                                    if (r2 == 0) goto L_0x0240
                                    com.bytedance.sdk.component.vDE.Is.sWS r2 = r20.rJU()
                                    long r2 = r2.Is()
                                    r4 = 0
                                    int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                                    if (r6 > 0) goto L_0x005c
                                    long r2 = com.bytedance.sdk.component.bTR.vDE.Is.rJU(r0)
                                L_0x005c:
                                    boolean r6 = com.bytedance.sdk.component.bTR.vDE.Is.eV(r0)
                                    r7 = -1
                                    if (r6 == 0) goto L_0x00c2
                                    long r8 = r1
                                    long r2 = r2 + r8
                                    java.lang.String r8 = "Content-Range"
                                    java.lang.Object r8 = r0.get(r8)
                                    java.lang.String r8 = (java.lang.String) r8
                                    boolean r9 = android.text.TextUtils.isEmpty(r8)
                                    if (r9 != 0) goto L_0x00c2
                                    java.lang.StringBuilder r9 = new java.lang.StringBuilder
                                    java.lang.String r10 = "bytes "
                                    r9.<init>(r10)
                                    long r10 = r1
                                    r9.append(r10)
                                    java.lang.String r10 = "-"
                                    r9.append(r10)
                                    r10 = 1
                                    long r10 = r2 - r10
                                    r9.append(r10)
                                    java.lang.String r9 = r9.toString()
                                    int r10 = android.text.TextUtils.indexOf(r8, r9)
                                    if (r10 != r7) goto L_0x00c2
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    r0.eV()
                                    com.bytedance.sdk.component.bTR.Is.Is r0 = r14
                                    com.bytedance.sdk.component.bTR.vDE.Is r2 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    java.io.IOException r3 = new java.io.IOException
                                    java.lang.String r4 = "The Content-Range Header is invalid Assume["
                                    java.lang.String r5 = "] vs Real["
                                    java.lang.String r6 = "], please remove the temporary file ["
                                    java.lang.StringBuilder r4 = oOOO0O0O.o000ooo0.OooOOO0.OooO0oo(r4, r9, r5, r8, r6)
                                    com.bytedance.sdk.component.bTR.vDE.Is r5 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    java.io.File r5 = r5.vDE
                                    r4.append(r5)
                                    java.lang.String r5 = "]."
                                    r4.append(r5)
                                    java.lang.String r4 = r4.toString()
                                    r3.<init>(r4)
                                    r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r2, (java.io.IOException) r3)
                                    return
                                L_0x00c2:
                                    int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                                    java.lang.String r9 = "Rename fail"
                                    if (r8 <= 0) goto L_0x0106
                                    com.bytedance.sdk.component.bTR.vDE.Is r8 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    java.io.File r8 = r8.vDE
                                    boolean r8 = r8.exists()
                                    if (r8 == 0) goto L_0x0106
                                    com.bytedance.sdk.component.bTR.vDE.Is r8 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    java.io.File r8 = r8.vDE
                                    long r10 = r8.length()
                                    int r8 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
                                    if (r8 != 0) goto L_0x0106
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    java.io.File r2 = r0.vDE
                                    java.io.File r0 = r0.Is
                                    boolean r0 = r2.renameTo(r0)
                                    if (r0 == 0) goto L_0x00f9
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    java.io.File r0 = r0.Is
                                    r13.Is((java.io.File) r0)
                                    com.bytedance.sdk.component.bTR.Is.Is r0 = r14
                                    com.bytedance.sdk.component.bTR.vDE.Is r2 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r2, (com.bytedance.sdk.component.bTR.vDE) r13)
                                    return
                                L_0x00f9:
                                    com.bytedance.sdk.component.bTR.Is.Is r0 = r14
                                    com.bytedance.sdk.component.bTR.vDE.Is r2 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    java.io.IOException r3 = new java.io.IOException
                                    r3.<init>(r9)
                                    r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r2, (java.io.IOException) r3)
                                    return
                                L_0x0106:
                                    r8 = 0
                                    java.io.RandomAccessFile r10 = new java.io.RandomAccessFile     // Catch:{ all -> 0x0121 }
                                    com.bytedance.sdk.component.bTR.vDE.Is r11 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0121 }
                                    java.io.File r11 = r11.vDE     // Catch:{ all -> 0x0121 }
                                    java.lang.String r14 = "rw"
                                    r10.<init>(r11, r14)     // Catch:{ all -> 0x0121 }
                                    if (r6 == 0) goto L_0x011c
                                    long r14 = r1     // Catch:{ all -> 0x011f }
                                    r10.seek(r14)     // Catch:{ all -> 0x011f }
                                    long r14 = r1     // Catch:{ all -> 0x011f }
                                    goto L_0x0123
                                L_0x011c:
                                    r10.setLength(r4)     // Catch:{ all -> 0x011f }
                                L_0x011f:
                                    r14 = r4
                                    goto L_0x0123
                                L_0x0121:
                                    r10 = r8
                                    goto L_0x011f
                                L_0x0123:
                                    com.bytedance.sdk.component.vDE.Is.sWS r11 = r20.rJU()     // Catch:{ all -> 0x013c }
                                    java.io.InputStream r8 = r11.Eq()     // Catch:{ all -> 0x013c }
                                    boolean r0 = com.bytedance.sdk.component.bTR.vDE.Is.bTR(r0)     // Catch:{ all -> 0x013c }
                                    if (r0 == 0) goto L_0x013f
                                    boolean r0 = r8 instanceof java.util.zip.GZIPInputStream     // Catch:{ all -> 0x013c }
                                    if (r0 != 0) goto L_0x013f
                                    java.util.zip.GZIPInputStream r0 = new java.util.zip.GZIPInputStream     // Catch:{ all -> 0x013c }
                                    r0.<init>(r8)     // Catch:{ all -> 0x013c }
                                    r8 = r0
                                    goto L_0x013f
                                L_0x013c:
                                    r0 = move-exception
                                    goto L_0x0214
                                L_0x013f:
                                    r0 = 16384(0x4000, float:2.2959E-41)
                                    byte[] r0 = new byte[r0]     // Catch:{ all -> 0x0211 }
                                    r16 = r4
                                    r11 = 0
                                L_0x0146:
                                    int r12 = 16384 - r11
                                    int r12 = r8.read(r0, r11, r12)     // Catch:{ all -> 0x0211 }
                                    if (r12 == r7) goto L_0x0188
                                    int r11 = r11 + r12
                                    r20 = r8
                                    long r7 = (long) r12
                                    long r16 = r16 + r7
                                    r7 = 16384(0x4000, double:8.0948E-320)
                                    long r7 = r16 % r7
                                    int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                                    if (r7 == 0) goto L_0x016a
                                    long r7 = r1     // Catch:{ all -> 0x0165 }
                                    long r7 = r2 - r7
                                    int r7 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
                                    if (r7 != 0) goto L_0x0174
                                    goto L_0x016a
                                L_0x0165:
                                    r0 = move-exception
                                    r8 = r20
                                    goto L_0x0214
                                L_0x016a:
                                    r10.seek(r14)     // Catch:{ all -> 0x0165 }
                                    r7 = 0
                                    r10.write(r0, r7, r11)     // Catch:{ all -> 0x0165 }
                                    long r7 = (long) r11     // Catch:{ all -> 0x0165 }
                                    long r14 = r14 + r7
                                    r11 = 0
                                L_0x0174:
                                    com.bytedance.sdk.component.bTR.vDE.Is r7 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    boolean r7 = r7.nO     // Catch:{ all -> 0x0165 }
                                    if (r7 != 0) goto L_0x0180
                                    r8 = r20
                                    r7 = -1
                                    goto L_0x0146
                                L_0x0180:
                                    java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0165 }
                                    java.lang.String r2 = "net is cancel"
                                    r0.<init>(r2)     // Catch:{ all -> 0x0165 }
                                    throw r0     // Catch:{ all -> 0x0165 }
                                L_0x0188:
                                    r20 = r8
                                    if (r11 == 0) goto L_0x0194
                                    r10.seek(r14)     // Catch:{ all -> 0x0165 }
                                    r7 = 0
                                    r10.write(r0, r7, r11)     // Catch:{ all -> 0x0165 }
                                    goto L_0x0195
                                L_0x0194:
                                    r7 = 0
                                L_0x0195:
                                    if (r6 != 0) goto L_0x019f
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    java.io.File r0 = r0.vDE     // Catch:{ all -> 0x0165 }
                                    long r2 = r0.length()     // Catch:{ all -> 0x0165 }
                                L_0x019f:
                                    int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                                    if (r0 <= 0) goto L_0x01e1
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    java.io.File r0 = r0.vDE     // Catch:{ all -> 0x0165 }
                                    boolean r0 = r0.exists()     // Catch:{ all -> 0x0165 }
                                    if (r0 == 0) goto L_0x01e1
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    java.io.File r0 = r0.vDE     // Catch:{ all -> 0x0165 }
                                    long r4 = r0.length()     // Catch:{ all -> 0x0165 }
                                    int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                                    if (r0 != 0) goto L_0x01e1
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    java.io.File r2 = r0.vDE     // Catch:{ all -> 0x0165 }
                                    java.io.File r0 = r0.Is     // Catch:{ all -> 0x0165 }
                                    boolean r0 = r2.renameTo(r0)     // Catch:{ all -> 0x0165 }
                                    if (r0 == 0) goto L_0x01d4
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    java.io.File r0 = r0.Is     // Catch:{ all -> 0x0165 }
                                    r13.Is((java.io.File) r0)     // Catch:{ all -> 0x0165 }
                                    com.bytedance.sdk.component.bTR.Is.Is r0 = r14     // Catch:{ all -> 0x0165 }
                                    com.bytedance.sdk.component.bTR.vDE.Is r2 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r2, (com.bytedance.sdk.component.bTR.vDE) r13)     // Catch:{ all -> 0x0165 }
                                    goto L_0x020a
                                L_0x01d4:
                                    com.bytedance.sdk.component.bTR.Is.Is r0 = r14     // Catch:{ all -> 0x0165 }
                                    com.bytedance.sdk.component.bTR.vDE.Is r2 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x0165 }
                                    r3.<init>(r9)     // Catch:{ all -> 0x0165 }
                                    r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r2, (java.io.IOException) r3)     // Catch:{ all -> 0x0165 }
                                    goto L_0x020a
                                L_0x01e1:
                                    com.bytedance.sdk.component.bTR.Is.Is r0 = r14     // Catch:{ all -> 0x0165 }
                                    com.bytedance.sdk.component.bTR.vDE.Is r4 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    java.io.IOException r5 = new java.io.IOException     // Catch:{ all -> 0x0165 }
                                    java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0165 }
                                    java.lang.String r9 = " tempFile.length() == fileSize is"
                                    r8.<init>(r9)     // Catch:{ all -> 0x0165 }
                                    com.bytedance.sdk.component.bTR.vDE.Is r9 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x0165 }
                                    java.io.File r9 = r9.vDE     // Catch:{ all -> 0x0165 }
                                    long r11 = r9.length()     // Catch:{ all -> 0x0165 }
                                    int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
                                    if (r2 != 0) goto L_0x01fc
                                    r12 = 1
                                    goto L_0x01fd
                                L_0x01fc:
                                    r12 = r7
                                L_0x01fd:
                                    r8.append(r12)     // Catch:{ all -> 0x0165 }
                                    java.lang.String r2 = r8.toString()     // Catch:{ all -> 0x0165 }
                                    r5.<init>(r2)     // Catch:{ all -> 0x0165 }
                                    r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r4, (java.io.IOException) r5)     // Catch:{ all -> 0x0165 }
                                L_0x020a:
                                    r20.close()     // Catch:{ all -> 0x020d }
                                L_0x020d:
                                    r10.close()     // Catch:{ all -> 0x0210 }
                                L_0x0210:
                                    return
                                L_0x0211:
                                    r0 = move-exception
                                    r20 = r8
                                L_0x0214:
                                    com.bytedance.sdk.component.bTR.Is.Is r2 = r14     // Catch:{ all -> 0x022c }
                                    com.bytedance.sdk.component.bTR.vDE.Is r3 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x022c }
                                    java.io.IOException r4 = new java.io.IOException     // Catch:{ all -> 0x022c }
                                    java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x022c }
                                    r4.<init>(r0)     // Catch:{ all -> 0x022c }
                                    r2.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r3, (java.io.IOException) r4)     // Catch:{ all -> 0x022c }
                                    if (r6 != 0) goto L_0x022e
                                    com.bytedance.sdk.component.bTR.vDE.Is r0 = com.bytedance.sdk.component.bTR.vDE.Is.this     // Catch:{ all -> 0x022c }
                                    r0.eV()     // Catch:{ all -> 0x022c }
                                    goto L_0x022e
                                L_0x022c:
                                    r0 = move-exception
                                    goto L_0x0237
                                L_0x022e:
                                    if (r8 == 0) goto L_0x0233
                                    r8.close()     // Catch:{ all -> 0x0233 }
                                L_0x0233:
                                    r10.close()     // Catch:{ all -> 0x0236 }
                                L_0x0236:
                                    return
                                L_0x0237:
                                    if (r8 == 0) goto L_0x023c
                                    r8.close()     // Catch:{ all -> 0x023c }
                                L_0x023c:
                                    r10.close()     // Catch:{ all -> 0x023f }
                                L_0x023f:
                                    throw r0
                                L_0x0240:
                                    com.bytedance.sdk.component.bTR.Is.Is r0 = r14
                                    com.bytedance.sdk.component.bTR.vDE.Is r2 = com.bytedance.sdk.component.bTR.vDE.Is.this
                                    r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r2, (com.bytedance.sdk.component.bTR.vDE) r13)
                                L_0x0247:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTR.vDE.Is.AnonymousClass1.Is(com.bytedance.sdk.component.vDE.Is.vDE, com.bytedance.sdk.component.vDE.Is.Bm):void");
                            }
                        });
                    }
                } catch (IllegalArgumentException unused) {
                    is.Is((Eq) this, new IOException("Url is not a valid HTTP or HTTPS URL"));
                }
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                com.bytedance.sdk.component.bTR.vDE vde = new com.bytedance.sdk.component.bTR.vDE(true, 200, InitializationStatus.SUCCESS, (Map<String, String>) null, (String) null, currentTimeMillis, currentTimeMillis);
                vde.Is(this.Is);
                is.Is((Eq) this, vde);
            }
        } else if (is != null) {
            is.Is((Eq) this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01f1, code lost:
        if (r9 <= 0) goto L_0x0225;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01f9, code lost:
        if (r1.vDE.exists() == false) goto L_0x0225;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0203, code lost:
        if (r1.vDE.length() != r9) goto L_0x0225;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x020d, code lost:
        if (r1.vDE.renameTo(r1.Is) == false) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x020f, code lost:
        r3 = r21;
        r3.Is(r1.Is);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x021c, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:?, code lost:
        r1.vDE.length();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01d6, code lost:
        r21 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01d9, code lost:
        if (r8 == 0) goto L_0x01e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01db, code lost:
        r4.seek(r11);
        r4.write(r7, 0, r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01e3, code lost:
        if (r13 == false) goto L_0x01e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01e7, code lost:
        if (r5 != 0) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01e9, code lost:
        r9 = r1.vDE.length();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:110:0x0219 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:116:0x0220 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x022d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:138:0x0242 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:140:0x0245 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:145:0x024b */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0237 A[SYNTHETIC, Splitter:B:131:0x0237] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0248 A[SYNTHETIC, Splitter:B:143:0x0248] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x01d6 A[EDGE_INSN: B:154:0x01d6->B:91:0x01d6 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x01ce A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01a2 A[Catch:{ all -> 0x0232 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01c9 A[Catch:{ all -> 0x0232 }, LOOP:1: B:77:0x019a->B:88:0x01c9, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.bTR.vDE Is() {
        /*
            r22 = this;
            r1 = r22
            java.io.File r0 = r1.Is
            r2 = 0
            if (r0 == 0) goto L_0x025c
            java.io.File r3 = r1.vDE
            if (r3 != 0) goto L_0x000d
            goto L_0x025c
        L_0x000d:
            boolean r0 = r0.exists()
            r3 = 0
            if (r0 == 0) goto L_0x0037
            java.io.File r0 = r1.Is
            long r5 = r0.length()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 == 0) goto L_0x0037
            long r13 = java.lang.System.currentTimeMillis()
            com.bytedance.sdk.component.bTR.vDE r0 = new com.bytedance.sdk.component.bTR.vDE
            r9 = 0
            r10 = 0
            r6 = 1
            r7 = 200(0xc8, float:2.8E-43)
            java.lang.String r8 = "Success"
            r5 = r0
            r11 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11, r13)
            java.io.File r2 = r1.Is
            r0.Is((java.io.File) r2)
            return r0
        L_0x0037:
            java.io.File r0 = r1.vDE
            long r5 = r0.length()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0042
            r5 = r3
        L_0x0042:
            com.bytedance.sdk.component.vDE.Is.eAq$Is r0 = new com.bytedance.sdk.component.vDE.Is.eAq$Is
            r0.<init>()
            java.lang.String r7 = r22.Eq()
            r0.Is((java.lang.Object) r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "bytes="
            r7.<init>(r8)
            r7.append(r5)
            java.lang.String r8 = "-"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r9 = "Range"
            r1.vDE(r9, r7)
            java.lang.String r7 = r1.Da
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            java.lang.String r9 = "DownloadExecutor"
            if (r7 == 0) goto L_0x0076
            java.lang.String r0 = "execute: Url is Empty"
            android.util.Log.e(r9, r0)
            return r2
        L_0x0076:
            java.lang.String r7 = r1.Da     // Catch:{ IllegalArgumentException -> 0x0257 }
            r0.vDE(r7)     // Catch:{ IllegalArgumentException -> 0x0257 }
            r1.Is((com.bytedance.sdk.component.vDE.Is.eAq.Is) r0)
            com.bytedance.sdk.component.vDE.Is.eAq$Is r0 = r0.Is()
            com.bytedance.sdk.component.vDE.Is.eAq r0 = r0.vDE()
            com.bytedance.sdk.component.vDE.Is.PLq r7 = r1.Eq     // Catch:{ IOException -> 0x0252 }
            com.bytedance.sdk.component.vDE.Is.vDE r0 = r7.Is(r0)     // Catch:{ IOException -> 0x0252 }
            if (r0 != 0) goto L_0x008f
            return r2
        L_0x008f:
            com.bytedance.sdk.component.vDE.Is.Bm r0 = r0.vDE()     // Catch:{ IOException -> 0x0252 }
            if (r0 == 0) goto L_0x0250
            boolean r7 = r0.EM()     // Catch:{ IOException -> 0x0252 }
            if (r7 == 0) goto L_0x0250
            java.util.HashMap r7 = new java.util.HashMap     // Catch:{ IOException -> 0x0252 }
            r7.<init>()     // Catch:{ IOException -> 0x0252 }
            com.bytedance.sdk.component.vDE.Is.rJU r9 = r0.bTR()     // Catch:{ IOException -> 0x0252 }
            r15 = 0
            if (r9 == 0) goto L_0x00bc
            r10 = r15
        L_0x00a8:
            int r11 = r9.Is()     // Catch:{ IOException -> 0x0252 }
            if (r10 >= r11) goto L_0x00bc
            java.lang.String r11 = r9.Is(r10)     // Catch:{ IOException -> 0x0252 }
            java.lang.String r12 = r9.vDE(r10)     // Catch:{ IOException -> 0x0252 }
            r7.put(r11, r12)     // Catch:{ IOException -> 0x0252 }
            int r10 = r10 + 1
            goto L_0x00a8
        L_0x00bc:
            com.bytedance.sdk.component.bTR.vDE r14 = new com.bytedance.sdk.component.bTR.vDE     // Catch:{ IOException -> 0x0252 }
            boolean r10 = r0.EM()     // Catch:{ IOException -> 0x0252 }
            int r11 = r0.Eq()     // Catch:{ IOException -> 0x0252 }
            java.lang.String r12 = r0.eV()     // Catch:{ IOException -> 0x0252 }
            long r16 = r0.vDE()     // Catch:{ IOException -> 0x0252 }
            long r18 = r0.Is()     // Catch:{ IOException -> 0x0252 }
            r20 = 0
            r9 = r14
            r13 = r7
            r21 = r14
            r14 = r20
            r15 = r16
            r17 = r18
            r9.<init>(r10, r11, r12, r13, r14, r15, r17)     // Catch:{ IOException -> 0x0252 }
            com.bytedance.sdk.component.vDE.Is.sWS r9 = r0.rJU()     // Catch:{ IOException -> 0x0252 }
            long r9 = r9.Is()     // Catch:{ IOException -> 0x0252 }
            int r11 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r11 > 0) goto L_0x00f1
            long r9 = rJU(r7)     // Catch:{ IOException -> 0x0252 }
        L_0x00f1:
            java.io.File r11 = r1.vDE     // Catch:{ IOException -> 0x0252 }
            long r11 = r11.length()     // Catch:{ IOException -> 0x0252 }
            boolean r13 = eV(r7)     // Catch:{ IOException -> 0x0252 }
            r14 = -1
            if (r13 == 0) goto L_0x0136
            long r9 = r9 + r11
            java.lang.String r15 = "Content-Range"
            java.lang.Object r15 = r7.get(r15)     // Catch:{ IOException -> 0x0252 }
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ IOException -> 0x0252 }
            boolean r16 = android.text.TextUtils.isEmpty(r15)     // Catch:{ IOException -> 0x0252 }
            if (r16 != 0) goto L_0x0134
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0252 }
            java.lang.String r4 = "bytes "
            r3.<init>(r4)     // Catch:{ IOException -> 0x0252 }
            r3.append(r11)     // Catch:{ IOException -> 0x0252 }
            r3.append(r8)     // Catch:{ IOException -> 0x0252 }
            r11 = 1
            long r11 = r9 - r11
            r3.append(r11)     // Catch:{ IOException -> 0x0252 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0252 }
            int r3 = android.text.TextUtils.indexOf(r15, r3)     // Catch:{ IOException -> 0x0252 }
            if (r3 != r14) goto L_0x0134
            java.io.File r0 = r1.vDE     // Catch:{ IOException -> 0x0252 }
            java.util.Objects.toString(r0)     // Catch:{ IOException -> 0x0252 }
            r22.eV()     // Catch:{ IOException -> 0x0252 }
            return r2
        L_0x0134:
            r3 = 0
        L_0x0136:
            int r8 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r8 <= 0) goto L_0x015f
            java.io.File r3 = r1.vDE     // Catch:{ IOException -> 0x0252 }
            boolean r3 = r3.exists()     // Catch:{ IOException -> 0x0252 }
            if (r3 == 0) goto L_0x015f
            java.io.File r3 = r1.vDE     // Catch:{ IOException -> 0x0252 }
            long r3 = r3.length()     // Catch:{ IOException -> 0x0252 }
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x015f
            java.io.File r0 = r1.vDE     // Catch:{ IOException -> 0x0252 }
            java.io.File r3 = r1.Is     // Catch:{ IOException -> 0x0252 }
            boolean r0 = r0.renameTo(r3)     // Catch:{ IOException -> 0x0252 }
            if (r0 == 0) goto L_0x015e
            java.io.File r0 = r1.Is     // Catch:{ IOException -> 0x0252 }
            r3 = r21
            r3.Is((java.io.File) r0)     // Catch:{ IOException -> 0x0252 }
            return r3
        L_0x015e:
            return r2
        L_0x015f:
            r3 = r21
            java.io.RandomAccessFile r4 = new java.io.RandomAccessFile     // Catch:{ all -> 0x0179 }
            java.io.File r8 = r1.vDE     // Catch:{ all -> 0x0179 }
            java.lang.String r11 = "rw"
            r4.<init>(r8, r11)     // Catch:{ all -> 0x0179 }
            if (r13 == 0) goto L_0x0171
            r4.seek(r5)     // Catch:{ all -> 0x0176 }
            r11 = r5
            goto L_0x017b
        L_0x0171:
            r11 = 0
            r4.setLength(r11)     // Catch:{ all -> 0x0176 }
        L_0x0176:
            r11 = 0
            goto L_0x017b
        L_0x0179:
            r4 = r2
            goto L_0x0176
        L_0x017b:
            com.bytedance.sdk.component.vDE.Is.sWS r0 = r0.rJU()     // Catch:{ all -> 0x0234 }
            java.io.InputStream r0 = r0.Eq()     // Catch:{ all -> 0x0234 }
            boolean r7 = bTR(r7)     // Catch:{ all -> 0x0232 }
            if (r7 == 0) goto L_0x0193
            boolean r7 = r0 instanceof java.util.zip.GZIPInputStream     // Catch:{ all -> 0x0232 }
            if (r7 != 0) goto L_0x0193
            java.util.zip.GZIPInputStream r7 = new java.util.zip.GZIPInputStream     // Catch:{ all -> 0x0232 }
            r7.<init>(r0)     // Catch:{ all -> 0x0232 }
            r0 = r7
        L_0x0193:
            r7 = 16384(0x4000, float:2.2959E-41)
            byte[] r7 = new byte[r7]     // Catch:{ all -> 0x0232 }
            r15 = 0
            r18 = 0
        L_0x019a:
            int r8 = 16384 - r15
            int r8 = r0.read(r7, r15, r8)     // Catch:{ all -> 0x0232 }
            if (r8 == r14) goto L_0x01d6
            int r15 = r15 + r8
            r21 = r3
            long r2 = (long) r8     // Catch:{ all -> 0x0232 }
            long r18 = r18 + r2
            r2 = 16384(0x4000, double:8.0948E-320)
            long r2 = r18 % r2
            r16 = 0
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L_0x01bb
            long r2 = r9 - r5
            int r2 = (r18 > r2 ? 1 : (r18 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x01b9
            goto L_0x01bb
        L_0x01b9:
            r2 = 0
            goto L_0x01c5
        L_0x01bb:
            r4.seek(r11)     // Catch:{ all -> 0x0232 }
            r2 = 0
            r4.write(r7, r2, r15)     // Catch:{ all -> 0x0232 }
            long r14 = (long) r15     // Catch:{ all -> 0x0232 }
            long r11 = r11 + r14
            r15 = r2
        L_0x01c5:
            boolean r8 = r1.nO     // Catch:{ all -> 0x0232 }
            if (r8 != 0) goto L_0x01ce
            r3 = r21
            r2 = 0
            r14 = -1
            goto L_0x019a
        L_0x01ce:
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x0232 }
            java.lang.String r3 = "net is cancel"
            r2.<init>(r3)     // Catch:{ all -> 0x0232 }
            throw r2     // Catch:{ all -> 0x0232 }
        L_0x01d6:
            r21 = r3
            r2 = 0
            if (r8 == 0) goto L_0x01e1
            r4.seek(r11)     // Catch:{ all -> 0x0232 }
            r4.write(r7, r2, r15)     // Catch:{ all -> 0x0232 }
        L_0x01e1:
            r2 = 0
            if (r13 == 0) goto L_0x01e9
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 != 0) goto L_0x01ef
        L_0x01e9:
            java.io.File r5 = r1.vDE     // Catch:{ all -> 0x0232 }
            long r9 = r5.length()     // Catch:{ all -> 0x0232 }
        L_0x01ef:
            int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0225
            java.io.File r2 = r1.vDE     // Catch:{ all -> 0x0232 }
            boolean r2 = r2.exists()     // Catch:{ all -> 0x0232 }
            if (r2 == 0) goto L_0x0225
            java.io.File r2 = r1.vDE     // Catch:{ all -> 0x0232 }
            long r2 = r2.length()     // Catch:{ all -> 0x0232 }
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 != 0) goto L_0x0225
            java.io.File r2 = r1.vDE     // Catch:{ all -> 0x0232 }
            java.io.File r3 = r1.Is     // Catch:{ all -> 0x0232 }
            boolean r2 = r2.renameTo(r3)     // Catch:{ all -> 0x0232 }
            if (r2 == 0) goto L_0x021d
            java.io.File r2 = r1.Is     // Catch:{ all -> 0x0232 }
            r3 = r21
            r3.Is((java.io.File) r2)     // Catch:{ all -> 0x0232 }
            r0.close()     // Catch:{ all -> 0x0219 }
        L_0x0219:
            r4.close()     // Catch:{ all -> 0x021c }
        L_0x021c:
            return r3
        L_0x021d:
            r0.close()     // Catch:{ all -> 0x0220 }
        L_0x0220:
            r4.close()     // Catch:{ all -> 0x0223 }
        L_0x0223:
            r2 = 0
            return r2
        L_0x0225:
            java.io.File r2 = r1.vDE     // Catch:{ all -> 0x0232 }
            r2.length()     // Catch:{ all -> 0x0232 }
            r0.close()     // Catch:{ all -> 0x022d }
        L_0x022d:
            r4.close()     // Catch:{ all -> 0x0230 }
        L_0x0230:
            r2 = 0
            return r2
        L_0x0232:
            r2 = r0
            goto L_0x0235
        L_0x0234:
            r2 = 0
        L_0x0235:
            if (r13 != 0) goto L_0x0246
            r22.eV()     // Catch:{ all -> 0x023b }
            goto L_0x0246
        L_0x023b:
            r0 = move-exception
            r3 = r0
            if (r2 == 0) goto L_0x0242
            r2.close()     // Catch:{ all -> 0x0242 }
        L_0x0242:
            r4.close()     // Catch:{ all -> 0x0245 }
        L_0x0245:
            throw r3     // Catch:{ IOException -> 0x0252 }
        L_0x0246:
            if (r2 == 0) goto L_0x024b
            r2.close()     // Catch:{ all -> 0x024b }
        L_0x024b:
            r4.close()     // Catch:{ all -> 0x024e }
        L_0x024e:
            r2 = 0
            return r2
        L_0x0250:
            r2 = 0
            goto L_0x0256
        L_0x0252:
            r22.eV()
            goto L_0x0250
        L_0x0256:
            return r2
        L_0x0257:
            java.lang.String r0 = "execute: Url is not a valid HTTP or HTTPS URL"
            android.util.Log.e(r9, r0)
        L_0x025c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTR.vDE.Is.Is():com.bytedance.sdk.component.bTR.vDE");
    }
}
