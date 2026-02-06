package oOOO0O0O.o0ooO0Oo;

/* renamed from: oOOO0O0O.o0ooO0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6776HISPj7KHQ7 {
    private static final byte EQUALS_SIGN = 61;
    private static final byte EQUALS_SIGN_ENC = -1;
    private static final int MAX_LINE_LENGTH = 76;
    private static final byte NEW_LINE = 10;
    private static final String PREFERRED_ENCODING = "UTF-8";
    private static final byte WHITE_SPACE_ENC = -5;
    private static final byte[] _ORDERED_ALPHABET = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};
    private static final byte[] _ORDERED_DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, NEW_LINE, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, EQUALS_SIGN, 62, 63, -9, -9, -9, -9};
    private static final byte[] _STANDARD_ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] _STANDARD_DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, EQUALS_SIGN, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, NEW_LINE, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9};
    private static final byte[] _URL_SAFE_ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] _URL_SAFE_DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, EQUALS_SIGN, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, NEW_LINE, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9};

    /* JADX WARNING: Can't wrap try/catch for region: R(6:37|(10:38|39|40|41|42|43|(3:44|45|(1:47)(1:91))|52|53|54)|55|56|57|58) */
    /* JADX WARNING: Can't wrap try/catch for region: R(9:48|49|73|74|75|76|77|78|79) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0197 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x019a */
    /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x01b8 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x01bb */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] HISPj7KHQ7(java.lang.String r18) {
        /*
            java.lang.String r0 = "UTF-8"
            r1 = r18
            byte[] r0 = r1.getBytes(r0)     // Catch:{ UnsupportedEncodingException -> 0x000b }
            goto L_0x000f
        L_0x0009:
            r1 = r18
        L_0x000b:
            byte[] r0 = r18.getBytes()
        L_0x000f:
            int r1 = r0.length
            byte[] r2 = _STANDARD_DECODABET
            int r3 = r1 * 3
            r4 = 4
            int r3 = r3 / r4
            byte[] r3 = new byte[r3]
            byte[] r5 = new byte[r4]
            r6 = 0
            r7 = r6
            r8 = r7
            r9 = r8
        L_0x001e:
            r10 = 1
            if (r7 >= r1) goto L_0x0151
            byte r12 = r0[r7]
            r12 = r12 & 127(0x7f, float:1.78E-43)
            byte r12 = (byte) r12
            byte r13 = r2[r12]
            r14 = -5
            java.lang.String r15 = ": "
            if (r13 < r14) goto L_0x0136
            r14 = -1
            if (r13 < r14) goto L_0x0131
            int r13 = r8 + 1
            r5[r8] = r12
            r8 = 3
            if (r13 <= r8) goto L_0x0130
            byte[] r13 = _STANDARD_DECODABET
            r16 = 2
            byte r11 = r5[r16]
            r14 = 61
            if (r11 != r14) goto L_0x005a
            byte r8 = r5[r6]
            byte r8 = r13[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 18
            byte r11 = r5[r10]
            byte r11 = r13[r11]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 12
            r8 = r8 | r11
            int r8 = r8 >>> 16
            byte r8 = (byte) r8
            r3[r9] = r8
            r14 = r10
            goto L_0x0128
        L_0x005a:
            byte r4 = r5[r8]
            if (r4 != r14) goto L_0x0086
            byte r4 = r5[r6]
            byte r4 = r13[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 18
            byte r8 = r5[r10]
            byte r8 = r13[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 12
            r4 = r4 | r8
            byte r8 = r13[r11]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 6
            r4 = r4 | r8
            int r8 = r4 >>> 16
            byte r8 = (byte) r8
            r3[r9] = r8
            int r8 = r9 + 1
            int r4 = r4 >>> 8
            byte r4 = (byte) r4
            r3[r8] = r4
            r14 = r16
            goto L_0x0128
        L_0x0086:
            byte r17 = r5[r6]     // Catch:{ Exception -> 0x00b6 }
            byte r14 = r13[r17]     // Catch:{ Exception -> 0x00b6 }
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 18
            byte r17 = r5[r10]     // Catch:{ Exception -> 0x00b6 }
            byte r8 = r13[r17]     // Catch:{ Exception -> 0x00b6 }
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 12
            r8 = r8 | r14
            byte r11 = r13[r11]     // Catch:{ Exception -> 0x00b6 }
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 6
            r8 = r8 | r11
            byte r4 = r13[r4]     // Catch:{ Exception -> 0x00b6 }
            r4 = r4 & 255(0xff, float:3.57E-43)
            r4 = r4 | r8
            int r8 = r4 >> 16
            byte r8 = (byte) r8     // Catch:{ Exception -> 0x00b6 }
            r3[r9] = r8     // Catch:{ Exception -> 0x00b6 }
            int r8 = r9 + 1
            int r11 = r4 >> 8
            byte r11 = (byte) r11     // Catch:{ Exception -> 0x00b6 }
            r3[r8] = r11     // Catch:{ Exception -> 0x00b6 }
            int r8 = r9 + 2
            byte r4 = (byte) r4     // Catch:{ Exception -> 0x00b6 }
            r3[r8] = r4     // Catch:{ Exception -> 0x00b6 }
            r14 = 3
            goto L_0x0128
        L_0x00b6:
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r11 = ""
            r8.<init>(r11)
            byte r14 = r5[r6]
            r8.append(r14)
            r8.append(r15)
            byte r14 = r5[r6]
            byte r14 = r13[r14]
            r8.append(r14)
            java.lang.String r8 = r8.toString()
            r4.println(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r11)
            byte r14 = r5[r10]
            r8.append(r14)
            r8.append(r15)
            byte r14 = r5[r10]
            byte r14 = r13[r14]
            r8.append(r14)
            java.lang.String r8 = r8.toString()
            r4.println(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r11)
            byte r14 = r5[r16]
            r8.append(r14)
            r8.append(r15)
            byte r14 = r5[r16]
            byte r14 = r13[r14]
            r8.append(r14)
            java.lang.String r8 = r8.toString()
            r4.println(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r11)
            r11 = 3
            byte r14 = r5[r11]
            r8.append(r14)
            r8.append(r15)
            byte r11 = r5[r11]
            byte r11 = r13[r11]
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            r4.println(r8)
            r14 = -1
        L_0x0128:
            int r9 = r9 + r14
            r4 = 61
            if (r12 != r4) goto L_0x012e
            goto L_0x0151
        L_0x012e:
            r8 = r6
            goto L_0x0131
        L_0x0130:
            r8 = r13
        L_0x0131:
            int r7 = r7 + 1
            r4 = 4
            goto L_0x001e
        L_0x0136:
            java.io.PrintStream r1 = java.lang.System.err
            java.lang.String r2 = "Bad Base64 input character at "
            java.lang.StringBuilder r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r7, r2, r15)
            byte r0 = r0[r7]
            r2.append(r0)
            java.lang.String r0 = "(decimal)"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.println(r0)
            r0 = 0
            goto L_0x0156
        L_0x0151:
            byte[] r0 = new byte[r9]
            java.lang.System.arraycopy(r3, r6, r0, r6, r9)
        L_0x0156:
            if (r0 == 0) goto L_0x01c3
            int r1 = r0.length
            r2 = 4
            if (r1 < r2) goto L_0x01c3
            byte r1 = r0[r6]
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r2 = r0[r10]
            int r2 = r2 << 8
            r3 = 65280(0xff00, float:9.1477E-41)
            r2 = r2 & r3
            r1 = r1 | r2
            r2 = 35615(0x8b1f, float:4.9907E-41)
            if (r2 != r1) goto L_0x01c3
            r1 = 2048(0x800, float:2.87E-42)
            byte[] r1 = new byte[r1]
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x01b1, all -> 0x01ac }
            r2.<init>()     // Catch:{ IOException -> 0x01b1, all -> 0x01ac }
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x01a9, all -> 0x01a5 }
            r3.<init>(r0)     // Catch:{ IOException -> 0x01a9, all -> 0x01a5 }
            java.util.zip.GZIPInputStream r4 = new java.util.zip.GZIPInputStream     // Catch:{ IOException -> 0x01a2, all -> 0x019e }
            r4.<init>(r3)     // Catch:{ IOException -> 0x01a2, all -> 0x019e }
        L_0x0181:
            int r5 = r4.read(r1)     // Catch:{ IOException -> 0x018e, all -> 0x018b }
            if (r5 < 0) goto L_0x0190
            r2.write(r1, r6, r5)     // Catch:{ IOException -> 0x018e, all -> 0x018b }
            goto L_0x0181
        L_0x018b:
            r0 = move-exception
            r11 = r2
            goto L_0x01b5
        L_0x018e:
            r11 = r2
            goto L_0x01bf
        L_0x0190:
            byte[] r0 = r2.toByteArray()     // Catch:{ IOException -> 0x018e, all -> 0x018b }
            r2.close()     // Catch:{ Exception -> 0x0197 }
        L_0x0197:
            r4.close()     // Catch:{ Exception -> 0x019a }
        L_0x019a:
            r3.close()     // Catch:{ Exception -> 0x01c3 }
            goto L_0x01c3
        L_0x019e:
            r0 = move-exception
            r11 = r2
        L_0x01a0:
            r4 = 0
            goto L_0x01b5
        L_0x01a2:
            r11 = r2
        L_0x01a3:
            r4 = 0
            goto L_0x01bf
        L_0x01a5:
            r0 = move-exception
            r11 = r2
            r3 = 0
            goto L_0x01a0
        L_0x01a9:
            r11 = r2
            r3 = 0
            goto L_0x01a3
        L_0x01ac:
            r0 = move-exception
            r3 = 0
            r4 = 0
            r11 = 0
            goto L_0x01b5
        L_0x01b1:
            r3 = 0
            r4 = 0
            r11 = 0
            goto L_0x01bf
        L_0x01b5:
            r11.close()     // Catch:{ Exception -> 0x01b8 }
        L_0x01b8:
            r4.close()     // Catch:{ Exception -> 0x01bb }
        L_0x01bb:
            r3.close()     // Catch:{ Exception -> 0x01be }
        L_0x01be:
            throw r0
        L_0x01bf:
            r11.close()     // Catch:{ Exception -> 0x0197 }
            goto L_0x0197
        L_0x01c3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0Oo.C6776HISPj7KHQ7.HISPj7KHQ7(java.lang.String):byte[]");
    }
}
