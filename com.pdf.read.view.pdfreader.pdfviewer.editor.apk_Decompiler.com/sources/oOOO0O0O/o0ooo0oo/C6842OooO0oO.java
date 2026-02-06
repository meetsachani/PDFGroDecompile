package oOOO0O0O.o0ooo0oo;

import com.itextpdf.xmp.XMPException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooo0o.C6831Wja3o2vx62;
import oOOO0O0O.o0oooO0.C6849DxDJysLV5r;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.o0ooo0oo.OooO0oO  reason: case insensitive filesystem */
public final class C6842OooO0oO {
    private static final int DEFAULT_PAD = 2048;
    public static final HashSet HISPj7KHQ7 = new HashSet(Arrays.asList(new String[]{"xml:lang", "rdf:resource", "rdf:ID", "rdf:bagID", "rdf:nodeID"}));
    private static final String PACKET_HEADER = "<?xpacket begin=\"﻿\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>";
    private static final String PACKET_TRAILER = "<?xpacket end=\"";
    private static final String PACKET_TRAILER2 = "\"?>";
    private static final String RDF_EMPTY_STRUCT = "<rdf:Description/>";
    private static final String RDF_RDF_END = "</rdf:RDF>";
    private static final String RDF_RDF_START = "<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">";
    private static final String RDF_SCHEMA_END = "</rdf:Description>";
    private static final String RDF_SCHEMA_START = "<rdf:Description rdf:about=";
    private static final String RDF_STRUCT_END = "</rdf:Description>";
    private static final String RDF_STRUCT_START = "<rdf:Description";
    private static final String RDF_XMPMETA_END = "</x:xmpmeta>";
    private static final String RDF_XMPMETA_START = "<x:xmpmeta xmlns:x=\"adobe:ns:meta/\" x:xmptk=\"";
    private C6849DxDJysLV5r options;
    private C6848eyd3OXAZgV outputStream;
    private int padding;
    private int unicodeSize = 1;
    private OutputStreamWriter writer;
    private C6836OooO00o xmp;

    public static boolean eyd3OXAZgV(C6838OooO0OO oooO0OO) {
        return !oooO0OO.OooOO0O() && !oooO0OO.OooO0Oo().DxDJysLV5r(2) && !oooO0OO.OooO0Oo().OyIbF7L6XB() && !oooO0OO.OooO0Oo().eyd3OXAZgV() && !HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(oooO0OO.OooO0OO());
    }

    public final void BsUTWEAMAI(String str, String str2, HashSet hashSet, int i) {
        if (str2 == null) {
            C6847cWbN6pumKk cwbn6pumkk = new C6847cWbN6pumKk(str);
            if (cwbn6pumkk.Wja3o2vx62()) {
                str = cwbn6pumkk.HISPj7KHQ7();
                str2 = ((C6840OooO0o) C6831Wja3o2vx62.HISPj7KHQ7()).eyd3OXAZgV(C2371HISPj7KHQ7.OyIbF7L6XB(str, ":"));
                BsUTWEAMAI(str, str2, hashSet, i);
            } else {
                return;
            }
        }
        if (!hashSet.contains(str)) {
            OooO0oO();
            OooO0o(i);
            OooO0o0("xmlns:");
            OooO0o0(str);
            OooO0o0("=\"");
            OooO0o0(str2);
            OooO0Oo(34);
            hashSet.add(str);
        }
    }

    public final void DxDJysLV5r() {
        if (((this.options.BsUTWEAMAI() & 3) == 2) || ((this.options.BsUTWEAMAI() & 3) == 3)) {
            this.unicodeSize = 2;
        }
        if (this.options.DxDJysLV5r(512)) {
            if (this.options.DxDJysLV5r(16) || this.options.DxDJysLV5r(256)) {
                throw new XMPException("Inconsistent options for exact size serialize", 103);
            } else if ((this.options.OooO0Oo() & (this.unicodeSize - 1)) != 0) {
                throw new XMPException("Exact size must be a multiple of the Unicode element", 103);
            }
        } else if (this.options.DxDJysLV5r(32)) {
            if (!this.options.DxDJysLV5r(16) && !this.options.DxDJysLV5r(256)) {
                this.padding = 0;
                return;
            }
            throw new XMPException("Inconsistent options for read-only packet", 103);
        } else if (!this.options.DxDJysLV5r(16)) {
            if (this.padding == 0) {
                this.padding = this.unicodeSize * 2048;
            }
            if (this.options.DxDJysLV5r(256) && !this.xmp.Wja3o2vx62()) {
                this.padding = (this.unicodeSize * 10000) + this.padding;
            }
        } else if (!this.options.DxDJysLV5r(256)) {
            this.padding = 0;
        } else {
            throw new XMPException("Inconsistent options for non-packet serialize", 103);
        }
    }

