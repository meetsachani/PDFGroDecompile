package com.ping.abis.client.util;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DateTime implements Serializable {
    private static final TimeZone GMT = TimeZone.getTimeZone("GMT");
    private static final Pattern RFC3339_PATTERN = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d+)?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");
    private static final long serialVersionUID = 1;
    private final boolean dateOnly;
    private final int tzShift;
    private final long value;

    public DateTime(long j) {
        this(false, j, (Integer) null);
    }

    private static void appendInt(StringBuilder sb, int i, int i2) {
        if (i < 0) {
            sb.append('-');
            i = -i;
        }
        int i3 = i;
        while (i3 > 0) {
            i3 /= 10;
            i2--;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            sb.append('0');
        }
        if (i != 0) {
            sb.append(i);
        }
    }

    public static DateTime parseRfc3339(String str) throws NumberFormatException {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Integer num;
        int i6;
        String str2 = str;
        Matcher matcher = RFC3339_PATTERN.matcher(str2);
        if (matcher.matches()) {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2));
            int parseInt3 = Integer.parseInt(matcher.group(3));
            boolean z2 = matcher.group(4) != null;
            String group = matcher.group(9);
            boolean z3 = group != null;
            if (!z3 || z2) {
                if (z2) {
                    int parseInt4 = Integer.parseInt(matcher.group(5));
                    int parseInt5 = Integer.parseInt(matcher.group(6));
                    int parseInt6 = Integer.parseInt(matcher.group(7));
                    if (matcher.group(8) != null) {
                        z = z2;
                        double parseInt7 = (double) ((float) Integer.parseInt(matcher.group(8).substring(1)));
                        i4 = parseInt2;
                        double pow = Math.pow(10.0d, (double) (matcher.group(8).substring(1).length() - 3));
                        Double.isNaN(parseInt7);
                        Double.isNaN(parseInt7);
                        Double.isNaN(parseInt7);
                        i5 = (int) (parseInt7 / pow);
                    } else {
                        i4 = parseInt2;
                        z = z2;
                        i5 = 0;
                    }
                    i2 = parseInt5;
                    i = parseInt6;
                    i3 = parseInt4;
                } else {
                    i4 = parseInt2;
                    z = z2;
                    i5 = 0;
                    i3 = 0;
                    i2 = 0;
                    i = 0;
                }
                GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
                gregorianCalendar.set(parseInt, i4 - 1, parseInt3, i3, i2, i);
                gregorianCalendar.set(14, i5);
                long timeInMillis = gregorianCalendar.getTimeInMillis();
                if (!z || !z3) {
                    num = null;
                } else {
                    if (Character.toUpperCase(group.charAt(0)) == 'Z') {
                        i6 = 0;
                    } else {
                        int parseInt8 = Integer.parseInt(matcher.group(12)) + (Integer.parseInt(matcher.group(11)) * 60);
                        i6 = matcher.group(10).charAt(0) == '-' ? -parseInt8 : parseInt8;
                        timeInMillis -= ((long) i6) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                    }
                    num = Integer.valueOf(i6);
                }
                return new DateTime(true ^ z, timeInMillis, num);
            }
            throw new NumberFormatException("Invalid date/time format, cannot specify time zone shift without specifying time: " + str2);
        }
        throw new NumberFormatException("Invalid date/time format: " + str2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DateTime)) {
            return false;
        }
        DateTime dateTime = (DateTime) obj;
        return this.dateOnly == dateTime.dateOnly && this.value == dateTime.value && this.tzShift == dateTime.tzShift;
    }

    public int getTimeZoneShift() {
        return this.tzShift;
    }

    public long getValue() {
        return this.value;
    }

    public int hashCode() {
        return Arrays.hashCode(new long[]{this.value, this.dateOnly ? 1 : 0, (long) this.tzShift});
    }

    public boolean isDateOnly() {
        return this.dateOnly;
    }

    public String toString() {
        return toStringRfc3339();
    }

    public String toStringRfc3339() {
        StringBuilder sb = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.setTimeInMillis((((long) this.tzShift) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + this.value);
        appendInt(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        appendInt(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        appendInt(sb, gregorianCalendar.get(5), 2);
        if (!this.dateOnly) {
            sb.append('T');
            appendInt(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            appendInt(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            appendInt(sb, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                sb.append('.');
                appendInt(sb, gregorianCalendar.get(14), 3);
            }
            int i = this.tzShift;
            if (i == 0) {
                sb.append('Z');
            } else {
                if (i > 0) {
                    sb.append('+');
                } else {
                    sb.append('-');
                    i = -i;
                }
                appendInt(sb, i / 60, 2);
                sb.append(':');
                appendInt(sb, i % 60, 2);
            }
        }
        return sb.toString();
    }

    public DateTime(long j, int i) {
        this(false, j, Integer.valueOf(i));
    }

    public DateTime(String str) {
        DateTime parseRfc3339 = parseRfc3339(str);
        this.dateOnly = parseRfc3339.dateOnly;
        this.value = parseRfc3339.value;
        this.tzShift = parseRfc3339.tzShift;
    }

    public DateTime(Date date) {
        this(date.getTime());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DateTime(Date date, TimeZone timeZone) {
        this(false, date.getTime(), timeZone == null ? null : Integer.valueOf(timeZone.getOffset(date.getTime()) / 60000));
    }

    public DateTime(boolean z, long j, Integer num) {
        this.dateOnly = z;
        this.value = j;
        this.tzShift = z ? 0 : num == null ? TimeZone.getDefault().getOffset(j) / 60000 : num.intValue();
    }
}
