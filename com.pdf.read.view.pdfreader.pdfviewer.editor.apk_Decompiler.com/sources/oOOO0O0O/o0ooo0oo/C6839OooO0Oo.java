package oOOO0O0O.o0ooo0oo;

import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.itextpdf.text.xml.xmp.LangAlt;
import com.itextpdf.xmp.XMPException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0oooO0.C6851Wja3o2vx62;
import oOOO0O0O.o0oooO0.C6852eyd3OXAZgV;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.o0ooo0oo.OooO0Oo  reason: case insensitive filesystem */
public abstract class C6839OooO0Oo {
    private static Map dcArrayForms = new HashMap();

    static {
        C6851Wja3o2vx62 wja3o2vx62 = new C6851Wja3o2vx62();
        wja3o2vx62.cWbN6pumKk(512, true);
        dcArrayForms.put(DublinCoreSchema.CONTRIBUTOR, wja3o2vx62);
        dcArrayForms.put(DublinCoreSchema.LANGUAGE, wja3o2vx62);
        dcArrayForms.put(DublinCoreSchema.PUBLISHER, wja3o2vx62);
        dcArrayForms.put(DublinCoreSchema.RELATION, wja3o2vx62);
        dcArrayForms.put(DublinCoreSchema.SUBJECT, wja3o2vx62);
        dcArrayForms.put(DublinCoreSchema.TYPE, wja3o2vx62);
        C6851Wja3o2vx62 wja3o2vx622 = new C6851Wja3o2vx62();
        wja3o2vx622.cWbN6pumKk(512, true);
        wja3o2vx622.cWbN6pumKk(1024, true);
        dcArrayForms.put(DublinCoreSchema.CREATOR, wja3o2vx622);
        dcArrayForms.put(DublinCoreSchema.DATE, wja3o2vx622);
        C6851Wja3o2vx62 wja3o2vx623 = new C6851Wja3o2vx62();
        wja3o2vx623.cWbN6pumKk(512, true);
        wja3o2vx623.cWbN6pumKk(1024, true);
        wja3o2vx623.cWbN6pumKk(2048, true);
        wja3o2vx623.cWbN6pumKk(4096, true);
        dcArrayForms.put(DublinCoreSchema.DESCRIPTION, wja3o2vx623);
        dcArrayForms.put(DublinCoreSchema.RIGHTS, wja3o2vx623);
        dcArrayForms.put(DublinCoreSchema.TITLE, wja3o2vx623);
    }