    public final void HISPj7KHQ7(int i) {
        int i2;
        if (this.options.DxDJysLV5r(512)) {
            int Wja3o2vx62 = (i * this.unicodeSize) + this.outputStream.Wja3o2vx62();
            int i3 = this.padding;
            if (Wja3o2vx62 <= i3) {
                this.padding = i3 - Wja3o2vx62;
            } else {
                throw new XMPException("Can't fit into specified packet size", 107);
            }
        }
        this.padding /= this.unicodeSize;
        int length = this.options.OooO0O0().length();
        int i4 = this.padding;
        if (i4 >= length) {
            this.padding = i4 - length;
            while (true) {
                i2 = this.padding;
                int i5 = length + 100;
                if (i2 < i5) {
                    break;
                }
                for (int i6 = 100; i6 > 0; i6--) {
                    this.writer.write(32);
                }
                OooO0oO();
                this.padding -= i5;
            }
            while (i2 > 0) {
                this.writer.write(32);
                i2--;
            }
            OooO0oO();
            return;
        }
        while (i4 > 0) {
            this.writer.write(32);
            i4--;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:81:0x0225  */
    /* JADX WARNING: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(oOOO0O0O.o0ooo0oo.C6838OooO0OO r18, boolean r19, boolean r20, int r21) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r21
            java.lang.String r4 = r18.OooO0OO()
            if (r20 == 0) goto L_0x0011
            java.lang.String r4 = "rdf:value"
            goto L_0x001b
        L_0x0011:
            java.lang.String r5 = "[]"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x001b
            java.lang.String r4 = "rdf:li"
        L_0x001b:
            r0.OooO0o(r3)
            r5 = 60
            r0.OooO0Oo(r5)
            r0.OooO0o0(r4)
            java.util.Iterator r5 = r18.OooOOOO()
            r6 = 0
            r7 = r6
            r8 = r7
        L_0x002d:
            boolean r9 = r5.hasNext()
            java.util.HashSet r10 = HISPj7KHQ7
            r11 = 1
            r12 = 34
            java.lang.String r13 = "=\""
            r14 = 32
            if (r9 == 0) goto L_0x0072
            java.lang.Object r9 = r5.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r9 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r9
            java.lang.String r15 = r9.OooO0OO()
            boolean r10 = r10.contains(r15)
            if (r10 != 0) goto L_0x004e
            r7 = r11
            goto L_0x002d
        L_0x004e:
            java.lang.String r8 = "rdf:resource"
            java.lang.String r10 = r9.OooO0OO()
            boolean r8 = r8.equals(r10)
            if (r20 != 0) goto L_0x002d
            r0.OooO0Oo(r14)
            java.lang.String r10 = r9.OooO0OO()
            r0.OooO0o0(r10)
            r0.OooO0o0(r13)
            java.lang.String r9 = r9.OooO()
            r0.Wja3o2vx62(r9, r11)
            r0.OooO0Oo(r12)
            goto L_0x002d
        L_0x0072:
            java.lang.String r5 = "</rdf:Description>"
            java.lang.String r9 = " rdf:parseType=\"Resource\">"
            java.lang.String r15 = "<rdf:Description"
            r12 = 202(0xca, float:2.83E-43)
            java.lang.String r14 = ">"
            if (r7 == 0) goto L_0x00d8
            if (r20 != 0) goto L_0x00d8
            if (r8 != 0) goto L_0x00d0
            if (r2 == 0) goto L_0x0096
            r0.OooO0o0(r14)
            r17.OooO0oO()
            int r3 = r3 + 1
            r0.OooO0o(r3)
            r0.OooO0o0(r15)
            r0.OooO0o0(r14)
            goto L_0x0099
        L_0x0096:
            r0.OooO0o0(r9)
        L_0x0099:
            r17.OooO0oO()
            int r7 = r3 + 1
            r0.OooO00o(r1, r2, r11, r7)
            java.util.Iterator r1 = r18.OooOOOO()
        L_0x00a5:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L_0x00bf
            java.lang.Object r8 = r1.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r8 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r8
            java.lang.String r9 = r8.OooO0OO()
            boolean r9 = r10.contains(r9)
            if (r9 != 0) goto L_0x00a5
            r0.OooO00o(r8, r2, r6, r7)
            goto L_0x00a5
        L_0x00bf:
            if (r2 == 0) goto L_0x00cd
            r0.OooO0o(r3)
            r0.OooO0o0(r5)
            r17.OooO0oO()
        L_0x00ca:
            int r1 = r3 + -1
            r3 = r1
        L_0x00cd:
            r6 = r11
            goto L_0x0223
        L_0x00d0:
            com.itextpdf.xmp.XMPException r1 = new com.itextpdf.xmp.XMPException
            java.lang.String r2 = "Can't mix rdf:resource and general qualifiers"
            r1.<init>(r2, r12)
            throw r1
        L_0x00d8:
            oOOO0O0O.o0oooO0.eyd3OXAZgV r7 = r18.OooO0Oo()
            boolean r7 = r7.OyIbF7L6XB()
            java.lang.String r10 = "/>"
            if (r7 != 0) goto L_0x0133
            oOOO0O0O.o0oooO0.eyd3OXAZgV r2 = r18.OooO0Oo()
            r5 = 2
            boolean r2 = r2.DxDJysLV5r(r5)
            if (r2 == 0) goto L_0x0105
            java.lang.String r2 = " rdf:resource=\""
            r0.OooO0o0(r2)
            java.lang.String r1 = r18.OooO()
            r0.Wja3o2vx62(r1, r11)
            java.lang.String r1 = "\"/>"
            r0.OooO0o0(r1)
            r17.OooO0oO()
            goto L_0x0223
        L_0x0105:
            java.lang.String r2 = r18.OooO()
            if (r2 == 0) goto L_0x012b
            java.lang.String r2 = ""
            java.lang.String r5 = r18.OooO()
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x0118
            goto L_0x012b
        L_0x0118:
            r2 = 62
            r0.OooO0Oo(r2)
            java.lang.String r1 = r18.OooO()
            r0.Wja3o2vx62(r1, r6)
            r16 = r11
            r11 = r6
            r6 = r16
            goto L_0x0223
        L_0x012b:
            r0.OooO0o0(r10)
            r17.OooO0oO()
            goto L_0x0223
        L_0x0133:
            oOOO0O0O.o0oooO0.eyd3OXAZgV r7 = r18.OooO0Oo()
            r12 = 512(0x200, float:7.175E-43)
            boolean r7 = r7.DxDJysLV5r(r12)
            if (r7 == 0) goto L_0x0176
            r7 = 62
            r0.OooO0Oo(r7)
            r17.OooO0oO()
            int r5 = r3 + 1
            r0.cWbN6pumKk(r1, r11, r5)
            oOOO0O0O.o0oooO0.eyd3OXAZgV r7 = r18.OooO0Oo()
            r8 = 4096(0x1000, float:5.74E-42)
            boolean r7 = r7.DxDJysLV5r(r8)
            if (r7 == 0) goto L_0x015b
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0oo(r18)
        L_0x015b:
            java.util.Iterator r7 = r18.OooOOO()
        L_0x015f:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0171
            java.lang.Object r8 = r7.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r8 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r8
            int r9 = r3 + 2
            r0.OooO00o(r8, r2, r6, r9)
            goto L_0x015f
        L_0x0171:
            r0.cWbN6pumKk(r1, r6, r5)
            goto L_0x00cd
        L_0x0176:
            if (r8 != 0) goto L_0x01d9
            boolean r7 = r18.OooOO0()
            if (r7 != 0) goto L_0x019c
            if (r2 == 0) goto L_0x0192
            r0.OooO0o0(r14)
            r17.OooO0oO()
            int r1 = r3 + 1
            r0.OooO0o(r1)
            java.lang.String r1 = "<rdf:Description/>"
            r0.OooO0o0(r1)
            r6 = r11
            goto L_0x0197
        L_0x0192:
            java.lang.String r1 = " rdf:parseType=\"Resource\"/>"
            r0.OooO0o0(r1)
        L_0x0197:
            r17.OooO0oO()
            goto L_0x0223
        L_0x019c:
            if (r2 == 0) goto L_0x01b0
            r0.OooO0o0(r14)
            r17.OooO0oO()
            int r3 = r3 + 1
            r0.OooO0o(r3)
            r0.OooO0o0(r15)
            r0.OooO0o0(r14)
            goto L_0x01b3
        L_0x01b0:
            r0.OooO0o0(r9)
        L_0x01b3:
            r17.OooO0oO()
            java.util.Iterator r1 = r18.OooOOO()
        L_0x01ba:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L_0x01cc
            java.lang.Object r7 = r1.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r7 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r7
            int r8 = r3 + 1
            r0.OooO00o(r7, r2, r6, r8)
            goto L_0x01ba
        L_0x01cc:
            if (r2 == 0) goto L_0x00cd
            r0.OooO0o(r3)
            r0.OooO0o0(r5)
            r17.OooO0oO()
            goto L_0x00ca
        L_0x01d9:
            java.util.Iterator r1 = r18.OooOOO()
        L_0x01dd:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x021d
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r2 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r2
            boolean r5 = eyd3OXAZgV(r2)
            if (r5 == 0) goto L_0x0213
            r17.OooO0oO()
            int r5 = r3 + 1
            r0.OooO0o(r5)
            r5 = 32
            r0.OooO0Oo(r5)
            java.lang.String r7 = r2.OooO0OO()
            r0.OooO0o0(r7)
            r0.OooO0o0(r13)
            java.lang.String r2 = r2.OooO()
            r0.Wja3o2vx62(r2, r11)
            r2 = 34
            r0.OooO0Oo(r2)
            goto L_0x01dd
        L_0x0213:
            com.itextpdf.xmp.XMPException r1 = new com.itextpdf.xmp.XMPException
            java.lang.String r2 = "Can't mix rdf:resource and complex fields"
            r3 = 202(0xca, float:2.83E-43)
            r1.<init>(r2, r3)
            throw r1
        L_0x021d:
            r0.OooO0o0(r10)
            r17.OooO0oO()
        L_0x0223:
            if (r6 == 0) goto L_0x023a
            if (r11 == 0) goto L_0x022a
            r0.OooO0o(r3)
        L_0x022a:
            java.lang.String r1 = "</"
            r0.OooO0o0(r1)
            r0.OooO0o0(r4)
            r1 = 62
            r0.OooO0Oo(r1)
            r17.OooO0oO()
        L_0x023a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo0oo.C6842OooO0oO.OooO00o(oOOO0O0O.o0ooo0oo.OooO0OO, boolean, boolean, int):void");
    }

    public final boolean OooO0O0(int i, C6838OooO0OO oooO0OO) {
        Iterator OooOOO = oooO0OO.OooOOO();
        boolean z = true;
        while (OooOOO.hasNext()) {
            C6838OooO0OO oooO0OO2 = (C6838OooO0OO) OooOOO.next();
            if (eyd3OXAZgV(oooO0OO2)) {
                OooO0oO();
                OooO0o(i);
                OooO0o0(oooO0OO2.OooO0OO());
                OooO0o0("=\"");
                Wja3o2vx62(oooO0OO2.OooO(), true);
                OooO0Oo(34);
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0004 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0OO(int r14, oOOO0O0O.o0ooo0oo.C6838OooO0OO r15) {
        /*
            r13 = this;
            java.util.Iterator r15 = r15.OooOOO()
        L_0x0004:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x01e0
            java.lang.Object r0 = r15.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r0 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r0
            boolean r1 = eyd3OXAZgV(r0)
            if (r1 == 0) goto L_0x0017
            goto L_0x0004
        L_0x0017:
            java.lang.String r1 = r0.OooO0OO()
            java.lang.String r2 = "[]"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L_0x0025
            java.lang.String r1 = "rdf:li"
        L_0x0025:
            r13.OooO0o(r14)
            r2 = 60
            r13.OooO0Oo(r2)
            r13.OooO0o0(r1)
            java.util.Iterator r2 = r0.OooOOOO()
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x0037:
            boolean r6 = r2.hasNext()
            r7 = 1
            if (r6 == 0) goto L_0x007a
            java.lang.Object r6 = r2.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r6 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r6
            java.util.HashSet r8 = HISPj7KHQ7
            java.lang.String r9 = r6.OooO0OO()
            boolean r8 = r8.contains(r9)
            if (r8 != 0) goto L_0x0052
            r4 = r7
            goto L_0x0037
        L_0x0052:
            java.lang.String r5 = "rdf:resource"
            java.lang.String r8 = r6.OooO0OO()
            boolean r5 = r5.equals(r8)
            r8 = 32
            r13.OooO0Oo(r8)
            java.lang.String r8 = r6.OooO0OO()
            r13.OooO0o0(r8)
            java.lang.String r8 = "=\""
            r13.OooO0o0(r8)
            java.lang.String r6 = r6.OooO()
            r13.Wja3o2vx62(r6, r7)
            r6 = 34
            r13.OooO0Oo(r6)
            goto L_0x0037
        L_0x007a:
            java.lang.String r2 = " rdf:parseType=\"Resource\">"
            r6 = 62
            if (r4 == 0) goto L_0x009f
            r13.OooO0o0(r2)
            r13.OooO0oO()
            int r2 = r14 + 1
            r13.OooO00o(r0, r3, r7, r2)
            java.util.Iterator r0 = r0.OooOOOO()
        L_0x008f:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x013f
            java.lang.Object r4 = r0.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r4 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r4
            r13.OooO00o(r4, r3, r3, r2)
            goto L_0x008f
        L_0x009f:
            oOOO0O0O.o0oooO0.eyd3OXAZgV r4 = r0.OooO0Oo()
            boolean r4 = r4.OyIbF7L6XB()
            java.lang.String r8 = "/>"
            if (r4 != 0) goto L_0x0111
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            oOOO0O0O.o0oooO0.eyd3OXAZgV r4 = r0.OooO0Oo()
            r5 = 2
            boolean r4 = r4.DxDJysLV5r(r5)
            if (r4 == 0) goto L_0x00d2
            java.lang.String r4 = " rdf:resource=\""
            r13.OooO0o0(r4)
            java.lang.String r0 = r0.OooO()
            r13.Wja3o2vx62(r0, r7)
            java.lang.String r0 = "\"/>"
            r13.OooO0o0(r0)
            r13.OooO0oO()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L_0x00ce:
            r12 = r2
            r2 = r0
            r0 = r12
            goto L_0x00f9
        L_0x00d2:
            java.lang.String r4 = r0.OooO()
            if (r4 == 0) goto L_0x00f0
            java.lang.String r4 = r0.OooO()
            int r4 = r4.length()
            if (r4 != 0) goto L_0x00e3
            goto L_0x00f0
        L_0x00e3:
            r13.OooO0Oo(r6)
            java.lang.String r0 = r0.OooO()
            r13.Wja3o2vx62(r0, r3)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x00f9
        L_0x00f0:
            r13.OooO0o0(r8)
            r13.OooO0oO()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x00ce
        L_0x00f9:
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            r2 = r0[r3]
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r0 = r0[r7]
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r7 = r0.booleanValue()
            r0 = r7
            r7 = r2
            goto L_0x01c9
        L_0x0111:
            oOOO0O0O.o0oooO0.eyd3OXAZgV r4 = r0.OooO0Oo()
            r9 = 512(0x200, float:7.175E-43)
            boolean r4 = r4.DxDJysLV5r(r9)
            if (r4 == 0) goto L_0x0142
            r13.OooO0Oo(r6)
            r13.OooO0oO()
            int r2 = r14 + 1
            r13.cWbN6pumKk(r0, r7, r2)
            oOOO0O0O.o0oooO0.eyd3OXAZgV r4 = r0.OooO0Oo()
            r5 = 4096(0x1000, float:5.74E-42)
            boolean r4 = r4.DxDJysLV5r(r5)
            if (r4 == 0) goto L_0x0137
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0oo(r0)
        L_0x0137:
            int r4 = r14 + 2
            r13.OooO0OO(r4, r0)
            r13.cWbN6pumKk(r0, r3, r2)
        L_0x013f:
            r0 = r7
            goto L_0x01c9
        L_0x0142:
            java.util.Iterator r4 = r0.OooOOO()
            r9 = r3
            r10 = r9
        L_0x0148:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L_0x0161
            java.lang.Object r11 = r4.next()
            oOOO0O0O.o0ooo0oo.OooO0OO r11 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r11
            boolean r11 = eyd3OXAZgV(r11)
            if (r11 == 0) goto L_0x015c
            r9 = r7
            goto L_0x015d
        L_0x015c:
            r10 = r7
        L_0x015d:
            if (r9 == 0) goto L_0x0148
            if (r10 == 0) goto L_0x0148
        L_0x0161:
            if (r5 == 0) goto L_0x0170
            if (r10 != 0) goto L_0x0166
            goto L_0x0170
        L_0x0166:
            com.itextpdf.xmp.XMPException r14 = new com.itextpdf.xmp.XMPException
            java.lang.String r15 = "Can't mix rdf:resource qualifier and element fields"
            r0 = 202(0xca, float:2.83E-43)
            r14.<init>(r15, r0)
            throw r14
        L_0x0170:
            boolean r4 = r0.OooOO0()
            if (r4 != 0) goto L_0x017f
            java.lang.String r0 = " rdf:parseType=\"Resource\"/>"
            r13.OooO0o0(r0)
            r13.OooO0oO()
            goto L_0x01c7
        L_0x017f:
            if (r10 != 0) goto L_0x018d
            int r2 = r14 + 1
            r13.OooO0O0(r2, r0)
            r13.OooO0o0(r8)
            r13.OooO0oO()
            goto L_0x01c7
        L_0x018d:
            if (r9 != 0) goto L_0x019b
            r13.OooO0o0(r2)
            r13.OooO0oO()
            int r2 = r14 + 1
            r13.OooO0OO(r2, r0)
            goto L_0x01c6
        L_0x019b:
            r13.OooO0Oo(r6)
            r13.OooO0oO()
            int r2 = r14 + 1
            r13.OooO0o(r2)
            java.lang.String r3 = "<rdf:Description"
            r13.OooO0o0(r3)
            int r3 = r14 + 2
            r13.OooO0O0(r3, r0)
            java.lang.String r3 = ">"
            r13.OooO0o0(r3)
            r13.OooO0oO()
            r13.OooO0OO(r2, r0)
            r13.OooO0o(r2)
            java.lang.String r0 = "</rdf:Description>"
            r13.OooO0o0(r0)
            r13.OooO0oO()
        L_0x01c6:
            r3 = r7
        L_0x01c7:
            r0 = r7
            r7 = r3
        L_0x01c9:
            if (r7 == 0) goto L_0x0004
            if (r0 == 0) goto L_0x01d0
            r13.OooO0o(r14)
        L_0x01d0:
            java.lang.String r0 = "</"
            r13.OooO0o0(r0)
            r13.OooO0o0(r1)
            r13.OooO0Oo(r6)
            r13.OooO0oO()
            goto L_0x0004
        L_0x01e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo0oo.C6842OooO0oO.OooO0OO(int, oOOO0O0O.o0ooo0oo.OooO0OO):void");
    }

    public final void OooO0Oo(int i) {
        this.writer.write(i);
    }

    public final void OooO0o(int i) {
        for (int OyIbF7L6XB = this.options.OyIbF7L6XB() + i; OyIbF7L6XB > 0; OyIbF7L6XB--) {
            this.writer.write(this.options.OooO00o());
        }
    }

    public final void OooO0o0(String str) {
        this.writer.write(str);
    }

    public final void OooO0oO() {
        this.writer.write(this.options.OooO0O0());
    }

    public final void OooO0oo() {
        OooO0Oo(34);
        String OooO0OO = this.xmp.eyd3OXAZgV().OooO0OO();
        if (OooO0OO != null) {
            Wja3o2vx62(OooO0OO, true);
        }
        OooO0Oo(34);
    }

    public final String OyIbF7L6XB() {
        int i;
        if (!this.options.DxDJysLV5r(16)) {
            OooO0o(0);
            OooO0o0(PACKET_HEADER);
            OooO0oO();
        }
        boolean z = true;
        if (!this.options.DxDJysLV5r(4096)) {
            OooO0o(0);
            OooO0o0(RDF_XMPMETA_START);
            if (!this.options.OooO0OO()) {
                C6831Wja3o2vx62.Wja3o2vx62().getClass();
                OooO0o0("Adobe XMP Core 5.1.0-jc003");
            }
            OooO0o0("\">");
            OooO0oO();
            i = 1;
        } else {
            i = 0;
        }
        OooO0o(i);
        OooO0o0(RDF_RDF_START);
        OooO0oO();
        if (!this.options.DxDJysLV5r(128)) {
            int i2 = i + 1;
            OooO0o(i2);
            OooO0o0(RDF_SCHEMA_START);
            OooO0oo();
            HashSet hashSet = new HashSet();
            hashSet.add("xml");
            hashSet.add("rdf");
            Iterator OooOOO = this.xmp.eyd3OXAZgV().OooOOO();
            while (OooOOO.hasNext()) {
                R7N8DF4OVS((C6838OooO0OO) OooOOO.next(), hashSet, i + 3);
            }
            Iterator OooOOO2 = this.xmp.eyd3OXAZgV().OooOOO();
            while (OooOOO2.hasNext()) {
                z &= OooO0O0(i + 2, (C6838OooO0OO) OooOOO2.next());
            }
            if (!z) {
                OooO0Oo(62);
                OooO0oO();
                Iterator OooOOO3 = this.xmp.eyd3OXAZgV().OooOOO();
                while (OooOOO3.hasNext()) {
                    OooO0OO(i + 2, (C6838OooO0OO) OooOOO3.next());
                }
                OooO0o(i2);
                OooO0o0("</rdf:Description>");
                OooO0oO();
            } else {
                OooO0o0("/>");
                OooO0oO();
            }
        } else if (this.xmp.eyd3OXAZgV().OyIbF7L6XB() > 0) {
            C6838OooO0OO eyd3OXAZgV = this.xmp.eyd3OXAZgV();
            int i3 = i + 1;
            OooO0o(i3);
            OooO0o0(RDF_SCHEMA_START);
            OooO0oo();
            HashSet hashSet2 = new HashSet();
            hashSet2.add("xml");
            hashSet2.add("rdf");
            R7N8DF4OVS(eyd3OXAZgV, hashSet2, i + 3);
            OooO0Oo(62);
            OooO0oO();
            Iterator OooOOO4 = this.xmp.eyd3OXAZgV().OooOOO();
            while (OooOOO4.hasNext()) {
                Iterator OooOOO5 = ((C6838OooO0OO) OooOOO4.next()).OooOOO();
                while (OooOOO5.hasNext()) {
                    OooO00o((C6838OooO0OO) OooOOO5.next(), this.options.DxDJysLV5r(128), false, i + 2);
                }
            }
            OooO0o(i3);
            OooO0o0("</rdf:Description>");
            OooO0oO();
        } else {
            OooO0o(i + 1);
            OooO0o0(RDF_SCHEMA_START);
            OooO0oo();
            OooO0o0("/>");
            OooO0oO();
        }
        OooO0o(i);
        OooO0o0(RDF_RDF_END);
        OooO0oO();
        if (!this.options.DxDJysLV5r(4096)) {
            OooO0o(i - 1);
            OooO0o0(RDF_XMPMETA_END);
            OooO0oO();
        }
        String str = "";
        if (this.options.DxDJysLV5r(16)) {
            return str;
        }
        for (int OyIbF7L6XB = this.options.OyIbF7L6XB(); OyIbF7L6XB > 0; OyIbF7L6XB--) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(this.options.OooO00o());
            str = OooOO0O.toString();
        }
        StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OyIbF7L6XB(str, PACKET_TRAILER));
        OooOO0O2.append(this.options.DxDJysLV5r(32) ? 'r' : 'w');
        return C2371HISPj7KHQ7.OyIbF7L6XB(OooOO0O2.toString(), PACKET_TRAILER2);
    }

    public final void R7N8DF4OVS(C6838OooO0OO oooO0OO, HashSet hashSet, int i) {
        if (oooO0OO.OooO0Oo().DxDJysLV5r(Integer.MIN_VALUE)) {
            BsUTWEAMAI(oooO0OO.OooO().substring(0, oooO0OO.OooO().length() - 1), oooO0OO.OooO0OO(), hashSet, i);
        } else if (oooO0OO.OooO0Oo().DxDJysLV5r(256)) {
            Iterator OooOOO = oooO0OO.OooOOO();
            while (OooOOO.hasNext()) {
                BsUTWEAMAI(((C6838OooO0OO) OooOOO.next()).OooO0OO(), (String) null, hashSet, i);
            }
        }
        Iterator OooOOO2 = oooO0OO.OooOOO();
        while (OooOOO2.hasNext()) {
            R7N8DF4OVS((C6838OooO0OO) OooOOO2.next(), hashSet, i);
        }
        Iterator OooOOOO = oooO0OO.OooOOOO();
        while (OooOOOO.hasNext()) {
            C6838OooO0OO oooO0OO2 = (C6838OooO0OO) OooOOOO.next();
            BsUTWEAMAI(oooO0OO2.OooO0OO(), (String) null, hashSet, i);
            R7N8DF4OVS(oooO0OO2, hashSet, i);
        }
    }

    public final void SJowARcXwM(C6836OooO00o oooO00o, OutputStream outputStream2, C6849DxDJysLV5r dxDJysLV5r) {
        try {
            this.outputStream = new C6848eyd3OXAZgV(outputStream2);
            C6848eyd3OXAZgV eyd3oxazgv = this.outputStream;
            int BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI() & 3;
            String str = C.UTF8_NAME;
            this.writer = new OutputStreamWriter(eyd3oxazgv, BsUTWEAMAI == 2 ? "UTF-16BE" : (dxDJysLV5r.BsUTWEAMAI() & 3) == 3 ? "UTF-16LE" : str);
            this.xmp = oooO00o;
            this.options = dxDJysLV5r;
            this.padding = dxDJysLV5r.OooO0Oo();
            C6848eyd3OXAZgV eyd3oxazgv2 = this.outputStream;
            if ((dxDJysLV5r.BsUTWEAMAI() & 3) == 2) {
                str = "UTF-16BE";
            } else if ((dxDJysLV5r.BsUTWEAMAI() & 3) == 3) {
                str = "UTF-16LE";
            }
            this.writer = new OutputStreamWriter(eyd3oxazgv2, str);
            DxDJysLV5r();
            String OyIbF7L6XB = OyIbF7L6XB();
            this.writer.flush();
            HISPj7KHQ7(OyIbF7L6XB.length());
            OooO0o0(OyIbF7L6XB);
            this.writer.flush();
            this.outputStream.close();
        } catch (IOException unused) {
            throw new XMPException("Error writing to the OutputStream", 0);
        }
    }

    public final void Wja3o2vx62(String str, boolean z) {
        if (str == null) {
            str = "";
        }
        int i = C6845SJowARcXwM.HISPj7KHQ7;
        int i2 = 0;
        while (true) {
            if (i2 >= str.length()) {
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt == '<' || charAt == '>' || charAt == '&' || charAt == 9 || charAt == 10 || charAt == 13 || (z && charAt == '\"')) {
                StringBuffer stringBuffer = new StringBuffer((str.length() * 4) / 3);
            } else {
                i2++;
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer((str.length() * 4) / 3);
        for (int i3 = 0; i3 < str.length(); i3++) {
            char charAt2 = str.charAt(i3);
            if (charAt2 == 9 || charAt2 == 10 || charAt2 == 13) {
                stringBuffer2.append("&#x");
                stringBuffer2.append(Integer.toHexString(charAt2).toUpperCase());
                stringBuffer2.append(';');
            } else if (charAt2 == '\"') {
                stringBuffer2.append(z ? "&quot;" : "\"");
            } else if (charAt2 == '&') {
                stringBuffer2.append("&amp;");
            } else if (charAt2 == '<') {
                stringBuffer2.append("&lt;");
            } else if (charAt2 != '>') {
                stringBuffer2.append(charAt2);
            } else {
                stringBuffer2.append("&gt;");
            }
        }
        str = stringBuffer2.toString();
        OooO0o0(str);
    }

    public final void cWbN6pumKk(C6838OooO0OO oooO0OO, boolean z, int i) {
        if (z || oooO0OO.OooOO0()) {
            OooO0o(i);
            OooO0o0(z ? "<rdf:" : "</rdf:");
            if (oooO0OO.OooO0Oo().DxDJysLV5r(2048)) {
                OooO0o0("Alt");
            } else if (oooO0OO.OooO0Oo().DxDJysLV5r(1024)) {
                OooO0o0("Seq");
            } else {
                OooO0o0("Bag");
            }
            if (!z || oooO0OO.OooOO0()) {
                OooO0o0(">");
            } else {
                OooO0o0("/>");
            }
            OooO0oO();
        }
    }
}
