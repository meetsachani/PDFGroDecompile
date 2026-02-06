package oOOO0O0O.o00OO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00OO0o.C2266OooO0oo;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class Wja3o2vx62 implements C2266OooO0oo {
    private static final float DEFAULT_MARGIN = 0.05f;
    private static final String DIALOGUE_LINE_PREFIX = "Dialogue:";
    private static final Pattern SSA_TIMECODE_PATTERN = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private static final String TAG = "SsaParser";
    private final HISPj7KHQ7 dialogueFormatFromInitializationData;
    private final boolean haveInitializationData;
    private final C1913OooOOOo parsableByteArray = new C1913OooOOOo();
    private float screenHeight = -3.4028235E38f;
    private float screenWidth = -3.4028235E38f;
    private Map<String, BsUTWEAMAI> styles;

    public Wja3o2vx62(List list) {
        if (list == null || list.isEmpty()) {
            this.haveInitializationData = false;
            this.dialogueFormatFromInitializationData = null;
            return;
        }
        this.haveInitializationData = true;
        String OooO0o0 = C1919OooOo0o.OooO0o0((byte[]) list.get(0));
        C8253OooO0Oo.OooO0oo(OooO0o0.startsWith("Format:"));
        HISPj7KHQ7 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(OooO0o0);
        HISPj7KHQ7.getClass();
        this.dialogueFormatFromInitializationData = HISPj7KHQ7;
        BsUTWEAMAI(new C1913OooOOOo((byte[]) list.get(1)), C5391OyIbF7L6XB.eyd3OXAZgV);
    }

    public static int DxDJysLV5r(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        ArrayList arrayList3;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            } else if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            } else {
                if (((Long) arrayList.get(size)).longValue() < j) {
                    i = size + 1;
                    break;
                }
                size--;
            }
        }
        arrayList.add(i, Long.valueOf(j));
        if (i != 0) {
            arrayList3 = new ArrayList((Collection) arrayList2.get(i - 1));
        }
        arrayList2.add(i, arrayList3);
        return i;
    }

    public static long R7N8DF4OVS(String str) {
        Matcher matcher = SSA_TIMECODE_PATTERN.matcher(str.trim());
        if (!matcher.matches()) {
            return C.TIME_UNSET;
        }
        String group = matcher.group(1);
        int i = C1919OooOo0o.HISPj7KHQ7;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(group) * 3600000000L);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:149|150) */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x029d, code lost:
        if (r4 != 3) goto L_0x029f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:?, code lost:
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS("SsaStyle", "Ignoring unknown BorderStyle: " + r0);
        r4 = -1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:149:0x029f */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x02d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI(oOOO0O0O.o00O00O.C1913OooOOOo r38, java.nio.charset.Charset r39) {
        /*
            r37 = this;
            r1 = r37
            r2 = 6
            r3 = 3
            r4 = 7
            r5 = -1
            r6 = 2
            r7 = 0
            r8 = 1
        L_0x0009:
            java.lang.String r0 = r38.OooO0o0(r39)
            if (r0 == 0) goto L_0x02ff
            java.lang.String r9 = "[Script Info]"
            boolean r9 = r9.equalsIgnoreCase(r0)
            r10 = 91
            if (r9 == 0) goto L_0x006d
        L_0x0019:
            java.lang.String r0 = r38.OooO0o0(r39)
            if (r0 == 0) goto L_0x0009
            int r9 = r38.HISPj7KHQ7()
            if (r9 == 0) goto L_0x002b
            char r9 = r38.cWbN6pumKk(r39)
            if (r9 == r10) goto L_0x0009
        L_0x002b:
            java.lang.String r9 = ":"
            java.lang.String[] r0 = r0.split(r9)
            int r9 = r0.length
            if (r9 == r6) goto L_0x0035
            goto L_0x0019
        L_0x0035:
            r9 = r0[r7]
            java.lang.String r9 = r9.trim()
            java.lang.String r9 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r9)
            r9.getClass()
            java.lang.String r11 = "playresx"
            boolean r11 = r9.equals(r11)
            if (r11 != 0) goto L_0x0060
            java.lang.String r11 = "playresy"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x0053
            goto L_0x0019
        L_0x0053:
            r0 = r0[r8]     // Catch:{ NumberFormatException -> 0x0019 }
            java.lang.String r0 = r0.trim()     // Catch:{ NumberFormatException -> 0x0019 }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x0019 }
            r1.screenHeight = r0     // Catch:{ NumberFormatException -> 0x0019 }
            goto L_0x0019
        L_0x0060:
            r0 = r0[r8]     // Catch:{ NumberFormatException -> 0x0019 }
            java.lang.String r0 = r0.trim()     // Catch:{ NumberFormatException -> 0x0019 }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x0019 }
            r1.screenWidth = r0     // Catch:{ NumberFormatException -> 0x0019 }
            goto L_0x0019
        L_0x006d:
            java.lang.String r9 = "[V4+ Styles]"
            boolean r9 = r9.equalsIgnoreCase(r0)
            java.lang.String r11 = "SsaParser"
            if (r9 == 0) goto L_0x02e9
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r13 = 0
        L_0x007d:
            java.lang.String r14 = r38.OooO0o0(r39)
            if (r14 == 0) goto L_0x02e1
            int r0 = r38.HISPj7KHQ7()
            if (r0 == 0) goto L_0x008f
            char r0 = r38.cWbN6pumKk(r39)
            if (r0 == r10) goto L_0x02e1
        L_0x008f:
            java.lang.String r0 = "Format:"
            boolean r0 = r14.startsWith(r0)
            java.lang.String r15 = ","
            if (r0 == 0) goto L_0x0175
            java.lang.String r0 = r14.substring(r4)
            java.lang.String[] r0 = android.text.TextUtils.split(r0, r15)
            r15 = r5
            r16 = r15
            r17 = r16
            r18 = r17
            r19 = r18
            r20 = r19
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r13 = r7
        L_0x00b5:
            int r14 = r0.length
            if (r13 >= r14) goto L_0x0164
            r14 = r0[r13]
            java.lang.String r14 = r14.trim()
            java.lang.String r14 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r14)
            r14.getClass()
            int r25 = r14.hashCode()
            switch(r25) {
                case -1178781136: goto L_0x0136;
                case -1026963764: goto L_0x012b;
                case -192095652: goto L_0x0120;
                case -70925746: goto L_0x0115;
                case 3029637: goto L_0x010a;
                case 3373707: goto L_0x00ff;
                case 366554320: goto L_0x00f4;
                case 767321349: goto L_0x00e9;
                case 1767875043: goto L_0x00dc;
                case 1988365454: goto L_0x00cf;
                default: goto L_0x00cc;
            }
        L_0x00cc:
            r4 = r5
            goto L_0x0140
        L_0x00cf:
            java.lang.String r4 = "outlinecolour"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x00d8
            goto L_0x00cc
        L_0x00d8:
            r4 = 9
            goto L_0x0140
        L_0x00dc:
            java.lang.String r4 = "alignment"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x00e5
            goto L_0x00cc
        L_0x00e5:
            r4 = 8
            goto L_0x0140
        L_0x00e9:
            java.lang.String r4 = "borderstyle"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x00f2
            goto L_0x00cc
        L_0x00f2:
            r4 = 7
            goto L_0x0140
        L_0x00f4:
            java.lang.String r4 = "fontsize"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x00fd
            goto L_0x00cc
        L_0x00fd:
            r4 = r2
            goto L_0x0140
        L_0x00ff:
            java.lang.String r4 = "name"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x0108
            goto L_0x00cc
        L_0x0108:
            r4 = 5
            goto L_0x0140
        L_0x010a:
            java.lang.String r4 = "bold"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x0113
            goto L_0x00cc
        L_0x0113:
            r4 = 4
            goto L_0x0140
        L_0x0115:
            java.lang.String r4 = "primarycolour"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x011e
            goto L_0x00cc
        L_0x011e:
            r4 = r3
            goto L_0x0140
        L_0x0120:
            java.lang.String r4 = "strikeout"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x0129
            goto L_0x00cc
        L_0x0129:
            r4 = r6
            goto L_0x0140
        L_0x012b:
            java.lang.String r4 = "underline"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x0134
            goto L_0x00cc
        L_0x0134:
            r4 = r8
            goto L_0x0140
        L_0x0136:
            java.lang.String r4 = "italic"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x013f
            goto L_0x00cc
        L_0x013f:
            r4 = r7
        L_0x0140:
            switch(r4) {
                case 0: goto L_0x015e;
                case 1: goto L_0x015b;
                case 2: goto L_0x0158;
                case 3: goto L_0x0155;
                case 4: goto L_0x0152;
                case 5: goto L_0x0150;
                case 6: goto L_0x014d;
                case 7: goto L_0x014a;
                case 8: goto L_0x0147;
                case 9: goto L_0x0144;
                default: goto L_0x0143;
            }
        L_0x0143:
            goto L_0x0160
        L_0x0144:
            r18 = r13
            goto L_0x0160
        L_0x0147:
            r16 = r13
            goto L_0x0160
        L_0x014a:
            r24 = r13
            goto L_0x0160
        L_0x014d:
            r19 = r13
            goto L_0x0160
        L_0x0150:
            r15 = r13
            goto L_0x0160
        L_0x0152:
            r20 = r13
            goto L_0x0160
        L_0x0155:
            r17 = r13
            goto L_0x0160
        L_0x0158:
            r23 = r13
            goto L_0x0160
        L_0x015b:
            r22 = r13
            goto L_0x0160
        L_0x015e:
            r21 = r13
        L_0x0160:
            int r13 = r13 + r8
            r4 = 7
            goto L_0x00b5
        L_0x0164:
            if (r15 == r5) goto L_0x0171
            oOOO0O0O.o00OO.eyd3OXAZgV r4 = new oOOO0O0O.o00OO.eyd3OXAZgV
            int r0 = r0.length
            r14 = r4
            r25 = r0
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r13 = r4
            goto L_0x0172
        L_0x0171:
            r13 = 0
        L_0x0172:
            r4 = 7
            goto L_0x007d
        L_0x0175:
            java.lang.String r0 = "Style:"
            boolean r4 = r14.startsWith(r0)
            if (r4 == 0) goto L_0x02d9
            if (r13 != 0) goto L_0x018a
            java.lang.String r0 = "Skipping 'Style:' line before 'Format:' line: "
            java.lang.String r0 = r0.concat(r14)
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r11, r0)
            goto L_0x02d9
        L_0x018a:
            boolean r0 = r14.startsWith(r0)
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r0)
            java.lang.String r0 = r14.substring(r2)
            java.lang.String[] r4 = android.text.TextUtils.split(r0, r15)
            int r0 = r4.length
            int r15 = r13.OooO0O0
            java.lang.String r2 = "'"
            java.lang.String r6 = "SsaStyle"
            if (r0 == r15) goto L_0x01c1
            int r0 = r4.length
            int r4 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r4 = "Skipping malformed 'Style:' line (expected "
            java.lang.String r7 = " values, found "
            java.lang.String r10 = "): '"
            java.lang.StringBuilder r0 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r15, r0, r4, r7, r10)
            r0.append(r14)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r6, r0)
        L_0x01be:
            r7 = 0
            goto L_0x02d2
        L_0x01c1:
            oOOO0O0O.o00OO.BsUTWEAMAI r7 = new oOOO0O0O.o00OO.BsUTWEAMAI     // Catch:{ RuntimeException -> 0x01dc }
            int r0 = r13.HISPj7KHQ7     // Catch:{ RuntimeException -> 0x01dc }
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r27 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            int r0 = r13.Wja3o2vx62     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x01df
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            int r0 = oOOO0O0O.o00OO.BsUTWEAMAI.HISPj7KHQ7(r0)     // Catch:{ RuntimeException -> 0x01dc }
            r28 = r0
            goto L_0x01e1
        L_0x01dc:
            r0 = move-exception
            goto L_0x02bc
        L_0x01df:
            r28 = r5
        L_0x01e1:
            int r0 = r13.eyd3OXAZgV     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x01f2
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.Integer r0 = oOOO0O0O.o00OO.BsUTWEAMAI.eyd3OXAZgV(r0)     // Catch:{ RuntimeException -> 0x01dc }
            r29 = r0
            goto L_0x01f4
        L_0x01f2:
            r29 = 0
        L_0x01f4:
            int r0 = r13.DxDJysLV5r     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x0205
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.Integer r0 = oOOO0O0O.o00OO.BsUTWEAMAI.eyd3OXAZgV(r0)     // Catch:{ RuntimeException -> 0x01dc }
            r30 = r0
            goto L_0x0207
        L_0x0205:
            r30 = 0
        L_0x0207:
            int r0 = r13.BsUTWEAMAI     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x0232
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r15 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            float r10 = java.lang.Float.parseFloat(r15)     // Catch:{ NumberFormatException -> 0x0216 }
            goto L_0x022f
        L_0x0216:
            r0 = move-exception
            r10 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r12 = "Failed to parse font size: '"
            r0.<init>(r12)     // Catch:{ RuntimeException -> 0x01dc }
            r0.append(r15)     // Catch:{ RuntimeException -> 0x01dc }
            r0.append(r2)     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.toString()     // Catch:{ RuntimeException -> 0x01dc }
            oOOO0O0O.o00O00O.OooO.cWbN6pumKk(r6, r0, r10)     // Catch:{ RuntimeException -> 0x01dc }
            r10 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L_0x022f:
            r31 = r10
            goto L_0x0235
        L_0x0232:
            r31 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L_0x0235:
            int r0 = r13.R7N8DF4OVS     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x0248
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            boolean r0 = oOOO0O0O.o00OO.BsUTWEAMAI.Wja3o2vx62(r0)     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == 0) goto L_0x0248
            r32 = r8
            goto L_0x024a
        L_0x0248:
            r32 = 0
        L_0x024a:
            int r0 = r13.cWbN6pumKk     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x025d
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            boolean r0 = oOOO0O0O.o00OO.BsUTWEAMAI.Wja3o2vx62(r0)     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == 0) goto L_0x025d
            r33 = r8
            goto L_0x025f
        L_0x025d:
            r33 = 0
        L_0x025f:
            int r0 = r13.SJowARcXwM     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x0272
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            boolean r0 = oOOO0O0O.o00OO.BsUTWEAMAI.Wja3o2vx62(r0)     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == 0) goto L_0x0272
            r34 = r8
            goto L_0x0274
        L_0x0272:
            r34 = 0
        L_0x0274:
            int r0 = r13.OyIbF7L6XB     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x0287
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            boolean r0 = oOOO0O0O.o00OO.BsUTWEAMAI.Wja3o2vx62(r0)     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == 0) goto L_0x0287
            r35 = r8
            goto L_0x0289
        L_0x0287:
            r35 = 0
        L_0x0289:
            int r0 = r13.OooO00o     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x02b4
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r4 = r0.trim()     // Catch:{ NumberFormatException -> 0x029f }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x029f }
            if (r4 == r8) goto L_0x02b1
            if (r4 == r3) goto L_0x02b1
        L_0x029f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r10 = "Ignoring unknown BorderStyle: "
            r4.<init>(r10)     // Catch:{ RuntimeException -> 0x01dc }
            r4.append(r0)     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r4.toString()     // Catch:{ RuntimeException -> 0x01dc }
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r6, r0)     // Catch:{ RuntimeException -> 0x01dc }
            r4 = r5
        L_0x02b1:
            r36 = r4
            goto L_0x02b6
        L_0x02b4:
            r36 = r5
        L_0x02b6:
            r26 = r7
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)     // Catch:{ RuntimeException -> 0x01dc }
            goto L_0x02d2
        L_0x02bc:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Skipping malformed 'Style:' line: '"
            r4.<init>(r7)
            r4.append(r14)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            oOOO0O0O.o00O00O.OooO.cWbN6pumKk(r6, r2, r0)
            goto L_0x01be
        L_0x02d2:
            if (r7 == 0) goto L_0x02d9
            java.lang.String r0 = r7.HISPj7KHQ7
            r9.put(r0, r7)
        L_0x02d9:
            r2 = 6
            r4 = 7
            r6 = 2
            r7 = 0
            r10 = 91
            goto L_0x007d
        L_0x02e1:
            r1.styles = r9
        L_0x02e3:
            r2 = 6
            r4 = 7
            r6 = 2
            r7 = 0
            goto L_0x0009
        L_0x02e9:
            java.lang.String r2 = "[V4 Styles]"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x02f7
            java.lang.String r0 = "[V4 Styles] are not supported"
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r11, r0)
            goto L_0x02e3
        L_0x02f7:
            java.lang.String r2 = "[Events]"
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x02e3
        L_0x02ff:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO.Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.o00O00O.OooOOOo, java.nio.charset.Charset):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0214, code lost:
        if (r12 == -3.4028235E38f) goto L_0x0224;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0216, code lost:
        r8.OooO0O0(r0.x / r12);
        r8.SJowARcXwM(r0.y / r13, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0224, code lost:
        r0 = r8.DxDJysLV5r();
        r6 = DEFAULT_MARGIN;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0230, code lost:
        if (r0 == 0) goto L_0x0240;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0232, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0233, code lost:
        if (r0 == 1) goto L_0x023d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0235, code lost:
        r11 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0236, code lost:
        if (r0 == 2) goto L_0x023b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0238, code lost:
        r0 = -3.4028235E38f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x023b, code lost:
        r0 = 0.95f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x023d, code lost:
        r11 = 2;
        r0 = 0.5f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0240, code lost:
        r10 = 1;
        r11 = 2;
        r0 = 0.05f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0243, code lost:
        r8.OooO0O0(r0);
        r0 = r8.eyd3OXAZgV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x024a, code lost:
        if (r0 == 0) goto L_0x0252;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x024c, code lost:
        if (r0 == r10) goto L_0x0256;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x024e, code lost:
        if (r0 == r11) goto L_0x0254;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0250, code lost:
        r6 = -3.4028235E38f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0254, code lost:
        r6 = 0.95f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0256, code lost:
        r6 = 0.5f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0258, code lost:
        r8.SJowARcXwM(r6, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x025b, code lost:
        r0 = r8.HISPj7KHQ7();
        r6 = DxDJysLV5r(r16, r5, r4);
        r1 = DxDJysLV5r(r1, r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0269, code lost:
        if (r6 >= r1) goto L_0x0277;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x026b, code lost:
        ((java.util.List) r4.get(r6)).add(r0);
        r6 = r6 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01dc, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01e6, code lost:
        r8.OooO0oO(r6);
        r6 = Integer.MIN_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01eb, code lost:
        switch(r10) {
            case -1: goto L_0x01f1;
            case 0: goto L_0x01ee;
            case 1: goto L_0x01f7;
            case 2: goto L_0x01f5;
            case 3: goto L_0x01f3;
            case 4: goto L_0x01f7;
            case 5: goto L_0x01f5;
            case 6: goto L_0x01f3;
            case 7: goto L_0x01f7;
            case 8: goto L_0x01f5;
            case 9: goto L_0x01f3;
            default: goto L_0x01ee;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01ee, code lost:
        oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r10, "Unknown alignment: ", TAG);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01f1, code lost:
        r7 = Integer.MIN_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01f3, code lost:
        r7 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01f5, code lost:
        r7 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01f7, code lost:
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01f8, code lost:
        r8.OooO0OO(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01fb, code lost:
        switch(r10) {
            case -1: goto L_0x0207;
            case 0: goto L_0x01fe;
            case 1: goto L_0x0206;
            case 2: goto L_0x0206;
            case 3: goto L_0x0206;
            case 4: goto L_0x0204;
            case 5: goto L_0x0204;
            case 6: goto L_0x0204;
            case 7: goto L_0x0202;
            case 8: goto L_0x0202;
            case 9: goto L_0x0202;
            default: goto L_0x01fe;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01fe, code lost:
        oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r10, "Unknown alignment: ", TAG);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0202, code lost:
        r6 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0204, code lost:
        r6 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0206, code lost:
        r6 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0207, code lost:
        r8.OyIbF7L6XB(r6);
        r0 = r11.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x020c, code lost:
        if (r0 == null) goto L_0x0224;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0210, code lost:
        if (r13 == -3.4028235E38f) goto L_0x0224;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(byte[] r24, int r25, int r26, oOOO0O0O.o00OO0o.C2265OooO0oO r27, oOOO0O0O.o00O00O.R7N8DF4OVS r28) {
        /*
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = r27
            r3 = r28
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.parsableByteArray
            int r7 = r1 + r26
            r8 = r24
            r6.OooOoo0(r8, r7)
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.parsableByteArray
            r6.OooOooO(r1)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.parsableByteArray
            java.nio.charset.Charset r1 = r1.OooOoO()
            if (r1 == 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            java.nio.charset.Charset r1 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
        L_0x002b:
            boolean r6 = r0.haveInitializationData
            if (r6 != 0) goto L_0x0034
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.parsableByteArray
            r0.BsUTWEAMAI(r6, r1)
        L_0x0034:
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.parsableByteArray
            boolean r7 = r0.haveInitializationData
            if (r7 == 0) goto L_0x003d
            oOOO0O0O.o00OO.HISPj7KHQ7 r7 = r0.dialogueFormatFromInitializationData
            goto L_0x003e
        L_0x003d:
            r7 = 0
        L_0x003e:
            java.lang.String r9 = r6.OooO0o0(r1)
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r9 == 0) goto L_0x0283
            java.lang.String r14 = "Format:"
            boolean r14 = r9.startsWith(r14)
            if (r14 == 0) goto L_0x0056
            oOOO0O0O.o00OO.HISPj7KHQ7 r7 = oOOO0O0O.o00OO.HISPj7KHQ7.HISPj7KHQ7(r9)
            goto L_0x003e
        L_0x0056:
            java.lang.String r14 = "Dialogue:"
            boolean r15 = r9.startsWith(r14)
            if (r15 == 0) goto L_0x006b
            java.lang.String r15 = "SsaParser"
            if (r7 != 0) goto L_0x0073
            java.lang.String r10 = "Skipping dialogue line before complete format: "
            java.lang.String r9 = r10.concat(r9)
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r15, r9)
        L_0x006b:
            r22 = r1
            r20 = r6
            r21 = r7
            goto L_0x0277
        L_0x0073:
            boolean r14 = r9.startsWith(r14)
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r14)
            r14 = 9
            java.lang.String r14 = r9.substring(r14)
            java.lang.String r8 = ","
            int r10 = r7.BsUTWEAMAI
            java.lang.String[] r8 = r14.split(r8, r10)
            int r14 = r8.length
            if (r14 == r10) goto L_0x0095
            java.lang.String r8 = "Skipping dialogue line with fewer columns than format: "
            java.lang.String r8 = r8.concat(r9)
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r15, r8)
            goto L_0x006b
        L_0x0095:
            int r10 = r7.HISPj7KHQ7
            r10 = r8[r10]
            r14 = r1
            long r1 = R7N8DF4OVS(r10)
            int r10 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            java.lang.String r11 = "Skipping invalid timing: "
            if (r10 != 0) goto L_0x00b3
            java.lang.String r1 = r11.concat(r9)
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r15, r1)
        L_0x00ab:
            r20 = r6
            r21 = r7
            r22 = r14
            goto L_0x0277
        L_0x00b3:
            int r10 = r7.Wja3o2vx62
            r10 = r8[r10]
            r16 = r1
            long r1 = R7N8DF4OVS(r10)
            int r10 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r10 != 0) goto L_0x00c9
            java.lang.String r1 = r11.concat(r9)
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r15, r1)
            goto L_0x00ab
        L_0x00c9:
            java.util.Map<java.lang.String, oOOO0O0O.o00OO.BsUTWEAMAI> r9 = r0.styles
            r10 = -1
            if (r9 == 0) goto L_0x00df
            int r11 = r7.eyd3OXAZgV
            if (r11 == r10) goto L_0x00df
            r11 = r8[r11]
            java.lang.String r11 = r11.trim()
            java.lang.Object r9 = r9.get(r11)
            oOOO0O0O.o00OO.BsUTWEAMAI r9 = (oOOO0O0O.o00OO.BsUTWEAMAI) r9
            goto L_0x00e0
        L_0x00df:
            r9 = 0
        L_0x00e0:
            int r11 = r7.DxDJysLV5r
            r8 = r8[r11]
            oOOO0O0O.o00OO.DxDJysLV5r r11 = oOOO0O0O.o00OO.DxDJysLV5r.HISPj7KHQ7(r8)
            java.lang.String r8 = oOOO0O0O.o00OO.DxDJysLV5r.eyd3OXAZgV(r8)
            java.lang.String r12 = "\\N"
            java.lang.String r13 = "\n"
            java.lang.String r8 = r8.replace(r12, r13)
            java.lang.String r12 = "\\n"
            java.lang.String r8 = r8.replace(r12, r13)
            java.lang.String r12 = "\\h"
            java.lang.String r13 = " "
            java.lang.String r8 = r8.replace(r12, r13)
            float r12 = r0.screenWidth
            float r13 = r0.screenHeight
            android.text.SpannableString r10 = new android.text.SpannableString
            r10.<init>(r8)
            oOOO0O0O.o00O00.HISPj7KHQ7 r8 = new oOOO0O0O.o00O00.HISPj7KHQ7
            r8.<init>()
            r8.OooO0o(r10)
            r19 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            if (r9 == 0) goto L_0x01c1
            java.lang.Integer r0 = r9.eyd3OXAZgV
            r20 = r6
            if (r0 == 0) goto L_0x0136
            android.text.style.ForegroundColorSpan r6 = new android.text.style.ForegroundColorSpan
            int r0 = r0.intValue()
            r6.<init>(r0)
            int r0 = r10.length()
            r21 = r7
            r22 = r14
            r7 = 0
            r14 = 33
            r10.setSpan(r6, r7, r0, r14)
            goto L_0x013a
        L_0x0136:
            r21 = r7
            r22 = r14
        L_0x013a:
            int r0 = r9.OooO00o
            r6 = 3
            if (r0 != r6) goto L_0x0156
            java.lang.Integer r0 = r9.DxDJysLV5r
            if (r0 == 0) goto L_0x0156
            android.text.style.BackgroundColorSpan r7 = new android.text.style.BackgroundColorSpan
            int r0 = r0.intValue()
            r7.<init>(r0)
            int r0 = r10.length()
            r6 = 33
            r14 = 0
            r10.setSpan(r7, r14, r0, r6)
        L_0x0156:
            float r0 = r9.BsUTWEAMAI
            int r6 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r6 == 0) goto L_0x0165
            int r6 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
            if (r6 == 0) goto L_0x0165
            float r0 = r0 / r13
            r6 = 1
            r8.OooO0oo(r0, r6)
        L_0x0165:
            boolean r0 = r9.cWbN6pumKk
            boolean r6 = r9.R7N8DF4OVS
            if (r6 == 0) goto L_0x017e
            if (r0 == 0) goto L_0x017e
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r6 = 3
            r0.<init>(r6)
            int r6 = r10.length()
            r7 = 0
            r14 = 33
            r10.setSpan(r0, r7, r6, r14)
            goto L_0x01a0
        L_0x017e:
            r7 = 0
            r14 = 33
            if (r6 == 0) goto L_0x0191
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r6 = 1
            r0.<init>(r6)
            int r6 = r10.length()
            r10.setSpan(r0, r7, r6, r14)
            goto L_0x01a0
        L_0x0191:
            if (r0 == 0) goto L_0x01a0
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r6 = 2
            r0.<init>(r6)
            int r6 = r10.length()
            r10.setSpan(r0, r7, r6, r14)
        L_0x01a0:
            boolean r0 = r9.SJowARcXwM
            if (r0 == 0) goto L_0x01b0
            android.text.style.UnderlineSpan r0 = new android.text.style.UnderlineSpan
            r0.<init>()
            int r6 = r10.length()
            r10.setSpan(r0, r7, r6, r14)
        L_0x01b0:
            boolean r0 = r9.OyIbF7L6XB
            if (r0 == 0) goto L_0x01c7
            android.text.style.StrikethroughSpan r0 = new android.text.style.StrikethroughSpan
            r0.<init>()
            int r6 = r10.length()
            r10.setSpan(r0, r7, r6, r14)
            goto L_0x01c7
        L_0x01c1:
            r20 = r6
            r21 = r7
            r22 = r14
        L_0x01c7:
            int r0 = r11.HISPj7KHQ7
            r6 = -1
            if (r0 == r6) goto L_0x01ce
            r10 = r0
            goto L_0x01d4
        L_0x01ce:
            if (r9 == 0) goto L_0x01d3
            int r10 = r9.Wja3o2vx62
            goto L_0x01d4
        L_0x01d3:
            r10 = r6
        L_0x01d4:
            java.lang.String r0 = "Unknown alignment: "
            switch(r10) {
                case -1: goto L_0x01dc;
                case 0: goto L_0x01d9;
                case 1: goto L_0x01e4;
                case 2: goto L_0x01e1;
                case 3: goto L_0x01de;
                case 4: goto L_0x01e4;
                case 5: goto L_0x01e1;
                case 6: goto L_0x01de;
                case 7: goto L_0x01e4;
                case 8: goto L_0x01e1;
                case 9: goto L_0x01de;
                default: goto L_0x01d9;
            }
        L_0x01d9:
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r10, r0, r15)
        L_0x01dc:
            r6 = 0
            goto L_0x01e6
        L_0x01de:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L_0x01e6
        L_0x01e1:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L_0x01e6
        L_0x01e4:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_NORMAL
        L_0x01e6:
            r8.OooO0oO(r6)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            switch(r10) {
                case -1: goto L_0x01f1;
                case 0: goto L_0x01ee;
                case 1: goto L_0x01f7;
                case 2: goto L_0x01f5;
                case 3: goto L_0x01f3;
                case 4: goto L_0x01f7;
                case 5: goto L_0x01f5;
                case 6: goto L_0x01f3;
                case 7: goto L_0x01f7;
                case 8: goto L_0x01f5;
                case 9: goto L_0x01f3;
                default: goto L_0x01ee;
            }
        L_0x01ee:
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r10, r0, r15)
        L_0x01f1:
            r7 = r6
            goto L_0x01f8
        L_0x01f3:
            r7 = 2
            goto L_0x01f8
        L_0x01f5:
            r7 = 1
            goto L_0x01f8
        L_0x01f7:
            r7 = 0
        L_0x01f8:
            r8.OooO0OO(r7)
            switch(r10) {
                case -1: goto L_0x0207;
                case 0: goto L_0x01fe;
                case 1: goto L_0x0206;
                case 2: goto L_0x0206;
                case 3: goto L_0x0206;
                case 4: goto L_0x0204;
                case 5: goto L_0x0204;
                case 6: goto L_0x0204;
                case 7: goto L_0x0202;
                case 8: goto L_0x0202;
                case 9: goto L_0x0202;
                default: goto L_0x01fe;
            }
        L_0x01fe:
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r10, r0, r15)
            goto L_0x0207
        L_0x0202:
            r6 = 0
            goto L_0x0207
        L_0x0204:
            r6 = 1
            goto L_0x0207
        L_0x0206:
            r6 = 2
        L_0x0207:
            r8.OyIbF7L6XB(r6)
            android.graphics.PointF r0 = r11.Wja3o2vx62
            if (r0 == 0) goto L_0x0224
            int r6 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
            if (r6 == 0) goto L_0x0224
            int r6 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            if (r6 == 0) goto L_0x0224
            float r6 = r0.x
            float r6 = r6 / r12
            r8.OooO0O0(r6)
            float r0 = r0.y
            float r0 = r0 / r13
            r6 = 0
            r8.SJowARcXwM(r0, r6)
            goto L_0x025b
        L_0x0224:
            int r0 = r8.DxDJysLV5r()
            r6 = 1028443341(0x3d4ccccd, float:0.05)
            r7 = 1056964608(0x3f000000, float:0.5)
            r9 = 1064514355(0x3f733333, float:0.95)
            if (r0 == 0) goto L_0x0240
            r10 = 1
            if (r0 == r10) goto L_0x023d
            r11 = 2
            if (r0 == r11) goto L_0x023b
            r0 = r19
            goto L_0x0243
        L_0x023b:
            r0 = r9
            goto L_0x0243
        L_0x023d:
            r11 = 2
            r0 = r7
            goto L_0x0243
        L_0x0240:
            r10 = 1
            r11 = 2
            r0 = r6
        L_0x0243:
            r8.OooO0O0(r0)
            int r0 = r8.eyd3OXAZgV()
            if (r0 == 0) goto L_0x0252
            if (r0 == r10) goto L_0x0256
            if (r0 == r11) goto L_0x0254
            r6 = r19
        L_0x0252:
            r0 = 0
            goto L_0x0258
        L_0x0254:
            r6 = r9
            goto L_0x0252
        L_0x0256:
            r6 = r7
            goto L_0x0252
        L_0x0258:
            r8.SJowARcXwM(r6, r0)
        L_0x025b:
            oOOO0O0O.o00O00.Wja3o2vx62 r0 = r8.HISPj7KHQ7()
            r6 = r16
            int r6 = DxDJysLV5r(r6, r5, r4)
            int r1 = DxDJysLV5r(r1, r5, r4)
        L_0x0269:
            if (r6 >= r1) goto L_0x0277
            java.lang.Object r2 = r4.get(r6)
            java.util.List r2 = (java.util.List) r2
            r2.add(r0)
            int r6 = r6 + 1
            goto L_0x0269
        L_0x0277:
            r0 = r23
            r2 = r27
            r6 = r20
            r7 = r21
            r1 = r22
            goto L_0x003e
        L_0x0283:
            r1 = r2
            r0 = 0
            long r6 = r1.HISPj7KHQ7
            int r2 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r2 == 0) goto L_0x0295
            boolean r2 = r1.Wja3o2vx62
            if (r2 == 0) goto L_0x0295
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            goto L_0x0296
        L_0x0295:
            r8 = 0
        L_0x0296:
            r11 = r0
        L_0x0297:
            int r0 = r4.size()
            if (r11 >= r0) goto L_0x0301
            java.lang.Object r0 = r4.get(r11)
            r15 = r0
            java.util.List r15 = (java.util.List) r15
            boolean r0 = r15.isEmpty()
            if (r0 == 0) goto L_0x02ae
            if (r11 == 0) goto L_0x02ae
            r2 = 1
            goto L_0x02f8
        L_0x02ae:
            int r0 = r4.size()
            r2 = 1
            int r0 = r0 - r2
            if (r11 == r0) goto L_0x02fb
            java.lang.Object r0 = r5.get(r11)
            java.lang.Long r0 = (java.lang.Long) r0
            long r16 = r0.longValue()
            int r0 = r11 + 1
            java.lang.Object r0 = r5.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r6 = r0.longValue()
            java.lang.Object r0 = r5.get(r11)
            java.lang.Long r0 = (java.lang.Long) r0
            long r9 = r0.longValue()
            long r18 = r6 - r9
            long r6 = r1.HISPj7KHQ7
            int r0 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r0 == 0) goto L_0x02ef
            int r0 = (r16 > r6 ? 1 : (r16 == r6 ? 0 : -1))
            if (r0 < 0) goto L_0x02e3
            goto L_0x02ef
        L_0x02e3:
            if (r8 == 0) goto L_0x02f8
            oOOO0O0O.o00OO0o.eyd3OXAZgV r0 = new oOOO0O0O.o00OO0o.eyd3OXAZgV
            r14 = r0
            r14.<init>(r15, r16, r18)
            r8.add(r0)
            goto L_0x02f8
        L_0x02ef:
            oOOO0O0O.o00OO0o.eyd3OXAZgV r0 = new oOOO0O0O.o00OO0o.eyd3OXAZgV
            r14 = r0
            r14.<init>(r15, r16, r18)
            r3.accept(r0)
        L_0x02f8:
            int r11 = r11 + 1
            goto L_0x0297
        L_0x02fb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x0301:
            if (r8 == 0) goto L_0x0317
            java.util.Iterator r0 = r8.iterator()
        L_0x0307:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0317
            java.lang.Object r1 = r0.next()
            oOOO0O0O.o00OO0o.eyd3OXAZgV r1 = (oOOO0O0O.o00OO0o.C2274eyd3OXAZgV) r1
            r3.accept(r1)
            goto L_0x0307
        L_0x0317:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO.Wja3o2vx62.HISPj7KHQ7(byte[], int, int, oOOO0O0O.o00OO0o.OooO0oO, oOOO0O0O.o00O00O.R7N8DF4OVS):void");
    }

    public final int eyd3OXAZgV() {
        return 1;
    }
}
