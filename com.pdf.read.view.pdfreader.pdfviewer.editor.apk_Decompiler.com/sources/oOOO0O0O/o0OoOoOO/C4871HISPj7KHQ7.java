package oOOO0O0O.o0ooOOOO;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o0Oo0O0.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0ooOOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4871HISPj7KHQ7 extends OyIbF7L6XB {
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
    private static final String TAG = "SubripDecoder";
    private final ArrayList<String> tags = new ArrayList<>();
    private final StringBuilder textBuilder = new StringBuilder();

    public C4871HISPj7KHQ7() {
        super(TAG);
    }

    public static long cWbN6pumKk(Matcher matcher, int i) {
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
    /* JADX WARNING: Removed duplicated region for block: B:127:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x020b  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0215  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0Oo0O0.OooO00o R7N8DF4OVS(byte[] r20, int r21, boolean r22) {
        /*
            r19 = this;
            r0 = r19
            java.lang.String r1 = "SubripDecoder"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            oOOO0O0O.o0Oo0Oo.OooOOo0 r3 = new oOOO0O0O.o0Oo0Oo.OooOOo0
            r3.<init>()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r5 = r20
            r6 = r21
            r4.<init>(r5, r6)
        L_0x0017:
            java.lang.String r5 = r4.OooO0OO()
            r6 = 0
            if (r5 == 0) goto L_0x0033
            int r7 = r5.length()
            if (r7 != 0) goto L_0x0025
            goto L_0x0017
        L_0x0025:
            java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x024a }
            java.lang.String r5 = r4.OooO0OO()
            if (r5 != 0) goto L_0x0036
            java.lang.String r4 = "Unexpected end"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r1, r4)
        L_0x0033:
            r0 = r6
            goto L_0x0256
        L_0x0036:
            java.util.regex.Pattern r7 = SUBRIP_TIMING_LINE
            java.util.regex.Matcher r7 = r7.matcher(r5)
            boolean r8 = r7.matches()
            if (r8 == 0) goto L_0x023b
            r5 = 1
            long r8 = cWbN6pumKk(r7, r5)
            r3.HISPj7KHQ7(r8)
            r8 = 6
            long r9 = cWbN6pumKk(r7, r8)
            r3.HISPj7KHQ7(r9)
            java.lang.StringBuilder r7 = r0.textBuilder
            r7.setLength(r6)
            java.util.ArrayList<java.lang.String> r7 = r0.tags
            r7.clear()
            java.lang.String r7 = r4.OooO0OO()
        L_0x0060:
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 != 0) goto L_0x00b6
            java.lang.StringBuilder r9 = r0.textBuilder
            int r9 = r9.length()
            if (r9 <= 0) goto L_0x0075
            java.lang.StringBuilder r9 = r0.textBuilder
            java.lang.String r10 = "<br>"
            r9.append(r10)
        L_0x0075:
            java.lang.StringBuilder r9 = r0.textBuilder
            java.util.ArrayList<java.lang.String> r10 = r0.tags
            java.lang.String r7 = r7.trim()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r7)
            java.util.regex.Pattern r12 = SUBRIP_TAG_PATTERN
            java.util.regex.Matcher r7 = r12.matcher(r7)
            r12 = r6
        L_0x0089:
            boolean r13 = r7.find()
            if (r13 == 0) goto L_0x00a9
            java.lang.String r13 = r7.group()
            r10.add(r13)
            int r14 = r7.start()
            int r14 = r14 - r12
            int r13 = r13.length()
            int r15 = r14 + r13
            java.lang.String r8 = ""
            r11.replace(r14, r15, r8)
            int r12 = r12 + r13
            r8 = 6
            goto L_0x0089
        L_0x00a9:
            java.lang.String r7 = r11.toString()
            r9.append(r7)
            java.lang.String r7 = r4.OooO0OO()
            r8 = 6
            goto L_0x0060
        L_0x00b6:
            java.lang.StringBuilder r7 = r0.textBuilder
            java.lang.String r7 = r7.toString()
            android.text.Spanned r7 = android.text.Html.fromHtml(r7)
            r8 = r6
        L_0x00c1:
            java.util.ArrayList<java.lang.String> r9 = r0.tags
            int r9 = r9.size()
            if (r8 >= r9) goto L_0x00dd
            java.util.ArrayList<java.lang.String> r9 = r0.tags
            java.lang.Object r9 = r9.get(r8)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = "\\{\\\\an[1-9]\\}"
            boolean r10 = r9.matches(r10)
            if (r10 == 0) goto L_0x00da
            goto L_0x00de
        L_0x00da:
            int r8 = r8 + 1
            goto L_0x00c1
        L_0x00dd:
            r9 = 0
        L_0x00de:
            oOOO0O0O.o0Oo0O0.HISPj7KHQ7 r8 = new oOOO0O0O.o0Oo0O0.HISPj7KHQ7
            r8.<init>()
            r8.OooO0o(r7)
            if (r9 != 0) goto L_0x00f0
            oOOO0O0O.o0Oo0O0.Wja3o2vx62 r5 = r8.HISPj7KHQ7()
            r18 = r4
            goto L_0x022d
        L_0x00f0:
            int r7 = r9.hashCode()
            java.lang.String r11 = "{\\an1}"
            java.lang.String r12 = "{\\an2}"
            java.lang.String r13 = "{\\an3}"
            java.lang.String r14 = "{\\an4}"
            java.lang.String r15 = "{\\an5}"
            java.lang.String r6 = "{\\an6}"
            java.lang.String r10 = "{\\an7}"
            r16 = 8
            java.lang.String r5 = "{\\an8}"
            java.lang.String r0 = "{\\an9}"
            r17 = -1
            r18 = r4
            switch(r7) {
                case -685620710: goto L_0x0151;
                case -685620679: goto L_0x0149;
                case -685620648: goto L_0x0141;
                case -685620617: goto L_0x0139;
                case -685620586: goto L_0x0131;
                case -685620555: goto L_0x0129;
                case -685620524: goto L_0x0121;
                case -685620493: goto L_0x0118;
                case -685620462: goto L_0x0110;
                default: goto L_0x010f;
            }
        L_0x010f:
            goto L_0x0159
        L_0x0110:
            boolean r7 = r9.equals(r0)
            if (r7 == 0) goto L_0x0159
            r7 = 5
            goto L_0x015b
        L_0x0118:
            boolean r7 = r9.equals(r5)
            if (r7 == 0) goto L_0x0159
            r7 = r16
            goto L_0x015b
        L_0x0121:
            boolean r7 = r9.equals(r10)
            if (r7 == 0) goto L_0x0159
            r7 = 2
            goto L_0x015b
        L_0x0129:
            boolean r7 = r9.equals(r6)
            if (r7 == 0) goto L_0x0159
            r7 = 4
            goto L_0x015b
        L_0x0131:
            boolean r7 = r9.equals(r15)
            if (r7 == 0) goto L_0x0159
            r7 = 7
            goto L_0x015b
        L_0x0139:
            boolean r7 = r9.equals(r14)
            if (r7 == 0) goto L_0x0159
            r7 = 1
            goto L_0x015b
        L_0x0141:
            boolean r7 = r9.equals(r13)
            if (r7 == 0) goto L_0x0159
            r7 = 3
            goto L_0x015b
        L_0x0149:
            boolean r7 = r9.equals(r12)
            if (r7 == 0) goto L_0x0159
            r7 = 6
            goto L_0x015b
        L_0x0151:
            boolean r7 = r9.equals(r11)
            if (r7 == 0) goto L_0x0159
            r7 = 0
            goto L_0x015b
        L_0x0159:
            r7 = r17
        L_0x015b:
            if (r7 == 0) goto L_0x0176
            r4 = 1
            if (r7 == r4) goto L_0x0176
            r4 = 2
            if (r7 == r4) goto L_0x0176
            r4 = 3
            if (r7 == r4) goto L_0x0171
            r4 = 4
            if (r7 == r4) goto L_0x0171
            r4 = 5
            if (r7 == r4) goto L_0x0171
            r4 = 1
            r8.OooO0OO(r4)
            goto L_0x017a
        L_0x0171:
            r4 = 2
            r8.OooO0OO(r4)
            goto L_0x017a
        L_0x0176:
            r4 = 0
            r8.OooO0OO(r4)
        L_0x017a:
            int r4 = r9.hashCode()
            switch(r4) {
                case -685620710: goto L_0x01c3;
                case -685620679: goto L_0x01bb;
                case -685620648: goto L_0x01b3;
                case -685620617: goto L_0x01ab;
                case -685620586: goto L_0x01a3;
                case -685620555: goto L_0x019a;
                case -685620524: goto L_0x0192;
                case -685620493: goto L_0x018a;
                case -685620462: goto L_0x0182;
                default: goto L_0x0181;
            }
        L_0x0181:
            goto L_0x01cb
        L_0x0182:
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L_0x01cb
            r0 = 5
            goto L_0x01cd
        L_0x018a:
            boolean r0 = r9.equals(r5)
            if (r0 == 0) goto L_0x01cb
            r0 = 4
            goto L_0x01cd
        L_0x0192:
            boolean r0 = r9.equals(r10)
            if (r0 == 0) goto L_0x01cb
            r0 = 3
            goto L_0x01cd
        L_0x019a:
            boolean r0 = r9.equals(r6)
            if (r0 == 0) goto L_0x01cb
            r0 = r16
            goto L_0x01cd
        L_0x01a3:
            boolean r0 = r9.equals(r15)
            if (r0 == 0) goto L_0x01cb
            r0 = 7
            goto L_0x01cd
        L_0x01ab:
            boolean r0 = r9.equals(r14)
            if (r0 == 0) goto L_0x01cb
            r0 = 6
            goto L_0x01cd
        L_0x01b3:
            boolean r0 = r9.equals(r13)
            if (r0 == 0) goto L_0x01cb
            r0 = 2
            goto L_0x01cd
        L_0x01bb:
            boolean r0 = r9.equals(r12)
            if (r0 == 0) goto L_0x01cb
            r0 = 1
            goto L_0x01cd
        L_0x01c3:
            boolean r0 = r9.equals(r11)
            if (r0 == 0) goto L_0x01cb
            r0 = 0
            goto L_0x01cd
        L_0x01cb:
            r0 = r17
        L_0x01cd:
            if (r0 == 0) goto L_0x01ea
            r4 = 1
            if (r0 == r4) goto L_0x01ea
            r5 = 2
            if (r0 == r5) goto L_0x01e8
            r5 = 3
            if (r0 == r5) goto L_0x01e3
            r5 = 4
            if (r0 == r5) goto L_0x01e3
            r5 = 5
            if (r0 == r5) goto L_0x01e3
            r8.OyIbF7L6XB(r4)
        L_0x01e1:
            r0 = 2
            goto L_0x01ee
        L_0x01e3:
            r0 = 0
            r8.OyIbF7L6XB(r0)
            goto L_0x01e1
        L_0x01e8:
            r0 = r5
            goto L_0x01eb
        L_0x01ea:
            r0 = 2
        L_0x01eb:
            r8.OyIbF7L6XB(r0)
        L_0x01ee:
            int r4 = r8.DxDJysLV5r()
            r5 = 1034147594(0x3da3d70a, float:0.08)
            r6 = 1056964608(0x3f000000, float:0.5)
            r7 = 1064011039(0x3f6b851f, float:0.92)
            if (r4 == 0) goto L_0x020b
            r9 = 1
            if (r4 == r9) goto L_0x0209
            if (r4 != r0) goto L_0x0203
            r0 = r7
            goto L_0x020c
        L_0x0203:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0209:
            r0 = r6
            goto L_0x020c
        L_0x020b:
            r0 = r5
        L_0x020c:
            r8.OooO0O0(r0)
            int r0 = r8.eyd3OXAZgV()
            if (r0 == 0) goto L_0x021c
            r4 = 1
            if (r0 == r4) goto L_0x0224
            r4 = 2
            if (r0 != r4) goto L_0x021e
            r5 = r7
        L_0x021c:
            r0 = 0
            goto L_0x0226
        L_0x021e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0224:
            r5 = r6
            goto L_0x021c
        L_0x0226:
            r8.SJowARcXwM(r5, r0)
            oOOO0O0O.o0Oo0O0.Wja3o2vx62 r5 = r8.HISPj7KHQ7()
        L_0x022d:
            r2.add(r5)
            oOOO0O0O.o0Oo0O0.Wja3o2vx62 r0 = oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62.o000O000
            r2.add(r0)
            r0 = r19
            r4 = r18
            goto L_0x0017
        L_0x023b:
            r18 = r4
            java.lang.String r0 = "Skipping invalid timing: "
            java.lang.String r0 = r0.concat(r5)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r1, r0)
        L_0x0246:
            r0 = r19
            goto L_0x0017
        L_0x024a:
            r18 = r4
            java.lang.String r0 = "Skipping invalid index: "
            java.lang.String r0 = r0.concat(r5)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r1, r0)
            goto L_0x0246
        L_0x0256:
            oOOO0O0O.o0Oo0O0.Wja3o2vx62[] r0 = new oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62[r0]
            java.lang.Object[] r0 = r2.toArray(r0)
            oOOO0O0O.o0Oo0O0.Wja3o2vx62[] r0 = (oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62[]) r0
            long[] r1 = r3.DxDJysLV5r()
            oOOO0O0O.o0ooOOOO.Wja3o2vx62 r2 = new oOOO0O0O.o0ooOOOO.Wja3o2vx62
            r2.<init>(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooOOOO.C4871HISPj7KHQ7.R7N8DF4OVS(byte[], int, boolean):oOOO0O0O.o0Oo0O0.OooO00o");
    }
}