    public static void DxDJysLV5r(Iterator it2, C6838OooO0OO oooO0OO, C6838OooO0OO oooO0OO2) {
        if (oooO0OO2.OooO0Oo().DxDJysLV5r(4096)) {
            if (!oooO0OO.OooO0Oo().DxDJysLV5r(64)) {
                oooO0OO.eyd3OXAZgV(new C6838OooO0OO("xml:lang", LangAlt.DEFAULT, (C6852eyd3OXAZgV) null));
            } else {
                throw new XMPException("Alias to x-default already has a language qualifier", 203);
            }
        }
        it2.remove();
        oooO0OO.OooOoO(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        oooO0OO2.Wja3o2vx62(oooO0OO);
    }

    public static void HISPj7KHQ7(C6838OooO0OO oooO0OO, C6838OooO0OO oooO0OO2, boolean z) {
        if (!oooO0OO.OooO().equals(oooO0OO2.OooO()) || oooO0OO.OyIbF7L6XB() != oooO0OO2.OyIbF7L6XB()) {
            throw new XMPException("Mismatch between alias and base nodes", 203);
        } else if (z || (oooO0OO.OooO0OO().equals(oooO0OO2.OooO0OO()) && oooO0OO.OooO0Oo().equals(oooO0OO2.OooO0Oo()) && oooO0OO.OooO0oo() == oooO0OO2.OooO0oo())) {
            Iterator OooOOO = oooO0OO.OooOOO();
            Iterator OooOOO2 = oooO0OO2.OooOOO();
            while (OooOOO.hasNext() && OooOOO2.hasNext()) {
                HISPj7KHQ7((C6838OooO0OO) OooOOO.next(), (C6838OooO0OO) OooOOO2.next(), false);
            }
            Iterator OooOOOO = oooO0OO.OooOOOO();
            Iterator OooOOOO2 = oooO0OO2.OooOOOO();
            while (OooOOOO.hasNext() && OooOOOO2.hasNext()) {
                HISPj7KHQ7((C6838OooO0OO) OooOOOO.next(), (C6838OooO0OO) OooOOOO2.next(), false);
            }
        } else {
            throw new XMPException("Mismatch between alias and base nodes", 203);
        }
    }

    /* JADX WARNING: type inference failed for: r8v9, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02d2  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Wja3o2vx62(oOOO0O0O.o0ooo0oo.C6836OooO00o r16, oOOO0O0O.o0oooO0.C6850HISPj7KHQ7 r17) {
        /*
            r0 = r16
            r1 = 2
            r2 = 1
            oOOO0O0O.o0ooo0oo.OooO0OO r3 = r16.eyd3OXAZgV()
            oOOO0O0O.o0ooo0oo.OooO0OO r4 = r16.eyd3OXAZgV()
            java.lang.String r5 = "http://purl.org/dc/elements/1.1/"
            r6 = 0
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0o(r4, r5, r6, r2)
            oOOO0O0O.o0ooo0oo.OooO0OO r4 = r16.eyd3OXAZgV()
            java.util.Iterator r4 = r4.OooOOO()
        L_0x001a:
            boolean r7 = r4.hasNext()
            r8 = 5
            r9 = 4096(0x1000, float:5.74E-42)
            java.lang.String r10 = "x-default"
            r11 = 0
            if (r7 == 0) goto L_0x01e7
            java.lang.Object r7 = r4.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r7 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r7
            java.lang.String r12 = r7.OooO0OO()
            boolean r12 = r5.equals(r12)
            if (r12 == 0) goto L_0x00a8
            r8 = r2
        L_0x0037:
            int r12 = r7.OyIbF7L6XB()
            if (r8 > r12) goto L_0x001a
            oOOO0O0O.o0ooo0oo.OooO0OO r12 = r7.cWbN6pumKk(r8)
            java.util.Map r13 = dcArrayForms
            java.lang.String r14 = r12.OooO0OO()
            java.lang.Object r13 = r13.get(r14)
            oOOO0O0O.o0oooO0.eyd3OXAZgV r13 = (oOOO0O0O.o0oooO0.C6852eyd3OXAZgV) r13
            if (r13 != 0) goto L_0x0050
            goto L_0x00a6
        L_0x0050:
            oOOO0O0O.o0oooO0.eyd3OXAZgV r14 = r12.OooO0Oo()
            int r14 = r14.BsUTWEAMAI()
            r14 = r14 & 768(0x300, float:1.076E-42)
            if (r14 != 0) goto L_0x008d
            oOOO0O0O.o0ooo0oo.OooO0OO r14 = new oOOO0O0O.o0ooo0oo.OooO0OO
            java.lang.String r15 = r12.OooO0OO()
            r14.<init>(r15, r6, r13)
            java.lang.String r15 = "[]"
            r12.OooOoO(r15)
            r14.Wja3o2vx62(r12)
            r7.OooOo0(r8, r14)
            boolean r13 = r13.DxDJysLV5r(r9)
            if (r13 == 0) goto L_0x00a6
            oOOO0O0O.o0oooO0.eyd3OXAZgV r13 = r12.OooO0Oo()
            r14 = 64
            boolean r13 = r13.DxDJysLV5r(r14)
            if (r13 != 0) goto L_0x00a6
            oOOO0O0O.o0ooo0oo.OooO0OO r13 = new oOOO0O0O.o0ooo0oo.OooO0OO
            java.lang.String r14 = "xml:lang"
            r13.<init>(r14, r10, r6)
            r12.eyd3OXAZgV(r13)
            goto L_0x00a6
        L_0x008d:
            oOOO0O0O.o0oooO0.eyd3OXAZgV r14 = r12.OooO0Oo()
            r15 = 7680(0x1e00, float:1.0762E-41)
            r14.cWbN6pumKk(r15, r11)
            oOOO0O0O.o0oooO0.eyd3OXAZgV r14 = r12.OooO0Oo()
            r14.OooO00o(r13)
            boolean r13 = r13.DxDJysLV5r(r9)
            if (r13 == 0) goto L_0x00a6
            eyd3OXAZgV(r12)
        L_0x00a6:
            int r8 = r8 + r2
            goto L_0x0037
        L_0x00a8:
            java.lang.String r9 = "http://ns.adobe.com/exif/1.0/"
            java.lang.String r12 = r7.OooO0OO()
            boolean r9 = r9.equals(r12)
            if (r9 == 0) goto L_0x0120
            java.lang.String r9 = "exif:GPSTimeStamp"
            oOOO0O0O.o0ooo0oo.OooO0OO r9 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0(r7, r9, r11)
            if (r9 != 0) goto L_0x00bd
            goto L_0x0113
        L_0x00bd:
            java.lang.String r10 = r9.OooO()     // Catch:{ XMPException -> 0x0113 }
            oOOO0O0O.o0ooo0oo.OyIbF7L6XB r10 = oOOO0O0O.o00O0O.SJowARcXwM.OooOO0O(r10)     // Catch:{ XMPException -> 0x0113 }
            int r12 = r10.OyIbF7L6XB()     // Catch:{ XMPException -> 0x0113 }
            if (r12 != 0) goto L_0x0113
            int r12 = r10.BsUTWEAMAI()     // Catch:{ XMPException -> 0x0113 }
            if (r12 != 0) goto L_0x0113
            int r12 = r10.Wja3o2vx62()     // Catch:{ XMPException -> 0x0113 }
            if (r12 == 0) goto L_0x00d8
            goto L_0x0113
        L_0x00d8:
            java.lang.String r12 = "exif:DateTimeOriginal"
            oOOO0O0O.o0ooo0oo.OooO0OO r12 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0(r7, r12, r11)     // Catch:{ XMPException -> 0x0113 }
            if (r12 != 0) goto L_0x00e6
            java.lang.String r12 = "exif:DateTimeDigitized"
            oOOO0O0O.o0ooo0oo.OooO0OO r12 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0(r7, r12, r11)     // Catch:{ XMPException -> 0x0113 }
        L_0x00e6:
            java.lang.String r12 = r12.OooO()     // Catch:{ XMPException -> 0x0113 }
            oOOO0O0O.o0ooo0oo.OyIbF7L6XB r12 = oOOO0O0O.o00O0O.SJowARcXwM.OooOO0O(r12)     // Catch:{ XMPException -> 0x0113 }
            java.util.GregorianCalendar r10 = r10.HISPj7KHQ7()     // Catch:{ XMPException -> 0x0113 }
            int r13 = r12.OyIbF7L6XB()     // Catch:{ XMPException -> 0x0113 }
            r10.set(r2, r13)     // Catch:{ XMPException -> 0x0113 }
            int r13 = r12.BsUTWEAMAI()     // Catch:{ XMPException -> 0x0113 }
            r10.set(r1, r13)     // Catch:{ XMPException -> 0x0113 }
            int r12 = r12.Wja3o2vx62()     // Catch:{ XMPException -> 0x0113 }
            r10.set(r8, r12)     // Catch:{ XMPException -> 0x0113 }
            oOOO0O0O.o0ooo0oo.OyIbF7L6XB r8 = new oOOO0O0O.o0ooo0oo.OyIbF7L6XB     // Catch:{ XMPException -> 0x0113 }
            r8.<init>(r10)     // Catch:{ XMPException -> 0x0113 }
            java.lang.String r8 = oOOO0O0O.o00oo000.OooO0O0.OooOoO0(r8)     // Catch:{ XMPException -> 0x0113 }
            r9.OooOoo0(r8)     // Catch:{ XMPException -> 0x0113 }
        L_0x0113:
            java.lang.String r8 = "exif:UserComment"
            oOOO0O0O.o0ooo0oo.OooO0OO r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0(r7, r8, r11)
            if (r7 == 0) goto L_0x001a
            eyd3OXAZgV(r7)
            goto L_0x001a
        L_0x0120:
            java.lang.String r8 = "http://ns.adobe.com/xmp/1.0/DynamicMedia/"
            java.lang.String r9 = r7.OooO0OO()
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x01ce
            java.lang.String r8 = "xmpDM:copyright"
            oOOO0O0O.o0ooo0oo.OooO0OO r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0(r7, r8, r11)
            if (r7 == 0) goto L_0x001a
            oOOO0O0O.o0ooo0oo.OooO0OO r8 = r16.eyd3OXAZgV()     // Catch:{ XMPException -> 0x001a }
            oOOO0O0O.o0ooo0oo.OooO0OO r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0o(r8, r5, r6, r2)     // Catch:{ XMPException -> 0x001a }
            java.lang.String r9 = r7.OooO()     // Catch:{ XMPException -> 0x001a }
            java.lang.String r12 = "dc:rights"
            oOOO0O0O.o0ooo0oo.OooO0OO r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0(r8, r12, r11)     // Catch:{ XMPException -> 0x001a }
            java.lang.String r12 = ""
            java.lang.String r13 = "rights"
            java.lang.String r14 = "\n\n"
            if (r8 == 0) goto L_0x01b6
            boolean r15 = r8.OooOO0()     // Catch:{ XMPException -> 0x001a }
            if (r15 != 0) goto L_0x0155
            goto L_0x01b6
        L_0x0155:
            int r15 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0o(r8, r10)     // Catch:{ XMPException -> 0x001a }
            if (r15 >= 0) goto L_0x016a
            oOOO0O0O.o0ooo0oo.OooO0OO r15 = r8.cWbN6pumKk(r2)     // Catch:{ XMPException -> 0x001a }
            java.lang.String r15 = r15.OooO()     // Catch:{ XMPException -> 0x001a }
            r0.DxDJysLV5r(r13, r12, r15)     // Catch:{ XMPException -> 0x001a }
            int r15 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0o(r8, r10)     // Catch:{ XMPException -> 0x001a }
        L_0x016a:
            oOOO0O0O.o0ooo0oo.OooO0OO r8 = r8.cWbN6pumKk(r15)     // Catch:{ XMPException -> 0x001a }
            java.lang.String r10 = r8.OooO()     // Catch:{ XMPException -> 0x001a }
            int r12 = r10.indexOf(r14)     // Catch:{ XMPException -> 0x001a }
            if (r12 >= 0) goto L_0x0194
            boolean r11 = r9.equals(r10)     // Catch:{ XMPException -> 0x001a }
            if (r11 != 0) goto L_0x01c5
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ XMPException -> 0x001a }
            r11.<init>()     // Catch:{ XMPException -> 0x001a }
            r11.append(r10)     // Catch:{ XMPException -> 0x001a }
            r11.append(r14)     // Catch:{ XMPException -> 0x001a }
            r11.append(r9)     // Catch:{ XMPException -> 0x001a }
            java.lang.String r9 = r11.toString()     // Catch:{ XMPException -> 0x001a }
            r8.OooOoo0(r9)     // Catch:{ XMPException -> 0x001a }
            goto L_0x01c5
        L_0x0194:
            int r12 = r12 + r1
            java.lang.String r13 = r10.substring(r12)     // Catch:{ XMPException -> 0x001a }
            boolean r13 = r13.equals(r9)     // Catch:{ XMPException -> 0x001a }
            if (r13 != 0) goto L_0x01c5
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ XMPException -> 0x001a }
            r13.<init>()     // Catch:{ XMPException -> 0x001a }
            java.lang.String r10 = r10.substring(r11, r12)     // Catch:{ XMPException -> 0x001a }
            r13.append(r10)     // Catch:{ XMPException -> 0x001a }
            r13.append(r9)     // Catch:{ XMPException -> 0x001a }
            java.lang.String r9 = r13.toString()     // Catch:{ XMPException -> 0x001a }
            r8.OooOoo0(r9)     // Catch:{ XMPException -> 0x001a }
            goto L_0x01c5
        L_0x01b6:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ XMPException -> 0x001a }
            r8.<init>(r14)     // Catch:{ XMPException -> 0x001a }
            r8.append(r9)     // Catch:{ XMPException -> 0x001a }
            java.lang.String r8 = r8.toString()     // Catch:{ XMPException -> 0x001a }
            r0.DxDJysLV5r(r13, r12, r8)     // Catch:{ XMPException -> 0x001a }
        L_0x01c5:
            oOOO0O0O.o0ooo0oo.OooO0OO r8 = r7.OooO0o0()     // Catch:{ XMPException -> 0x001a }
            r8.OooOOo0(r7)     // Catch:{ XMPException -> 0x001a }
            goto L_0x001a
        L_0x01ce:
            java.lang.String r8 = "http://ns.adobe.com/xap/1.0/rights/"
            java.lang.String r9 = r7.OooO0OO()
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x001a
            java.lang.String r8 = "xmpRights:UsageTerms"
            oOOO0O0O.o0ooo0oo.OooO0OO r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0(r7, r8, r11)
            if (r7 == 0) goto L_0x001a
            eyd3OXAZgV(r7)
            goto L_0x001a
        L_0x01e7:
            boolean r0 = r3.OooO00o()
            r1 = 4
            if (r0 != 0) goto L_0x01f0
            goto L_0x02e9
        L_0x01f0:
            r3.OooOo0o(r11)
            r0 = r17
            boolean r0 = r0.DxDJysLV5r(r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.List r5 = r3.SJowARcXwM()
            r4.<init>(r5)
            java.util.List r4 = java.util.Collections.unmodifiableList(r4)
            java.util.Iterator r4 = r4.iterator()
        L_0x020a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x02e9
            java.lang.Object r5 = r4.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r5 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r5
            boolean r7 = r5.OooO00o()
            if (r7 != 0) goto L_0x021d
            goto L_0x020a
        L_0x021d:
            java.util.Iterator r7 = r5.OooOOO()
        L_0x0221:
            boolean r12 = r7.hasNext()
            if (r12 == 0) goto L_0x02e2
            java.lang.Object r12 = r7.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r12 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r12
            boolean r13 = r12.OooOO0o()
            if (r13 != 0) goto L_0x0234
            goto L_0x0221
        L_0x0234:
            r12.OooOo0O(r11)
            oOOO0O0O.o0ooo0o.eyd3OXAZgV r13 = oOOO0O0O.o0ooo0o.C6831Wja3o2vx62.HISPj7KHQ7()
            java.lang.String r14 = r12.OooO0OO()
            oOOO0O0O.o0ooo0oo.OooO0o r13 = (oOOO0O0O.o0ooo0oo.C6840OooO0o) r13
            oOOO0O0O.o0ooo0oo.OooO0o0 r13 = r13.HISPj7KHQ7(r14)
            if (r13 == 0) goto L_0x02de
            java.lang.String r14 = r13.HISPj7KHQ7
            oOOO0O0O.o0ooo0oo.OooO0OO r14 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0o(r3, r14, r6, r2)
            r14.OooOoO0(r11)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r1 = r13.Wja3o2vx62
            r15.append(r1)
            java.lang.String r8 = r13.eyd3OXAZgV
            r15.append(r8)
            java.lang.String r15 = r15.toString()
            oOOO0O0O.o0ooo0oo.OooO0OO r15 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0(r14, r15, r11)
            oOOO0O0O.o0oooO0.HISPj7KHQ7 r13 = r13.DxDJysLV5r
            if (r15 != 0) goto L_0x02a3
            int r15 = r13.BsUTWEAMAI()
            if (r15 != 0) goto L_0x028a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r1)
            r13.append(r8)
            java.lang.String r1 = r13.toString()
            r12.OooOoO(r1)
            r14.Wja3o2vx62(r12)
            r7.remove()
            goto L_0x02de
        L_0x028a:
            oOOO0O0O.o0ooo0oo.OooO0OO r15 = new oOOO0O0O.o0ooo0oo.OooO0OO
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r8)
            oOOO0O0O.o0oooO0.eyd3OXAZgV r8 = new oOOO0O0O.o0oooO0.eyd3OXAZgV
            int r13 = r13.BsUTWEAMAI()
            r8.<init>(r13)
            r15.<init>(r1, r6, r8)
            r14.Wja3o2vx62(r15)
            DxDJysLV5r(r7, r12, r15)
            goto L_0x02de
        L_0x02a3:
            int r1 = r13.BsUTWEAMAI()
            if (r1 != 0) goto L_0x02b2
            if (r0 == 0) goto L_0x02ae
            HISPj7KHQ7(r12, r15, r2)
        L_0x02ae:
            r7.remove()
            goto L_0x02de
        L_0x02b2:
            boolean r1 = r13.DxDJysLV5r(r9)
            if (r1 == 0) goto L_0x02c4
            int r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0o(r15, r10)
            r8 = -1
            if (r1 == r8) goto L_0x02cf
            oOOO0O0O.o0ooo0oo.OooO0OO r1 = r15.cWbN6pumKk(r1)
            goto L_0x02d0
        L_0x02c4:
            boolean r1 = r15.OooOO0()
            if (r1 == 0) goto L_0x02cf
            oOOO0O0O.o0ooo0oo.OooO0OO r1 = r15.cWbN6pumKk(r2)
            goto L_0x02d0
        L_0x02cf:
            r1 = r6
        L_0x02d0:
            if (r1 != 0) goto L_0x02d6
            DxDJysLV5r(r7, r12, r15)
            goto L_0x02de
        L_0x02d6:
            if (r0 == 0) goto L_0x02db
            HISPj7KHQ7(r12, r1, r2)
        L_0x02db:
            r7.remove()
        L_0x02de:
            r1 = 4
            r8 = 5
            goto L_0x0221
        L_0x02e2:
            r5.OooOo0o(r11)
            r1 = 4
            r8 = 5
            goto L_0x020a
        L_0x02e9:
            java.lang.String r0 = r3.OooO0OO()
            if (r0 == 0) goto L_0x0371
            java.lang.String r0 = r3.OooO0OO()
            int r0 = r0.length()
            r1 = 36
            if (r0 < r1) goto L_0x0371
            java.lang.String r0 = r3.OooO0OO()
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r4 = "uuid:"
            boolean r5 = r0.startsWith(r4)
            if (r5 == 0) goto L_0x0310
            r5 = 5
            java.lang.String r0 = r0.substring(r5)
        L_0x0310:
            int r5 = oOOO0O0O.o0ooo0oo.C6845SJowARcXwM.HISPj7KHQ7
            if (r0 != 0) goto L_0x0315
            goto L_0x0371
        L_0x0315:
            r7 = r2
            r5 = r11
            r8 = r5
        L_0x0318:
            int r9 = r0.length()
            if (r5 >= r9) goto L_0x033e
            char r9 = r0.charAt(r5)
            r10 = 45
            if (r9 != r10) goto L_0x033c
            int r8 = r8 + r2
            if (r7 == 0) goto L_0x033b
            r7 = 8
            if (r5 == r7) goto L_0x0339
            r7 = 13
            if (r5 == r7) goto L_0x0339
            r7 = 18
            if (r5 == r7) goto L_0x0339
            r7 = 23
            if (r5 != r7) goto L_0x033b
        L_0x0339:
            r7 = r2
            goto L_0x033c
        L_0x033b:
            r7 = r11
        L_0x033c:
            int r5 = r5 + r2
            goto L_0x0318
        L_0x033e:
            if (r7 == 0) goto L_0x0371
            r7 = 4
            if (r7 != r8) goto L_0x0371
            if (r1 != r5) goto L_0x0371
            java.lang.String r1 = "http://ns.adobe.com/xap/1.0/mm/"
            java.lang.String r5 = "InstanceID"
            oOOO0O0O.o0oooO00.HISPj7KHQ7 r1 = oOOO0O0O.o0OoooOo.C5505OooOOO0.ooOO(r1, r5)
            oOOO0O0O.o0ooo0oo.OooO0OO r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo0O(r3, r1, r2, r6)
            if (r1 == 0) goto L_0x0367
            r1.OooOoOO(r6)
            java.lang.String r0 = r4.concat(r0)
            r1.OooOoo0(r0)
            r1.OooOOo()
            r1.OooOo00()
            r3.OooOoO(r6)
            goto L_0x0371
        L_0x0367:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Failure creating xmpMM:InstanceID"
            r2 = 9
            r0.<init>(r1, r2)
            throw r0
        L_0x0371:
            java.util.Iterator r0 = r3.OooOOO()
        L_0x0375:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x038b
            java.lang.Object r1 = r0.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r1 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r1
            boolean r1 = r1.OooOO0()
            if (r1 != 0) goto L_0x0375
            r0.remove()
            goto L_0x0375
        L_0x038b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo0oo.C6839OooO0Oo.Wja3o2vx62(oOOO0O0O.o0ooo0oo.OooO00o, oOOO0O0O.o0oooO0.HISPj7KHQ7):void");
    }

    public static void eyd3OXAZgV(C6838OooO0OO oooO0OO) {
        if (oooO0OO.OooO0Oo().DxDJysLV5r(512)) {
            C6852eyd3OXAZgV OooO0Oo = oooO0OO.OooO0Oo();
            OooO0Oo.cWbN6pumKk(1024, true);
            OooO0Oo.cWbN6pumKk(2048, true);
            OooO0Oo.cWbN6pumKk(4096, true);
            Iterator OooOOO = oooO0OO.OooOOO();
            while (OooOOO.hasNext()) {
                C6838OooO0OO oooO0OO2 = (C6838OooO0OO) OooOOO.next();
                if (oooO0OO2.OooO0Oo().OyIbF7L6XB()) {
                    OooOOO.remove();
                } else if (!oooO0OO2.OooO0Oo().DxDJysLV5r(64)) {
                    String OooO = oooO0OO2.OooO();
                    if (OooO == null || OooO.length() == 0) {
                        OooOOO.remove();
                    } else {
                        oooO0OO2.eyd3OXAZgV(new C6838OooO0OO("xml:lang", "x-repair", (C6852eyd3OXAZgV) null));
                    }
                }
            }
        }
    }
}
