package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.cWbN6pumKk;
import java.io.FileOutputStream;
import java.util.Map;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooo00O.C6828HISPj7KHQ7;

public final class o00000O0 {
    public final cWbN6pumKk HISPj7KHQ7;
    private Map<String, String> moreInfo;
    private C6828HISPj7KHQ7 verification;

    public o00000O0(o000000O o000000o, FileOutputStream fileOutputStream) {
        this.HISPj7KHQ7 = new cWbN6pumKk(o000000o, fileOutputStream);
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x033f  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0359  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0373  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0382  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0387  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x038a A[SYNTHETIC, Splitter:B:120:0x038a] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x03de  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x03e1  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0440  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x02d2  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r16 = this;
            r0 = r16
            java.lang.String r1 = "http://ns.adobe.com/xap/1.0/"
            com.itextpdf.text.pdf.cWbN6pumKk r2 = r0.HISPj7KHQ7
            boolean r3 = r2.o000o0O0
            if (r3 == 0) goto L_0x000b
            return
        L_0x000b:
            java.util.Map<java.lang.String, java.lang.String> r4 = r0.moreInfo
            if (r3 == 0) goto L_0x0011
            goto L_0x04c3
        L_0x0011:
            java.util.HashSet r3 = r2.o000o0O
            boolean r5 = r3.isEmpty()
            oOOO0O0O.o0ooO0OO.o000000O r6 = r2.o000o00O
            if (r5 == 0) goto L_0x001d
            goto L_0x00f0
        L_0x001d:
            com.itextpdf.text.pdf.PdfDictionary r5 = r6.SJowARcXwM
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.ACROFORM
            com.itextpdf.text.pdf.PdfObject r8 = r5.get(r7)
            com.itextpdf.text.pdf.PdfObject r8 = oOOO0O0O.o0ooO0OO.o000000O.OooO0o(r8, r5)
            com.itextpdf.text.pdf.PdfDictionary r8 = (com.itextpdf.text.pdf.PdfDictionary) r8
            if (r8 != 0) goto L_0x0038
            com.itextpdf.text.pdf.PdfDictionary r8 = new com.itextpdf.text.pdf.PdfDictionary
            r8.<init>()
            r5.put(r7, r8)
            r2.Oooo0oO(r5)
        L_0x0038:
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.DR
            com.itextpdf.text.pdf.PdfObject r7 = r8.get(r5)
            com.itextpdf.text.pdf.PdfObject r7 = oOOO0O0O.o0ooO0OO.o000000O.OooO0o(r7, r8)
            com.itextpdf.text.pdf.PdfDictionary r7 = (com.itextpdf.text.pdf.PdfDictionary) r7
            if (r7 != 0) goto L_0x0051
            com.itextpdf.text.pdf.PdfDictionary r7 = new com.itextpdf.text.pdf.PdfDictionary
            r7.<init>()
            r8.put(r5, r7)
            r2.Oooo0oO(r8)
        L_0x0051:
            r2.Oooo0oO(r7)
            java.util.Iterator r3 = r3.iterator()
        L_0x0058:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x006e
            java.lang.Object r5 = r3.next()
            oOOO0O0O.o0ooO0OO.o00000Oo r5 = (oOOO0O0O.o0ooO0OO.C6762o00000Oo) r5
            com.itextpdf.text.pdf.PdfObject r5 = r5.o0ooOO0()
            com.itextpdf.text.pdf.PdfDictionary r5 = (com.itextpdf.text.pdf.PdfDictionary) r5
            com.itextpdf.text.pdf.PdfFormField.mergeResources(r7, r5, r2)
            goto L_0x0058
        L_0x006e:
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.FONT
            com.itextpdf.text.pdf.PdfDictionary r5 = r7.getAsDict(r3)
            if (r5 != 0) goto L_0x007e
            com.itextpdf.text.pdf.PdfDictionary r5 = new com.itextpdf.text.pdf.PdfDictionary
            r5.<init>()
            r7.put(r3, r5)
        L_0x007e:
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.HELV
            boolean r9 = r5.contains(r7)
            if (r9 != 0) goto L_0x00b0
            com.itextpdf.text.pdf.PdfDictionary r9 = new com.itextpdf.text.pdf.PdfDictionary
            r9.<init>((com.itextpdf.text.pdf.PdfName) r3)
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.HELVETICA
            r9.put(r10, r11)
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.ENCODING
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.WIN_ANSI_ENCODING
            r9.put(r10, r11)
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.NAME
            r9.put(r10, r7)
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.TYPE1
            r9.put(r10, r11)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r9 = r2.OooO(r9)
            com.itextpdf.text.pdf.PdfIndirectReference r9 = r9.HISPj7KHQ7()
            r5.put(r7, r9)
        L_0x00b0:
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.ZADB
            boolean r9 = r5.contains(r7)
            if (r9 != 0) goto L_0x00db
            com.itextpdf.text.pdf.PdfDictionary r9 = new com.itextpdf.text.pdf.PdfDictionary
            r9.<init>((com.itextpdf.text.pdf.PdfName) r3)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.ZAPFDINGBATS
            r9.put(r3, r10)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.NAME
            r9.put(r3, r7)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.TYPE1
            r9.put(r3, r10)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r3 = r2.OooO(r9)
            com.itextpdf.text.pdf.PdfIndirectReference r3 = r3.HISPj7KHQ7()
            r5.put(r7, r3)
        L_0x00db:
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.DA
            com.itextpdf.text.pdf.PdfObject r5 = r8.get(r3)
            if (r5 != 0) goto L_0x00f0
            com.itextpdf.text.pdf.PdfString r5 = new com.itextpdf.text.pdf.PdfString
            java.lang.String r7 = "/Helv 0 Tf 0 g "
            r5.<init>((java.lang.String) r7)
            r8.put(r3, r5)
            r2.Oooo0oO(r8)
        L_0x00f0:
            com.itextpdf.text.pdf.PdfDictionary r3 = r6.SJowARcXwM
            oOOO0O0O.o0ooOO0o.HISPj7KHQ7 r5 = r2.o0000oO0
            com.itextpdf.text.pdf.PdfName r5 = r5.DxDJysLV5r
            if (r5 == 0) goto L_0x00fd
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.VERSION
            r3.put(r7, r5)
        L_0x00fd:
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.ACROFORM
            com.itextpdf.text.pdf.PdfObject r5 = r3.get(r5)
            com.itextpdf.text.pdf.PdfDictionary r7 = r6.SJowARcXwM
            com.itextpdf.text.pdf.PdfObject r5 = oOOO0O0O.o0ooO0OO.o000000O.OooO0o(r5, r7)
            com.itextpdf.text.pdf.PdfDictionary r5 = (com.itextpdf.text.pdf.PdfDictionary) r5
            r2.getClass()
            r5 = 1
            r2.o000o0O0 = r5
            r2.OooO0Oo()
            com.itextpdf.text.pdf.R7N8DF4OVS r7 = r2.o0000OOO
            java.util.HashMap r8 = r7.o000OO0o
            boolean r9 = r8.isEmpty()
            if (r9 == 0) goto L_0x011f
            goto L_0x014e
        L_0x011f:
            com.itextpdf.text.pdf.PdfDictionary r9 = r6.SJowARcXwM
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.NAMES
            com.itextpdf.text.pdf.PdfObject r11 = r9.get(r10)
            com.itextpdf.text.pdf.PdfObject r11 = oOOO0O0O.o0ooO0OO.o000000O.OooO0o(r11, r9)
            com.itextpdf.text.pdf.PdfDictionary r11 = (com.itextpdf.text.pdf.PdfDictionary) r11
            if (r11 != 0) goto L_0x013a
            com.itextpdf.text.pdf.PdfDictionary r11 = new com.itextpdf.text.pdf.PdfDictionary
            r11.<init>()
            r9.put(r10, r11)
            r2.Oooo0oO(r9)
        L_0x013a:
            r2.Oooo0oO(r11)
            com.itextpdf.text.pdf.PdfDictionary r8 = oOOO0O0O.o0ooO0OO.o00O0O.Wja3o2vx62(r8, r2)
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.JAVASCRIPT
            oOOO0O0O.o0ooO0OO.o0OoOo0 r8 = r2.OooO(r8)
            com.itextpdf.text.pdf.PdfIndirectReference r8 = r8.HISPj7KHQ7()
            r11.put(r9, r8)
        L_0x014e:
            java.util.HashMap r7 = r7.o000OOO
            boolean r8 = r7.isEmpty()
            r9 = 0
            r10 = 0
            if (r8 == 0) goto L_0x015a
            goto L_0x01e8
        L_0x015a:
            com.itextpdf.text.pdf.PdfDictionary r8 = r6.SJowARcXwM
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.NAMES
            com.itextpdf.text.pdf.PdfObject r12 = r8.get(r11)
            com.itextpdf.text.pdf.PdfObject r12 = oOOO0O0O.o0ooO0OO.o000000O.OooO0o(r12, r8)
            com.itextpdf.text.pdf.PdfDictionary r12 = (com.itextpdf.text.pdf.PdfDictionary) r12
            if (r12 != 0) goto L_0x0175
            com.itextpdf.text.pdf.PdfDictionary r12 = new com.itextpdf.text.pdf.PdfDictionary
            r12.<init>()
            r8.put(r11, r12)
            r2.Oooo0oO(r8)
        L_0x0175:
            r2.Oooo0oO(r12)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.EMBEDDEDFILES
            com.itextpdf.text.pdf.PdfObject r8 = r12.get(r8)
            com.itextpdf.text.pdf.PdfObject r8 = oOOO0O0O.o0ooO0OO.o000000O.OooO0oO(r8)
            com.itextpdf.text.pdf.PdfDictionary r8 = (com.itextpdf.text.pdf.PdfDictionary) r8
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            if (r8 == 0) goto L_0x018e
            oOOO0O0O.o0ooO0OO.o00O0O.HISPj7KHQ7(r8, r11, r10)
        L_0x018e:
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x0196:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x01ce
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r13 = r8.getKey()
            java.lang.String r13 = (java.lang.String) r13
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r13)
            r13 = r9
        L_0x01ae:
            java.lang.String r15 = r14.toString()
            boolean r15 = r11.containsKey(r15)
            if (r15 == 0) goto L_0x01c2
            int r13 = r13 + r5
            java.lang.String r15 = " "
            r14.append(r15)
            r14.append(r13)
            goto L_0x01ae
        L_0x01c2:
            java.lang.String r13 = r14.toString()
            java.lang.Object r8 = r8.getValue()
            r11.put(r13, r8)
            goto L_0x0196
        L_0x01ce:
            com.itextpdf.text.pdf.PdfDictionary r7 = oOOO0O0O.o0ooO0OO.o00O0O.Wja3o2vx62(r11, r2)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.EMBEDDEDFILES
            com.itextpdf.text.pdf.PdfObject r11 = r12.get(r8)
            if (r11 == 0) goto L_0x01dd
            oOOO0O0O.o0ooO0OO.o000000O.OooOOO0(r11)
        L_0x01dd:
            oOOO0O0O.o0ooO0OO.o0OoOo0 r7 = r2.OooO(r7)
            com.itextpdf.text.pdf.PdfIndirectReference r7 = r7.HISPj7KHQ7()
            r12.put(r8, r7)
        L_0x01e8:
            java.util.LinkedHashSet r7 = r2.o0OoO0o
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x0260
            r2.OooOOo()
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.OCPROPERTIES
            com.itextpdf.text.pdf.PdfDictionary r8 = r3.getAsDict(r7)
            if (r8 != 0) goto L_0x0203
            com.itextpdf.text.pdf.PdfDictionary r8 = r6.SJowARcXwM
            com.itextpdf.text.pdf.PdfOCProperties r11 = r2.o000OOO
            r8.put(r7, r11)
            goto L_0x025a
        L_0x0203:
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.OCGS
            com.itextpdf.text.pdf.PdfOCProperties r11 = r2.o000OOO
            com.itextpdf.text.pdf.PdfObject r11 = r11.get(r7)
            r8.put(r7, r11)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.D
            com.itextpdf.text.pdf.PdfDictionary r11 = r8.getAsDict(r7)
            if (r11 != 0) goto L_0x021e
            com.itextpdf.text.pdf.PdfDictionary r11 = new com.itextpdf.text.pdf.PdfDictionary
            r11.<init>()
            r8.put(r7, r11)
        L_0x021e:
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.ORDER
            com.itextpdf.text.pdf.PdfOCProperties r12 = r2.o000OOO
            com.itextpdf.text.pdf.PdfDictionary r12 = r12.getAsDict(r7)
            com.itextpdf.text.pdf.PdfObject r12 = r12.get(r8)
            r11.put(r8, r12)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.RBGROUPS
            com.itextpdf.text.pdf.PdfOCProperties r12 = r2.o000OOO
            com.itextpdf.text.pdf.PdfDictionary r12 = r12.getAsDict(r7)
            com.itextpdf.text.pdf.PdfObject r12 = r12.get(r8)
            r11.put(r8, r12)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.OFF
            com.itextpdf.text.pdf.PdfOCProperties r12 = r2.o000OOO
            com.itextpdf.text.pdf.PdfDictionary r12 = r12.getAsDict(r7)
            com.itextpdf.text.pdf.PdfObject r12 = r12.get(r8)
            r11.put(r8, r12)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.AS
            com.itextpdf.text.pdf.PdfOCProperties r12 = r2.o000OOO
            com.itextpdf.text.pdf.PdfDictionary r7 = r12.getAsDict(r7)
            com.itextpdf.text.pdf.PdfObject r7 = r7.get(r8)
            r11.put(r8, r7)
        L_0x025a:
            r7 = 7
            com.itextpdf.text.pdf.PdfOCProperties r8 = r2.o000OOO
            com.itextpdf.text.pdf.SJowARcXwM.OooOOOO(r2, r7, r8)
        L_0x0260:
            com.itextpdf.text.pdf.PdfDictionary r7 = r6.cWbN6pumKk
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.INFO
            com.itextpdf.text.pdf.PdfIndirectReference r7 = r7.getAsIndirectObject(r8)
            r11 = -1
            if (r7 == 0) goto L_0x0270
            int r12 = r7.getNumber()
            goto L_0x0271
        L_0x0270:
            r12 = r11
        L_0x0271:
            com.itextpdf.text.pdf.PdfDictionary r13 = r6.cWbN6pumKk
            com.itextpdf.text.pdf.PdfDictionary r8 = r13.getAsDict(r8)
            if (r8 == 0) goto L_0x028a
            com.itextpdf.text.pdf.PdfName r13 = com.itextpdf.text.pdf.PdfName.PRODUCER
            com.itextpdf.text.pdf.PdfObject r14 = r8.get(r13)
            if (r14 == 0) goto L_0x028a
            com.itextpdf.text.pdf.PdfString r13 = r8.getAsString(r13)
            java.lang.String r13 = r13.toUnicodeString()
            goto L_0x028b
        L_0x028a:
            r13 = r10
        L_0x028b:
            oOOO0O0O.o0oo0ooo.OooOo0 r14 = oOOO0O0O.o0oo0ooo.C6657OooOo0.HISPj7KHQ7()
            if (r13 == 0) goto L_0x02c7
            java.lang.String r15 = r14.eyd3OXAZgV()
            java.lang.String r10 = "iText®"
            int r10 = r15.indexOf(r10)
            if (r10 != r11) goto L_0x029e
            goto L_0x02c7
        L_0x029e:
            java.lang.String r10 = "; modified using"
            int r10 = r13.indexOf(r10)
            if (r10 != r11) goto L_0x02ac
            java.lang.StringBuffer r10 = new java.lang.StringBuffer
            r10.<init>(r13)
            goto L_0x02b6
        L_0x02ac:
            java.lang.StringBuffer r11 = new java.lang.StringBuffer
            java.lang.String r10 = r13.substring(r9, r10)
            r11.<init>(r10)
            r10 = r11
        L_0x02b6:
            java.lang.String r11 = "; modified using "
            r10.append(r11)
            java.lang.String r11 = r14.eyd3OXAZgV()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            goto L_0x02cb
        L_0x02c7:
            java.lang.String r10 = r14.eyd3OXAZgV()
        L_0x02cb:
            com.itextpdf.text.pdf.PdfDictionary r11 = new com.itextpdf.text.pdf.PdfDictionary
            r11.<init>()
            if (r8 == 0) goto L_0x02ee
            java.util.Set r13 = r8.getKeys()
            java.util.Iterator r13 = r13.iterator()
        L_0x02da:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x02ee
            java.lang.Object r14 = r13.next()
            com.itextpdf.text.pdf.PdfName r14 = (com.itextpdf.text.pdf.PdfName) r14
            com.itextpdf.text.pdf.PdfObject r15 = r8.get(r14)
            r11.put(r14, r15)
            goto L_0x02da
        L_0x02ee:
            java.lang.String r8 = "UnicodeBig"
            if (r4 == 0) goto L_0x0327
            java.util.Set r13 = r4.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x02fa:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x0327
            java.lang.Object r14 = r13.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r15 = r14.getKey()
            java.lang.String r15 = (java.lang.String) r15
            com.itextpdf.text.pdf.PdfName r5 = new com.itextpdf.text.pdf.PdfName
            r5.<init>((java.lang.String) r15)
            java.lang.Object r14 = r14.getValue()
            java.lang.String r14 = (java.lang.String) r14
            if (r14 != 0) goto L_0x031d
            r11.remove(r5)
            goto L_0x0325
        L_0x031d:
            com.itextpdf.text.pdf.PdfString r15 = new com.itextpdf.text.pdf.PdfString
            r15.<init>(r14, r8)
            r11.put(r5, r15)
        L_0x0325:
            r5 = 1
            goto L_0x02fa
        L_0x0327:
            com.itextpdf.text.pdf.PdfDate r5 = new com.itextpdf.text.pdf.PdfDate
            r5.<init>()
            com.itextpdf.text.pdf.PdfName r13 = com.itextpdf.text.pdf.PdfName.MODDATE
            r11.put(r13, r5)
            com.itextpdf.text.pdf.PdfName r13 = com.itextpdf.text.pdf.PdfName.PRODUCER
            com.itextpdf.text.pdf.PdfString r14 = new com.itextpdf.text.pdf.PdfString
            r14.<init>(r10, r8)
            r11.put(r13, r14)
            boolean r8 = r2.o000o0OO
            if (r8 == 0) goto L_0x0359
            if (r7 != 0) goto L_0x034a
            oOOO0O0O.o0ooO0OO.o0OoOo0 r7 = r2.OooOO0o(r11)
            com.itextpdf.text.pdf.PdfIndirectReference r7 = r7.HISPj7KHQ7()
            goto L_0x0361
        L_0x034a:
            int r7 = r7.getNumber()
            oOOO0O0O.o0ooO0OO.o00000oO r13 = r2.o0000Oo
            oOOO0O0O.o0ooO0OO.o0OoOo0 r7 = r13.HISPj7KHQ7(r11, r7, r9, r9)
            com.itextpdf.text.pdf.PdfIndirectReference r7 = r7.HISPj7KHQ7()
            goto L_0x0361
        L_0x0359:
            oOOO0O0O.o0ooO0OO.o0OoOo0 r7 = r2.OooOO0o(r11)
            com.itextpdf.text.pdf.PdfIndirectReference r7 = r7.HISPj7KHQ7()
        L_0x0361:
            com.itextpdf.text.pdf.PdfName r13 = com.itextpdf.text.pdf.PdfName.METADATA
            com.itextpdf.text.pdf.PdfObject r14 = r3.get(r13)
            com.itextpdf.text.pdf.PdfObject r14 = oOOO0O0O.o0ooO0OO.o000000O.OooO0o0(r14)
            if (r14 == 0) goto L_0x0382
            boolean r15 = r14.isStream()
            if (r15 == 0) goto L_0x0382
            r15 = r14
            com.itextpdf.text.pdf.PRStream r15 = (com.itextpdf.text.pdf.PRStream) r15
            byte[] r15 = oOOO0O0O.o0ooO0OO.o000000O.OooO(r15)
            com.itextpdf.text.pdf.PdfObject r13 = r3.get(r13)
            oOOO0O0O.o0ooO0OO.o000000O.OooOOO0(r13)
            goto L_0x0383
        L_0x0382:
            r15 = 0
        L_0x0383:
            byte[] r13 = r2.o0000oOO
            if (r13 == 0) goto L_0x0388
            r15 = r13
        L_0x0388:
            if (r15 == 0) goto L_0x03de
            java.io.ByteArrayOutputStream r13 = new java.io.ByteArrayOutputStream     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            r13.<init>()     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            if (r4 == 0) goto L_0x039e
            byte[] r4 = r2.o0000oOO     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            if (r4 == 0) goto L_0x0396
            goto L_0x039e
        L_0x0396:
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r1 = com.itextpdf.text.pdf.SJowARcXwM.OooOOo0(r13, r11)     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            r1.SJowARcXwM()     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            goto L_0x03c8
        L_0x039e:
            int r4 = oOOO0O0O.o0ooo0o.C6831Wja3o2vx62.HISPj7KHQ7     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            oOOO0O0O.o0ooo0oo.OooO00o r4 = oOOO0O0O.o0ooo0oo.C6837OooO0O0.Wja3o2vx62(r15)     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            java.lang.String r11 = "Producer"
            java.lang.String r9 = "http://ns.adobe.com/pdf/1.3/"
            r4.SJowARcXwM(r9, r11, r10)     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            java.lang.String r9 = r5.getW3CDate()     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            java.lang.String r10 = "ModifyDate"
            r4.SJowARcXwM(r1, r10, r9)     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            java.lang.String r5 = r5.getW3CDate()     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            java.lang.String r9 = "MetadataDate"
            r4.SJowARcXwM(r1, r9, r5)     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            oOOO0O0O.o0oooO0.DxDJysLV5r r1 = new oOOO0O0O.o0oooO0.DxDJysLV5r     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            r1.<init>()     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            r1.OooO0o0()     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            oOOO0O0O.o0ooo0o.C6831Wja3o2vx62.eyd3OXAZgV(r4, r13, r1)     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
        L_0x03c8:
            com.itextpdf.text.pdf.PdfStream r10 = new com.itextpdf.text.pdf.PdfStream     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            byte[] r1 = r13.toByteArray()     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            r10.<init>(r1)     // Catch:{ XMPException -> 0x03d8, IOException -> 0x03d2 }
            goto L_0x03df
        L_0x03d2:
            com.itextpdf.text.pdf.PdfStream r10 = new com.itextpdf.text.pdf.PdfStream
            r10.<init>(r15)
            goto L_0x03df
        L_0x03d8:
            com.itextpdf.text.pdf.PdfStream r10 = new com.itextpdf.text.pdf.PdfStream
            r10.<init>(r15)
            goto L_0x03df
        L_0x03de:
            r10 = 0
        L_0x03df:
            if (r10 == 0) goto L_0x0438
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.TYPE
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.METADATA
            r10.put(r1, r4)
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.XML
            r10.put(r1, r5)
            oOOO0O0O.o0ooO0OO.Oooooo r1 = r2.o0000oo0
            if (r1 == 0) goto L_0x0408
            boolean r1 = r1.OooO00o()
            if (r1 != 0) goto L_0x0408
            com.itextpdf.text.pdf.PdfArray r1 = new com.itextpdf.text.pdf.PdfArray
            r1.<init>()
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.CRYPT
            r1.add((com.itextpdf.text.pdf.PdfObject) r5)
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.FILTER
            r10.put(r5, r1)
        L_0x0408:
            if (r8 == 0) goto L_0x0422
            if (r14 == 0) goto L_0x0422
            oOOO0O0O.o0ooO0OO.o00000oO r1 = r2.o0000Oo
            com.itextpdf.text.pdf.PRIndirectReference r3 = r14.getIndRef()
            r1.getClass()
            int r4 = r3.getNumber()
            int r3 = r3.getGeneration()
            r5 = 1
            r1.HISPj7KHQ7(r10, r4, r3, r5)
            goto L_0x0438
        L_0x0422:
            r5 = 1
            oOOO0O0O.o0ooO0OO.o00000oO r1 = r2.o0000Oo
            int r8 = r1.DxDJysLV5r()
            r9 = 0
            oOOO0O0O.o0ooO0OO.o0OoOo0 r1 = r1.HISPj7KHQ7(r10, r8, r9, r5)
            com.itextpdf.text.pdf.PdfIndirectReference r1 = r1.HISPj7KHQ7()
            r3.put(r4, r1)
            r2.Oooo0oO(r3)
        L_0x0438:
            java.util.HashMap r1 = r2.o000o0o0
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L_0x04c0
            com.itextpdf.text.pdf.PdfDictionary r3 = r6.SJowARcXwM
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.NAMES
            com.itextpdf.text.pdf.PdfDictionary r3 = r3.getAsDict(r4)
            if (r3 == 0) goto L_0x0450
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.DESTS
            com.itextpdf.text.pdf.PdfDictionary r3 = r3.getAsDict(r5)
        L_0x0450:
            if (r3 != 0) goto L_0x045a
            com.itextpdf.text.pdf.PdfDictionary r3 = r6.SJowARcXwM
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.DESTS
            com.itextpdf.text.pdf.PdfDictionary r3 = r3.getAsDict(r5)
        L_0x045a:
            if (r3 != 0) goto L_0x0478
            com.itextpdf.text.pdf.PdfDictionary r3 = new com.itextpdf.text.pdf.PdfDictionary
            r3.<init>()
            com.itextpdf.text.pdf.PdfDictionary r5 = new com.itextpdf.text.pdf.PdfDictionary
            r5.<init>()
            com.itextpdf.text.pdf.PdfArray r8 = new com.itextpdf.text.pdf.PdfArray
            r8.<init>()
            r3.put(r4, r8)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.DESTS
            r5.put(r8, r3)
            com.itextpdf.text.pdf.PdfDictionary r6 = r6.SJowARcXwM
            r6.put(r4, r5)
        L_0x0478:
            com.itextpdf.text.pdf.PdfArray r3 = com.itextpdf.text.pdf.cWbN6pumKk.Oooo0o(r3)
            java.util.Set r4 = r1.keySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x0484:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x04c0
            java.lang.Object r5 = r4.next()
            com.itextpdf.text.pdf.PdfString r6 = new com.itextpdf.text.pdf.PdfString
            java.lang.String r8 = r5.toString()
            r6.<init>((java.lang.String) r8)
            r3.add((com.itextpdf.text.pdf.PdfObject) r6)
            java.lang.Object r5 = r1.get(r5)
            com.itextpdf.text.pdf.PdfObject r5 = (com.itextpdf.text.pdf.PdfObject) r5
            oOOO0O0O.o0ooO0OO.o00000oO r6 = r2.o0000Oo
            com.itextpdf.text.pdf.PdfIndirectReference r6 = r6.BsUTWEAMAI()
            oOOO0O0O.o0ooO0OO.o00000oO r8 = r2.o0000Oo
            r8.getClass()
            int r9 = r6.getNumber()
            int r6 = r6.getGeneration()
            r10 = 1
            oOOO0O0O.o0ooO0OO.o0OoOo0 r5 = r8.HISPj7KHQ7(r5, r9, r6, r10)
            com.itextpdf.text.pdf.PdfIndirectReference r5 = r5.HISPj7KHQ7()
            r3.add((com.itextpdf.text.pdf.PdfObject) r5)
            goto L_0x0484
        L_0x04c0:
            r2.Oooo0o0(r12, r7)
        L_0x04c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.o00000O0.HISPj7KHQ7():void");
    }

    public final void Wja3o2vx62(byte[] bArr, byte[] bArr2) {
        cWbN6pumKk cwbn6pumkk = this.HISPj7KHQ7;
        if (cwbn6pumkk.o000o0OO) {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("append.mode.does.not.support.changing.the.encryption.status", new Object[0]));
        } else if (cwbn6pumkk.o0000Oo.R7N8DF4OVS() > 1) {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("content.was.already.written.to.the.output", new Object[0]));
        } else if (!cwbn6pumkk.o0000OOO.o0000OO) {
            C6751Oooooo oooooo = new C6751Oooooo();
            cwbn6pumkk.o0000oo0 = oooooo;
            oooooo.OooO0Oo(10, 0);
            cwbn6pumkk.o0000oo0.OooO0o(bArr, bArr2);
        } else {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("encryption.can.only.be.added.before.opening.the.document", new Object[0]));
        }
    }
}
