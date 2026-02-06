package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.OoooOOo  reason: case insensitive filesystem */
public final class C6742OoooOOo {
    private C6735Oooo0oo tokeniser;

    public C6742OoooOOo(C6735Oooo0oo oooo0oo) {
        this.tokeniser = oooo0oo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.itextpdf.text.pdf.PdfObject HISPj7KHQ7() {
        /*
            r7 = this;
        L_0x0000:
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r7.tokeniser
            boolean r0 = r0.OooO0O0()
            r1 = 0
            if (r0 == 0) goto L_0x0014
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r7.tokeniser
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = r0.HISPj7KHQ7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r2 = com.itextpdf.text.pdf.PRTokeniser$TokenType.COMMENT
            if (r0 != r2) goto L_0x0012
            goto L_0x0000
        L_0x0012:
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            r2 = 0
            if (r0 != 0) goto L_0x0019
            return r2
        L_0x0019:
            oOOO0O0O.o0ooO0OO.Oooo0oo r0 = r7.tokeniser
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = r0.HISPj7KHQ7
            int[] r3 = oOOO0O0O.o0ooO0OO.C6741OoooOOO.HISPj7KHQ7
            int r4 = r0.ordinal()
            r3 = r3[r4]
            java.lang.String r4 = "unexpected.gt.gt"
            switch(r3) {
                case 1: goto L_0x009a;
                case 2: goto L_0x006b;
                case 3: goto L_0x0059;
                case 4: goto L_0x004f;
                case 5: goto L_0x0045;
                case 6: goto L_0x0039;
                default: goto L_0x002a;
            }
        L_0x002a:
            com.itextpdf.text.pdf.PdfLiteral r1 = new com.itextpdf.text.pdf.PdfLiteral
            int r0 = r0.ordinal()
            int r0 = -r0
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r7.tokeniser
            java.lang.String r2 = r2.Wja3o2vx62
            r1.<init>((int) r0, (java.lang.String) r2)
            return r1
        L_0x0039:
            com.itextpdf.text.pdf.PdfLiteral r0 = new com.itextpdf.text.pdf.PdfLiteral
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r7.tokeniser
            java.lang.String r1 = r1.Wja3o2vx62
            r2 = 200(0xc8, float:2.8E-43)
            r0.<init>((int) r2, (java.lang.String) r1)
            return r0
        L_0x0045:
            com.itextpdf.text.pdf.PdfNumber r0 = new com.itextpdf.text.pdf.PdfNumber
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r7.tokeniser
            java.lang.String r1 = r1.Wja3o2vx62
            r0.<init>((java.lang.String) r1)
            return r0
        L_0x004f:
            com.itextpdf.text.pdf.PdfName r0 = new com.itextpdf.text.pdf.PdfName
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r7.tokeniser
            java.lang.String r2 = r2.Wja3o2vx62
            r0.<init>(r2, r1)
            return r0
        L_0x0059:
            com.itextpdf.text.pdf.PdfString r0 = new com.itextpdf.text.pdf.PdfString
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r7.tokeniser
            java.lang.String r1 = r1.Wja3o2vx62
            r0.<init>(r1, r2)
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r7.tokeniser
            boolean r1 = r1.BsUTWEAMAI
            com.itextpdf.text.pdf.PdfString r0 = r0.setHexWriting(r1)
            return r0
        L_0x006b:
            com.itextpdf.text.pdf.PdfArray r0 = new com.itextpdf.text.pdf.PdfArray
            r0.<init>()
        L_0x0070:
            com.itextpdf.text.pdf.PdfObject r2 = r7.HISPj7KHQ7()
            int r3 = r2.type()
            int r3 = -r3
            com.itextpdf.text.pdf.PRTokeniser$TokenType r5 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_ARRAY
            int r5 = r5.ordinal()
            if (r3 != r5) goto L_0x0082
            return r0
        L_0x0082:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r5 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_DIC
            int r5 = r5.ordinal()
            if (r3 == r5) goto L_0x008e
            r0.add((com.itextpdf.text.pdf.PdfObject) r2)
            goto L_0x0070
        L_0x008e:
            java.io.IOException r0 = new java.io.IOException
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r4, r1)
            r0.<init>(r1)
            throw r0
        L_0x009a:
            com.itextpdf.text.pdf.PdfDictionary r0 = new com.itextpdf.text.pdf.PdfDictionary
            r0.<init>()
        L_0x009f:
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r7.tokeniser
            boolean r2 = r2.OooO0O0()
            if (r2 == 0) goto L_0x011e
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r7.tokeniser
            com.itextpdf.text.pdf.PRTokeniser$TokenType r3 = r2.HISPj7KHQ7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r5 = com.itextpdf.text.pdf.PRTokeniser$TokenType.COMMENT
            if (r3 != r5) goto L_0x00b0
            goto L_0x009f
        L_0x00b0:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r5 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_DIC
            if (r3 != r5) goto L_0x00b5
            return r0
        L_0x00b5:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r6 = com.itextpdf.text.pdf.PRTokeniser$TokenType.OTHER
            if (r3 != r6) goto L_0x00c4
            java.lang.String r2 = r2.Wja3o2vx62
            java.lang.String r3 = "def"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x00c4
            goto L_0x009f
        L_0x00c4:
            oOOO0O0O.o0ooO0OO.Oooo0oo r2 = r7.tokeniser
            com.itextpdf.text.pdf.PRTokeniser$TokenType r2 = r2.HISPj7KHQ7
            com.itextpdf.text.pdf.PRTokeniser$TokenType r3 = com.itextpdf.text.pdf.PRTokeniser$TokenType.NAME
            if (r2 != r3) goto L_0x010a
            com.itextpdf.text.pdf.PdfName r2 = new com.itextpdf.text.pdf.PdfName
            oOOO0O0O.o0ooO0OO.Oooo0oo r3 = r7.tokeniser
            java.lang.String r3 = r3.Wja3o2vx62
            r2.<init>(r3, r1)
            com.itextpdf.text.pdf.PdfObject r3 = r7.HISPj7KHQ7()
            int r6 = r3.type()
            int r6 = -r6
            int r5 = r5.ordinal()
            if (r6 == r5) goto L_0x00fe
            com.itextpdf.text.pdf.PRTokeniser$TokenType r5 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_ARRAY
            int r5 = r5.ordinal()
            if (r6 == r5) goto L_0x00f0
            r0.put(r2, r3)
            goto L_0x009f
        L_0x00f0:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "unexpected.close.bracket"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r1)
            r0.<init>(r1)
            throw r0
        L_0x00fe:
            java.io.IOException r0 = new java.io.IOException
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r4, r1)
            r0.<init>(r1)
            throw r0
        L_0x010a:
            java.io.IOException r0 = new java.io.IOException
            oOOO0O0O.o0ooO0OO.Oooo0oo r1 = r7.tokeniser
            java.lang.String r1 = r1.Wja3o2vx62
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "dictionary.key.1.is.not.a.name"
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r1)
            r0.<init>(r1)
            throw r0
        L_0x011e:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "unexpected.end.of.file"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r1)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6742OoooOOo.HISPj7KHQ7():com.itextpdf.text.pdf.PdfObject");
    }
}
