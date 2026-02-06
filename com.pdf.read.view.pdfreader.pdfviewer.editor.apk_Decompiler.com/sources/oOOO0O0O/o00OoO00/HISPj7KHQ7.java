package oOOO0O0O.o00OOO00;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2265OooO0oO;
import oOOO0O0O.o00OO0o.C2266OooO0oo;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

public final class HISPj7KHQ7 implements C2266OooO0oo {
    private static final String ALIGN_BOTTOM_LEFT = "{\\an1}";
    private static final String ALIGN_BOTTOM_MID = "{\\an2}";
    private static final String ALIGN_BOTTOM_RIGHT = "{\\an3}";
    private static final String ALIGN_MID_LEFT = "{\\an4}";
    private static final String ALIGN_MID_MID = "{\\an5}";
    private static final String ALIGN_MID_RIGHT = "{\\an6}";
    private static final String ALIGN_TOP_LEFT = "{\\an7}";
    private static final String ALIGN_TOP_MID = "{\\an8}";
    private static final String ALIGN_TOP_RIGHT = "{\\an9}";
    private static final float END_FRACTION = 0.92f;
    private static final float MID_FRACTION = 0.5f;
    private static final float START_FRACTION = 0.08f;
    private static final String SUBRIP_ALIGNMENT_TAG = "\\{\\\\an[1-9]\\}";
    private static final Pattern SUBRIP_TAG_PATTERN = Pattern.compile("\\{\\\\.*?\\}");
    private static final String SUBRIP_TIMECODE = "(?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?";
    private static final Pattern SUBRIP_TIMING_LINE = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    private static final String TAG = "SubripParser";
    private final C1913OooOOOo parsableByteArray = new C1913OooOOOo();
    private final ArrayList<String> tags = new ArrayList<>();
    private final StringBuilder textBuilder = new StringBuilder();

