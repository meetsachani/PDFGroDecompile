package oOOO0O0O.o0oOo0o0;

import java.util.regex.Pattern;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0oOo0o0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4843eyd3OXAZgV {
    private static final Pattern FONT_SIZE_PATTERN = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private static final String PROPERTY_BGCOLOR = "background-color";
    private static final String PROPERTY_COLOR = "color";
    private static final String PROPERTY_FONT_FAMILY = "font-family";
    private static final String PROPERTY_FONT_SIZE = "font-size";
    private static final String PROPERTY_FONT_STYLE = "font-style";
    private static final String PROPERTY_FONT_WEIGHT = "font-weight";
    private static final String PROPERTY_RUBY_POSITION = "ruby-position";
    private static final String PROPERTY_TEXT_COMBINE_UPRIGHT = "text-combine-upright";
    private static final String PROPERTY_TEXT_DECORATION = "text-decoration";
    private static final String RULE_END = "}";
    private static final String RULE_START = "{";
    private static final String TAG = "WebvttCssParser";
    private static final String VALUE_ALL = "all";
    private static final String VALUE_BOLD = "bold";
    private static final String VALUE_DIGITS = "digits";
    private static final String VALUE_ITALIC = "italic";
    private static final String VALUE_OVER = "over";
    private static final String VALUE_UNDER = "under";
    private static final String VALUE_UNDERLINE = "underline";
    private static final Pattern VOICE_NAME_PATTERN = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private final StringBuilder stringBuilder = new StringBuilder();
    private final C4643OooOoo0 styleInput = new C4643OooOoo0();

    public static void DxDJysLV5r(C4643OooOoo0 oooOoo0) {
        while (true) {
            boolean z = true;
            while (oooOoo0.HISPj7KHQ7() > 0 && z) {
                char c = (char) oooOoo0.DxDJysLV5r()[oooOoo0.BsUTWEAMAI()];
                if (c == 9 || c == 10 || c == 12 || c == 13 || c == ' ') {
                    oooOoo0.OooOoo0(1);
                } else {
                    int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
                    int R7N8DF4OVS = oooOoo0.R7N8DF4OVS();
                    byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
                    int i = BsUTWEAMAI + 2;
                    if (i <= R7N8DF4OVS) {
                        int i2 = BsUTWEAMAI + 1;
                        if (DxDJysLV5r[BsUTWEAMAI] == 47 && DxDJysLV5r[i2] == 42) {
                            while (true) {
                                int i3 = i + 1;
                                if (i3 >= R7N8DF4OVS) {
                                    break;
                                } else if (((char) DxDJysLV5r[i]) == '*' && ((char) DxDJysLV5r[i3]) == '/') {
                                    i += 2;
                                    R7N8DF4OVS = i;
                                } else {
                                    i = i3;
                                }
                            }
                            oooOoo0.OooOoo0(R7N8DF4OVS - oooOoo0.BsUTWEAMAI());
                        }
                    }
                    z = false;
                }
            }
            return;
        }
    }

    public static String Wja3o2vx62(C4643OooOoo0 oooOoo0, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
        int R7N8DF4OVS = oooOoo0.R7N8DF4OVS();
        while (BsUTWEAMAI < R7N8DF4OVS && !z) {
            char c = (char) oooOoo0.DxDJysLV5r()[BsUTWEAMAI];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                BsUTWEAMAI++;
                sb.append(c);
            }
        }
        oooOoo0.OooOoo0(BsUTWEAMAI - oooOoo0.BsUTWEAMAI());
        return sb.toString();
    }

    public static String eyd3OXAZgV(C4643OooOoo0 oooOoo0, StringBuilder sb) {
        DxDJysLV5r(oooOoo0);
        if (oooOoo0.HISPj7KHQ7() == 0) {
            return null;
        }
        String Wja3o2vx62 = Wja3o2vx62(oooOoo0, sb);
        if (!"".equals(Wja3o2vx62)) {
            return Wja3o2vx62;
        }
        return "" + ((char) oooOoo0.OooOOOo());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: boolean} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00ac, code lost:
        if (")".equals(eyd3OXAZgV(r6, r7)) == false) goto L_0x0041;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bf A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r18) {
        /*
            r17 = this;
            r0 = r17
            r2 = -1
            r3 = 1
            java.lang.StringBuilder r4 = r0.stringBuilder
            r5 = 0
            r4.setLength(r5)
            int r4 = r18.BsUTWEAMAI()
        L_0x000e:
            java.lang.String r6 = r18.OooO0OO()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x031a
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.styleInput
            byte[] r7 = r18.DxDJysLV5r()
            int r8 = r18.BsUTWEAMAI()
            r6.OooOoO0(r7, r8)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.styleInput
            r6.OooOoOO(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x002f:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.styleInput
            java.lang.StringBuilder r7 = r0.stringBuilder
            DxDJysLV5r(r6)
            int r8 = r6.HISPj7KHQ7()
            java.lang.String r9 = "{"
            java.lang.String r10 = ""
            r12 = 5
            if (r8 >= r12) goto L_0x0044
        L_0x0041:
            r8 = 0
            goto L_0x00af
        L_0x0044:
            java.nio.charset.Charset r8 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r8 = r6.OooOOO(r12, r8)
            java.lang.String r12 = "::cue"
            boolean r8 = r12.equals(r8)
            if (r8 != 0) goto L_0x0053
            goto L_0x0041
        L_0x0053:
            int r8 = r6.BsUTWEAMAI()
            java.lang.String r12 = eyd3OXAZgV(r6, r7)
            if (r12 != 0) goto L_0x005e
            goto L_0x0041
        L_0x005e:
            boolean r13 = r9.equals(r12)
            if (r13 == 0) goto L_0x0069
            r6.OooOoOO(r8)
            r8 = r10
            goto L_0x00af
        L_0x0069:
            java.lang.String r8 = "("
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L_0x00a1
            int r8 = r6.BsUTWEAMAI()
            int r12 = r6.R7N8DF4OVS()
            r13 = r5
        L_0x007a:
            if (r8 >= r12) goto L_0x0090
            if (r13 != 0) goto L_0x0090
            byte[] r13 = r6.DxDJysLV5r()
            int r14 = r8 + 1
            byte r8 = r13[r8]
            char r8 = (char) r8
            r13 = 41
            if (r8 != r13) goto L_0x008d
            r13 = r3
            goto L_0x008e
        L_0x008d:
            r13 = r5
        L_0x008e:
            r8 = r14
            goto L_0x007a
        L_0x0090:
            int r8 = r8 + r2
            int r12 = r6.BsUTWEAMAI()
            int r8 = r8 - r12
            java.nio.charset.Charset r12 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r8 = r6.OooOOO(r8, r12)
            java.lang.String r8 = r8.trim()
            goto L_0x00a2
        L_0x00a1:
            r8 = 0
        L_0x00a2:
            java.lang.String r6 = eyd3OXAZgV(r6, r7)
            java.lang.String r7 = ")"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L_0x00af
            goto L_0x0041
        L_0x00af:
            if (r8 == 0) goto L_0x0319
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.styleInput
            java.lang.StringBuilder r7 = r0.stringBuilder
            java.lang.String r6 = eyd3OXAZgV(r6, r7)
            boolean r6 = r9.equals(r6)
            if (r6 != 0) goto L_0x00c0
            return r4
        L_0x00c0:
            oOOO0O0O.o0oOo0o0.DxDJysLV5r r6 = new oOOO0O0O.o0oOo0o0.DxDJysLV5r
            r6.<init>()
            boolean r7 = r10.equals(r8)
            if (r7 == 0) goto L_0x00cc
            goto L_0x012d
        L_0x00cc:
            r7 = 91
            int r7 = r8.indexOf(r7)
            if (r7 == r2) goto L_0x00f2
            java.util.regex.Pattern r9 = VOICE_NAME_PATTERN
            java.lang.String r12 = r8.substring(r7)
            java.util.regex.Matcher r9 = r9.matcher(r12)
            boolean r12 = r9.matches()
            if (r12 == 0) goto L_0x00ee
            java.lang.String r9 = r9.group(r3)
            r9.getClass()
            r6.OooOOo0(r9)
        L_0x00ee:
            java.lang.String r8 = r8.substring(r5, r7)
        L_0x00f2:
            int r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.lang.String r7 = "\\."
            java.lang.String[] r7 = r8.split(r7, r2)
            r8 = r7[r5]
            r9 = 35
            int r9 = r8.indexOf(r9)
            if (r9 == r2) goto L_0x0114
            java.lang.String r12 = r8.substring(r5, r9)
            r6.OooOOOo(r12)
            int r9 = r9 + r3
            java.lang.String r8 = r8.substring(r9)
            r6.OooOOOO(r8)
            goto L_0x0117
        L_0x0114:
            r6.OooOOOo(r8)
        L_0x0117:
            int r8 = r7.length
            if (r8 <= r3) goto L_0x012d
            int r8 = r7.length
            int r9 = r7.length
            if (r8 > r9) goto L_0x0120
            r9 = r3
            goto L_0x0121
        L_0x0120:
            r9 = r5
        L_0x0121:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO00o(r9)
            java.lang.Object[] r7 = java.util.Arrays.copyOfRange(r7, r3, r8)
            java.lang.String[] r7 = (java.lang.String[]) r7
            r6.OooOOO(r7)
        L_0x012d:
            r7 = r5
            r8 = 0
        L_0x012f:
            java.lang.String r9 = "}"
            if (r7 != 0) goto L_0x030b
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.styleInput
            int r7 = r7.BsUTWEAMAI()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r0.styleInput
            java.lang.StringBuilder r12 = r0.stringBuilder
            java.lang.String r8 = eyd3OXAZgV(r8, r12)
            if (r8 == 0) goto L_0x014c
            boolean r12 = r9.equals(r8)
            if (r12 == 0) goto L_0x014a
            goto L_0x014c
        L_0x014a:
            r12 = r5
            goto L_0x014d
        L_0x014c:
            r12 = r3
        L_0x014d:
            if (r12 != 0) goto L_0x0305
            oOOO0O0O.o0Oo0Oo.OooOoo0 r13 = r0.styleInput
            r13.OooOoOO(r7)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.styleInput
            java.lang.StringBuilder r13 = r0.stringBuilder
            DxDJysLV5r(r7)
            java.lang.String r14 = Wja3o2vx62(r7, r13)
            boolean r15 = r10.equals(r14)
            if (r15 == 0) goto L_0x0167
            goto L_0x0305
        L_0x0167:
            java.lang.String r15 = ":"
            java.lang.String r2 = eyd3OXAZgV(r7, r13)
            boolean r2 = r15.equals(r2)
            if (r2 != 0) goto L_0x0175
            goto L_0x0305
        L_0x0175:
            DxDJysLV5r(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r15 = r5
        L_0x017e:
            java.lang.String r5 = ";"
            if (r15 != 0) goto L_0x01a4
            int r11 = r7.BsUTWEAMAI()
            java.lang.String r1 = eyd3OXAZgV(r7, r13)
            if (r1 != 0) goto L_0x018e
            r1 = 0
            goto L_0x01a8
        L_0x018e:
            boolean r16 = r9.equals(r1)
            if (r16 != 0) goto L_0x019f
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x019b
            goto L_0x019f
        L_0x019b:
            r2.append(r1)
            goto L_0x017e
        L_0x019f:
            r7.OooOoOO(r11)
            r15 = r3
            goto L_0x017e
        L_0x01a4:
            java.lang.String r1 = r2.toString()
        L_0x01a8:
            if (r1 == 0) goto L_0x0305
            boolean r2 = r10.equals(r1)
            if (r2 == 0) goto L_0x01b2
            goto L_0x0305
        L_0x01b2:
            int r2 = r7.BsUTWEAMAI()
            java.lang.String r11 = eyd3OXAZgV(r7, r13)
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x01c1
            goto L_0x01ca
        L_0x01c1:
            boolean r5 = r9.equals(r11)
            if (r5 == 0) goto L_0x0305
            r7.OooOoOO(r2)
        L_0x01ca:
            java.lang.String r2 = "color"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x01db
            int r1 = oOOO0O0O.o0Oo0Oo.BsUTWEAMAI.HISPj7KHQ7(r1, r3)
            r6.OooO0oo(r1)
            goto L_0x0305
        L_0x01db:
            java.lang.String r2 = "background-color"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x01ec
            int r1 = oOOO0O0O.o0Oo0Oo.BsUTWEAMAI.HISPj7KHQ7(r1, r3)
            r6.OooO0o0(r1)
            goto L_0x0305
        L_0x01ec:
            java.lang.String r2 = "ruby-position"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x020f
            java.lang.String r2 = "over"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L_0x0201
            r6.OooOOO0(r3)
            goto L_0x0305
        L_0x0201:
            java.lang.String r2 = "under"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0305
            r1 = 2
            r6.OooOOO0(r1)
            goto L_0x0306
        L_0x020f:
            java.lang.String r2 = "text-combine-upright"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0230
            java.lang.String r2 = "all"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L_0x022a
            java.lang.String r2 = "digits"
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L_0x0228
            goto L_0x022a
        L_0x0228:
            r1 = 0
            goto L_0x022b
        L_0x022a:
            r1 = r3
        L_0x022b:
            r6.OooO0oO(r1)
            goto L_0x0305
        L_0x0230:
            java.lang.String r2 = "text-decoration"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0245
            java.lang.String r2 = "underline"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0305
            r6.OooOOo()
            goto L_0x0305
        L_0x0245:
            java.lang.String r2 = "font-family"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0252
            r6.OooO(r1)
            goto L_0x0305
        L_0x0252:
            java.lang.String r2 = "font-weight"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0267
            java.lang.String r2 = "bold"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0305
            r6.OooO0o()
            goto L_0x0305
        L_0x0267:
            java.lang.String r2 = "font-style"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x027c
            java.lang.String r2 = "italic"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0305
            r6.OooOO0o()
            goto L_0x0305
        L_0x027c:
            java.lang.String r2 = "font-size"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0305
            java.util.regex.Pattern r2 = FONT_SIZE_PATTERN
            java.lang.String r5 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r1)
            java.util.regex.Matcher r2 = r2.matcher(r5)
            boolean r5 = r2.matches()
            if (r5 != 0) goto L_0x02ad
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "Invalid font-size: '"
            r2.<init>(r5)
            r2.append(r1)
            java.lang.String r1 = "'."
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "WebvttCssParser"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r2, r1)
            goto L_0x0305
        L_0x02ad:
            r1 = 2
            java.lang.String r5 = r2.group(r1)
            r5.getClass()
            int r1 = r5.hashCode()
            switch(r1) {
                case 37: goto L_0x02d4;
                case 3240: goto L_0x02c9;
                case 3592: goto L_0x02be;
                default: goto L_0x02bc;
            }
        L_0x02bc:
            r1 = -1
            goto L_0x02de
        L_0x02be:
            java.lang.String r1 = "px"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02c7
            goto L_0x02bc
        L_0x02c7:
            r1 = 2
            goto L_0x02de
        L_0x02c9:
            java.lang.String r1 = "em"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02d2
            goto L_0x02bc
        L_0x02d2:
            r1 = r3
            goto L_0x02de
        L_0x02d4:
            java.lang.String r1 = "%"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02dd
            goto L_0x02bc
        L_0x02dd:
            r1 = 0
        L_0x02de:
            switch(r1) {
                case 0: goto L_0x02f1;
                case 1: goto L_0x02ec;
                case 2: goto L_0x02e7;
                default: goto L_0x02e1;
            }
        L_0x02e1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x02e7:
            r6.OooOO0O(r3)
            r1 = 2
            goto L_0x02f6
        L_0x02ec:
            r1 = 2
            r6.OooOO0O(r1)
            goto L_0x02f6
        L_0x02f1:
            r1 = 2
            r5 = 3
            r6.OooOO0O(r5)
        L_0x02f6:
            java.lang.String r2 = r2.group(r3)
            r2.getClass()
            float r2 = java.lang.Float.parseFloat(r2)
            r6.OooOO0(r2)
            goto L_0x0306
        L_0x0305:
            r1 = 2
        L_0x0306:
            r7 = r12
            r2 = -1
            r5 = 0
            goto L_0x012f
        L_0x030b:
            r1 = 2
            boolean r2 = r9.equals(r8)
            if (r2 == 0) goto L_0x0315
            r4.add(r6)
        L_0x0315:
            r2 = -1
            r5 = 0
            goto L_0x002f
        L_0x0319:
            return r4
        L_0x031a:
            r1 = 2
            goto L_0x000e
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo0o0.C4843eyd3OXAZgV.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):java.util.ArrayList");
    }
}
