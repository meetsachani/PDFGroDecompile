package oOOO0O0O.o0o0Oo;

import java.util.regex.Pattern;
import oOOO0O0O.o00O00O.C1913OooOOOo;

public final class Wja3o2vx62 {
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
    private final C1913OooOOOo styleInput = new C1913OooOOOo();

    public static void DxDJysLV5r(C1913OooOOOo oooOOOo) {
        while (true) {
            boolean z = true;
            while (oooOOOo.HISPj7KHQ7() > 0 && z) {
                char c = (char) oooOOOo.DxDJysLV5r()[oooOOOo.BsUTWEAMAI()];
                if (c == 9 || c == 10 || c == 12 || c == 13 || c == ' ') {
                    oooOOOo.OooOooo(1);
                } else {
                    int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
                    int R7N8DF4OVS = oooOOOo.R7N8DF4OVS();
                    byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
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
                            oooOOOo.OooOooo(R7N8DF4OVS - oooOOOo.BsUTWEAMAI());
                        }
                    }
                    z = false;
                }
            }
            return;
        }
    }

    public static String Wja3o2vx62(C1913OooOOOo oooOOOo, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        int R7N8DF4OVS = oooOOOo.R7N8DF4OVS();
        while (BsUTWEAMAI < R7N8DF4OVS && !z) {
            char c = (char) oooOOOo.DxDJysLV5r()[BsUTWEAMAI];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                BsUTWEAMAI++;
                sb.append(c);
            }
        }
        oooOOOo.OooOooo(BsUTWEAMAI - oooOOOo.BsUTWEAMAI());
        return sb.toString();
    }

    public static String eyd3OXAZgV(C1913OooOOOo oooOOOo, StringBuilder sb) {
        DxDJysLV5r(oooOOOo);
        if (oooOOOo.HISPj7KHQ7() == 0) {
            return null;
        }
        String Wja3o2vx62 = Wja3o2vx62(oooOOOo, sb);
        if (!"".equals(Wja3o2vx62)) {
            return Wja3o2vx62;
        }
        return "" + ((char) oooOOOo.OooOOo());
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
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b0, code lost:
        if (")".equals(eyd3OXAZgV(r6, r7)) == false) goto L_0x0045;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList HISPj7KHQ7(oOOO0O0O.o00O00O.C1913OooOOOo r18) {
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
            java.nio.charset.Charset r6 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            r7 = r18
            java.lang.String r6 = r7.OooO0o0(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x031e
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.styleInput
            byte[] r8 = r18.DxDJysLV5r()
            int r7 = r18.BsUTWEAMAI()
            r6.OooOoo0(r8, r7)
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.styleInput
            r6.OooOooO(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x0033:
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.styleInput
            java.lang.StringBuilder r7 = r0.stringBuilder
            DxDJysLV5r(r6)
            int r8 = r6.HISPj7KHQ7()
            java.lang.String r9 = "{"
            java.lang.String r10 = ""
            r12 = 5
            if (r8 >= r12) goto L_0x0048
        L_0x0045:
            r8 = 0
            goto L_0x00b3
        L_0x0048:
            java.nio.charset.Charset r8 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r8 = r6.OooOOOo(r12, r8)
            java.lang.String r12 = "::cue"
            boolean r8 = r12.equals(r8)
            if (r8 != 0) goto L_0x0057
            goto L_0x0045
        L_0x0057:
            int r8 = r6.BsUTWEAMAI()
            java.lang.String r12 = eyd3OXAZgV(r6, r7)
            if (r12 != 0) goto L_0x0062
            goto L_0x0045
        L_0x0062:
            boolean r13 = r9.equals(r12)
            if (r13 == 0) goto L_0x006d
            r6.OooOooO(r8)
            r8 = r10
            goto L_0x00b3
        L_0x006d:
            java.lang.String r8 = "("
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L_0x00a5
            int r8 = r6.BsUTWEAMAI()
            int r12 = r6.R7N8DF4OVS()
            r13 = r5
        L_0x007e:
            if (r8 >= r12) goto L_0x0094
            if (r13 != 0) goto L_0x0094
            byte[] r13 = r6.DxDJysLV5r()
            int r14 = r8 + 1
            byte r8 = r13[r8]
            char r8 = (char) r8
            r13 = 41
            if (r8 != r13) goto L_0x0091
            r13 = r3
            goto L_0x0092
        L_0x0091:
            r13 = r5
        L_0x0092:
            r8 = r14
            goto L_0x007e
        L_0x0094:
            int r8 = r8 + r2
            int r12 = r6.BsUTWEAMAI()
            int r8 = r8 - r12
            java.nio.charset.Charset r12 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r8 = r6.OooOOOo(r8, r12)
            java.lang.String r8 = r8.trim()
            goto L_0x00a6
        L_0x00a5:
            r8 = 0
        L_0x00a6:
            java.lang.String r6 = eyd3OXAZgV(r6, r7)
            java.lang.String r7 = ")"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L_0x00b3
            goto L_0x0045
        L_0x00b3:
            if (r8 == 0) goto L_0x031d
            oOOO0O0O.o00O00O.OooOOOo r6 = r0.styleInput
            java.lang.StringBuilder r7 = r0.stringBuilder
            java.lang.String r6 = eyd3OXAZgV(r6, r7)
            boolean r6 = r9.equals(r6)
            if (r6 != 0) goto L_0x00c4
            return r4
        L_0x00c4:
            oOOO0O0O.o0o0Oo.eyd3OXAZgV r6 = new oOOO0O0O.o0o0Oo.eyd3OXAZgV
            r6.<init>()
            boolean r7 = r10.equals(r8)
            if (r7 == 0) goto L_0x00d0
            goto L_0x0131
        L_0x00d0:
            r7 = 91
            int r7 = r8.indexOf(r7)
            if (r7 == r2) goto L_0x00f6
            java.util.regex.Pattern r9 = VOICE_NAME_PATTERN
            java.lang.String r12 = r8.substring(r7)
            java.util.regex.Matcher r9 = r9.matcher(r12)
            boolean r12 = r9.matches()
            if (r12 == 0) goto L_0x00f2
            java.lang.String r9 = r9.group(r3)
            r9.getClass()
            r6.OooOOo0(r9)
        L_0x00f2:
            java.lang.String r8 = r8.substring(r5, r7)
        L_0x00f6:
            int r7 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.lang.String r7 = "\\."
            java.lang.String[] r7 = r8.split(r7, r2)
            r8 = r7[r5]
            r9 = 35
            int r9 = r8.indexOf(r9)
            if (r9 == r2) goto L_0x0118
            java.lang.String r12 = r8.substring(r5, r9)
            r6.OooOOOo(r12)
            int r9 = r9 + r3
            java.lang.String r8 = r8.substring(r9)
            r6.OooOOOO(r8)
            goto L_0x011b
        L_0x0118:
            r6.OooOOOo(r8)
        L_0x011b:
            int r8 = r7.length
            if (r8 <= r3) goto L_0x0131
            int r8 = r7.length
            int r9 = r7.length
            if (r8 > r9) goto L_0x0124
            r9 = r3
            goto L_0x0125
        L_0x0124:
            r9 = r5
        L_0x0125:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r9)
            java.lang.Object[] r7 = java.util.Arrays.copyOfRange(r7, r3, r8)
            java.lang.String[] r7 = (java.lang.String[]) r7
            r6.OooOOO(r7)
        L_0x0131:
            r7 = r5
            r8 = 0
        L_0x0133:
            java.lang.String r9 = "}"
            if (r7 != 0) goto L_0x030f
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.styleInput
            int r7 = r7.BsUTWEAMAI()
            oOOO0O0O.o00O00O.OooOOOo r8 = r0.styleInput
            java.lang.StringBuilder r12 = r0.stringBuilder
            java.lang.String r8 = eyd3OXAZgV(r8, r12)
            if (r8 == 0) goto L_0x0150
            boolean r12 = r9.equals(r8)
            if (r12 == 0) goto L_0x014e
            goto L_0x0150
        L_0x014e:
            r12 = r5
            goto L_0x0151
        L_0x0150:
            r12 = r3
        L_0x0151:
            if (r12 != 0) goto L_0x0309
            oOOO0O0O.o00O00O.OooOOOo r13 = r0.styleInput
            r13.OooOooO(r7)
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.styleInput
            java.lang.StringBuilder r13 = r0.stringBuilder
            DxDJysLV5r(r7)
            java.lang.String r14 = Wja3o2vx62(r7, r13)
            boolean r15 = r10.equals(r14)
            if (r15 == 0) goto L_0x016b
            goto L_0x0309
        L_0x016b:
            java.lang.String r15 = ":"
            java.lang.String r2 = eyd3OXAZgV(r7, r13)
            boolean r2 = r15.equals(r2)
            if (r2 != 0) goto L_0x0179
            goto L_0x0309
        L_0x0179:
            DxDJysLV5r(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r15 = r5
        L_0x0182:
            java.lang.String r5 = ";"
            if (r15 != 0) goto L_0x01a8
            int r11 = r7.BsUTWEAMAI()
            java.lang.String r1 = eyd3OXAZgV(r7, r13)
            if (r1 != 0) goto L_0x0192
            r1 = 0
            goto L_0x01ac
        L_0x0192:
            boolean r16 = r9.equals(r1)
            if (r16 != 0) goto L_0x01a3
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x019f
            goto L_0x01a3
        L_0x019f:
            r2.append(r1)
            goto L_0x0182
        L_0x01a3:
            r7.OooOooO(r11)
            r15 = r3
            goto L_0x0182
        L_0x01a8:
            java.lang.String r1 = r2.toString()
        L_0x01ac:
            if (r1 == 0) goto L_0x0309
            boolean r2 = r10.equals(r1)
            if (r2 == 0) goto L_0x01b6
            goto L_0x0309
        L_0x01b6:
            int r2 = r7.BsUTWEAMAI()
            java.lang.String r11 = eyd3OXAZgV(r7, r13)
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x01c5
            goto L_0x01ce
        L_0x01c5:
            boolean r5 = r9.equals(r11)
            if (r5 == 0) goto L_0x0309
            r7.OooOooO(r2)
        L_0x01ce:
            java.lang.String r2 = "color"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x01df
            int r1 = oOOO0O0O.o00O00O.DxDJysLV5r.HISPj7KHQ7(r1, r3)
            r6.OooO0oo(r1)
            goto L_0x0309
        L_0x01df:
            java.lang.String r2 = "background-color"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x01f0
            int r1 = oOOO0O0O.o00O00O.DxDJysLV5r.HISPj7KHQ7(r1, r3)
            r6.OooO0o0(r1)
            goto L_0x0309
        L_0x01f0:
            java.lang.String r2 = "ruby-position"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0213
            java.lang.String r2 = "over"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L_0x0205
            r6.OooOOO0(r3)
            goto L_0x0309
        L_0x0205:
            java.lang.String r2 = "under"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0309
            r1 = 2
            r6.OooOOO0(r1)
            goto L_0x030a
        L_0x0213:
            java.lang.String r2 = "text-combine-upright"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0234
            java.lang.String r2 = "all"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L_0x022e
            java.lang.String r2 = "digits"
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L_0x022c
            goto L_0x022e
        L_0x022c:
            r1 = 0
            goto L_0x022f
        L_0x022e:
            r1 = r3
        L_0x022f:
            r6.OooO0oO(r1)
            goto L_0x0309
        L_0x0234:
            java.lang.String r2 = "text-decoration"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0249
            java.lang.String r2 = "underline"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0309
            r6.OooOOo()
            goto L_0x0309
        L_0x0249:
            java.lang.String r2 = "font-family"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0256
            r6.OooO(r1)
            goto L_0x0309
        L_0x0256:
            java.lang.String r2 = "font-weight"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x026b
            java.lang.String r2 = "bold"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0309
            r6.OooO0o()
            goto L_0x0309
        L_0x026b:
            java.lang.String r2 = "font-style"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0280
            java.lang.String r2 = "italic"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0309
            r6.OooOO0o()
            goto L_0x0309
        L_0x0280:
            java.lang.String r2 = "font-size"
            boolean r2 = r2.equals(r14)
            if (r2 == 0) goto L_0x0309
            java.util.regex.Pattern r2 = FONT_SIZE_PATTERN
            java.lang.String r5 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r1)
            java.util.regex.Matcher r2 = r2.matcher(r5)
            boolean r5 = r2.matches()
            if (r5 != 0) goto L_0x02b1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "Invalid font-size: '"
            r2.<init>(r5)
            r2.append(r1)
            java.lang.String r1 = "'."
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "WebvttCssParser"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r2, r1)
            goto L_0x0309
        L_0x02b1:
            r1 = 2
            java.lang.String r5 = r2.group(r1)
            r5.getClass()
            int r1 = r5.hashCode()
            switch(r1) {
                case 37: goto L_0x02d8;
                case 3240: goto L_0x02cd;
                case 3592: goto L_0x02c2;
                default: goto L_0x02c0;
            }
        L_0x02c0:
            r1 = -1
            goto L_0x02e2
        L_0x02c2:
            java.lang.String r1 = "px"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02cb
            goto L_0x02c0
        L_0x02cb:
            r1 = 2
            goto L_0x02e2
        L_0x02cd:
            java.lang.String r1 = "em"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02d6
            goto L_0x02c0
        L_0x02d6:
            r1 = r3
            goto L_0x02e2
        L_0x02d8:
            java.lang.String r1 = "%"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L_0x02e1
            goto L_0x02c0
        L_0x02e1:
            r1 = 0
        L_0x02e2:
            switch(r1) {
                case 0: goto L_0x02f5;
                case 1: goto L_0x02f0;
                case 2: goto L_0x02eb;
                default: goto L_0x02e5;
            }
        L_0x02e5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x02eb:
            r6.OooOO0O(r3)
            r1 = 2
            goto L_0x02fa
        L_0x02f0:
            r1 = 2
            r6.OooOO0O(r1)
            goto L_0x02fa
        L_0x02f5:
            r1 = 2
            r5 = 3
            r6.OooOO0O(r5)
        L_0x02fa:
            java.lang.String r2 = r2.group(r3)
            r2.getClass()
            float r2 = java.lang.Float.parseFloat(r2)
            r6.OooOO0(r2)
            goto L_0x030a
        L_0x0309:
            r1 = 2
        L_0x030a:
            r7 = r12
            r2 = -1
            r5 = 0
            goto L_0x0133
        L_0x030f:
            r1 = 2
            boolean r2 = r9.equals(r8)
            if (r2 == 0) goto L_0x0319
            r4.add(r6)
        L_0x0319:
            r2 = -1
            r5 = 0
            goto L_0x0033
        L_0x031d:
            return r4
        L_0x031e:
            r1 = 2
            goto L_0x000e
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0Oo.Wja3o2vx62.HISPj7KHQ7(oOOO0O0O.o00O00O.OooOOOo):java.util.ArrayList");
    }
}
