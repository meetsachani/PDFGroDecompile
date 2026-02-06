package oOOO0O0O.o00oo0oO;

/* renamed from: oOOO0O0O.o00oo0oO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3308R7N8DF4OVS {
    private final C3310eyd3OXAZgV fetcher;
    private final C3306DxDJysLV5r networkCache;

    public C3308R7N8DF4OVS(C3306DxDJysLV5r dxDJysLV5r, C3310eyd3OXAZgV eyd3oxazgv) {
        this.networkCache = dxDJysLV5r;
        this.fetcher = eyd3oxazgv;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00oOoo0.C3193OooOOo0 HISPj7KHQ7(android.content.Context r10, java.lang.String r11, java.lang.String r12) {
        /*
            r9 = this;
            r0 = 0
            if (r12 == 0) goto L_0x0042
            oOOO0O0O.o00oo0oO.DxDJysLV5r r1 = r9.networkCache
            if (r1 != 0) goto L_0x0008
            goto L_0x0042
        L_0x0008:
            java.io.File r1 = r1.Wja3o2vx62(r11)     // Catch:{ FileNotFoundException -> 0x000e }
            if (r1 != 0) goto L_0x0010
        L_0x000e:
            r1 = r0
            goto L_0x0040
        L_0x0010:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x000e }
            r2.<init>(r1)     // Catch:{ FileNotFoundException -> 0x000e }
            java.lang.String r3 = r1.getAbsolutePath()
            java.lang.String r4 = ".zip"
            boolean r3 = r3.endsWith(r4)
            if (r3 == 0) goto L_0x0024
            com.airbnb.lottie.network.FileExtension r3 = com.airbnb.lottie.network.FileExtension.ZIP
            goto L_0x0035
        L_0x0024:
            java.lang.String r3 = r1.getAbsolutePath()
            java.lang.String r4 = ".gz"
            boolean r3 = r3.endsWith(r4)
            if (r3 == 0) goto L_0x0033
            com.airbnb.lottie.network.FileExtension r3 = com.airbnb.lottie.network.FileExtension.GZIP
            goto L_0x0035
        L_0x0033:
            com.airbnb.lottie.network.FileExtension r3 = com.airbnb.lottie.network.FileExtension.JSON
        L_0x0035:
            r1.getAbsolutePath()
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.HISPj7KHQ7()
            android.util.Pair r1 = new android.util.Pair
            r1.<init>(r3, r2)
        L_0x0040:
            if (r1 != 0) goto L_0x0044
        L_0x0042:
            r1 = r0
            goto L_0x0086
        L_0x0044:
            java.lang.Object r2 = r1.first
            com.airbnb.lottie.network.FileExtension r2 = (com.airbnb.lottie.network.FileExtension) r2
            java.lang.Object r1 = r1.second
            java.io.InputStream r1 = (java.io.InputStream) r1
            int[] r3 = oOOO0O0O.o00oo0oO.C3305BsUTWEAMAI.HISPj7KHQ7
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L_0x0071
            r3 = 2
            if (r2 == r3) goto L_0x005f
            oOOO0O0O.o00oOoo0.OooOOo0 r1 = oOOO0O0O.o00oOoo0.C3178OooO0O0.R7N8DF4OVS(r1, r12)
            goto L_0x007a
        L_0x005f:
            java.util.zip.GZIPInputStream r2 = new java.util.zip.GZIPInputStream     // Catch:{ IOException -> 0x0069 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0069 }
            oOOO0O0O.o00oOoo0.OooOOo0 r1 = oOOO0O0O.o00oOoo0.C3178OooO0O0.R7N8DF4OVS(r2, r12)     // Catch:{ IOException -> 0x0069 }
            goto L_0x007a
        L_0x0069:
            r1 = move-exception
            oOOO0O0O.o00oOoo0.OooOOo0 r2 = new oOOO0O0O.o00oOoo0.OooOOo0
            r2.<init>((java.lang.Throwable) r1)
            r1 = r2
            goto L_0x007a
        L_0x0071:
            java.util.zip.ZipInputStream r2 = new java.util.zip.ZipInputStream
            r2.<init>(r1)
            oOOO0O0O.o00oOoo0.OooOOo0 r1 = oOOO0O0O.o00oOoo0.C3178OooO0O0.OyIbF7L6XB(r10, r2, r12)
        L_0x007a:
            java.lang.Object r2 = r1.Wja3o2vx62()
            if (r2 == 0) goto L_0x0042
            java.lang.Object r1 = r1.Wja3o2vx62()
            oOOO0O0O.o00oOoo0.cWbN6pumKk r1 = (oOOO0O0O.o00oOoo0.C3203cWbN6pumKk) r1
        L_0x0086:
            if (r1 == 0) goto L_0x008e
            oOOO0O0O.o00oOoo0.OooOOo0 r10 = new oOOO0O0O.o00oOoo0.OooOOo0
            r10.<init>((oOOO0O0O.o00oOoo0.C3203cWbN6pumKk) r1)
            return r10
        L_0x008e:
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.HISPj7KHQ7()
            java.lang.String r1 = "LottieFetchResult close failed "
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.HISPj7KHQ7()
            oOOO0O0O.o00oo0oO.eyd3OXAZgV r2 = r9.fetcher     // Catch:{ Exception -> 0x00c5 }
            oOOO0O0O.o00OO0o.OooO0o0 r2 = (oOOO0O0O.o00OO0o.C2264OooO0o0) r2     // Catch:{ Exception -> 0x00c5 }
            oOOO0O0O.o00oo0oO.HISPj7KHQ7 r0 = r2.OooOOo(r11)     // Catch:{ Exception -> 0x00c5 }
            boolean r2 = r0.OyIbF7L6XB()     // Catch:{ Exception -> 0x00c5 }
            if (r2 == 0) goto L_0x00c7
            java.io.InputStream r6 = r0.Wja3o2vx62()     // Catch:{ Exception -> 0x00c5 }
            java.lang.String r7 = r0.eyd3OXAZgV()     // Catch:{ Exception -> 0x00c5 }
            r3 = r9
            r4 = r10
            r5 = r11
            r8 = r12
            oOOO0O0O.o00oOoo0.OooOOo0 r10 = r3.Wja3o2vx62(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00c5 }
            r10.Wja3o2vx62()     // Catch:{ Exception -> 0x00c5 }
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.HISPj7KHQ7()     // Catch:{ Exception -> 0x00c5 }
            r0.close()     // Catch:{ IOException -> 0x00be }
            goto L_0x00e9
        L_0x00be:
            r11 = move-exception
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.DxDJysLV5r(r1, r11)
            goto L_0x00e9
        L_0x00c3:
            r10 = move-exception
            goto L_0x00ea
        L_0x00c5:
            r10 = move-exception
            goto L_0x00d9
        L_0x00c7:
            oOOO0O0O.o00oOoo0.OooOOo0 r10 = new oOOO0O0O.o00oOoo0.OooOOo0     // Catch:{ Exception -> 0x00c5 }
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x00c5 }
            java.lang.String r12 = r0.DxDJysLV5r()     // Catch:{ Exception -> 0x00c5 }
            r11.<init>(r12)     // Catch:{ Exception -> 0x00c5 }
            r10.<init>((java.lang.Throwable) r11)     // Catch:{ Exception -> 0x00c5 }
            r0.close()     // Catch:{ IOException -> 0x00be }
            goto L_0x00e9
        L_0x00d9:
            oOOO0O0O.o00oOoo0.OooOOo0 r11 = new oOOO0O0O.o00oOoo0.OooOOo0     // Catch:{ all -> 0x00c3 }
            r11.<init>((java.lang.Throwable) r10)     // Catch:{ all -> 0x00c3 }
            if (r0 == 0) goto L_0x00e8
            r0.close()     // Catch:{ IOException -> 0x00e4 }
            goto L_0x00e8
        L_0x00e4:
            r10 = move-exception
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.DxDJysLV5r(r1, r10)
        L_0x00e8:
            r10 = r11
        L_0x00e9:
            return r10
        L_0x00ea:
            if (r0 == 0) goto L_0x00f4
            r0.close()     // Catch:{ IOException -> 0x00f0 }
            goto L_0x00f4
        L_0x00f0:
            r11 = move-exception
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.DxDJysLV5r(r1, r11)
        L_0x00f4:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo0oO.C3308R7N8DF4OVS.HISPj7KHQ7(android.content.Context, java.lang.String, java.lang.String):oOOO0O0O.o00oOoo0.OooOOo0");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a2, code lost:
        r0 = r5.networkCache;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00oOoo0.C3193OooOOo0 Wja3o2vx62(android.content.Context r6, java.lang.String r7, java.io.InputStream r8, java.lang.String r9, java.lang.String r10) {
        /*
            r5 = this;
            if (r9 != 0) goto L_0x0004
            java.lang.String r9 = "application/json"
        L_0x0004:
            java.lang.String r0 = "application/zip"
            boolean r0 = r9.contains(r0)
            r1 = 0
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "application/x-zip"
            boolean r0 = r9.contains(r0)
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "application/x-zip-compressed"
            boolean r0 = r9.contains(r0)
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "\\?"
            java.lang.String[] r2 = r7.split(r0)
            r3 = 0
            r2 = r2[r3]
            java.lang.String r4 = ".lottie"
            boolean r2 = r2.endsWith(r4)
            if (r2 == 0) goto L_0x0030
            goto L_0x009b
        L_0x0030:
            java.lang.String r6 = "application/gzip"
            boolean r6 = r9.contains(r6)
            if (r6 != 0) goto L_0x0072
            java.lang.String r6 = "application/x-gzip"
            boolean r6 = r9.contains(r6)
            if (r6 != 0) goto L_0x0072
            java.lang.String[] r6 = r7.split(r0)
            r6 = r6[r3]
            java.lang.String r9 = ".tgs"
            boolean r6 = r6.endsWith(r9)
            if (r6 == 0) goto L_0x004f
            goto L_0x0072
        L_0x004f:
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.HISPj7KHQ7()
            com.airbnb.lottie.network.FileExtension r6 = com.airbnb.lottie.network.FileExtension.JSON
            if (r10 == 0) goto L_0x006d
            oOOO0O0O.o00oo0oO.DxDJysLV5r r9 = r5.networkCache
            if (r9 != 0) goto L_0x005b
            goto L_0x006d
        L_0x005b:
            java.io.File r8 = r9.DxDJysLV5r(r7, r8, r6)
            java.io.FileInputStream r9 = new java.io.FileInputStream
            java.lang.String r8 = r8.getAbsolutePath()
            r9.<init>(r8)
            oOOO0O0O.o00oOoo0.OooOOo0 r8 = oOOO0O0O.o00oOoo0.C3178OooO0O0.R7N8DF4OVS(r9, r7)
            goto L_0x00c6
        L_0x006d:
            oOOO0O0O.o00oOoo0.OooOOo0 r8 = oOOO0O0O.o00oOoo0.C3178OooO0O0.R7N8DF4OVS(r8, r1)
            goto L_0x00c6
        L_0x0072:
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.HISPj7KHQ7()
            com.airbnb.lottie.network.FileExtension r6 = com.airbnb.lottie.network.FileExtension.GZIP
            if (r10 == 0) goto L_0x0091
            oOOO0O0O.o00oo0oO.DxDJysLV5r r9 = r5.networkCache
            if (r9 != 0) goto L_0x007e
            goto L_0x0091
        L_0x007e:
            java.io.File r8 = r9.DxDJysLV5r(r7, r8, r6)
            java.util.zip.GZIPInputStream r9 = new java.util.zip.GZIPInputStream
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r8)
            r9.<init>(r0)
            oOOO0O0O.o00oOoo0.OooOOo0 r8 = oOOO0O0O.o00oOoo0.C3178OooO0O0.R7N8DF4OVS(r9, r7)
            goto L_0x00c6
        L_0x0091:
            java.util.zip.GZIPInputStream r9 = new java.util.zip.GZIPInputStream
            r9.<init>(r8)
            oOOO0O0O.o00oOoo0.OooOOo0 r8 = oOOO0O0O.o00oOoo0.C3178OooO0O0.R7N8DF4OVS(r9, r1)
            goto L_0x00c6
        L_0x009b:
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.HISPj7KHQ7()
            com.airbnb.lottie.network.FileExtension r9 = com.airbnb.lottie.network.FileExtension.ZIP
            if (r10 == 0) goto L_0x00bb
            oOOO0O0O.o00oo0oO.DxDJysLV5r r0 = r5.networkCache
            if (r0 != 0) goto L_0x00a7
            goto L_0x00bb
        L_0x00a7:
            java.io.File r8 = r0.DxDJysLV5r(r7, r8, r9)
            java.util.zip.ZipInputStream r0 = new java.util.zip.ZipInputStream
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r8)
            r0.<init>(r1)
            oOOO0O0O.o00oOoo0.OooOOo0 r6 = oOOO0O0O.o00oOoo0.C3178OooO0O0.OyIbF7L6XB(r6, r0, r7)
        L_0x00b9:
            r8 = r6
            goto L_0x00c5
        L_0x00bb:
            java.util.zip.ZipInputStream r0 = new java.util.zip.ZipInputStream
            r0.<init>(r8)
            oOOO0O0O.o00oOoo0.OooOOo0 r6 = oOOO0O0O.o00oOoo0.C3178OooO0O0.OyIbF7L6XB(r6, r0, r1)
            goto L_0x00b9
        L_0x00c5:
            r6 = r9
        L_0x00c6:
            if (r10 == 0) goto L_0x0123
            java.lang.Object r9 = r8.Wja3o2vx62()
            if (r9 == 0) goto L_0x0123
            oOOO0O0O.o00oo0oO.DxDJysLV5r r9 = r5.networkCache
            if (r9 == 0) goto L_0x0123
            r10 = 1
            java.lang.String r6 = oOOO0O0O.o00oo0oO.C3306DxDJysLV5r.HISPj7KHQ7(r7, r6, r10)
            java.io.File r7 = new java.io.File
            java.io.File r9 = r9.eyd3OXAZgV()
            r7.<init>(r9, r6)
            java.lang.String r6 = r7.getAbsolutePath()
            java.lang.String r9 = ".temp"
            java.lang.String r10 = ""
            java.lang.String r6 = r6.replace(r9, r10)
            java.io.File r9 = new java.io.File
            r9.<init>(r6)
            boolean r6 = r7.renameTo(r9)
            r9.toString()
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.HISPj7KHQ7()
            if (r6 != 0) goto L_0x0123
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r10 = "Unable to rename cache file "
            r6.<init>(r10)
            java.lang.String r7 = r7.getAbsolutePath()
            r6.append(r7)
            java.lang.String r7 = " to "
            r6.append(r7)
            java.lang.String r7 = r9.getAbsolutePath()
            r6.append(r7)
            java.lang.String r7 = "."
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.eyd3OXAZgV(r6)
        L_0x0123:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo0oO.C3308R7N8DF4OVS.Wja3o2vx62(android.content.Context, java.lang.String, java.io.InputStream, java.lang.String, java.lang.String):oOOO0O0O.o00oOoo0.OooOOo0");
    }
}
