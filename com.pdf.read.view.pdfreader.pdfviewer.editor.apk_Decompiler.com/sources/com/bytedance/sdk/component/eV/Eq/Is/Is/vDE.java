package com.bytedance.sdk.component.eV.Eq.Is.Is;

import android.util.Log;
import com.bytedance.sdk.component.eV.Eq;
import com.bytedance.sdk.component.eV.Eq.Is.Is.Is;
import com.bytedance.sdk.component.utils.nO;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

public class vDE implements Eq {
    private long Is;
    private Is vDE;

    public vDE(File file, long j, ExecutorService executorService) {
        this.Is = j;
        try {
            this.vDE = Is.Is(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.toString());
        }
    }

    /* renamed from: Eq */
    public boolean vDE(String str) {
        boolean z = false;
        Is.Eq eq = null;
        try {
            eq = this.vDE.Is(str);
            if (eq != null) {
                z = true;
            }
            return z;
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.getMessage());
            return false;
        } finally {
            nO.Is(eq);
        }
    }

    /* renamed from: vDE */
    public byte[] Is(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        Is is = this.vDE;
        InputStream inputStream2 = null;
        if (is == null || str == null) {
            return null;
        }
        try {
            Is.Eq Is2 = is.Is(str);
            if (Is2 == null) {
                nO.Is((Closeable) null);
                nO.Is((Closeable) null);
                return null;
            }
            inputStream = Is2.Is(0);
            if (inputStream != null) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (IOException e) {
                    e = e;
                    byteArrayOutputStream = null;
                    try {
                        Log.w("LruCountDiskCache", e.toString());
                        nO.Is(inputStream);
                        nO.Is(byteArrayOutputStream);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        nO.Is(inputStream2);
                        nO.Is(byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                    inputStream2 = inputStream;
                    nO.Is(inputStream2);
                    nO.Is(byteArrayOutputStream);
                    throw th;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } catch (IOException e2) {
                    e = e2;
                    Log.w("LruCountDiskCache", e.toString());
                    nO.Is(inputStream);
                    nO.Is(byteArrayOutputStream);
                    return null;
                }
            } else {
                byteArrayOutputStream = null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            nO.Is(inputStream);
            nO.Is(byteArrayOutputStream);
            return byteArray;
        } catch (IOException e3) {
            e = e3;
            inputStream = null;
            byteArrayOutputStream = null;
            Log.w("LruCountDiskCache", e.toString());
            nO.Is(inputStream);
            nO.Is(byteArrayOutputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            nO.Is(inputStream2);
            nO.Is(byteArrayOutputStream);
            throw th;
        }
    }

    public InputStream Is(String str) {
        Is is = this.vDE;
        if (is == null) {
            return null;
        }
        try {
            Is.Eq Is2 = is.Is(str);
            if (Is2 != null) {
                return Is2.Is(0);
            }
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.io.OutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is} */
    /* JADX WARNING: type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r3v3 */
    /* JADX WARNING: type inference failed for: r8v2 */
    /* JADX WARNING: type inference failed for: r8v4 */
    /* JADX WARNING: type inference failed for: r3v8 */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002e, code lost:
        r7 = th;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0030, code lost:
        r7 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0031, code lost:
        r8 = r3;
        r3 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r3.vDE();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x002e A[ExcHandler: all (th java.lang.Throwable), PHI: r3 
      PHI: (r3v4 com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is) = (r3v0 com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is), (r3v0 com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is), (r3v0 com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is), (r3v0 com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is), (r3v10 com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is), (r3v12 com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is) binds: [B:5:0x000e, B:16:0x0034, B:9:0x0016, B:10:?, B:22:0x0054, B:23:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:5:0x000e] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006f A[SYNTHETIC, Splitter:B:31:0x006f] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Is(java.lang.String r7, byte[] r8) {
        /*
            r6 = this;
            java.lang.String r0 = "LruCountDiskCache"
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is r1 = r6.vDE
            r2 = 0
            if (r1 == 0) goto L_0x007e
            if (r8 == 0) goto L_0x007e
            if (r7 != 0) goto L_0x000d
            goto L_0x007e
        L_0x000d:
            r3 = 0
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is r1 = r1.vDE((java.lang.String) r7)     // Catch:{ IOException -> 0x0064, all -> 0x002e }
            java.lang.String r4 = "save "
            if (r1 != 0) goto L_0x0034
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r8.<init>(r4)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r8.append(r7)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            java.lang.String r7 = " failed for edit null"
            r8.append(r7)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            java.lang.String r7 = r8.toString()     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            android.util.Log.w(r0, r7)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            com.bytedance.sdk.component.utils.nO.Is(r3)
            return r2
        L_0x002e:
            r7 = move-exception
            goto L_0x007a
        L_0x0030:
            r7 = move-exception
            r8 = r3
            r3 = r1
            goto L_0x0066
        L_0x0034:
            java.io.OutputStream r3 = r1.Is((int) r2)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            java.io.OutputStream r5 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Eq     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            if (r3 != r5) goto L_0x0054
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r8.<init>(r4)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r8.append(r7)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            java.lang.String r7 = " failed for null OutputStream"
            r8.append(r7)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            java.lang.String r7 = r8.toString()     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            android.util.Log.w(r0, r7)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            com.bytedance.sdk.component.utils.nO.Is(r3)
            return r2
        L_0x0054:
            r3.write(r8)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r1.Is()     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is r7 = r6.vDE     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r7.Is()     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            com.bytedance.sdk.component.utils.nO.Is(r3)
            r7 = 1
            return r7
        L_0x0064:
            r7 = move-exception
            r8 = r3
        L_0x0066:
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x0073 }
            android.util.Log.w(r0, r7)     // Catch:{ all -> 0x0073 }
            if (r3 == 0) goto L_0x0076
            r3.vDE()     // Catch:{ IOException -> 0x0076 }
            goto L_0x0076
        L_0x0073:
            r7 = move-exception
            r3 = r8
            goto L_0x007a
        L_0x0076:
            com.bytedance.sdk.component.utils.nO.Is(r8)
            return r2
        L_0x007a:
            com.bytedance.sdk.component.utils.nO.Is(r3)
            throw r7
        L_0x007e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Is.vDE.Is(java.lang.String, byte[]):boolean");
    }
}
