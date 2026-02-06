package oOOO0O0O.o0o0O0oo;

import oOOO0O0O.o0o00ooo.C6199BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0o0O0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6253HISPj7KHQ7 implements C6199BsUTWEAMAI {
    private static final int QUIET_ZONE_SIZE = 4;

    /* JADX WARNING: Code restructure failed: missing block: B:276:0x057d, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x05f1, code lost:
        r9 = r9 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0o0O00O.C6228Wja3o2vx62 cWbN6pumKk(java.lang.String r25, com.google.zxing.BarcodeFormat r26, java.util.EnumMap r27) {
        /*
            r24 = this;
            r0 = r25
            r1 = r27
            boolean r2 = r25.isEmpty()
            if (r2 != 0) goto L_0x0761
            com.google.zxing.BarcodeFormat r2 = com.google.zxing.BarcodeFormat.QR_CODE
            r3 = r26
            if (r3 != r2) goto L_0x0751
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r2 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.L
            com.google.zxing.EncodeHintType r3 = com.google.zxing.EncodeHintType.ERROR_CORRECTION
            boolean r4 = r1.containsKey(r3)
            if (r4 == 0) goto L_0x0026
            java.lang.Object r2 = r1.get(r3)
            java.lang.String r2 = r2.toString()
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r2 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.valueOf(r2)
        L_0x0026:
            com.google.zxing.EncodeHintType r3 = com.google.zxing.EncodeHintType.MARGIN
            boolean r4 = r1.containsKey(r3)
            r5 = 4
            if (r4 == 0) goto L_0x003c
            java.lang.Object r3 = r1.get(r3)
            java.lang.String r3 = r3.toString()
            int r3 = java.lang.Integer.parseInt(r3)
            goto L_0x003d
        L_0x003c:
            r3 = r5
        L_0x003d:
            com.google.zxing.EncodeHintType r4 = com.google.zxing.EncodeHintType.CHARACTER_SET
            boolean r6 = r1.containsKey(r4)
            if (r6 == 0) goto L_0x004e
            java.lang.Object r4 = r1.get(r4)
            java.lang.String r4 = r4.toString()
            goto L_0x0050
        L_0x004e:
            java.lang.String r4 = "ISO-8859-1"
        L_0x0050:
            java.lang.String r7 = "Shift_JIS"
            boolean r8 = r7.equals(r4)
            r10 = 1
            r11 = 48
            r12 = -1
            if (r8 == 0) goto L_0x0084
            byte[] r8 = r0.getBytes(r7)     // Catch:{ UnsupportedEncodingException -> 0x0084 }
            int r13 = r8.length
            int r14 = r13 % 2
            if (r14 == 0) goto L_0x0066
            goto L_0x0084
        L_0x0066:
            r14 = 0
        L_0x0067:
            if (r14 >= r13) goto L_0x0081
            byte r15 = r8[r14]
            r15 = r15 & 255(0xff, float:3.57E-43)
            r9 = 129(0x81, float:1.81E-43)
            if (r15 < r9) goto L_0x0075
            r9 = 159(0x9f, float:2.23E-43)
            if (r15 <= r9) goto L_0x007e
        L_0x0075:
            r9 = 224(0xe0, float:3.14E-43)
            if (r15 < r9) goto L_0x0084
            r9 = 235(0xeb, float:3.3E-43)
            if (r15 <= r9) goto L_0x007e
            goto L_0x0084
        L_0x007e:
            int r14 = r14 + 2
            goto L_0x0067
        L_0x0081:
            com.google.zxing.qrcode.decoder.Mode r8 = com.google.zxing.qrcode.decoder.Mode.KANJI
            goto L_0x00b2
        L_0x0084:
            r8 = 0
            r9 = 0
            r13 = 0
        L_0x0087:
            int r14 = r25.length()
            if (r8 >= r14) goto L_0x00a6
            char r14 = r0.charAt(r8)
            if (r14 < r11) goto L_0x0099
            r15 = 57
            if (r14 > r15) goto L_0x0099
            r13 = r10
            goto L_0x00a0
        L_0x0099:
            int r9 = oOOO0O0O.o0ooo.C6809DxDJysLV5r.HISPj7KHQ7(r14)
            if (r9 == r12) goto L_0x00a3
            r9 = r10
        L_0x00a0:
            int r8 = r8 + 1
            goto L_0x0087
        L_0x00a3:
            com.google.zxing.qrcode.decoder.Mode r8 = com.google.zxing.qrcode.decoder.Mode.BYTE
            goto L_0x00b2
        L_0x00a6:
            if (r9 == 0) goto L_0x00ab
            com.google.zxing.qrcode.decoder.Mode r8 = com.google.zxing.qrcode.decoder.Mode.ALPHANUMERIC
            goto L_0x00b2
        L_0x00ab:
            if (r13 == 0) goto L_0x00b0
            com.google.zxing.qrcode.decoder.Mode r8 = com.google.zxing.qrcode.decoder.Mode.NUMERIC
            goto L_0x00b2
        L_0x00b0:
            com.google.zxing.qrcode.decoder.Mode r8 = com.google.zxing.qrcode.decoder.Mode.BYTE
        L_0x00b2:
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r9 = new oOOO0O0O.o0o0O00O.HISPj7KHQ7
            r9.<init>()
            com.google.zxing.qrcode.decoder.Mode r13 = com.google.zxing.qrcode.decoder.Mode.BYTE
            r14 = 8
            if (r8 != r13) goto L_0x00d5
            if (r6 == 0) goto L_0x00d5
            com.google.zxing.common.CharacterSetECI r6 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByName(r4)
            if (r6 == 0) goto L_0x00d5
            com.google.zxing.qrcode.decoder.Mode r13 = com.google.zxing.qrcode.decoder.Mode.ECI
            int r13 = r13.getBits()
            r9.eyd3OXAZgV(r13, r5)
            int r6 = r6.getValue()
            r9.eyd3OXAZgV(r6, r14)
        L_0x00d5:
            com.google.zxing.EncodeHintType r6 = com.google.zxing.EncodeHintType.GS1_FORMAT
            boolean r13 = r1.containsKey(r6)
            if (r13 == 0) goto L_0x00f8
            java.lang.Object r6 = r1.get(r6)
            java.lang.String r6 = r6.toString()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L_0x00f8
            com.google.zxing.qrcode.decoder.Mode r6 = com.google.zxing.qrcode.decoder.Mode.FNC1_FIRST_POSITION
            int r6 = r6.getBits()
            r9.eyd3OXAZgV(r6, r5)
        L_0x00f8:
            int r6 = r8.getBits()
            r9.eyd3OXAZgV(r6, r5)
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r6 = new oOOO0O0O.o0o0O00O.HISPj7KHQ7
            r6.<init>()
            int[] r13 = oOOO0O0O.o0ooo.C6814eyd3OXAZgV.HISPj7KHQ7
            int r15 = r8.ordinal()
            r13 = r13[r15]
            r15 = 2
            if (r13 == r10) goto L_0x01cd
            if (r13 == r15) goto L_0x0191
            r11 = 3
            if (r13 == r11) goto L_0x0179
            if (r13 != r5) goto L_0x0169
            byte[] r4 = r0.getBytes(r7)     // Catch:{ UnsupportedEncodingException -> 0x0161 }
            int r7 = r4.length
            r11 = 0
        L_0x011c:
            if (r11 >= r7) goto L_0x020d
            byte r13 = r4[r11]
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r16 = r11 + 1
            byte r15 = r4[r16]
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r13 = r13 << r14
            r13 = r13 | r15
            r15 = 33088(0x8140, float:4.6366E-41)
            if (r13 < r15) goto L_0x0136
            r10 = 40956(0x9ffc, float:5.7392E-41)
            if (r13 > r10) goto L_0x0136
            int r13 = r13 - r15
            goto L_0x0146
        L_0x0136:
            r10 = 57408(0xe040, float:8.0446E-41)
            if (r13 < r10) goto L_0x0145
            r10 = 60351(0xebbf, float:8.457E-41)
            if (r13 > r10) goto L_0x0145
            r10 = 49472(0xc140, float:6.9325E-41)
            int r13 = r13 - r10
            goto L_0x0146
        L_0x0145:
            r13 = r12
        L_0x0146:
            if (r13 == r12) goto L_0x0159
            int r10 = r13 >> 8
            int r10 = r10 * 192
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r10 = r10 + r13
            r13 = 13
            r6.eyd3OXAZgV(r10, r13)
            int r11 = r11 + 2
            r10 = 1
            r15 = 2
            goto L_0x011c
        L_0x0159:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "Invalid byte sequence"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x0161:
            r0 = move-exception
            r1 = r0
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            r0.<init>((java.lang.Throwable) r1)
            throw r0
        L_0x0169:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r2 = "Invalid mode: "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x0179:
            byte[] r4 = r0.getBytes(r4)     // Catch:{ UnsupportedEncodingException -> 0x0189 }
            int r7 = r4.length
            r10 = 0
        L_0x017f:
            if (r10 >= r7) goto L_0x020d
            byte r11 = r4[r10]
            r6.eyd3OXAZgV(r11, r14)
            int r10 = r10 + 1
            goto L_0x017f
        L_0x0189:
            r0 = move-exception
            r1 = r0
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            r0.<init>((java.lang.Throwable) r1)
            throw r0
        L_0x0191:
            int r4 = r25.length()
            r7 = 0
        L_0x0196:
            if (r7 >= r4) goto L_0x020d
            char r10 = r0.charAt(r7)
            int r10 = oOOO0O0O.o0ooo.C6809DxDJysLV5r.HISPj7KHQ7(r10)
            if (r10 == r12) goto L_0x01c7
            int r11 = r7 + 1
            if (r11 >= r4) goto L_0x01c1
            char r11 = r0.charAt(r11)
            int r11 = oOOO0O0O.o0ooo.C6809DxDJysLV5r.HISPj7KHQ7(r11)
            if (r11 == r12) goto L_0x01bb
            int r10 = r10 * 45
            int r10 = r10 + r11
            r11 = 11
            r6.eyd3OXAZgV(r10, r11)
            int r7 = r7 + 2
            goto L_0x0196
        L_0x01bb:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            r0.<init>()
            throw r0
        L_0x01c1:
            r7 = 6
            r6.eyd3OXAZgV(r10, r7)
            r7 = r11
            goto L_0x0196
        L_0x01c7:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            r0.<init>()
            throw r0
        L_0x01cd:
            int r4 = r25.length()
            r7 = 0
        L_0x01d2:
            if (r7 >= r4) goto L_0x020d
            char r10 = r0.charAt(r7)
            int r10 = r10 - r11
            int r13 = r7 + 2
            if (r13 >= r4) goto L_0x01f7
            int r15 = r7 + 1
            char r15 = r0.charAt(r15)
            int r15 = r15 - r11
            char r13 = r0.charAt(r13)
            int r13 = r13 - r11
            int r10 = r10 * 100
            r12 = 10
            int r15 = r15 * r12
            int r15 = r15 + r10
            int r15 = r15 + r13
            r6.eyd3OXAZgV(r15, r12)
            int r7 = r7 + 3
        L_0x01f5:
            r12 = -1
            goto L_0x01d2
        L_0x01f7:
            int r7 = r7 + 1
            if (r7 >= r4) goto L_0x0209
            char r7 = r0.charAt(r7)
            int r7 = r7 - r11
            int r10 = r10 * 10
            int r10 = r10 + r7
            r7 = 7
            r6.eyd3OXAZgV(r10, r7)
            r7 = r13
            goto L_0x01f5
        L_0x0209:
            r6.eyd3OXAZgV(r10, r5)
            goto L_0x01f5
        L_0x020d:
            com.google.zxing.EncodeHintType r4 = com.google.zxing.EncodeHintType.QR_VERSION
            boolean r7 = r1.containsKey(r4)
            if (r7 == 0) goto L_0x024e
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = r1.toString()
            int r1 = java.lang.Integer.parseInt(r1)
            oOOO0O0O.oO0Oo.eyd3OXAZgV r1 = oOOO0O0O.oO0Oo.eyd3OXAZgV.BsUTWEAMAI(r1)
            int r4 = r9.R7N8DF4OVS()
            int r7 = r8.getCharacterCountBits(r1)
            int r7 = r7 + r4
            int r4 = r6.R7N8DF4OVS()
            int r4 = r4 + r7
            int r7 = r1.DxDJysLV5r()
            oOOO0O0O.oO0Oo.Wja3o2vx62 r10 = r1.eyd3OXAZgV(r2)
            int r10 = r10.DxDJysLV5r()
            int r7 = r7 - r10
            r10 = 7
            int r4 = r4 + r10
            int r4 = r4 / r14
            if (r7 < r4) goto L_0x0246
            goto L_0x02a8
        L_0x0246:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "Data too big for requested version"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x024e:
            r1 = 1
            oOOO0O0O.oO0Oo.eyd3OXAZgV r4 = oOOO0O0O.oO0Oo.eyd3OXAZgV.BsUTWEAMAI(r1)
            int r1 = r9.R7N8DF4OVS()
            int r4 = r8.getCharacterCountBits(r4)
            int r4 = r4 + r1
            int r1 = r6.R7N8DF4OVS()
            int r1 = r1 + r4
            r4 = 1
        L_0x0262:
            java.lang.String r7 = "Data too big"
            r10 = 40
            if (r4 > r10) goto L_0x074b
            oOOO0O0O.oO0Oo.eyd3OXAZgV r11 = oOOO0O0O.oO0Oo.eyd3OXAZgV.BsUTWEAMAI(r4)
            int r12 = r11.DxDJysLV5r()
            oOOO0O0O.oO0Oo.Wja3o2vx62 r13 = r11.eyd3OXAZgV(r2)
            int r13 = r13.DxDJysLV5r()
            int r12 = r12 - r13
            r13 = 7
            int r15 = r1 + 7
            int r15 = r15 / r14
            if (r12 < r15) goto L_0x073c
            int r1 = r9.R7N8DF4OVS()
            int r4 = r8.getCharacterCountBits(r11)
            int r4 = r4 + r1
            int r1 = r6.R7N8DF4OVS()
            int r1 = r1 + r4
            r4 = 1
        L_0x028e:
            if (r4 > r10) goto L_0x0736
            oOOO0O0O.oO0Oo.eyd3OXAZgV r11 = oOOO0O0O.oO0Oo.eyd3OXAZgV.BsUTWEAMAI(r4)
            int r12 = r11.DxDJysLV5r()
            oOOO0O0O.oO0Oo.Wja3o2vx62 r13 = r11.eyd3OXAZgV(r2)
            int r13 = r13.DxDJysLV5r()
            int r12 = r12 - r13
            r13 = 7
            int r15 = r1 + 7
            int r15 = r15 / r14
            if (r12 < r15) goto L_0x0727
            r1 = r11
        L_0x02a8:
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r4 = new oOOO0O0O.o0o0O00O.HISPj7KHQ7
            r4.<init>()
            r4.Wja3o2vx62(r9)
            com.google.zxing.qrcode.decoder.Mode r7 = com.google.zxing.qrcode.decoder.Mode.BYTE
            if (r8 != r7) goto L_0x02b9
            int r0 = r6.cWbN6pumKk()
            goto L_0x02bd
        L_0x02b9:
            int r0 = r25.length()
        L_0x02bd:
            int r7 = r8.getCharacterCountBits(r1)
            r9 = 1
            int r10 = r9 << r7
            if (r0 >= r10) goto L_0x070b
            r4.eyd3OXAZgV(r0, r7)
            r4.Wja3o2vx62(r6)
            oOOO0O0O.oO0Oo.Wja3o2vx62 r0 = r1.eyd3OXAZgV(r2)
            int r6 = r1.DxDJysLV5r()
            int r7 = r0.DxDJysLV5r()
            int r6 = r6 - r7
            int r7 = r6 << 3
            int r9 = r4.R7N8DF4OVS()
            if (r9 > r7) goto L_0x06eb
            r9 = 0
        L_0x02e2:
            if (r9 >= r5) goto L_0x02f1
            int r10 = r4.R7N8DF4OVS()
            if (r10 >= r7) goto L_0x02f1
            r10 = 0
            r4.HISPj7KHQ7(r10)
            int r9 = r9 + 1
            goto L_0x02e2
        L_0x02f1:
            r10 = 0
            int r5 = r4.R7N8DF4OVS()
            r11 = 7
            r5 = r5 & r11
            if (r5 <= 0) goto L_0x0303
        L_0x02fa:
            if (r5 >= r14) goto L_0x0303
            r4.HISPj7KHQ7(r10)
            int r5 = r5 + 1
            r10 = 0
            goto L_0x02fa
        L_0x0303:
            int r5 = r4.cWbN6pumKk()
            int r5 = r6 - r5
            r9 = 0
        L_0x030a:
            if (r9 >= r5) goto L_0x031b
            r10 = r9 & 1
            if (r10 != 0) goto L_0x0313
            r10 = 236(0xec, float:3.31E-43)
            goto L_0x0315
        L_0x0313:
            r10 = 17
        L_0x0315:
            r4.eyd3OXAZgV(r10, r14)
            int r9 = r9 + 1
            goto L_0x030a
        L_0x031b:
            int r5 = r4.R7N8DF4OVS()
            if (r5 != r7) goto L_0x06e3
            int r5 = r1.DxDJysLV5r()
            int r0 = r0.eyd3OXAZgV()
            int r7 = r4.cWbN6pumKk()
            if (r7 != r6) goto L_0x06db
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r0)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
        L_0x0338:
            if (r9 >= r0) goto L_0x0422
            r13 = 1
            int[] r15 = new int[r13]
            int[] r14 = new int[r13]
            if (r9 >= r0) goto L_0x041a
            int r13 = r5 % r0
            r18 = r3
            int r3 = r0 - r13
            int r19 = r5 / r0
            int r20 = r19 + 1
            int r21 = r6 / r0
            int r22 = r21 + 1
            r27 = r1
            int r1 = r19 - r21
            r19 = r8
            int r8 = r20 - r22
            if (r1 != r8) goto L_0x0412
            r20 = r2
            int r2 = r3 + r13
            if (r0 != r2) goto L_0x040a
            int r2 = r21 + r1
            int r2 = r2 * r3
            int r23 = r22 + r8
            int r23 = r23 * r13
            int r2 = r23 + r2
            if (r5 != r2) goto L_0x0402
            if (r9 >= r3) goto L_0x0372
            r2 = 0
            r15[r2] = r21
            r14[r2] = r1
            goto L_0x0377
        L_0x0372:
            r2 = 0
            r15[r2] = r22
            r14[r2] = r8
        L_0x0377:
            r1 = r15[r2]
            byte[] r2 = new byte[r1]
            int r3 = r10 << 3
            r8 = r3
            r3 = 0
        L_0x037f:
            if (r3 >= r1) goto L_0x03ac
            r25 = r0
            r21 = r5
            r0 = r8
            r5 = 8
            r8 = 0
            r13 = 0
        L_0x038a:
            if (r8 >= r5) goto L_0x03a1
            boolean r5 = r4.BsUTWEAMAI(r0)
            if (r5 == 0) goto L_0x039a
            int r5 = 7 - r8
            r16 = 1
            int r5 = r16 << r5
            r5 = r5 | r13
            r13 = r5
        L_0x039a:
            int r0 = r0 + 1
            int r8 = r8 + 1
            r5 = 8
            goto L_0x038a
        L_0x03a1:
            byte r5 = (byte) r13
            r2[r3] = r5
            int r3 = r3 + 1
            r8 = r0
            r5 = r21
            r0 = r25
            goto L_0x037f
        L_0x03ac:
            r25 = r0
            r21 = r5
            r0 = 0
            r3 = r14[r0]
            int r0 = r1 + r3
            int[] r0 = new int[r0]
            r5 = 0
        L_0x03b8:
            if (r5 >= r1) goto L_0x03c3
            byte r8 = r2[r5]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r0[r5] = r8
            int r5 = r5 + 1
            goto L_0x03b8
        L_0x03c3:
            oOOO0O0O.o0o0O00o.eyd3OXAZgV r5 = new oOOO0O0O.o0o0O00o.eyd3OXAZgV
            oOOO0O0O.o0o0O00o.HISPj7KHQ7 r8 = oOOO0O0O.o0o0O00o.C6229HISPj7KHQ7.BsUTWEAMAI
            r5.<init>(r8)
            r5.HISPj7KHQ7(r3, r0)
            byte[] r5 = new byte[r3]
            r8 = 0
        L_0x03d0:
            if (r8 >= r3) goto L_0x03dc
            int r13 = r1 + r8
            r13 = r0[r13]
            byte r13 = (byte) r13
            r5[r8] = r13
            int r8 = r8 + 1
            goto L_0x03d0
        L_0x03dc:
            oOOO0O0O.o0ooo.HISPj7KHQ7 r0 = new oOOO0O0O.o0ooo.HISPj7KHQ7
            r0.<init>(r2, r5)
            r7.add(r0)
            int r11 = java.lang.Math.max(r11, r1)
            int r12 = java.lang.Math.max(r12, r3)
            r0 = 0
            r1 = r15[r0]
            int r10 = r10 + r1
            int r9 = r9 + 1
            r0 = r25
            r1 = r27
            r3 = r18
            r8 = r19
            r2 = r20
            r5 = r21
            r14 = 8
            goto L_0x0338
        L_0x0402:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "Total bytes mismatch"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x040a:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "RS blocks mismatch"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x0412:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "EC bytes mismatch"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x041a:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "Block ID too large"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x0422:
            r27 = r1
            r20 = r2
            r18 = r3
            r21 = r5
            r19 = r8
            if (r6 != r10) goto L_0x06d3
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r0 = new oOOO0O0O.o0o0O00O.HISPj7KHQ7
            r0.<init>()
            r1 = 0
        L_0x0434:
            if (r1 >= r11) goto L_0x0458
            java.util.Iterator r2 = r7.iterator()
        L_0x043a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0455
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o0ooo.HISPj7KHQ7 r3 = (oOOO0O0O.o0ooo.C6810HISPj7KHQ7) r3
            byte[] r3 = r3.HISPj7KHQ7()
            int r4 = r3.length
            if (r1 >= r4) goto L_0x043a
            byte r3 = r3[r1]
            r4 = 8
            r0.eyd3OXAZgV(r3, r4)
            goto L_0x043a
        L_0x0455:
            int r1 = r1 + 1
            goto L_0x0434
        L_0x0458:
            r1 = 0
        L_0x0459:
            if (r1 >= r12) goto L_0x047d
            java.util.Iterator r2 = r7.iterator()
        L_0x045f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x047a
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o0ooo.HISPj7KHQ7 r3 = (oOOO0O0O.o0ooo.C6810HISPj7KHQ7) r3
            byte[] r3 = r3.Wja3o2vx62()
            int r4 = r3.length
            if (r1 >= r4) goto L_0x045f
            byte r3 = r3[r1]
            r4 = 8
            r0.eyd3OXAZgV(r3, r4)
            goto L_0x045f
        L_0x047a:
            int r1 = r1 + 1
            goto L_0x0459
        L_0x047d:
            int r1 = r0.cWbN6pumKk()
            r2 = r21
            if (r2 != r1) goto L_0x06b5
            oOOO0O0O.o0ooo.cWbN6pumKk r1 = new oOOO0O0O.o0ooo.cWbN6pumKk
            r1.<init>()
            r2 = r20
            r1.Wja3o2vx62(r2)
            r8 = r19
            r1.BsUTWEAMAI(r8)
            r11 = r27
            r1.R7N8DF4OVS(r11)
            int r3 = r11.Wja3o2vx62()
            oOOO0O0O.o0ooo.Wja3o2vx62 r4 = new oOOO0O0O.o0ooo.Wja3o2vx62
            r4.<init>(r3, r3)
            r3 = 2147483647(0x7fffffff, float:NaN)
            r10 = 0
            r12 = -1
        L_0x04a7:
            r13 = 8
            if (r10 >= r13) goto L_0x0652
            oOOO0O0O.o0ooo.C6811R7N8DF4OVS.HISPj7KHQ7(r0, r2, r11, r10, r4)
            r5 = 1
            int r6 = oOOO0O0O.o0ooo.C6808BsUTWEAMAI.HISPj7KHQ7(r4, r5)
            r7 = 0
            int r8 = oOOO0O0O.o0ooo.C6808BsUTWEAMAI.HISPj7KHQ7(r4, r7)
            int r8 = r8 + r6
            byte[][] r6 = r4.eyd3OXAZgV()
            int r7 = r4.BsUTWEAMAI()
            int r9 = r4.DxDJysLV5r()
            r14 = 0
            r15 = 0
        L_0x04c7:
            int r13 = r9 + -1
            if (r14 >= r13) goto L_0x04fd
            r13 = r6[r14]
            r25 = r9
            r17 = r15
            r15 = 0
        L_0x04d2:
            int r9 = r7 + -1
            if (r15 >= r9) goto L_0x04f3
            byte r5 = r13[r15]
            int r9 = r15 + 1
            r27 = r7
            byte r7 = r13[r9]
            if (r5 != r7) goto L_0x04ee
            int r7 = r14 + 1
            r7 = r6[r7]
            byte r15 = r7[r15]
            if (r5 != r15) goto L_0x04ee
            byte r7 = r7[r9]
            if (r5 != r7) goto L_0x04ee
            int r17 = r17 + 1
        L_0x04ee:
            r7 = r27
            r15 = r9
            r5 = 1
            goto L_0x04d2
        L_0x04f3:
            r27 = r7
            int r14 = r14 + 1
            r9 = r25
            r15 = r17
            r5 = 1
            goto L_0x04c7
        L_0x04fd:
            int r15 = r15 * 3
            int r15 = r15 + r8
            byte[][] r5 = r4.eyd3OXAZgV()
            int r6 = r4.BsUTWEAMAI()
            int r7 = r4.DxDJysLV5r()
            r8 = 0
            r9 = 0
        L_0x050e:
            if (r8 >= r7) goto L_0x0607
            r13 = 0
        L_0x0511:
            if (r13 >= r6) goto L_0x05fd
            r14 = r5[r8]
            r25 = r0
            int r0 = r13 + 6
            if (r0 >= r6) goto L_0x0580
            r27 = r6
            byte r6 = r14[r13]
            r20 = r2
            r2 = 1
            if (r6 != r2) goto L_0x0584
            int r6 = r13 + 1
            byte r6 = r14[r6]
            if (r6 != 0) goto L_0x0584
            int r6 = r13 + 2
            byte r6 = r14[r6]
            if (r6 != r2) goto L_0x0584
            int r6 = r13 + 3
            byte r6 = r14[r6]
            if (r6 != r2) goto L_0x0584
            int r6 = r13 + 4
            byte r6 = r14[r6]
            if (r6 != r2) goto L_0x0584
            int r6 = r13 + 5
            byte r6 = r14[r6]
            if (r6 != 0) goto L_0x0584
            byte r0 = r14[r0]
            if (r0 != r2) goto L_0x0584
            int r0 = r13 + -4
            r6 = 0
            int r0 = java.lang.Math.max(r0, r6)
            int r6 = r14.length
            int r6 = java.lang.Math.min(r13, r6)
        L_0x0552:
            if (r0 >= r6) goto L_0x057d
            r17 = r6
            byte r6 = r14[r0]
            if (r6 != r2) goto L_0x0577
            int r0 = r13 + 7
            int r2 = r13 + 11
            r6 = 0
            int r0 = java.lang.Math.max(r0, r6)
            int r6 = r14.length
            int r2 = java.lang.Math.min(r2, r6)
        L_0x0568:
            if (r0 >= r2) goto L_0x057d
            byte r6 = r14[r0]
            r17 = r2
            r2 = 1
            if (r6 != r2) goto L_0x0572
            goto L_0x0584
        L_0x0572:
            int r0 = r0 + 1
            r2 = r17
            goto L_0x0568
        L_0x0577:
            int r0 = r0 + 1
            r6 = r17
            r2 = 1
            goto L_0x0552
        L_0x057d:
            int r9 = r9 + 1
            goto L_0x0584
        L_0x0580:
            r20 = r2
            r27 = r6
        L_0x0584:
            int r0 = r8 + 6
            if (r0 >= r7) goto L_0x05f3
            r2 = r5[r8]
            byte r2 = r2[r13]
            r6 = 1
            if (r2 != r6) goto L_0x05f3
            int r2 = r8 + 1
            r2 = r5[r2]
            byte r2 = r2[r13]
            if (r2 != 0) goto L_0x05f3
            int r2 = r8 + 2
            r2 = r5[r2]
            byte r2 = r2[r13]
            if (r2 != r6) goto L_0x05f3
            int r2 = r8 + 3
            r2 = r5[r2]
            byte r2 = r2[r13]
            if (r2 != r6) goto L_0x05f3
            int r2 = r8 + 4
            r2 = r5[r2]
            byte r2 = r2[r13]
            if (r2 != r6) goto L_0x05f3
            int r2 = r8 + 5
            r2 = r5[r2]
            byte r2 = r2[r13]
            if (r2 != 0) goto L_0x05f3
            r0 = r5[r0]
            byte r0 = r0[r13]
            if (r0 != r6) goto L_0x05f3
            int r0 = r8 + -4
            r2 = 0
            int r0 = java.lang.Math.max(r0, r2)
            int r2 = r5.length
            int r2 = java.lang.Math.min(r8, r2)
        L_0x05c9:
            if (r0 >= r2) goto L_0x05f1
            r14 = r5[r0]
            byte r14 = r14[r13]
            if (r14 != r6) goto L_0x05ed
            int r0 = r8 + 7
            int r2 = r8 + 11
            r14 = 0
            int r0 = java.lang.Math.max(r0, r14)
            int r6 = r5.length
            int r2 = java.lang.Math.min(r2, r6)
        L_0x05df:
            if (r0 >= r2) goto L_0x05f1
            r6 = r5[r0]
            byte r6 = r6[r13]
            r14 = 1
            if (r6 != r14) goto L_0x05e9
            goto L_0x05f3
        L_0x05e9:
            int r0 = r0 + 1
            r14 = 0
            goto L_0x05df
        L_0x05ed:
            int r0 = r0 + 1
            r6 = 1
            goto L_0x05c9
        L_0x05f1:
            int r9 = r9 + 1
        L_0x05f3:
            int r13 = r13 + 1
            r0 = r25
            r6 = r27
            r2 = r20
            goto L_0x0511
        L_0x05fd:
            r25 = r0
            r20 = r2
            r27 = r6
            int r8 = r8 + 1
            goto L_0x050e
        L_0x0607:
            r25 = r0
            r20 = r2
            int r9 = r9 * 40
            int r9 = r9 + r15
            byte[][] r0 = r4.eyd3OXAZgV()
            int r2 = r4.BsUTWEAMAI()
            int r5 = r4.DxDJysLV5r()
            r6 = 0
            r7 = 0
        L_0x061c:
            if (r6 >= r5) goto L_0x0630
            r8 = r0[r6]
            r13 = 0
        L_0x0621:
            if (r13 >= r2) goto L_0x062d
            byte r14 = r8[r13]
            r15 = 1
            if (r14 != r15) goto L_0x062a
            int r7 = r7 + 1
        L_0x062a:
            int r13 = r13 + 1
            goto L_0x0621
        L_0x062d:
            int r6 = r6 + 1
            goto L_0x061c
        L_0x0630:
            int r0 = r4.DxDJysLV5r()
            int r2 = r4.BsUTWEAMAI()
            int r2 = r2 * r0
            int r0 = r7 << 1
            int r0 = r0 - r2
            int r0 = java.lang.Math.abs(r0)
            r13 = 10
            int r0 = r0 * r13
            int r0 = r0 / r2
            int r0 = r0 * r13
            int r0 = r0 + r9
            if (r0 >= r3) goto L_0x064a
            r3 = r0
            r12 = r10
        L_0x064a:
            int r10 = r10 + 1
            r0 = r25
            r2 = r20
            goto L_0x04a7
        L_0x0652:
            r25 = r0
            r20 = r2
            r1.eyd3OXAZgV(r12)
            oOOO0O0O.o0ooo.C6811R7N8DF4OVS.HISPj7KHQ7(r0, r2, r11, r12, r4)
            r1.DxDJysLV5r(r4)
            oOOO0O0O.o0ooo.Wja3o2vx62 r0 = r1.HISPj7KHQ7()
            if (r0 == 0) goto L_0x06af
            int r1 = r0.BsUTWEAMAI()
            int r2 = r0.DxDJysLV5r()
            r3 = 1
            int r4 = r18 << 1
            int r3 = r1 + r4
            int r4 = r4 + r2
            r5 = 200(0xc8, float:2.8E-43)
            int r6 = java.lang.Math.max(r5, r3)
            int r5 = java.lang.Math.max(r5, r4)
            int r3 = r6 / r3
            int r4 = r5 / r4
            int r3 = java.lang.Math.min(r3, r4)
            int r4 = r1 * r3
            int r4 = r6 - r4
            r12 = 2
            int r4 = r4 / r12
            int r7 = r2 * r3
            int r7 = r5 - r7
            int r7 = r7 / r12
            oOOO0O0O.o0o0O00O.Wja3o2vx62 r8 = new oOOO0O0O.o0o0O00O.Wja3o2vx62
            r8.<init>(r6, r5)
            r10 = 0
        L_0x0696:
            if (r10 >= r2) goto L_0x06ae
            r6 = r4
            r5 = 0
        L_0x069a:
            if (r5 >= r1) goto L_0x06aa
            byte r9 = r0.Wja3o2vx62(r5, r10)
            r11 = 1
            if (r9 != r11) goto L_0x06a6
            r8.cWbN6pumKk(r6, r7, r3, r3)
        L_0x06a6:
            int r5 = r5 + 1
            int r6 = r6 + r3
            goto L_0x069a
        L_0x06aa:
            int r10 = r10 + 1
            int r7 = r7 + r3
            goto L_0x0696
        L_0x06ae:
            return r8
        L_0x06af:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x06b5:
            com.google.zxing.WriterException r1 = new com.google.zxing.WriterException
            java.lang.String r3 = "Interleaving error: "
            java.lang.String r4 = " and "
            java.lang.StringBuilder r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r2, r3, r4)
            int r0 = r0.cWbN6pumKk()
            r2.append(r0)
            java.lang.String r0 = " differ."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>((java.lang.String) r0)
            throw r1
        L_0x06d3:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "Data bytes does not match offset"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x06db:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "Number of bits and data bytes does not match"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x06e3:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "Bits size does not equal capacity"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x06eb:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "data bits cannot fit in the QR Code"
            r1.<init>(r2)
            int r2 = r4.R7N8DF4OVS()
            r1.append(r2)
            java.lang.String r2 = " > "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x070b:
            com.google.zxing.WriterException r1 = new com.google.zxing.WriterException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = " is bigger than "
            r2.append(r0)
            r3 = 1
            int r10 = r10 - r3
            r2.append(r10)
            java.lang.String r0 = r2.toString()
            r1.<init>((java.lang.String) r0)
            throw r1
        L_0x0727:
            r18 = r3
            r3 = 1
            r11 = 7
            r12 = 2
            r13 = 10
            int r4 = r4 + 1
            r3 = r18
            r14 = 8
            goto L_0x028e
        L_0x0736:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            r0.<init>((java.lang.String) r7)
            throw r0
        L_0x073c:
            r18 = r3
            r3 = 1
            r11 = 7
            r12 = 2
            r13 = 10
            int r4 = r4 + 1
            r3 = r18
            r14 = 8
            goto L_0x0262
        L_0x074b:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            r0.<init>((java.lang.String) r7)
            throw r0
        L_0x0751:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r26)
            java.lang.String r2 = "Can only encode QR_CODE, but got "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x0761:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Found empty contents"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0O0oo.C6253HISPj7KHQ7.cWbN6pumKk(java.lang.String, com.google.zxing.BarcodeFormat, java.util.EnumMap):oOOO0O0O.o0o0O00O.Wja3o2vx62");
    }
}
