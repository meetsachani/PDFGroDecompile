package com.zendesk.service;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;

public class ZendeskDateTypeAdapter extends TypeAdapter<Date> {
    private static final String LOG_TAG = "ZendeskDateTypeAdapter";
    private static final String PARSING_ERROR_FORMAT = "Failed to parse Date from: %s";
    private static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone(UTC_ID);
    private static final String UTC_ID = "UTC";

    public static int DxDJysLV5r(String str, int i, int i2) {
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
            int digit2 = Character.digit(str.charAt(i4), 10);
            if (digit2 >= 0) {
                i3 = (i3 * 10) - digit2;
                i4++;
            } else {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
        }
        return -i3;
    }

    public static boolean HISPj7KHQ7(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    public static void Wja3o2vx62(StringBuilder sb, int i, int i2) {
        String num = Integer.toString(i);
        for (int length = i2 - num.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(num);
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x00e5 A[Catch:{ IndexOutOfBoundsException -> 0x004c }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0138 A[Catch:{ IndexOutOfBoundsException -> 0x004c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.Date eyd3OXAZgV(java.lang.String r17, java.text.ParsePosition r18) {
        /*
            r1 = r17
            r2 = r18
            java.lang.String r3 = "'"
            int r0 = r18.getIndex()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            int r4 = r0 + 4
            int r5 = DxDJysLV5r(r1, r0, r4)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r6 = 45
            boolean r7 = HISPj7KHQ7(r1, r4, r6)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r8 = 5
            if (r7 == 0) goto L_0x001b
            int r4 = r0 + 5
        L_0x001b:
            int r0 = r4 + 2
            int r7 = DxDJysLV5r(r1, r4, r0)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            boolean r9 = HISPj7KHQ7(r1, r0, r6)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r9 == 0) goto L_0x0029
            int r0 = r4 + 3
        L_0x0029:
            int r4 = r0 + 2
            int r9 = DxDJysLV5r(r1, r0, r4)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r10 = 84
            boolean r10 = HISPj7KHQ7(r1, r4, r10)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r11 = 1
            if (r10 != 0) goto L_0x004f
            int r12 = r17.length()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r12 > r4) goto L_0x004f
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            int r7 = r7 - r11
            r0.<init>(r5, r7, r9)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r2.setIndex(r4)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            java.util.Date r0 = r0.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            return r0
        L_0x004c:
            r0 = move-exception
            goto L_0x0140
        L_0x004f:
            r12 = 2
            r13 = 90
            if (r10 == 0) goto L_0x00d5
            int r4 = r0 + 3
            int r10 = r0 + 5
            int r4 = DxDJysLV5r(r1, r4, r10)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r15 = 58
            boolean r16 = HISPj7KHQ7(r1, r10, r15)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r16 == 0) goto L_0x0066
            int r10 = r0 + 6
        L_0x0066:
            int r0 = r10 + 2
            int r16 = DxDJysLV5r(r1, r10, r0)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            boolean r15 = HISPj7KHQ7(r1, r0, r15)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r15 == 0) goto L_0x0075
            int r10 = r10 + 3
            r0 = r10
        L_0x0075:
            int r10 = r17.length()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r10 <= r0) goto L_0x00d9
            char r10 = r1.charAt(r0)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r10 == r13) goto L_0x00d9
            r15 = 43
            if (r10 == r15) goto L_0x00d9
            if (r10 == r6) goto L_0x00d9
            int r6 = r0 + 2
            int r10 = DxDJysLV5r(r1, r0, r6)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r15 = 59
            if (r10 <= r15) goto L_0x0097
            r15 = 63
            if (r10 >= r15) goto L_0x0097
            r10 = 59
        L_0x0097:
            r15 = 46
            boolean r15 = HISPj7KHQ7(r1, r6, r15)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r15 == 0) goto L_0x00db
            int r6 = r0 + 3
            int r15 = r0 + 4
        L_0x00a3:
            int r8 = r17.length()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r15 >= r8) goto L_0x00b9
            char r8 = r1.charAt(r15)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r14 = 48
            if (r8 < r14) goto L_0x00bd
            r14 = 57
            if (r8 <= r14) goto L_0x00b6
            goto L_0x00bd
        L_0x00b6:
            int r15 = r15 + 1
            goto L_0x00a3
        L_0x00b9:
            int r15 = r17.length()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
        L_0x00bd:
            int r0 = r0 + 6
            int r0 = java.lang.Math.min(r15, r0)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            int r8 = DxDJysLV5r(r1, r6, r0)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            int r0 = r0 - r6
            if (r0 == r11) goto L_0x00d0
            if (r0 == r12) goto L_0x00cd
            goto L_0x00d2
        L_0x00cd:
            int r8 = r8 * 10
            goto L_0x00d2
        L_0x00d0:
            int r8 = r8 * 100
        L_0x00d2:
            r0 = r16
            goto L_0x00df
        L_0x00d5:
            r0 = r4
            r4 = 0
            r16 = 0
        L_0x00d9:
            r6 = r0
            r10 = 0
        L_0x00db:
            r15 = r6
            r0 = r16
            r8 = 0
        L_0x00df:
            int r6 = r17.length()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r6 <= r15) goto L_0x0138
            char r6 = r1.charAt(r15)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            if (r6 != r13) goto L_0x011e
            java.util.TimeZone r6 = TIMEZONE_UTC     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            java.util.GregorianCalendar r13 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r13.<init>(r6)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r6 = 0
            r13.setLenient(r6)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r13.set(r11, r5)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            int r7 = r7 - r11
            r13.set(r12, r7)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r5 = 5
            r13.set(r5, r9)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r5 = 11
            r13.set(r5, r4)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r4 = 12
            r13.set(r4, r0)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r0 = 13
            r13.set(r0, r10)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r0 = 14
            r13.set(r0, r8)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            int r15 = r15 + r11
            r2.setIndex(r15)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            java.util.Date r0 = r13.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            return r0
        L_0x011e:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r4.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            java.lang.String r5 = "Invalid time zone indicator '"
            r4.append(r5)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r4.append(r6)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r4.append(r3)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            java.lang.String r4 = r4.toString()     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            r0.<init>(r4)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x004c }
        L_0x0138:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            java.lang.String r4 = "No time zone indicator"
            r0.<init>(r4)     // Catch:{ IndexOutOfBoundsException -> 0x004c }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x004c }
        L_0x0140:
            if (r1 != 0) goto L_0x0144
            r1 = 0
            goto L_0x014a
        L_0x0144:
            java.lang.String r4 = "\""
            java.lang.String r1 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r4, r1, r3)
        L_0x014a:
            java.lang.String r3 = r0.getMessage()
            if (r3 == 0) goto L_0x0156
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0171
        L_0x0156:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "("
            r3.<init>(r4)
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = ")"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L_0x0171:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed to parse date ["
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = "]: "
            r4.append(r1)
            r4.append(r3)
            java.text.ParseException r1 = new java.text.ParseException
            java.lang.String r3 = r4.toString()
            int r2 = r18.getIndex()
            r1.<init>(r3, r2)
            r1.initCause(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zendesk.service.ZendeskDateTypeAdapter.eyd3OXAZgV(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    public final Object read(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        try {
            return eyd3OXAZgV(nextString, new ParsePosition(0));
        } catch (ParseException e) {
            Locale locale = Locale.US;
            C7543eyd3OXAZgV.eyd3OXAZgV(LOG_TAG, C0810OooO0o.OooO0o("Failed to parse Date from: ", nextString), e, new Object[0]);
            return null;
        }
    }

    public final void write(JsonWriter jsonWriter, Object obj) {
        Date date = (Date) obj;
        if (date == null) {
            jsonWriter.nullValue();
            return;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TIMEZONE_UTC, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(21);
        Wja3o2vx62(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        Wja3o2vx62(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        Wja3o2vx62(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        Wja3o2vx62(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        Wja3o2vx62(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        Wja3o2vx62(sb, gregorianCalendar.get(13), 2);
        sb.append('Z');
        jsonWriter.value(sb.toString());
    }
}
