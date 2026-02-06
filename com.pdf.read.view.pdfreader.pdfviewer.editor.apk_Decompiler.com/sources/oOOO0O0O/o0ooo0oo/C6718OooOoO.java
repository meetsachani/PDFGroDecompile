package oOOO0O0O.o0ooO0OO;

import java.util.HashMap;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOoO  reason: case insensitive filesystem */
public abstract class C6718OooOoO {
    private static HashMap<String, int[]> names2unicode = new HashMap<>();
    private static HashMap<Integer, String> unicode2names = new HashMap<>();

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00be A[SYNTHETIC, Splitter:B:38:0x00be] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c4 A[SYNTHETIC, Splitter:B:42:0x00c4] */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    static {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            unicode2names = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            names2unicode = r0
            r0 = 0
            java.lang.String r1 = "com/itextpdf/text/pdf/fonts/glyphlist.txt"
            java.lang.Class<oOOO0O0O.o0ooO0o.HISPj7KHQ7> r2 = oOOO0O0O.o0ooO0o.C6783HISPj7KHQ7.class
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch:{ Exception -> 0x0089 }
            java.io.InputStream r1 = oOOO0O0O.o0ooO00o.C6676OooO0o.o00oO0O(r2, r1)     // Catch:{ Exception -> 0x0089 }
            if (r1 == 0) goto L_0x009a
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch:{ Exception -> 0x0090, all -> 0x008b }
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0090, all -> 0x008b }
            r3.<init>()     // Catch:{ Exception -> 0x0090, all -> 0x008b }
        L_0x0026:
            int r4 = r1.read(r2)     // Catch:{ Exception -> 0x0090, all -> 0x008b }
            if (r4 >= 0) goto L_0x0095
            r1.close()     // Catch:{ Exception -> 0x0090, all -> 0x008b }
            byte[] r1 = r3.toByteArray()     // Catch:{ Exception -> 0x0089 }
            java.lang.String r1 = oOOO0O0O.o0ooO0OO.C6752Oooooo0.DxDJysLV5r(r0, r1)     // Catch:{ Exception -> 0x0089 }
            java.util.StringTokenizer r2 = new java.util.StringTokenizer     // Catch:{ Exception -> 0x0089 }
            java.lang.String r3 = "\r\n"
            r2.<init>(r1, r3)     // Catch:{ Exception -> 0x0089 }
        L_0x003e:
            boolean r1 = r2.hasMoreTokens()     // Catch:{ Exception -> 0x0089 }
            if (r1 == 0) goto L_0x00c1
            java.lang.String r1 = r2.nextToken()     // Catch:{ Exception -> 0x0089 }
            java.lang.String r3 = "#"
            boolean r3 = r1.startsWith(r3)     // Catch:{ Exception -> 0x0089 }
            if (r3 == 0) goto L_0x0051
            goto L_0x003e
        L_0x0051:
            java.util.StringTokenizer r3 = new java.util.StringTokenizer     // Catch:{ Exception -> 0x0089 }
            java.lang.String r4 = " ;\r\n\t\f"
            r3.<init>(r1, r4)     // Catch:{ Exception -> 0x0089 }
            boolean r1 = r3.hasMoreTokens()     // Catch:{ Exception -> 0x0089 }
            if (r1 != 0) goto L_0x005f
            goto L_0x003e
        L_0x005f:
            java.lang.String r1 = r3.nextToken()     // Catch:{ Exception -> 0x0089 }
            boolean r4 = r3.hasMoreTokens()     // Catch:{ Exception -> 0x0089 }
            if (r4 != 0) goto L_0x006a
            goto L_0x003e
        L_0x006a:
            java.lang.String r3 = r3.nextToken()     // Catch:{ Exception -> 0x0089 }
            r4 = 16
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3, r4)     // Catch:{ Exception -> 0x0089 }
            java.util.HashMap<java.lang.Integer, java.lang.String> r4 = unicode2names     // Catch:{ Exception -> 0x0089 }
            r4.put(r3, r1)     // Catch:{ Exception -> 0x0089 }
            java.util.HashMap<java.lang.String, int[]> r4 = names2unicode     // Catch:{ Exception -> 0x0089 }
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x0089 }
            int[] r3 = new int[]{r3}     // Catch:{ Exception -> 0x0089 }
            r4.put(r1, r3)     // Catch:{ Exception -> 0x0089 }
            goto L_0x003e
        L_0x0087:
            r1 = move-exception
            goto L_0x00c2
        L_0x0089:
            r1 = move-exception
            goto L_0x00a2
        L_0x008b:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L_0x00c2
        L_0x0090:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L_0x00a2
        L_0x0095:
            r5 = 0
            r3.write(r2, r5, r4)     // Catch:{ Exception -> 0x0090, all -> 0x008b }
            goto L_0x0026
        L_0x009a:
            java.lang.String r0 = "glyphlist.txt not found as resource. (It must exist as resource in the package com.itextpdf.text.pdf.fonts)"
            java.lang.Exception r2 = new java.lang.Exception     // Catch:{ Exception -> 0x0090, all -> 0x008b }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0090, all -> 0x008b }
            throw r2     // Catch:{ Exception -> 0x0090, all -> 0x008b }
        L_0x00a2:
            java.io.PrintStream r2 = java.lang.System.err     // Catch:{ all -> 0x0087 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0087 }
            r3.<init>()     // Catch:{ all -> 0x0087 }
            java.lang.String r4 = "glyphlist.txt loading error: "
            r3.append(r4)     // Catch:{ all -> 0x0087 }
            java.lang.String r1 = r1.getMessage()     // Catch:{ all -> 0x0087 }
            r3.append(r1)     // Catch:{ all -> 0x0087 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0087 }
            r2.println(r1)     // Catch:{ all -> 0x0087 }
            if (r0 == 0) goto L_0x00c1
            r0.close()     // Catch:{ Exception -> 0x00c1 }
        L_0x00c1:
            return
        L_0x00c2:
            if (r0 == 0) goto L_0x00c7
            r0.close()     // Catch:{ Exception -> 0x00c7 }
        L_0x00c7:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6718OooOoO.<clinit>():void");
    }

    public static int[] HISPj7KHQ7(String str) {
        int[] iArr = names2unicode.get(str);
        if (iArr == null && str.length() == 7 && str.toLowerCase().startsWith("uni")) {
            try {
                return new int[]{Integer.parseInt(str.substring(3), 16)};
            } catch (Exception unused) {
            }
        }
        return iArr;
    }

    public static String Wja3o2vx62(int i) {
        return unicode2names.get(Integer.valueOf(i));
    }
}
