package oOOO0O0O.o0oo0ooo;

import java.util.ArrayList;
import java.util.Hashtable;
import oOOO0O0O.o0ooO0O.C6686BsUTWEAMAI;
import oOOO0O0O.o0ooO0O.C6687DxDJysLV5r;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

/* renamed from: oOOO0O0O.o0oo0ooo.OooO0O0  reason: case insensitive filesystem */
public final class C6640OooO0O0 {
    private static final C6687DxDJysLV5r LOGGER = C6686BsUTWEAMAI.HISPj7KHQ7();
    private static String[] TTFamilyOrder = {C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER, "1", "1033", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER, "0", "1033", "1", "0", "0", "0", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER, "0"};
    private final Hashtable<String, ArrayList<String>> fontFamilies;
    private final Hashtable<String, String> trueTypeFonts;

    public C6640OooO0O0() {
        Hashtable<String, String> hashtable = new Hashtable<>();
        this.trueTypeFonts = hashtable;
        Hashtable<String, ArrayList<String>> hashtable2 = new Hashtable<>();
        this.fontFamilies = hashtable2;
        hashtable.put("Courier".toLowerCase(), "Courier");
        hashtable.put("Courier-Bold".toLowerCase(), "Courier-Bold");
        hashtable.put("Courier-Oblique".toLowerCase(), "Courier-Oblique");
        hashtable.put("Courier-BoldOblique".toLowerCase(), "Courier-BoldOblique");
        hashtable.put("Helvetica".toLowerCase(), "Helvetica");
        hashtable.put("Helvetica-Bold".toLowerCase(), "Helvetica-Bold");
        hashtable.put("Helvetica-Oblique".toLowerCase(), "Helvetica-Oblique");
        hashtable.put("Helvetica-BoldOblique".toLowerCase(), "Helvetica-BoldOblique");
        hashtable.put("Symbol".toLowerCase(), "Symbol");
        hashtable.put("Times-Roman".toLowerCase(), "Times-Roman");
        hashtable.put("Times-Bold".toLowerCase(), "Times-Bold");
        hashtable.put("Times-Italic".toLowerCase(), "Times-Italic");
        hashtable.put("Times-BoldItalic".toLowerCase(), "Times-BoldItalic");
        hashtable.put("ZapfDingbats".toLowerCase(), "ZapfDingbats");
        ArrayList arrayList = new ArrayList();
        arrayList.add("Courier");
        arrayList.add("Courier-Bold");
        arrayList.add("Courier-Oblique");
        arrayList.add("Courier-BoldOblique");
        hashtable2.put("Courier".toLowerCase(), arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Helvetica");
        arrayList2.add("Helvetica-Bold");
        arrayList2.add("Helvetica-Oblique");
        arrayList2.add("Helvetica-BoldOblique");
        hashtable2.put("Helvetica".toLowerCase(), arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("Symbol");
        hashtable2.put("Symbol".toLowerCase(), arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add("Times-Roman");
        arrayList4.add("Times-Bold");
        arrayList4.add("Times-Italic");
        arrayList4.add("Times-BoldItalic");
        hashtable2.put("Times".toLowerCase(), arrayList4);
        hashtable2.put("Times-Roman".toLowerCase(), arrayList4);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add("ZapfDingbats");
        hashtable2.put("ZapfDingbats".toLowerCase(), arrayList5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000f, code lost:
        r6 = r12.trueTypeFonts.get(r13.toLowerCase());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.itextpdf.text.pdf.HISPj7KHQ7 HISPj7KHQ7(java.lang.String r13, java.lang.String r14, boolean r15) {
        /*
            r12 = this;
            r5 = 1
            r4 = 0
            r9 = 1
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r9
            com.itextpdf.text.pdf.HISPj7KHQ7 r0 = com.itextpdf.text.pdf.HISPj7KHQ7.DxDJysLV5r(r0, r1, r2, r3, r4, r5)     // Catch:{ DocumentException -> 0x000c }
            goto L_0x000d
        L_0x000c:
            r0 = 0
        L_0x000d:
            if (r0 != 0) goto L_0x0026
            java.util.Hashtable<java.lang.String, java.lang.String> r1 = r12.trueTypeFonts
            java.lang.String r13 = r13.toLowerCase()
            java.lang.Object r13 = r1.get(r13)
            r6 = r13
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x0026
            r11 = 0
            r10 = 0
            r7 = r14
            r8 = r15
            com.itextpdf.text.pdf.HISPj7KHQ7 r0 = com.itextpdf.text.pdf.HISPj7KHQ7.DxDJysLV5r(r6, r7, r8, r9, r10, r11)
        L_0x0026:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0ooo.C6640OooO0O0.HISPj7KHQ7(java.lang.String, java.lang.String, boolean):com.itextpdf.text.pdf.HISPj7KHQ7");
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0066 A[Catch:{ all -> 0x005c }, LOOP:0: B:12:0x002d->B:30:0x0066, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0064 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0oo0ooo.C6659OyIbF7L6XB Wja3o2vx62(java.lang.String r15, java.lang.String r16, boolean r17, float r18, int r19, oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7 r20) {
        /*
            r14 = this;
            r1 = r14
            r0 = r18
            r2 = r19
            r3 = r20
            if (r15 != 0) goto L_0x0012
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r4 = new oOOO0O0O.o0oo0ooo.OyIbF7L6XB
            com.itextpdf.text.Font$FontFamily r5 = com.itextpdf.text.Font$FontFamily.UNDEFINED
            r4.<init>((com.itextpdf.text.Font$FontFamily) r5, (float) r0, (int) r2, (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r3)
            goto L_0x00a0
        L_0x0012:
            java.lang.String r4 = r15.toLowerCase()
            java.util.Hashtable<java.lang.String, java.util.ArrayList<java.lang.String>> r5 = r1.fontFamilies
            java.lang.Object r4 = r5.get(r4)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L_0x0078
            monitor-enter(r4)
            r5 = 0
            r6 = -1
            if (r2 != r6) goto L_0x0027
            r7 = r5
            goto L_0x0028
        L_0x0027:
            r7 = r2
        L_0x0028:
            java.util.Iterator r8 = r4.iterator()     // Catch:{ all -> 0x005c }
            r9 = r5
        L_0x002d:
            boolean r10 = r8.hasNext()     // Catch:{ all -> 0x005c }
            if (r10 == 0) goto L_0x0068
            java.lang.Object r9 = r8.next()     // Catch:{ all -> 0x005c }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x005c }
            java.lang.String r10 = r9.toLowerCase()     // Catch:{ all -> 0x005c }
            java.lang.String r11 = "bold"
            int r11 = r10.indexOf(r11)     // Catch:{ all -> 0x005c }
            r12 = 1
            if (r11 == r6) goto L_0x0048
            r11 = r12
            goto L_0x0049
        L_0x0048:
            r11 = r5
        L_0x0049:
            java.lang.String r13 = "italic"
            int r13 = r10.indexOf(r13)     // Catch:{ all -> 0x005c }
            if (r13 != r6) goto L_0x005e
            java.lang.String r13 = "oblique"
            int r10 = r10.indexOf(r13)     // Catch:{ all -> 0x005c }
            if (r10 == r6) goto L_0x005a
            goto L_0x005e
        L_0x005a:
            r10 = r11
            goto L_0x0060
        L_0x005c:
            r0 = move-exception
            goto L_0x0076
        L_0x005e:
            r10 = r11 | 2
        L_0x0060:
            r11 = r7 & 3
            if (r11 != r10) goto L_0x0066
            r5 = r12
            goto L_0x006a
        L_0x0066:
            r9 = r10
            goto L_0x002d
        L_0x0068:
            r10 = r9
            r9 = r15
        L_0x006a:
            if (r2 == r6) goto L_0x0070
            if (r5 == 0) goto L_0x0070
            int r5 = ~r10     // Catch:{ all -> 0x005c }
            r2 = r2 & r5
        L_0x0070:
            monitor-exit(r4)     // Catch:{ all -> 0x005c }
        L_0x0071:
            r4 = r16
            r5 = r17
            goto L_0x007a
        L_0x0076:
            monitor-exit(r4)     // Catch:{ all -> 0x005c }
            throw r0
        L_0x0078:
            r9 = r15
            goto L_0x0071
        L_0x007a:
            com.itextpdf.text.pdf.HISPj7KHQ7 r4 = r14.HISPj7KHQ7(r9, r4, r5)     // Catch:{ DocumentException -> 0x0088, IOException -> 0x0099, NullPointerException -> 0x0091 }
            if (r4 != 0) goto L_0x008a
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r4 = new oOOO0O0O.o0oo0ooo.OyIbF7L6XB     // Catch:{ DocumentException -> 0x0088, IOException -> 0x0099, NullPointerException -> 0x0091 }
            com.itextpdf.text.Font$FontFamily r5 = com.itextpdf.text.Font$FontFamily.UNDEFINED     // Catch:{ DocumentException -> 0x0088, IOException -> 0x0099, NullPointerException -> 0x0091 }
            r4.<init>((com.itextpdf.text.Font$FontFamily) r5, (float) r0, (int) r2, (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r3)     // Catch:{ DocumentException -> 0x0088, IOException -> 0x0099, NullPointerException -> 0x0091 }
            goto L_0x00a0
        L_0x0088:
            r0 = move-exception
            goto L_0x00a1
        L_0x008a:
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r5 = new oOOO0O0O.o0oo0ooo.OyIbF7L6XB
            r5.<init>((com.itextpdf.text.pdf.HISPj7KHQ7) r4, (float) r0, (int) r2, (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r3)
            r4 = r5
            goto L_0x00a0
        L_0x0091:
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r4 = new oOOO0O0O.o0oo0ooo.OyIbF7L6XB
            com.itextpdf.text.Font$FontFamily r5 = com.itextpdf.text.Font$FontFamily.UNDEFINED
            r4.<init>((com.itextpdf.text.Font$FontFamily) r5, (float) r0, (int) r2, (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r3)
            goto L_0x00a0
        L_0x0099:
            oOOO0O0O.o0oo0ooo.OyIbF7L6XB r4 = new oOOO0O0O.o0oo0ooo.OyIbF7L6XB
            com.itextpdf.text.Font$FontFamily r5 = com.itextpdf.text.Font$FontFamily.UNDEFINED
            r4.<init>((com.itextpdf.text.Font$FontFamily) r5, (float) r0, (int) r2, (oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7) r3)
        L_0x00a0:
            return r4
        L_0x00a1:
            com.itextpdf.text.ExceptionConverter r2 = new com.itextpdf.text.ExceptionConverter
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0ooo.C6640OooO0O0.Wja3o2vx62(java.lang.String, java.lang.String, boolean, float, int, oOOO0O0O.o0oo0ooo.HISPj7KHQ7):oOOO0O0O.o0oo0ooo.OyIbF7L6XB");
    }
}
