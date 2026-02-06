package com.bytedance.sdk.component.eV.EM.Eq.Is.Is;

import com.bytedance.sdk.component.eV.Eq;
import com.bytedance.sdk.component.utils.nO;
import java.io.File;
import java.io.InputStream;

public class vDE implements Eq {
    private int Is;
    private Is vDE;

    public vDE(File file, long j) {
        int i = (int) j;
        this.Is = i;
        this.vDE = Is.Is(i, file);
    }

    /* renamed from: Eq */
    public boolean vDE(String str) {
        InputStream inputStream;
        boolean z = false;
        try {
            inputStream = this.vDE.Is(str);
            if (inputStream != null) {
                z = true;
            }
            return z;
        } catch (Throwable th) {
            inputStream = null;
            th.getMessage();
            return false;
        } finally {
            nO.Is(inputStream);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: java.io.ByteArrayOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is} */
    /* JADX WARNING: type inference failed for: r0v1 */
    /* JADX WARNING: type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r0v3 */
    /* JADX WARNING: type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r0v5, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r0v6 */
    /* JADX WARNING: type inference failed for: r0v8 */
    /* JADX WARNING: type inference failed for: r0v10 */
    /* JADX WARNING: type inference failed for: r0v15 */
    /* JADX WARNING: type inference failed for: r0v16 */
    /* JADX WARNING: type inference failed for: r0v19 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* renamed from: vDE */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] Is(java.lang.String r7) {
        /*
            r6 = this;
            com.bytedance.sdk.component.eV.EM.Eq.Is.Is.Is r0 = r6.vDE
            r1 = 0
            if (r0 == 0) goto L_0x004f
            if (r7 != 0) goto L_0x0008
            goto L_0x004f
        L_0x0008:
            java.io.InputStream r7 = r0.Is((java.lang.String) r7)     // Catch:{ IOException -> 0x004c, all -> 0x0041 }
            if (r7 == 0) goto L_0x002c
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x002a, all -> 0x0025 }
            r0.<init>()     // Catch:{ IOException -> 0x002a, all -> 0x0025 }
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch:{ IOException -> 0x003a, all -> 0x0023 }
        L_0x0017:
            int r3 = r7.read(r2)     // Catch:{ IOException -> 0x003a, all -> 0x0023 }
            r4 = -1
            if (r3 == r4) goto L_0x002d
            r4 = 0
            r0.write(r2, r4, r3)     // Catch:{ IOException -> 0x003a, all -> 0x0023 }
            goto L_0x0017
        L_0x0023:
            r1 = move-exception
            goto L_0x0045
        L_0x0025:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L_0x0045
        L_0x002a:
            r0 = r1
            goto L_0x003a
        L_0x002c:
            r0 = r1
        L_0x002d:
            if (r0 == 0) goto L_0x003a
            byte[] r1 = r0.toByteArray()     // Catch:{ IOException -> 0x003a, all -> 0x0023 }
            com.bytedance.sdk.component.utils.nO.Is(r7)
            com.bytedance.sdk.component.utils.nO.Is(r0)
            return r1
        L_0x003a:
            com.bytedance.sdk.component.utils.nO.Is(r7)
            com.bytedance.sdk.component.utils.nO.Is(r0)
            goto L_0x004f
        L_0x0041:
            r7 = move-exception
            r0 = r1
            r1 = r7
            r7 = r0
        L_0x0045:
            com.bytedance.sdk.component.utils.nO.Is(r7)
            com.bytedance.sdk.component.utils.nO.Is(r0)
            throw r1
        L_0x004c:
            r7 = r1
            r0 = r7
            goto L_0x003a
        L_0x004f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.EM.Eq.Is.Is.vDE.Is(java.lang.String):byte[]");
    }

    public InputStream Is(String str) {
        Is is = this.vDE;
        if (is == null) {
            return null;
        }
        return is.Is(str);
    }

    public boolean Is(String str, byte[] bArr) {
        Is is = this.vDE;
        if (is == null || bArr == null || str == null) {
            return false;
        }
        return is.Is(str, bArr);
    }
}
