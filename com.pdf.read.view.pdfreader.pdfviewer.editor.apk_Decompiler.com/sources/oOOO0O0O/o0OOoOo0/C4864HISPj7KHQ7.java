package oOOO0O0O.o0oOooO0;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0oOooO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4864HISPj7KHQ7 extends OyIbF7L6XB {
    private static final float DEFAULT_MARGIN = 0.05f;
    private static final String DIALOGUE_LINE_PREFIX = "Dialogue:";
    private static final Pattern SSA_TIMECODE_PATTERN = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private static final String TAG = "SsaDecoder";
    @Nullable
    private final C4865Wja3o2vx62 dialogueFormatFromInitializationData;
    private final boolean haveInitializationData;
    private float screenHeight = -3.4028235E38f;
    private float screenWidth = -3.4028235E38f;
    private Map<String, C4863DxDJysLV5r> styles;

    public C4864HISPj7KHQ7(List list) {
        super(TAG);
        if (list == null || list.isEmpty()) {
            this.haveInitializationData = false;
            this.dialogueFormatFromInitializationData = null;
            return;
        }
        this.haveInitializationData = true;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        String str = new String((byte[]) list.get(0), C5391OyIbF7L6XB.eyd3OXAZgV);
        C3607eyd3OXAZgV.OooO00o(str.startsWith("Format:"));
        C4865Wja3o2vx62 HISPj7KHQ7 = C4865Wja3o2vx62.HISPj7KHQ7(str);
        HISPj7KHQ7.getClass();
        this.dialogueFormatFromInitializationData = HISPj7KHQ7;
        SJowARcXwM(new C4643OooOoo0((byte[]) list.get(1)));
    }

    public static long OyIbF7L6XB(String str) {
        Matcher matcher = SSA_TIMECODE_PATTERN.matcher(str.trim());
        if (!matcher.matches()) {
            return C.TIME_UNSET;
        }
        String group = matcher.group(1);
        int i = C4650Oooo0o0.HISPj7KHQ7;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(group) * 3600000000L);
    }

    public static int cWbN6pumKk(long j, ArrayList arrayList, ArrayList arrayList2) {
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

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x020f, code lost:
        r6 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0210, code lost:
        if (r0 == 1) goto L_0x021a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0212, code lost:
        r8 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0213, code lost:
        if (r0 == 2) goto L_0x0218;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0215, code lost:
        r0 = -3.4028235E38f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0218, code lost:
        r0 = 0.95f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x021a, code lost:
        r8 = 2;
        r0 = 0.5f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x021d, code lost:
        r6 = 1;
        r8 = 2;
        r0 = 0.05f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0220, code lost:
        r7.OooO0O0(r0);
        r0 = r7.eyd3OXAZgV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0227, code lost:
        if (r0 == 0) goto L_0x022f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0229, code lost:
        if (r0 == r6) goto L_0x0233;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x022b, code lost:
        if (r0 == r8) goto L_0x0231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x022d, code lost:
        r3 = -3.4028235E38f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0231, code lost:
        r3 = 0.95f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0233, code lost:
        r3 = 0.5f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0235, code lost:
        r7.SJowARcXwM(r3, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0238, code lost:
        r0 = r7.HISPj7KHQ7();
        r3 = cWbN6pumKk(r9, r2, r1);
        r4 = cWbN6pumKk(r19, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0246, code lost:
        if (r3 >= r4) goto L_0x0254;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0248, code lost:
        ((java.util.List) r1.get(r3)).add(r0);
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01b9, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01c3, code lost:
        r7.OooO0oO(r3);
        r3 = Integer.MIN_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01c8, code lost:
        switch(r12) {
            case -1: goto L_0x01ce;
            case 0: goto L_0x01cb;
            case 1: goto L_0x01d4;
            case 2: goto L_0x01d2;
            case 3: goto L_0x01d0;
            case 4: goto L_0x01d4;
            case 5: goto L_0x01d2;
            case 6: goto L_0x01d0;
            case 7: goto L_0x01d4;
            case 8: goto L_0x01d2;
            case 9: goto L_0x01d0;
            default: goto L_0x01cb;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01cb, code lost:
        oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r12, "Unknown alignment: ", TAG);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01ce, code lost:
        r4 = Integer.MIN_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01d0, code lost:
        r4 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01d2, code lost:
        r4 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01d4, code lost:
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01d5, code lost:
        r7.OooO0OO(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01d8, code lost:
        switch(r12) {
            case -1: goto L_0x01e4;
            case 0: goto L_0x01db;
            case 1: goto L_0x01e3;
            case 2: goto L_0x01e3;
            case 3: goto L_0x01e3;
            case 4: goto L_0x01e1;
            case 5: goto L_0x01e1;
            case 6: goto L_0x01e1;
            case 7: goto L_0x01df;
            case 8: goto L_0x01df;
            case 9: goto L_0x01df;
            default: goto L_0x01db;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01db, code lost:
        oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r12, "Unknown alignment: ", TAG);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01df, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01e1, code lost:
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01e3, code lost:
        r3 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01e4, code lost:
        r7.OyIbF7L6XB(r3);
        r0 = r13.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01e9, code lost:
        if (r0 == null) goto L_0x0201;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01ed, code lost:
        if (r15 == -3.4028235E38f) goto L_0x0201;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01f1, code lost:
        if (r14 == -3.4028235E38f) goto L_0x0201;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01f3, code lost:
        r7.OooO0O0(r0.x / r14);
        r7.SJowARcXwM(r0.y / r15, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0201, code lost:
        r0 = r7.DxDJysLV5r();
        r3 = DEFAULT_MARGIN;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x020d, code lost:
        if (r0 == 0) goto L_0x021d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0Oo0O0.OooO00o R7N8DF4OVS(byte[] r22, int r23, boolean r24) {
        /*
            r21 = this;
            r0 = r21
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r4 = r22
            r5 = r23
            r3.<init>(r4, r5)
            boolean r4 = r0.haveInitializationData
            if (r4 != 0) goto L_0x001c
            r0.SJowARcXwM(r3)
        L_0x001c:
            boolean r4 = r0.haveInitializationData
            if (r4 == 0) goto L_0x0023
            oOOO0O0O.o0oOooO0.Wja3o2vx62 r4 = r0.dialogueFormatFromInitializationData
            goto L_0x0024
        L_0x0023:
            r4 = 0
        L_0x0024:
            java.lang.String r6 = r3.OooO0OO()
            if (r6 == 0) goto L_0x025c
            java.lang.String r7 = "Format:"
            boolean r7 = r6.startsWith(r7)
            if (r7 == 0) goto L_0x0037
            oOOO0O0O.o0oOooO0.Wja3o2vx62 r4 = oOOO0O0O.o0oOooO0.C4865Wja3o2vx62.HISPj7KHQ7(r6)
            goto L_0x0024
        L_0x0037:
            java.lang.String r7 = "Dialogue:"
            boolean r8 = r6.startsWith(r7)
            if (r8 == 0) goto L_0x004c
            java.lang.String r8 = "SsaDecoder"
            if (r4 != 0) goto L_0x0052
            java.lang.String r7 = "Skipping dialogue line before complete format: "
            java.lang.String r6 = r7.concat(r6)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r8, r6)
        L_0x004c:
            r17 = r3
            r18 = r4
            goto L_0x0254
        L_0x0052:
            boolean r7 = r6.startsWith(r7)
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO00o(r7)
            r7 = 9
            java.lang.String r7 = r6.substring(r7)
            java.lang.String r9 = ","
            int r10 = r4.BsUTWEAMAI
            java.lang.String[] r7 = r7.split(r9, r10)
            int r9 = r7.length
            if (r9 == r10) goto L_0x0074
            java.lang.String r7 = "Skipping dialogue line with fewer columns than format: "
            java.lang.String r6 = r7.concat(r6)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r8, r6)
            goto L_0x004c
        L_0x0074:
            int r9 = r4.HISPj7KHQ7
            r9 = r7[r9]
            long r9 = OyIbF7L6XB(r9)
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            java.lang.String r14 = "Skipping invalid timing: "
            if (r13 != 0) goto L_0x008f
            java.lang.String r6 = r14.concat(r6)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r8, r6)
            goto L_0x004c
        L_0x008f:
            int r13 = r4.Wja3o2vx62
            r13 = r7[r13]
            r23 = r6
            long r5 = OyIbF7L6XB(r13)
            int r11 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r11 != 0) goto L_0x00a7
            r11 = r23
            java.lang.String r5 = r14.concat(r11)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r8, r5)
            goto L_0x004c
        L_0x00a7:
            java.util.Map<java.lang.String, oOOO0O0O.o0oOooO0.DxDJysLV5r> r11 = r0.styles
            r12 = -1
            if (r11 == 0) goto L_0x00bd
            int r13 = r4.eyd3OXAZgV
            if (r13 == r12) goto L_0x00bd
            r13 = r7[r13]
            java.lang.String r13 = r13.trim()
            java.lang.Object r11 = r11.get(r13)
            oOOO0O0O.o0oOooO0.DxDJysLV5r r11 = (oOOO0O0O.o0oOooO0.C4863DxDJysLV5r) r11
            goto L_0x00be
        L_0x00bd:
            r11 = 0
        L_0x00be:
            int r13 = r4.DxDJysLV5r
            r7 = r7[r13]
            oOOO0O0O.o0oOooO0.eyd3OXAZgV r13 = oOOO0O0O.o0oOooO0.C4866eyd3OXAZgV.HISPj7KHQ7(r7)
            java.lang.String r7 = oOOO0O0O.o0oOooO0.C4866eyd3OXAZgV.eyd3OXAZgV(r7)
            java.lang.String r14 = "\\N"
            java.lang.String r15 = "\n"
            java.lang.String r7 = r7.replace(r14, r15)
            java.lang.String r14 = "\\n"
            java.lang.String r7 = r7.replace(r14, r15)
            java.lang.String r14 = "\\h"
            java.lang.String r15 = " "
            java.lang.String r7 = r7.replace(r14, r15)
            float r14 = r0.screenWidth
            float r15 = r0.screenHeight
            android.text.SpannableString r12 = new android.text.SpannableString
            r12.<init>(r7)
            oOOO0O0O.o0Oo0O0.HISPj7KHQ7 r7 = new oOOO0O0O.o0Oo0O0.HISPj7KHQ7
            r7.<init>()
            r7.OooO0o(r12)
            r16 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            if (r11 == 0) goto L_0x019e
            java.lang.Integer r0 = r11.eyd3OXAZgV
            r17 = r3
            if (r0 == 0) goto L_0x0114
            android.text.style.ForegroundColorSpan r3 = new android.text.style.ForegroundColorSpan
            int r0 = r0.intValue()
            r3.<init>(r0)
            int r0 = r12.length()
            r18 = r4
            r19 = r5
            r4 = 0
            r5 = 33
            r12.setSpan(r3, r4, r0, r5)
            goto L_0x0118
        L_0x0114:
            r18 = r4
            r19 = r5
        L_0x0118:
            int r0 = r11.OooO00o
            r3 = 3
            if (r0 != r3) goto L_0x0134
            java.lang.Integer r0 = r11.DxDJysLV5r
            if (r0 == 0) goto L_0x0134
            android.text.style.BackgroundColorSpan r4 = new android.text.style.BackgroundColorSpan
            int r0 = r0.intValue()
            r4.<init>(r0)
            int r0 = r12.length()
            r5 = 0
            r6 = 33
            r12.setSpan(r4, r5, r0, r6)
        L_0x0134:
            float r0 = r11.BsUTWEAMAI
            int r4 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r4 == 0) goto L_0x0143
            int r4 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r4 == 0) goto L_0x0143
            float r0 = r0 / r15
            r4 = 1
            r7.OooO0oo(r0, r4)
        L_0x0143:
            boolean r0 = r11.cWbN6pumKk
            boolean r4 = r11.R7N8DF4OVS
            if (r4 == 0) goto L_0x015b
            if (r0 == 0) goto L_0x015b
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r0.<init>(r3)
            int r3 = r12.length()
            r5 = 0
            r6 = 33
            r12.setSpan(r0, r5, r3, r6)
            goto L_0x017d
        L_0x015b:
            r5 = 0
            r6 = 33
            if (r4 == 0) goto L_0x016e
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r3 = 1
            r0.<init>(r3)
            int r3 = r12.length()
            r12.setSpan(r0, r5, r3, r6)
            goto L_0x017d
        L_0x016e:
            if (r0 == 0) goto L_0x017d
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r3 = 2
            r0.<init>(r3)
            int r3 = r12.length()
            r12.setSpan(r0, r5, r3, r6)
        L_0x017d:
            boolean r0 = r11.SJowARcXwM
            if (r0 == 0) goto L_0x018d
            android.text.style.UnderlineSpan r0 = new android.text.style.UnderlineSpan
            r0.<init>()
            int r3 = r12.length()
            r12.setSpan(r0, r5, r3, r6)
        L_0x018d:
            boolean r0 = r11.OyIbF7L6XB
            if (r0 == 0) goto L_0x01a4
            android.text.style.StrikethroughSpan r0 = new android.text.style.StrikethroughSpan
            r0.<init>()
            int r3 = r12.length()
            r12.setSpan(r0, r5, r3, r6)
            goto L_0x01a4
        L_0x019e:
            r17 = r3
            r18 = r4
            r19 = r5
        L_0x01a4:
            int r0 = r13.HISPj7KHQ7
            r3 = -1
            if (r0 == r3) goto L_0x01ab
            r12 = r0
            goto L_0x01b1
        L_0x01ab:
            if (r11 == 0) goto L_0x01b0
            int r12 = r11.Wja3o2vx62
            goto L_0x01b1
        L_0x01b0:
            r12 = r3
        L_0x01b1:
            java.lang.String r0 = "Unknown alignment: "
            switch(r12) {
                case -1: goto L_0x01b9;
                case 0: goto L_0x01b6;
                case 1: goto L_0x01c1;
                case 2: goto L_0x01be;
                case 3: goto L_0x01bb;
                case 4: goto L_0x01c1;
                case 5: goto L_0x01be;
                case 6: goto L_0x01bb;
                case 7: goto L_0x01c1;
                case 8: goto L_0x01be;
                case 9: goto L_0x01bb;
                default: goto L_0x01b6;
            }
        L_0x01b6:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r12, r0, r8)
        L_0x01b9:
            r3 = 0
            goto L_0x01c3
        L_0x01bb:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L_0x01c3
        L_0x01be:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L_0x01c3
        L_0x01c1:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_NORMAL
        L_0x01c3:
            r7.OooO0oO(r3)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            switch(r12) {
                case -1: goto L_0x01ce;
                case 0: goto L_0x01cb;
                case 1: goto L_0x01d4;
                case 2: goto L_0x01d2;
                case 3: goto L_0x01d0;
                case 4: goto L_0x01d4;
                case 5: goto L_0x01d2;
                case 6: goto L_0x01d0;
                case 7: goto L_0x01d4;
                case 8: goto L_0x01d2;
                case 9: goto L_0x01d0;
                default: goto L_0x01cb;
            }
        L_0x01cb:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r12, r0, r8)
        L_0x01ce:
            r4 = r3
            goto L_0x01d5
        L_0x01d0:
            r4 = 2
            goto L_0x01d5
        L_0x01d2:
            r4 = 1
            goto L_0x01d5
        L_0x01d4:
            r4 = 0
        L_0x01d5:
            r7.OooO0OO(r4)
            switch(r12) {
                case -1: goto L_0x01e4;
                case 0: goto L_0x01db;
                case 1: goto L_0x01e3;
                case 2: goto L_0x01e3;
                case 3: goto L_0x01e3;
                case 4: goto L_0x01e1;
                case 5: goto L_0x01e1;
                case 6: goto L_0x01e1;
                case 7: goto L_0x01df;
                case 8: goto L_0x01df;
                case 9: goto L_0x01df;
                default: goto L_0x01db;
            }
        L_0x01db:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r12, r0, r8)
            goto L_0x01e4
        L_0x01df:
            r3 = 0
            goto L_0x01e4
        L_0x01e1:
            r3 = 1
            goto L_0x01e4
        L_0x01e3:
            r3 = 2
        L_0x01e4:
            r7.OyIbF7L6XB(r3)
            android.graphics.PointF r0 = r13.Wja3o2vx62
            if (r0 == 0) goto L_0x0201
            int r3 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r3 == 0) goto L_0x0201
            int r3 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r3 == 0) goto L_0x0201
            float r3 = r0.x
            float r3 = r3 / r14
            r7.OooO0O0(r3)
            float r0 = r0.y
            float r0 = r0 / r15
            r3 = 0
            r7.SJowARcXwM(r0, r3)
            goto L_0x0238
        L_0x0201:
            int r0 = r7.DxDJysLV5r()
            r3 = 1028443341(0x3d4ccccd, float:0.05)
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 1064514355(0x3f733333, float:0.95)
            if (r0 == 0) goto L_0x021d
            r6 = 1
            if (r0 == r6) goto L_0x021a
            r8 = 2
            if (r0 == r8) goto L_0x0218
            r0 = r16
            goto L_0x0220
        L_0x0218:
            r0 = r5
            goto L_0x0220
        L_0x021a:
            r8 = 2
            r0 = r4
            goto L_0x0220
        L_0x021d:
            r6 = 1
            r8 = 2
            r0 = r3
        L_0x0220:
            r7.OooO0O0(r0)
            int r0 = r7.eyd3OXAZgV()
            if (r0 == 0) goto L_0x022f
            if (r0 == r6) goto L_0x0233
            if (r0 == r8) goto L_0x0231
            r3 = r16
        L_0x022f:
            r0 = 0
            goto L_0x0235
        L_0x0231:
            r3 = r5
            goto L_0x022f
        L_0x0233:
            r3 = r4
            goto L_0x022f
        L_0x0235:
            r7.SJowARcXwM(r3, r0)
        L_0x0238:
            oOOO0O0O.o0Oo0O0.Wja3o2vx62 r0 = r7.HISPj7KHQ7()
            int r3 = cWbN6pumKk(r9, r2, r1)
            r4 = r19
            int r4 = cWbN6pumKk(r4, r2, r1)
        L_0x0246:
            if (r3 >= r4) goto L_0x0254
            java.lang.Object r5 = r1.get(r3)
            java.util.List r5 = (java.util.List) r5
            r5.add(r0)
            int r3 = r3 + 1
            goto L_0x0246
        L_0x0254:
            r0 = r21
            r3 = r17
            r4 = r18
            goto L_0x0024
        L_0x025c:
            oOOO0O0O.o0oOooO0.BsUTWEAMAI r0 = new oOOO0O0O.o0oOooO0.BsUTWEAMAI
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOooO0.C4864HISPj7KHQ7.R7N8DF4OVS(byte[], int, boolean):oOOO0O0O.o0Oo0O0.OooO00o");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:149|150) */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x029d, code lost:
        if (r4 != 3) goto L_0x029f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:?, code lost:
        oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS("SsaStyle", "Ignoring unknown BorderStyle: " + r0);
        r4 = -1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:149:0x029f */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x02d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r38) {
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
            java.lang.String r0 = r38.OooO0OO()
            if (r0 == 0) goto L_0x02ff
            java.lang.String r9 = "[Script Info]"
            boolean r9 = r9.equalsIgnoreCase(r0)
            r10 = 91
            if (r9 == 0) goto L_0x006d
        L_0x0019:
            java.lang.String r0 = r38.OooO0OO()
            if (r0 == 0) goto L_0x0009
            int r9 = r38.HISPj7KHQ7()
            if (r9 == 0) goto L_0x002b
            int r9 = r38.SJowARcXwM()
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
            java.lang.String r11 = "SsaDecoder"
            if (r9 == 0) goto L_0x02e9
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r13 = 0
        L_0x007d:
            java.lang.String r14 = r38.OooO0OO()
            if (r14 == 0) goto L_0x02e1
            int r0 = r38.HISPj7KHQ7()
            if (r0 == 0) goto L_0x008f
            int r0 = r38.SJowARcXwM()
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r11, r0)
            goto L_0x02d9
        L_0x018a:
            boolean r0 = r14.startsWith(r0)
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO00o(r0)
            java.lang.String r0 = r14.substring(r2)
            java.lang.String[] r4 = android.text.TextUtils.split(r0, r15)
            int r0 = r4.length
            int r15 = r13.OooO0O0
            java.lang.String r2 = "'"
            java.lang.String r6 = "SsaStyle"
            if (r0 == r15) goto L_0x01c1
            int r0 = r4.length
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r4 = "Skipping malformed 'Style:' line (expected "
            java.lang.String r7 = " values, found "
            java.lang.String r10 = "): '"
            java.lang.StringBuilder r0 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r15, r0, r4, r7, r10)
            r0.append(r14)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r6, r0)
        L_0x01be:
            r7 = 0
            goto L_0x02d2
        L_0x01c1:
            oOOO0O0O.o0oOooO0.DxDJysLV5r r7 = new oOOO0O0O.o0oOooO0.DxDJysLV5r     // Catch:{ RuntimeException -> 0x01dc }
            int r0 = r13.HISPj7KHQ7     // Catch:{ RuntimeException -> 0x01dc }
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r27 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            int r0 = r13.Wja3o2vx62     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x01df
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            int r0 = oOOO0O0O.o0oOooO0.C4863DxDJysLV5r.HISPj7KHQ7(r0)     // Catch:{ RuntimeException -> 0x01dc }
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
            java.lang.Integer r0 = oOOO0O0O.o0oOooO0.C4863DxDJysLV5r.eyd3OXAZgV(r0)     // Catch:{ RuntimeException -> 0x01dc }
            r29 = r0
            goto L_0x01f4
        L_0x01f2:
            r29 = 0
        L_0x01f4:
            int r0 = r13.DxDJysLV5r     // Catch:{ RuntimeException -> 0x01dc }
            if (r0 == r5) goto L_0x0205
            r0 = r4[r0]     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.Integer r0 = oOOO0O0O.o0oOooO0.C4863DxDJysLV5r.eyd3OXAZgV(r0)     // Catch:{ RuntimeException -> 0x01dc }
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.cWbN6pumKk(r6, r0, r10)     // Catch:{ RuntimeException -> 0x01dc }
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
            boolean r0 = oOOO0O0O.o0oOooO0.C4863DxDJysLV5r.Wja3o2vx62(r0)     // Catch:{ RuntimeException -> 0x01dc }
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
            boolean r0 = oOOO0O0O.o0oOooO0.C4863DxDJysLV5r.Wja3o2vx62(r0)     // Catch:{ RuntimeException -> 0x01dc }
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
            boolean r0 = oOOO0O0O.o0oOooO0.C4863DxDJysLV5r.Wja3o2vx62(r0)     // Catch:{ RuntimeException -> 0x01dc }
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
            boolean r0 = oOOO0O0O.o0oOooO0.C4863DxDJysLV5r.Wja3o2vx62(r0)     // Catch:{ RuntimeException -> 0x01dc }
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r6, r0)     // Catch:{ RuntimeException -> 0x01dc }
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.cWbN6pumKk(r6, r2, r0)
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
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r11, r0)
            goto L_0x02e3
        L_0x02f7:
            java.lang.String r2 = "[Events]"
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x02e3
        L_0x02ff:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOooO0.C4864HISPj7KHQ7.SJowARcXwM(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }
}
