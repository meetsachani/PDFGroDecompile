package com.bykv.vk.openvk.preload.a.b.a.a;

import java.util.TimeZone;

public final class a {
    private static final TimeZone a = TimeZone.getTimeZone("UTC");

    /* JADX WARNING: Removed duplicated region for block: B:84:0x01b4  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01b6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.Date a(java.lang.String r19, java.text.ParsePosition r20) throws java.text.ParseException {
        /*
            r1 = r19
            r2 = r20
            java.lang.String r0 = "00"
            int r3 = r20.getIndex()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r4 = r3 + 4
            int r5 = a((java.lang.String) r1, (int) r3, (int) r4)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r6 = 45
            boolean r7 = a((java.lang.String) r1, (int) r4, (char) r6)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r8 = 5
            if (r7 == 0) goto L_0x001b
            int r4 = r3 + 5
        L_0x001b:
            int r3 = r4 + 2
            int r7 = a((java.lang.String) r1, (int) r4, (int) r3)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            boolean r9 = a((java.lang.String) r1, (int) r3, (char) r6)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r9 == 0) goto L_0x0029
            int r3 = r4 + 3
        L_0x0029:
            int r4 = r3 + 2
            int r9 = a((java.lang.String) r1, (int) r3, (int) r4)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r10 = 84
            boolean r10 = a((java.lang.String) r1, (int) r4, (char) r10)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r11 = 1
            if (r10 != 0) goto L_0x0055
            int r12 = r19.length()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r12 > r4) goto L_0x0055
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r7 = r7 - r11
            r0.<init>(r5, r7, r9)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r2.setIndex(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.util.Date r0 = r0.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            return r0
        L_0x004c:
            r0 = move-exception
            goto L_0x01b2
        L_0x004f:
            r0 = move-exception
            goto L_0x01b2
        L_0x0052:
            r0 = move-exception
            goto L_0x01b2
        L_0x0055:
            r12 = 43
            r13 = 90
            r15 = 2
            if (r10 == 0) goto L_0x00d9
            int r4 = r3 + 3
            int r10 = r3 + 5
            int r4 = a((java.lang.String) r1, (int) r4, (int) r10)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r14 = 58
            boolean r16 = a((java.lang.String) r1, (int) r10, (char) r14)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r16 == 0) goto L_0x006e
            int r10 = r3 + 6
        L_0x006e:
            int r3 = r10 + 2
            int r16 = a((java.lang.String) r1, (int) r10, (int) r3)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            boolean r14 = a((java.lang.String) r1, (int) r3, (char) r14)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r14 == 0) goto L_0x007d
            int r10 = r10 + 3
            r3 = r10
        L_0x007d:
            int r10 = r19.length()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r10 <= r3) goto L_0x00cf
            char r10 = r1.charAt(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r10 == r13) goto L_0x00cf
            if (r10 == r12) goto L_0x00cf
            if (r10 == r6) goto L_0x00cf
            int r10 = r3 + 2
            int r14 = a((java.lang.String) r1, (int) r3, (int) r10)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r8 = 59
            if (r14 <= r8) goto L_0x009d
            r8 = 63
            if (r14 >= r8) goto L_0x009d
            r14 = 59
        L_0x009d:
            r8 = 46
            boolean r8 = a((java.lang.String) r1, (int) r10, (char) r8)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r8 == 0) goto L_0x00c9
            int r8 = r3 + 3
            int r10 = r3 + 4
            int r10 = a((java.lang.String) r1, (int) r10)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r3 = r3 + 6
            int r3 = java.lang.Math.min(r10, r3)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r17 = a((java.lang.String) r1, (int) r8, (int) r3)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r3 = r3 - r8
            if (r3 == r11) goto L_0x00c0
            if (r3 == r15) goto L_0x00bd
            goto L_0x00c2
        L_0x00bd:
            int r17 = r17 * 10
            goto L_0x00c2
        L_0x00c0:
            int r17 = r17 * 100
        L_0x00c2:
            r3 = r4
            r4 = r10
            r8 = r16
            r10 = r17
            goto L_0x00dd
        L_0x00c9:
            r3 = r4
            r4 = r10
            r8 = r16
            r10 = 0
            goto L_0x00dd
        L_0x00cf:
            r8 = r16
            r10 = 0
            r14 = 0
            r18 = r4
            r4 = r3
            r3 = r18
            goto L_0x00dd
        L_0x00d9:
            r3 = 0
            r8 = 0
            r10 = 0
            r14 = 0
        L_0x00dd:
            int r15 = r19.length()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r15 <= r4) goto L_0x01aa
            char r15 = r1.charAt(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r15 != r13) goto L_0x00ee
            java.util.TimeZone r0 = a     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r4 = r4 + r11
            goto L_0x0179
        L_0x00ee:
            if (r15 == r12) goto L_0x010c
            if (r15 != r6) goto L_0x00f3
            goto L_0x010c
        L_0x00f3:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r4 = "Invalid time zone indicator '"
            r3.<init>(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r3.append(r15)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r4 = "'"
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r3 = r3.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
        L_0x010c:
            java.lang.String r6 = r1.substring(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r12 = r6.length()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r13 = 5
            if (r12 < r13) goto L_0x0118
            goto L_0x011c
        L_0x0118:
            java.lang.String r6 = r6.concat(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
        L_0x011c:
            int r0 = r6.length()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r4 = r4 + r0
            java.lang.String r0 = "+0000"
            boolean r0 = r0.equals(r6)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r0 != 0) goto L_0x0177
            java.lang.String r0 = "+00:00"
            boolean r0 = r0.equals(r6)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r0 == 0) goto L_0x0132
            goto L_0x0177
        L_0x0132:
            java.lang.String r0 = "GMT"
            java.lang.String r0 = r0.concat(r6)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.util.TimeZone r6 = java.util.TimeZone.getTimeZone(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r12 = r6.getID()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            boolean r13 = r12.equals(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r13 != 0) goto L_0x0175
            java.lang.String r13 = ":"
            java.lang.String r15 = ""
            java.lang.String r12 = r12.replace(r13, r15)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            boolean r12 = r12.equals(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            if (r12 == 0) goto L_0x0155
            goto L_0x0175
        L_0x0155:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r5 = "Mismatching time zone indicator: "
            r4.<init>(r5)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r4.append(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r0 = " given, resolves to "
            r4.append(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r0 = r6.getID()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r4.append(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r0 = r4.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r3.<init>(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            throw r3     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
        L_0x0175:
            r0 = r6
            goto L_0x0179
        L_0x0177:
            java.util.TimeZone r0 = a     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
        L_0x0179:
            java.util.GregorianCalendar r6 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r6.<init>(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r0 = 0
            r6.setLenient(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r6.set(r11, r5)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            int r7 = r7 - r11
            r0 = 2
            r6.set(r0, r7)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r0 = 5
            r6.set(r0, r9)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r0 = 11
            r6.set(r0, r3)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r0 = 12
            r6.set(r0, r8)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r0 = 13
            r6.set(r0, r14)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r0 = 14
            r6.set(r0, r10)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            r2.setIndex(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.util.Date r0 = r6.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            return r0
        L_0x01aa:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            java.lang.String r3 = "No time zone indicator"
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x0052, NumberFormatException -> 0x004f, IllegalArgumentException -> 0x004c }
        L_0x01b2:
            if (r1 != 0) goto L_0x01b6
            r1 = 0
            goto L_0x01be
        L_0x01b6:
            java.lang.String r3 = "\""
            r4 = 34
            java.lang.String r1 = oOOO0O0O.o000ooo0.OooOOO0.eyd3OXAZgV(r4, r3, r1)
        L_0x01be:
            java.lang.String r3 = r0.getMessage()
            if (r3 == 0) goto L_0x01ca
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x01e5
        L_0x01ca:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "("
            r3.<init>(r4)
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = ")"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L_0x01e5:
            java.text.ParseException r4 = new java.text.ParseException
            java.lang.String r5 = "Failed to parse date ["
            java.lang.String r6 = "]: "
            java.lang.String r1 = oOOO0O0O.o000ooo0.OooOOO0.OooO0O0(r5, r1, r6, r3)
            int r2 = r20.getIndex()
            r4.<init>(r1, r2)
            r4.initCause(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.b.a.a.a.a(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    private static boolean a(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    private static int a(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int digit = Character.digit(str.charAt(i), 10);
            if (digit >= 0) {
                i3 = -digit;
            } else {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int i5 = i4 + 1;
            int digit2 = Character.digit(str.charAt(i4), 10);
            if (digit2 >= 0) {
                i3 = (i3 * 10) - digit2;
                i4 = i5;
            } else {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
        }
        return -i3;
    }

    private static int a(String str, int i) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt < '0' || charAt > '9') {
                return i;
            }
            i++;
        }
        return str.length();
    }
}
