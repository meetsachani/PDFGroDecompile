package oOOO0O0O.o0ooO0oO;

import com.itextpdf.text.pdf.PdfName;

/* renamed from: oOOO0O0O.o0ooO0oO.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6788BsUTWEAMAI {
    private static final PdfName CMAPNAME = new PdfName("CMapName");
    private static final String DEF = "def";
    private static final String ENDBFCHAR = "endbfchar";
    private static final String ENDBFRANGE = "endbfrange";
    private static final String ENDCIDCHAR = "endcidchar";
    private static final String ENDCIDRANGE = "endcidrange";
    private static final int MAXLEVEL = 10;
    private static final String USECMAP = "usecmap";

    /* JADX WARNING: Can't wrap try/catch for region: R(6:7|8|(3:9|(2:11|12)(0)|14)|14|15|(2:82|17)(2:18|(4:39|40|41|(4:47|(3:49|(2:51|96)(1:97)|52)|89|81)(2:53|(4:59|(3:61|(2:63|(2:65|98)(1:100))(1:99)|66)|90|81)(3:67|(2:73|94)|81)))(3:24|(2:26|84)(2:29|(2:31|85)(2:32|(2:34|86)(2:35|(3:37|38|88)(1:87))))|81))) */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0165, code lost:
        r2 = r2 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0167, code lost:
        if (r2 < 0) goto L_0x0169;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0015 */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0015 A[LOOP:0: B:7:0x0015->B:81:0x0015, LOOP_START, PHI: r2 
      PHI: (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:6:0x0013, B:81:0x0015] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:7:0x0015] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(java.lang.String r9, oOOO0O0O.o0ooO0oO.C6790HISPj7KHQ7 r10, oOOO0O0O.o0ooO00O.C6668Wja3o2vx62 r11, int r12) {
        /*
            r0 = 10
            if (r12 < r0) goto L_0x0005
            return
        L_0x0005:
            oOOO0O0O.o0ooO0OO.Oooo0oo r9 = r11.BsUTWEAMAI(r9)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x006f }
            r0.<init>()     // Catch:{ all -> 0x006f }
            oOOO0O0O.o0ooO0OO.OoooOOo r1 = new oOOO0O0O.o0ooO0OO.OoooOOo     // Catch:{ all -> 0x006f }
            r1.<init>(r9)     // Catch:{ all -> 0x006f }
            r2 = 50
        L_0x0015:
            r0.clear()     // Catch:{ Exception -> 0x0165 }
        L_0x0018:
            com.itextpdf.text.pdf.PdfObject r3 = r1.HISPj7KHQ7()     // Catch:{ Exception -> 0x0165 }
            if (r3 == 0) goto L_0x0029
            r0.add(r3)     // Catch:{ Exception -> 0x0165 }
            int r3 = r3.type()     // Catch:{ Exception -> 0x0165 }
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 != r4) goto L_0x0018
        L_0x0029:
            boolean r3 = r0.isEmpty()     // Catch:{ all -> 0x006f }
            if (r3 == 0) goto L_0x0031
            goto L_0x0169
        L_0x0031:
            int r3 = r0.size()     // Catch:{ all -> 0x006f }
            r4 = 1
            int r3 = r3 - r4
            java.lang.Object r3 = r0.get(r3)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfObject r3 = (com.itextpdf.text.pdf.PdfObject) r3     // Catch:{ all -> 0x006f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x006f }
            r5 = 3
            r6 = 0
            if (r12 != 0) goto L_0x00b6
            int r7 = r0.size()     // Catch:{ all -> 0x006f }
            if (r7 != r5) goto L_0x00b6
            java.lang.String r7 = "def"
            boolean r7 = r3.equals(r7)     // Catch:{ all -> 0x006f }
            if (r7 == 0) goto L_0x00b6
            java.lang.Object r3 = r0.get(r6)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfObject r3 = (com.itextpdf.text.pdf.PdfObject) r3     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.REGISTRY     // Catch:{ all -> 0x006f }
            boolean r5 = r5.equals(r3)     // Catch:{ all -> 0x006f }
            if (r5 == 0) goto L_0x0072
            java.lang.Object r3 = r0.get(r4)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfObject r3 = (com.itextpdf.text.pdf.PdfObject) r3     // Catch:{ all -> 0x006f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x006f }
            r10.SJowARcXwM(r3)     // Catch:{ all -> 0x006f }
            goto L_0x0015
        L_0x006f:
            r10 = move-exception
            goto L_0x016d
        L_0x0072:
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.ORDERING     // Catch:{ all -> 0x006f }
            boolean r5 = r5.equals(r3)     // Catch:{ all -> 0x006f }
            if (r5 == 0) goto L_0x0088
            java.lang.Object r3 = r0.get(r4)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfObject r3 = (com.itextpdf.text.pdf.PdfObject) r3     // Catch:{ all -> 0x006f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x006f }
            r10.cWbN6pumKk(r3)     // Catch:{ all -> 0x006f }
            goto L_0x0015
        L_0x0088:
            com.itextpdf.text.pdf.PdfName r5 = CMAPNAME     // Catch:{ all -> 0x006f }
            boolean r5 = r5.equals(r3)     // Catch:{ all -> 0x006f }
            if (r5 == 0) goto L_0x009f
            java.lang.Object r3 = r0.get(r4)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfObject r3 = (com.itextpdf.text.pdf.PdfObject) r3     // Catch:{ all -> 0x006f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x006f }
            r10.R7N8DF4OVS(r3)     // Catch:{ all -> 0x006f }
            goto L_0x0015
        L_0x009f:
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.SUPPLEMENT     // Catch:{ all -> 0x006f }
            boolean r3 = r5.equals(r3)     // Catch:{ all -> 0x006f }
            if (r3 == 0) goto L_0x0015
            java.lang.Object r3 = r0.get(r4)     // Catch:{ Exception -> 0x0015 }
            com.itextpdf.text.pdf.PdfNumber r3 = (com.itextpdf.text.pdf.PdfNumber) r3     // Catch:{ Exception -> 0x0015 }
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x0015 }
            r10.OyIbF7L6XB(r3)     // Catch:{ Exception -> 0x0015 }
            goto L_0x0015
        L_0x00b6:
            java.lang.String r4 = "endcidchar"
            boolean r4 = r3.equals(r4)     // Catch:{ all -> 0x006f }
            r7 = 2
            if (r4 != 0) goto L_0x00c7
            java.lang.String r4 = "endbfchar"
            boolean r4 = r3.equals(r4)     // Catch:{ all -> 0x006f }
            if (r4 == 0) goto L_0x00f0
        L_0x00c7:
            int r4 = r0.size()     // Catch:{ all -> 0x006f }
            if (r4 < r5) goto L_0x00f0
            int r3 = r0.size()     // Catch:{ all -> 0x006f }
            int r3 = r3 - r7
        L_0x00d2:
            if (r6 >= r3) goto L_0x0015
            java.lang.Object r4 = r0.get(r6)     // Catch:{ all -> 0x006f }
            boolean r4 = r4 instanceof com.itextpdf.text.pdf.PdfString     // Catch:{ all -> 0x006f }
            if (r4 == 0) goto L_0x00ed
            java.lang.Object r4 = r0.get(r6)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfString r4 = (com.itextpdf.text.pdf.PdfString) r4     // Catch:{ all -> 0x006f }
            int r5 = r6 + 1
            java.lang.Object r5 = r0.get(r5)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfObject r5 = (com.itextpdf.text.pdf.PdfObject) r5     // Catch:{ all -> 0x006f }
            r10.HISPj7KHQ7(r4, r5)     // Catch:{ all -> 0x006f }
        L_0x00ed:
            int r6 = r6 + 2
            goto L_0x00d2
        L_0x00f0:
            java.lang.String r4 = "endcidrange"
            boolean r4 = r3.equals(r4)     // Catch:{ all -> 0x006f }
            if (r4 != 0) goto L_0x0100
            java.lang.String r4 = "endbfrange"
            boolean r4 = r3.equals(r4)     // Catch:{ all -> 0x006f }
            if (r4 == 0) goto L_0x013a
        L_0x0100:
            int r4 = r0.size()     // Catch:{ all -> 0x006f }
            r8 = 4
            if (r4 < r8) goto L_0x013a
            int r3 = r0.size()     // Catch:{ all -> 0x006f }
            int r3 = r3 - r5
        L_0x010c:
            if (r6 >= r3) goto L_0x0015
            java.lang.Object r4 = r0.get(r6)     // Catch:{ all -> 0x006f }
            boolean r4 = r4 instanceof com.itextpdf.text.pdf.PdfString     // Catch:{ all -> 0x006f }
            if (r4 == 0) goto L_0x0137
            int r4 = r6 + 1
            java.lang.Object r5 = r0.get(r4)     // Catch:{ all -> 0x006f }
            boolean r5 = r5 instanceof com.itextpdf.text.pdf.PdfString     // Catch:{ all -> 0x006f }
            if (r5 == 0) goto L_0x0137
            java.lang.Object r5 = r0.get(r6)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfString r5 = (com.itextpdf.text.pdf.PdfString) r5     // Catch:{ all -> 0x006f }
            java.lang.Object r4 = r0.get(r4)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfString r4 = (com.itextpdf.text.pdf.PdfString) r4     // Catch:{ all -> 0x006f }
            int r7 = r6 + 2
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfObject r7 = (com.itextpdf.text.pdf.PdfObject) r7     // Catch:{ all -> 0x006f }
            r10.Wja3o2vx62(r5, r4, r7)     // Catch:{ all -> 0x006f }
        L_0x0137:
            int r6 = r6 + 3
            goto L_0x010c
        L_0x013a:
            java.lang.String r4 = "usecmap"
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x006f }
            if (r3 == 0) goto L_0x0015
            int r3 = r0.size()     // Catch:{ all -> 0x006f }
            if (r3 != r7) goto L_0x0015
            java.lang.Object r3 = r0.get(r6)     // Catch:{ all -> 0x006f }
            boolean r3 = r3 instanceof com.itextpdf.text.pdf.PdfName     // Catch:{ all -> 0x006f }
            if (r3 == 0) goto L_0x0015
            java.lang.Object r3 = r0.get(r6)     // Catch:{ all -> 0x006f }
            com.itextpdf.text.pdf.PdfObject r3 = (com.itextpdf.text.pdf.PdfObject) r3     // Catch:{ all -> 0x006f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x006f }
            java.lang.String r3 = com.itextpdf.text.pdf.PdfName.decodeName(r3)     // Catch:{ all -> 0x006f }
            int r4 = r12 + 1
            HISPj7KHQ7(r3, r10, r11, r4)     // Catch:{ all -> 0x006f }
            goto L_0x0015
        L_0x0165:
            int r2 = r2 + -1
            if (r2 >= 0) goto L_0x0015
        L_0x0169:
            r9.eyd3OXAZgV()
            return
        L_0x016d:
            r9.eyd3OXAZgV()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0oO.C6788BsUTWEAMAI.HISPj7KHQ7(java.lang.String, oOOO0O0O.o0ooO0oO.HISPj7KHQ7, oOOO0O0O.o0ooO00O.Wja3o2vx62, int):void");
    }
}
