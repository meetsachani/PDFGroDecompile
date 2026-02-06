package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

class zc implements Callable<eb> {
    private static final String d = "FileWorkerThread";
    private static final String e = "X-Android-Protocols";
    private static final String f = "http/1.1,h2";
    private final db a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5377b;
    private long c;

    public zc(db dbVar, String str, long j) {
        this.a = dbVar;
        this.f5377b = str;
        this.c = j;
    }

    public int a(byte[] bArr, String str) throws Exception {
        return IronSourceStorageUtils.saveFile(bArr, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001a, code lost:
        r1 = a(r10.a.e(), r8, r10.a.a(), r10.a.c(), r10.a.f());
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.ironsource.eb call() {
        /*
            r10 = this;
            java.lang.String r0 = "FileWorkerThread"
            long r1 = r10.c
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x000e
            r1 = 1
            r10.c = r1
        L_0x000e:
            r1 = 0
            r2 = 0
            r8 = r2
        L_0x0011:
            long r2 = (long) r8
            long r4 = r10.c
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r9 = 1009(0x3f1, float:1.414E-42)
            if (r2 >= 0) goto L_0x0046
            com.ironsource.db r1 = r10.a
            java.lang.String r3 = r1.e()
            com.ironsource.db r1 = r10.a
            int r5 = r1.a()
            com.ironsource.db r1 = r10.a
            int r6 = r1.c()
            com.ironsource.db r1 = r10.a
            boolean r7 = r1.f()
            r2 = r10
            r4 = r8
            com.ironsource.eb r1 = r2.a(r3, r4, r5, r6, r7)
            int r2 = r1.b()
            r3 = 1008(0x3f0, float:1.413E-42)
            if (r2 == r3) goto L_0x0043
            if (r2 == r9) goto L_0x0043
            goto L_0x0046
        L_0x0043:
            int r8 = r8 + 1
            goto L_0x0011
        L_0x0046:
            if (r1 == 0) goto L_0x00f5
            byte[] r2 = r1.a()
            if (r2 == 0) goto L_0x00f5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r10.f5377b
            r2.append(r3)
            java.lang.String r3 = java.io.File.separator
            r2.append(r3)
            com.ironsource.db r4 = r10.a
            com.ironsource.vh r4 = r4.b()
            java.lang.String r4 = r4.getName()
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            com.ironsource.db r5 = r10.a
            java.lang.String r5 = r5.d()
            java.lang.String r6 = "tmp_"
            oOOO0O0O.OoooOoo.C0810OooO0o.OooOOoo(r4, r5, r3, r6)
            com.ironsource.db r3 = r10.a
            com.ironsource.vh r3 = r3.b()
            java.lang.String r3 = r3.getName()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            byte[] r4 = r1.a()     // Catch:{ FileNotFoundException -> 0x00a3, Exception -> 0x00a1, Error -> 0x009f }
            int r4 = r10.a((byte[]) r4, (java.lang.String) r3)     // Catch:{ FileNotFoundException -> 0x00a3, Exception -> 0x00a1, Error -> 0x009f }
            if (r4 != 0) goto L_0x00a5
            r2 = 1006(0x3ee, float:1.41E-42)
            r1.a((int) r2)     // Catch:{ FileNotFoundException -> 0x00a3, Exception -> 0x00a1, Error -> 0x009f }
            goto L_0x00f5
        L_0x009f:
            r2 = move-exception
            goto L_0x00b1
        L_0x00a1:
            r2 = move-exception
            goto L_0x00cf
        L_0x00a3:
            r0 = move-exception
            goto L_0x00eb
        L_0x00a5:
            boolean r2 = r10.a((java.lang.String) r3, (java.lang.String) r2)     // Catch:{ FileNotFoundException -> 0x00a3, Exception -> 0x00a1, Error -> 0x009f }
            if (r2 != 0) goto L_0x00f5
            r2 = 1014(0x3f6, float:1.421E-42)
            r1.a((int) r2)     // Catch:{ FileNotFoundException -> 0x00a3, Exception -> 0x00a1, Error -> 0x009f }
            goto L_0x00f5
        L_0x00b1:
            com.ironsource.q9 r3 = com.ironsource.q9.d()
            r3.a((java.lang.Throwable) r2)
            java.lang.String r3 = r2.getMessage()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x00c9
            java.lang.String r2 = r2.getMessage()
            com.ironsource.sdk.utils.Logger.i(r0, r2)
        L_0x00c9:
            r0 = 1019(0x3fb, float:1.428E-42)
        L_0x00cb:
            r1.a((int) r0)
            goto L_0x00f5
        L_0x00cf:
            com.ironsource.q9 r3 = com.ironsource.q9.d()
            r3.a((java.lang.Throwable) r2)
            java.lang.String r3 = r2.getMessage()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x00e7
            java.lang.String r2 = r2.getMessage()
            com.ironsource.sdk.utils.Logger.i(r0, r2)
        L_0x00e7:
            r1.a((int) r9)
            goto L_0x00f5
        L_0x00eb:
            com.ironsource.q9 r2 = com.ironsource.q9.d()
            r2.a((java.lang.Throwable) r0)
            r0 = 1018(0x3fa, float:1.427E-42)
            goto L_0x00cb
        L_0x00f5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.zc.call():com.ironsource.eb");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v13, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v15, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v16, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v19, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v20, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v21, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v22, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v23, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v24, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v25, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v26, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v27, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v28, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v29, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v36, resolved type: java.net.HttpURLConnection} */
    /* JADX WARNING: type inference failed for: r5v0, types: [java.net.HttpURLConnection] */
    /* JADX WARNING: type inference failed for: r5v1 */
    /* JADX WARNING: type inference failed for: r5v2 */
    /* JADX WARNING: type inference failed for: r5v3 */
    /* JADX WARNING: type inference failed for: r5v4 */
    /* JADX WARNING: type inference failed for: r5v5, types: [java.net.HttpURLConnection] */
    /* JADX WARNING: type inference failed for: r5v6 */
    /* JADX WARNING: type inference failed for: r5v8 */
    /* JADX WARNING: type inference failed for: r5v9 */
    /* JADX WARNING: type inference failed for: r5v10 */
    /* JADX WARNING: type inference failed for: r5v11 */
    /* JADX WARNING: type inference failed for: r5v12 */
    /* JADX WARNING: type inference failed for: r5v14 */
    /* JADX WARNING: type inference failed for: r5v30 */
    /* JADX WARNING: type inference failed for: r5v31 */
    /* JADX WARNING: type inference failed for: r5v32 */
    /* JADX WARNING: type inference failed for: r5v33 */
    /* JADX WARNING: type inference failed for: r5v34 */
    /* JADX WARNING: type inference failed for: r5v35 */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0160, code lost:
        if (r5 == 0) goto L_0x0173;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00dc, code lost:
        if (r5 == 0) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0119, code lost:
        if (r5 == 0) goto L_0x0173;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x011b, code lost:
        r5.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x012d, code lost:
        if (r5 == 0) goto L_0x0173;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x013e, code lost:
        if (r5 == 0) goto L_0x0173;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x014f, code lost:
        if (r5 == 0) goto L_0x0173;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x017c A[SYNTHETIC, Splitter:B:106:0x017c] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0184 A[Catch:{ all -> 0x0180 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0099 A[SYNTHETIC, Splitter:B:33:0x0099] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d0 A[Catch:{ all -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00d9 A[SYNTHETIC, Splitter:B:57:0x00d9] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0108 A[Catch:{ all -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0113 A[SYNTHETIC, Splitter:B:68:0x0113] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x012a A[SYNTHETIC, Splitter:B:78:0x012a] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x013b A[SYNTHETIC, Splitter:B:85:0x013b] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x014c A[SYNTHETIC, Splitter:B:92:0x014c] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x015d A[SYNTHETIC, Splitter:B:99:0x015d] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:81:0x0130=Splitter:B:81:0x0130, B:88:0x0141=Splitter:B:88:0x0141, B:95:0x0152=Splitter:B:95:0x0152, B:62:0x00f7=Splitter:B:62:0x00f7, B:52:0x00bd=Splitter:B:52:0x00bd, B:74:0x011f=Splitter:B:74:0x011f} */
    /* JADX WARNING: Unknown variable types count: 6 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.ironsource.eb a(java.lang.String r8, int r9, int r10, int r11, boolean r12) {
        /*
            r7 = this;
            java.lang.String r0 = "FileWorkerThread"
            java.lang.String r1 = " RESPONSE CODE: "
            com.ironsource.eb r2 = new com.ironsource.eb
            r2.<init>()
            boolean r3 = android.text.TextUtils.isEmpty(r8)
            if (r3 == 0) goto L_0x0018
            r2.a((java.lang.String) r8)
            r8 = 1007(0x3ef, float:1.411E-42)
            r2.a((int) r8)
            return r2
        L_0x0018:
            r3 = 0
            r4 = 0
            java.net.URL r5 = new java.net.URL     // Catch:{ MalformedURLException -> 0x00b9, URISyntaxException -> 0x00b5, SocketTimeoutException -> 0x00b1, FileNotFoundException -> 0x00ad, Exception -> 0x00aa, Error -> 0x00a7, all -> 0x00a3 }
            r5.<init>(r8)     // Catch:{ MalformedURLException -> 0x00b9, URISyntaxException -> 0x00b5, SocketTimeoutException -> 0x00b1, FileNotFoundException -> 0x00ad, Exception -> 0x00aa, Error -> 0x00a7, all -> 0x00a3 }
            r5.toURI()     // Catch:{ MalformedURLException -> 0x00b9, URISyntaxException -> 0x00b5, SocketTimeoutException -> 0x00b1, FileNotFoundException -> 0x00ad, Exception -> 0x00aa, Error -> 0x00a7, all -> 0x00a3 }
            java.net.URLConnection r5 = r5.openConnection()     // Catch:{ MalformedURLException -> 0x00b9, URISyntaxException -> 0x00b5, SocketTimeoutException -> 0x00b1, FileNotFoundException -> 0x00ad, Exception -> 0x00aa, Error -> 0x00a7, all -> 0x00a3 }
            java.net.HttpURLConnection r5 = (java.net.HttpURLConnection) r5     // Catch:{ MalformedURLException -> 0x00b9, URISyntaxException -> 0x00b5, SocketTimeoutException -> 0x00b1, FileNotFoundException -> 0x00ad, Exception -> 0x00aa, Error -> 0x00a7, all -> 0x00a3 }
            java.lang.String r6 = "GET"
            r5.setRequestMethod(r6)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            if (r12 == 0) goto L_0x0054
            java.lang.String r12 = "X-Android-Protocols"
            java.lang.String r6 = "http/1.1,h2"
            r5.setRequestProperty(r12, r6)     // Catch:{ IllegalStateException -> 0x004c }
            goto L_0x0054
        L_0x0037:
            r9 = move-exception
            goto L_0x017a
        L_0x003a:
            r9 = move-exception
            goto L_0x00bd
        L_0x003d:
            r9 = move-exception
            goto L_0x00f7
        L_0x0040:
            r9 = move-exception
            goto L_0x011f
        L_0x0043:
            r9 = move-exception
            goto L_0x0130
        L_0x0046:
            r9 = move-exception
            goto L_0x0141
        L_0x0049:
            r9 = move-exception
            goto L_0x0152
        L_0x004c:
            r12 = move-exception
            com.ironsource.q9 r6 = com.ironsource.q9.d()     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r6.a((java.lang.Throwable) r12)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
        L_0x0054:
            r5.setConnectTimeout(r10)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r5.setReadTimeout(r11)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r5.connect()     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            int r4 = r5.getResponseCode()     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r10 = 200(0xc8, float:2.8E-43)
            if (r4 < r10) goto L_0x0076
            r10 = 400(0x190, float:5.6E-43)
            if (r4 < r10) goto L_0x006a
            goto L_0x0076
        L_0x006a:
            java.io.InputStream r3 = r5.getInputStream()     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            byte[] r9 = r7.a(r3)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r2.a((byte[]) r9)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            goto L_0x0097
        L_0x0076:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r10.<init>(r1)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r10.append(r4)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            java.lang.String r11 = " URL: "
            r10.append(r11)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r10.append(r8)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            java.lang.String r11 = " ATTEMPT: "
            r10.append(r11)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r10.append(r9)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            java.lang.String r9 = r10.toString()     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            com.ironsource.sdk.utils.Logger.i(r0, r9)     // Catch:{ MalformedURLException -> 0x0049, URISyntaxException -> 0x0046, SocketTimeoutException -> 0x0043, FileNotFoundException -> 0x0040, Exception -> 0x003d, Error -> 0x003a }
            r4 = 1011(0x3f3, float:1.417E-42)
        L_0x0097:
            if (r3 == 0) goto L_0x009f
            r3.close()     // Catch:{ all -> 0x009d }
            goto L_0x009f
        L_0x009d:
            r9 = move-exception
            goto L_0x00df
        L_0x009f:
            r5.disconnect()     // Catch:{ all -> 0x009d }
            goto L_0x00ef
        L_0x00a3:
            r9 = move-exception
            r5 = r3
            goto L_0x017a
        L_0x00a7:
            r9 = move-exception
            r5 = r3
            goto L_0x00bd
        L_0x00aa:
            r9 = move-exception
            r5 = r3
            goto L_0x00f7
        L_0x00ad:
            r9 = move-exception
            r5 = r3
            goto L_0x011f
        L_0x00b1:
            r9 = move-exception
            r5 = r3
            goto L_0x0130
        L_0x00b5:
            r9 = move-exception
            r5 = r3
            goto L_0x0141
        L_0x00b9:
            r9 = move-exception
            r5 = r3
            goto L_0x0152
        L_0x00bd:
            com.ironsource.q9 r10 = com.ironsource.q9.d()     // Catch:{ all -> 0x0037 }
            r10.a((java.lang.Throwable) r9)     // Catch:{ all -> 0x0037 }
            r4 = 1019(0x3fb, float:1.428E-42)
            java.lang.String r10 = r9.getMessage()     // Catch:{ all -> 0x0037 }
            boolean r10 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x0037 }
            if (r10 != 0) goto L_0x00d7
            java.lang.String r9 = r9.getMessage()     // Catch:{ all -> 0x0037 }
            com.ironsource.sdk.utils.Logger.i(r0, r9)     // Catch:{ all -> 0x0037 }
        L_0x00d7:
            if (r3 == 0) goto L_0x00dc
            r3.close()     // Catch:{ all -> 0x009d }
        L_0x00dc:
            if (r5 == 0) goto L_0x00ef
            goto L_0x009f
        L_0x00df:
            com.ironsource.q9 r10 = com.ironsource.q9.d()
            r10.a((java.lang.Throwable) r9)
            com.ironsource.mediationsdk.logger.IronLog r10 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r9 = r9.toString()
            r10.error(r9)
        L_0x00ef:
            r2.a((java.lang.String) r8)
            r2.a((int) r4)
            goto L_0x0179
        L_0x00f7:
            com.ironsource.q9 r10 = com.ironsource.q9.d()     // Catch:{ all -> 0x0037 }
            r10.a((java.lang.Throwable) r9)     // Catch:{ all -> 0x0037 }
            java.lang.String r10 = r9.getMessage()     // Catch:{ all -> 0x0037 }
            boolean r10 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x0037 }
            if (r10 != 0) goto L_0x010f
            java.lang.String r9 = r9.getMessage()     // Catch:{ all -> 0x0037 }
            com.ironsource.sdk.utils.Logger.i(r0, r9)     // Catch:{ all -> 0x0037 }
        L_0x010f:
            r9 = 1009(0x3f1, float:1.414E-42)
            if (r3 == 0) goto L_0x0119
            r3.close()     // Catch:{ all -> 0x0117 }
            goto L_0x0119
        L_0x0117:
            r10 = move-exception
            goto L_0x0163
        L_0x0119:
            if (r5 == 0) goto L_0x0173
        L_0x011b:
            r5.disconnect()     // Catch:{ all -> 0x0117 }
            goto L_0x0173
        L_0x011f:
            com.ironsource.q9 r10 = com.ironsource.q9.d()     // Catch:{ all -> 0x0037 }
            r10.a((java.lang.Throwable) r9)     // Catch:{ all -> 0x0037 }
            r9 = 1018(0x3fa, float:1.427E-42)
            if (r3 == 0) goto L_0x012d
            r3.close()     // Catch:{ all -> 0x0117 }
        L_0x012d:
            if (r5 == 0) goto L_0x0173
            goto L_0x011b
        L_0x0130:
            com.ironsource.q9 r10 = com.ironsource.q9.d()     // Catch:{ all -> 0x0037 }
            r10.a((java.lang.Throwable) r9)     // Catch:{ all -> 0x0037 }
            r9 = 1008(0x3f0, float:1.413E-42)
            if (r3 == 0) goto L_0x013e
            r3.close()     // Catch:{ all -> 0x0117 }
        L_0x013e:
            if (r5 == 0) goto L_0x0173
            goto L_0x011b
        L_0x0141:
            com.ironsource.q9 r10 = com.ironsource.q9.d()     // Catch:{ all -> 0x0037 }
            r10.a((java.lang.Throwable) r9)     // Catch:{ all -> 0x0037 }
            r9 = 1010(0x3f2, float:1.415E-42)
            if (r3 == 0) goto L_0x014f
            r3.close()     // Catch:{ all -> 0x0117 }
        L_0x014f:
            if (r5 == 0) goto L_0x0173
            goto L_0x011b
        L_0x0152:
            com.ironsource.q9 r10 = com.ironsource.q9.d()     // Catch:{ all -> 0x0037 }
            r10.a((java.lang.Throwable) r9)     // Catch:{ all -> 0x0037 }
            r9 = 1004(0x3ec, float:1.407E-42)
            if (r3 == 0) goto L_0x0160
            r3.close()     // Catch:{ all -> 0x0117 }
        L_0x0160:
            if (r5 == 0) goto L_0x0173
            goto L_0x011b
        L_0x0163:
            com.ironsource.q9 r11 = com.ironsource.q9.d()
            r11.a((java.lang.Throwable) r10)
            com.ironsource.mediationsdk.logger.IronLog r11 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r10 = r10.toString()
            r11.error(r10)
        L_0x0173:
            r2.a((java.lang.String) r8)
            r2.a((int) r9)
        L_0x0179:
            return r2
        L_0x017a:
            if (r3 == 0) goto L_0x0182
            r3.close()     // Catch:{ all -> 0x0180 }
            goto L_0x0182
        L_0x0180:
            r10 = move-exception
            goto L_0x0188
        L_0x0182:
            if (r5 == 0) goto L_0x0198
            r5.disconnect()     // Catch:{ all -> 0x0180 }
            goto L_0x0198
        L_0x0188:
            com.ironsource.q9 r11 = com.ironsource.q9.d()
            r11.a((java.lang.Throwable) r10)
            com.ironsource.mediationsdk.logger.IronLog r11 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r10 = r10.toString()
            r11.error(r10)
        L_0x0198:
            r2.a((java.lang.String) r8)
            r2.a((int) r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.zc.a(java.lang.String, int, int, int, boolean):com.ironsource.eb");
    }

    public boolean a(String str, String str2) throws Exception {
        return IronSourceStorageUtils.renameFile(str, str2);
    }

    public byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr, 0, 8192);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
