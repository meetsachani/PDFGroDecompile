package com.bytedance.sdk.component.eV.vDE;

import com.bytedance.sdk.component.eV.EM;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Is implements EM<Eq> {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.google.common.util.concurrent.ClosingFuture$CloseableList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.google.common.util.concurrent.ClosingFuture$CloseableList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v12, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.util.Map<java.lang.String, java.lang.String>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: com.google.common.util.concurrent.ClosingFuture$CloseableList} */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r5v1 */
    /* JADX WARNING: type inference failed for: r5v2 */
    /* JADX WARNING: type inference failed for: r5v3 */
    /* JADX WARNING: type inference failed for: r5v4 */
    /* JADX WARNING: type inference failed for: r5v5 */
    /* JADX WARNING: type inference failed for: r5v6 */
    /* JADX WARNING: type inference failed for: r5v7 */
    /* JADX WARNING: type inference failed for: r5v9 */
    /* JADX WARNING: type inference failed for: r5v10 */
    /* JADX WARNING: type inference failed for: r5v12 */
    /* JADX WARNING: type inference failed for: r5v13 */
    /* JADX WARNING: type inference failed for: r5v14, types: [byte[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:38:0x007a=Splitter:B:38:0x007a, B:41:0x009a=Splitter:B:41:0x009a} */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: vDE */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.eV.vDE.Eq<byte[]> Is(com.bytedance.sdk.component.eV.eV r10) {
        /*
            r9 = this;
            java.lang.String r0 = "InternalHttpClient"
            r1 = 0
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            java.lang.String r4 = r10.Is()     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            r3.<init>(r4)     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            java.net.URLConnection r3 = r3.openConnection()     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            java.lang.String r4 = "GET"
            r3.setRequestMethod(r4)     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            r4 = 5000(0x1388, float:7.006E-42)
            r3.setConnectTimeout(r4)     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            r3.setReadTimeout(r4)     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            r3.connect()     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            java.io.InputStream r4 = r3.getInputStream()     // Catch:{ MalformedURLException -> 0x0076, IOException -> 0x0072, all -> 0x006f }
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch:{ MalformedURLException -> 0x006b, IOException -> 0x0067, all -> 0x0064 }
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch:{ MalformedURLException -> 0x006b, IOException -> 0x0067, all -> 0x0064 }
            r6.<init>()     // Catch:{ MalformedURLException -> 0x006b, IOException -> 0x0067, all -> 0x0064 }
        L_0x0030:
            int r7 = r4.read(r5)     // Catch:{ MalformedURLException -> 0x0042, IOException -> 0x003f }
            r8 = -1
            if (r7 == r8) goto L_0x0046
            r6.write(r5, r2, r7)     // Catch:{ MalformedURLException -> 0x0042, IOException -> 0x003f }
            goto L_0x0030
        L_0x003b:
            r10 = move-exception
        L_0x003c:
            r1 = r4
            goto L_0x00ba
        L_0x003f:
            r10 = move-exception
            r5 = r1
            goto L_0x007a
        L_0x0042:
            r10 = move-exception
            r5 = r1
            goto L_0x009a
        L_0x0046:
            r2 = 200(0xc8, float:2.8E-43)
            byte[] r5 = r6.toByteArray()     // Catch:{ MalformedURLException -> 0x0042, IOException -> 0x003f }
            boolean r10 = r10.vDE()     // Catch:{ MalformedURLException -> 0x0059, IOException -> 0x0057 }
            if (r10 == 0) goto L_0x005b
            java.util.Map r1 = r9.Is((java.net.HttpURLConnection) r3)     // Catch:{ MalformedURLException -> 0x0059, IOException -> 0x0057 }
            goto L_0x005b
        L_0x0057:
            r10 = move-exception
            goto L_0x007a
        L_0x0059:
            r10 = move-exception
            goto L_0x009a
        L_0x005b:
            com.bytedance.sdk.component.utils.nO.Is(r4)
            com.bytedance.sdk.component.utils.nO.Is(r6)
            java.lang.String r10 = "success"
            goto L_0x00b4
        L_0x0064:
            r10 = move-exception
            r6 = r1
            goto L_0x003c
        L_0x0067:
            r10 = move-exception
            r5 = r1
        L_0x0069:
            r6 = r5
            goto L_0x007a
        L_0x006b:
            r10 = move-exception
            r5 = r1
        L_0x006d:
            r6 = r5
            goto L_0x009a
        L_0x006f:
            r10 = move-exception
            r6 = r1
            goto L_0x00ba
        L_0x0072:
            r10 = move-exception
            r4 = r1
            r5 = r4
            goto L_0x0069
        L_0x0076:
            r10 = move-exception
            r4 = r1
            r5 = r4
            goto L_0x006d
        L_0x007a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x003b }
            java.lang.String r7 = "IOException:"
            r3.<init>(r7)     // Catch:{ all -> 0x003b }
            java.lang.String r7 = r10.getMessage()     // Catch:{ all -> 0x003b }
            r3.append(r7)     // Catch:{ all -> 0x003b }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x003b }
            android.util.Log.w(r0, r3)     // Catch:{ all -> 0x003b }
            java.lang.String r10 = r10.getMessage()     // Catch:{ all -> 0x003b }
        L_0x0093:
            com.bytedance.sdk.component.utils.nO.Is(r4)
            com.bytedance.sdk.component.utils.nO.Is(r6)
            goto L_0x00b4
        L_0x009a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x003b }
            java.lang.String r7 = "MalformedURLException:"
            r3.<init>(r7)     // Catch:{ all -> 0x003b }
            java.lang.String r7 = r10.getMessage()     // Catch:{ all -> 0x003b }
            r3.append(r7)     // Catch:{ all -> 0x003b }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x003b }
            android.util.Log.w(r0, r3)     // Catch:{ all -> 0x003b }
            java.lang.String r10 = r10.getMessage()     // Catch:{ all -> 0x003b }
            goto L_0x0093
        L_0x00b4:
            com.bytedance.sdk.component.eV.vDE.Eq r0 = new com.bytedance.sdk.component.eV.vDE.Eq
            r0.<init>(r2, r5, r10, r1)
            return r0
        L_0x00ba:
            com.bytedance.sdk.component.utils.nO.Is(r1)
            com.bytedance.sdk.component.utils.nO.Is(r6)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.vDE.Is.Is(com.bytedance.sdk.component.eV.eV):com.bytedance.sdk.component.eV.vDE.Eq");
    }

    private Map<String, String> Is(HttpURLConnection httpURLConnection) {
        HashMap hashMap = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String next : headerFields.keySet()) {
            List list = headerFields.get(next);
            if (list != null && list.size() > 0) {
                hashMap.put(next, list.get(0));
            }
        }
        return hashMap;
    }
}