    public static long BsUTWEAMAI(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = group != null ? Long.parseLong(group) * 3600000 : 0;
        String group2 = matcher.group(i + 2);
        group2.getClass();
        long parseLong2 = (Long.parseLong(group2) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + parseLong;
        String group3 = matcher.group(i + 3);
        group3.getClass();
        long parseLong3 = (Long.parseLong(group3) * 1000) + parseLong2;
        String group4 = matcher.group(i + 4);
        if (group4 != null) {
            parseLong3 += Long.parseLong(group4);
        }
        return parseLong3 * 1000;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00O00.Wja3o2vx62 DxDJysLV5r(android.text.Spanned r17, java.lang.String r18) {
        /*
            r0 = r18
            oOOO0O0O.o00O00.HISPj7KHQ7 r1 = new oOOO0O0O.o00O00.HISPj7KHQ7
            r1.<init>()
            r2 = r17
            r1.OooO0o(r2)
            if (r0 != 0) goto L_0x0013
            oOOO0O0O.o00O00.Wja3o2vx62 r0 = r1.HISPj7KHQ7()
            return r0
        L_0x0013:
            int r2 = r18.hashCode()
            r3 = 2
            r4 = 1
            java.lang.String r5 = "{\\an1}"
            java.lang.String r7 = "{\\an2}"
            java.lang.String r8 = "{\\an3}"
            java.lang.String r9 = "{\\an4}"
            java.lang.String r11 = "{\\an5}"
            java.lang.String r12 = "{\\an6}"
            java.lang.String r13 = "{\\an7}"
            java.lang.String r15 = "{\\an8}"
            java.lang.String r6 = "{\\an9}"
            r16 = -1
            r10 = 3
            r14 = 0
            switch(r2) {
                case -685620710: goto L_0x0074;
                case -685620679: goto L_0x006c;
                case -685620648: goto L_0x0064;
                case -685620617: goto L_0x005c;
                case -685620586: goto L_0x0054;
                case -685620555: goto L_0x004c;
                case -685620524: goto L_0x0044;
                case -685620493: goto L_0x003b;
                case -685620462: goto L_0x0033;
                default: goto L_0x0032;
            }
        L_0x0032:
            goto L_0x007c
        L_0x0033:
            boolean r2 = r0.equals(r6)
            if (r2 == 0) goto L_0x007c
            r2 = 5
            goto L_0x007e
        L_0x003b:
            boolean r2 = r0.equals(r15)
            if (r2 == 0) goto L_0x007c
            r2 = 8
            goto L_0x007e
        L_0x0044:
            boolean r2 = r0.equals(r13)
            if (r2 == 0) goto L_0x007c
            r2 = r3
            goto L_0x007e
        L_0x004c:
            boolean r2 = r0.equals(r12)
            if (r2 == 0) goto L_0x007c
            r2 = 4
            goto L_0x007e
        L_0x0054:
            boolean r2 = r0.equals(r11)
            if (r2 == 0) goto L_0x007c
            r2 = 7
            goto L_0x007e
        L_0x005c:
            boolean r2 = r0.equals(r9)
            if (r2 == 0) goto L_0x007c
            r2 = r4
            goto L_0x007e
        L_0x0064:
            boolean r2 = r0.equals(r8)
            if (r2 == 0) goto L_0x007c
            r2 = r10
            goto L_0x007e
        L_0x006c:
            boolean r2 = r0.equals(r7)
            if (r2 == 0) goto L_0x007c
            r2 = 6
            goto L_0x007e
        L_0x0074:
            boolean r2 = r0.equals(r5)
            if (r2 == 0) goto L_0x007c
            r2 = r14
            goto L_0x007e
        L_0x007c:
            r2 = r16
        L_0x007e:
            if (r2 == 0) goto L_0x0094
            if (r2 == r4) goto L_0x0094
            if (r2 == r3) goto L_0x0094
            if (r2 == r10) goto L_0x0090
            r10 = 4
            if (r2 == r10) goto L_0x0090
            r10 = 5
            if (r2 == r10) goto L_0x0090
            r1.OooO0OO(r4)
            goto L_0x0097
        L_0x0090:
            r1.OooO0OO(r3)
            goto L_0x0097
        L_0x0094:
            r1.OooO0OO(r14)
        L_0x0097:
            int r2 = r18.hashCode()
            switch(r2) {
                case -685620710: goto L_0x00e0;
                case -685620679: goto L_0x00d8;
                case -685620648: goto L_0x00d0;
                case -685620617: goto L_0x00c8;
                case -685620586: goto L_0x00c0;
                case -685620555: goto L_0x00b7;
                case -685620524: goto L_0x00af;
                case -685620493: goto L_0x00a7;
                case -685620462: goto L_0x009f;
                default: goto L_0x009e;
            }
        L_0x009e:
            goto L_0x00e8
        L_0x009f:
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L_0x00e8
            r6 = 5
            goto L_0x00ea
        L_0x00a7:
            boolean r0 = r0.equals(r15)
            if (r0 == 0) goto L_0x00e8
            r6 = 4
            goto L_0x00ea
        L_0x00af:
            boolean r0 = r0.equals(r13)
            if (r0 == 0) goto L_0x00e8
            r6 = 3
            goto L_0x00ea
        L_0x00b7:
            boolean r0 = r0.equals(r12)
            if (r0 == 0) goto L_0x00e8
            r6 = 8
            goto L_0x00ea
        L_0x00c0:
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto L_0x00e8
            r6 = 7
            goto L_0x00ea
        L_0x00c8:
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L_0x00e8
            r6 = 6
            goto L_0x00ea
        L_0x00d0:
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x00e8
            r6 = r3
            goto L_0x00ea
        L_0x00d8:
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L_0x00e8
            r6 = r4
            goto L_0x00ea
        L_0x00e0:
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L_0x00e8
            r6 = r14
            goto L_0x00ea
        L_0x00e8:
            r6 = r16
        L_0x00ea:
            if (r6 == 0) goto L_0x0101
            if (r6 == r4) goto L_0x0101
            if (r6 == r3) goto L_0x0101
            r0 = 3
            if (r6 == r0) goto L_0x00fd
            r0 = 4
            if (r6 == r0) goto L_0x00fd
            r0 = 5
            if (r6 == r0) goto L_0x00fd
            r1.OyIbF7L6XB(r4)
            goto L_0x0104
        L_0x00fd:
            r1.OyIbF7L6XB(r14)
            goto L_0x0104
        L_0x0101:
            r1.OyIbF7L6XB(r3)
        L_0x0104:
            int r0 = r1.DxDJysLV5r()
            r2 = 1034147594(0x3da3d70a, float:0.08)
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 1064011039(0x3f6b851f, float:0.92)
            if (r0 == 0) goto L_0x0120
            if (r0 == r4) goto L_0x011e
            if (r0 != r3) goto L_0x0118
            r0 = r6
            goto L_0x0121
        L_0x0118:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x011e:
            r0 = r5
            goto L_0x0121
        L_0x0120:
            r0 = r2
        L_0x0121:
            r1.OooO0O0(r0)
            int r0 = r1.eyd3OXAZgV()
            if (r0 == 0) goto L_0x0137
            if (r0 == r4) goto L_0x0136
            if (r0 != r3) goto L_0x0130
            r2 = r6
            goto L_0x0137
        L_0x0130:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0136:
            r2 = r5
        L_0x0137:
            r1.SJowARcXwM(r2, r14)
            oOOO0O0O.o00O00.Wja3o2vx62 r0 = r1.HISPj7KHQ7()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO00.HISPj7KHQ7.DxDJysLV5r(android.text.Spanned, java.lang.String):oOOO0O0O.o00O00.Wja3o2vx62");
    }

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2, C2265OooO0oO oooO0oO, R7N8DF4OVS r7n8df4ovs) {
        String str;
        String str2;
        int i3 = i;
        C2265OooO0oO oooO0oO2 = oooO0oO;
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        String str3 = TAG;
        this.parsableByteArray.OooOoo0(bArr, i3 + i2);
        this.parsableByteArray.OooOooO(i3);
        Charset OooOoO = this.parsableByteArray.OooOoO();
        if (OooOoO == null) {
            OooOoO = C5391OyIbF7L6XB.eyd3OXAZgV;
        }
        long j = oooO0oO2.HISPj7KHQ7;
        long j2 = C.TIME_UNSET;
        ArrayList<C2274eyd3OXAZgV> arrayList = (j == C.TIME_UNSET || !oooO0oO2.Wja3o2vx62) ? null : new ArrayList<>();
        while (true) {
            String OooO0o0 = this.parsableByteArray.OooO0o0(OooOoO);
            if (OooO0o0 == null) {
                break;
            } else if (OooO0o0.length() != 0) {
                try {
                    Integer.parseInt(OooO0o0);
                    String OooO0o02 = this.parsableByteArray.OooO0o0(OooOoO);
                    if (OooO0o02 == null) {
                        OooO.R7N8DF4OVS(str3, "Unexpected end");
                        break;
                    }
                    Matcher matcher = SUBRIP_TIMING_LINE.matcher(OooO0o02);
                    if (matcher.matches()) {
                        long BsUTWEAMAI = BsUTWEAMAI(matcher, 1);
                        long BsUTWEAMAI2 = BsUTWEAMAI(matcher, 6);
                        this.textBuilder.setLength(0);
                        this.tags.clear();
                        String OooO0o03 = this.parsableByteArray.OooO0o0(OooOoO);
                        while (!TextUtils.isEmpty(OooO0o03)) {
                            if (this.textBuilder.length() > 0) {
                                this.textBuilder.append("<br>");
                            }
                            StringBuilder sb = this.textBuilder;
                            ArrayList<String> arrayList2 = this.tags;
                            String trim = OooO0o03.trim();
                            StringBuilder sb2 = new StringBuilder(trim);
                            Matcher matcher2 = SUBRIP_TAG_PATTERN.matcher(trim);
                            int i4 = 0;
                            while (matcher2.find()) {
                                String group = matcher2.group();
                                arrayList2.add(group);
                                Matcher matcher3 = matcher2;
                                int start = matcher2.start() - i4;
                                int length = group.length();
                                sb2.replace(start, start + length, "");
                                i4 += length;
                                matcher2 = matcher3;
                                arrayList2 = arrayList2;
                                str3 = str3;
                            }
                            sb.append(sb2.toString());
                            OooO0o03 = this.parsableByteArray.OooO0o0(OooOoO);
                            str3 = str3;
                        }
                        String str4 = str3;
                        Spanned fromHtml = Html.fromHtml(this.textBuilder.toString());
                        int i5 = 0;
                        while (true) {
                            if (i5 >= this.tags.size()) {
                                str2 = null;
                                break;
                            }
                            str2 = this.tags.get(i5);
                            if (str2.matches(SUBRIP_ALIGNMENT_TAG)) {
                                break;
                            }
                            i5++;
                        }
                        long j3 = oooO0oO2.HISPj7KHQ7;
                        if (j3 == C.TIME_UNSET || BsUTWEAMAI >= j3) {
                            r7n8df4ovs2.accept(new C2274eyd3OXAZgV(ImmutableList.of(DxDJysLV5r(fromHtml, str2)), BsUTWEAMAI, BsUTWEAMAI2 - BsUTWEAMAI));
                        } else if (arrayList != null) {
                            arrayList.add(new C2274eyd3OXAZgV(ImmutableList.of(DxDJysLV5r(fromHtml, str2)), BsUTWEAMAI, BsUTWEAMAI2 - BsUTWEAMAI));
                        }
                        j2 = -9223372036854775807L;
                        str3 = str4;
                    } else {
                        long j4 = j2;
                        str = str3;
                        OooO.R7N8DF4OVS(str, "Skipping invalid timing: ".concat(OooO0o02));
                        str3 = str;
                    }
                } catch (NumberFormatException unused) {
                    str = str3;
                    long j5 = j2;
                    OooO.R7N8DF4OVS(str, "Skipping invalid index: ".concat(OooO0o0));
                }
            }
        }
        if (arrayList != null) {
            for (C2274eyd3OXAZgV accept : arrayList) {
                r7n8df4ovs2.accept(accept);
            }
        }
    }

    public final int eyd3OXAZgV() {
        return 1;
    }
}
