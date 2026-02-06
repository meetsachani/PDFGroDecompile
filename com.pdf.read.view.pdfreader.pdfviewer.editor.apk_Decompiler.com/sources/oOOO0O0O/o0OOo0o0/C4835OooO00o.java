package oOOO0O0O.o0oOo0o0;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0o0Oo.SJowARcXwM;

/* renamed from: oOOO0O0O.o0oOo0o0.OooO00o  reason: case insensitive filesystem */
public abstract class C4835OooO00o {
    private static final char CHAR_AMPERSAND = '&';
    private static final char CHAR_GREATER_THAN = '>';
    private static final char CHAR_LESS_THAN = '<';
    private static final char CHAR_SEMI_COLON = ';';
    private static final char CHAR_SLASH = '/';
    private static final char CHAR_SPACE = ' ';
    private static final Pattern CUE_SETTING_PATTERN = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map<String, Integer> DEFAULT_BACKGROUND_COLORS;
    private static final Map<String, Integer> DEFAULT_TEXT_COLORS;
    private static final String ENTITY_AMPERSAND = "amp";
    private static final String ENTITY_GREATER_THAN = "gt";
    private static final String ENTITY_LESS_THAN = "lt";
    private static final String ENTITY_NON_BREAK_SPACE = "nbsp";
    public static final Pattern HISPj7KHQ7 = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final int STYLE_BOLD = 1;
    private static final int STYLE_ITALIC = 2;
    private static final String TAG = "WebvttCueParser";
    private static final String TAG_BOLD = "b";
    private static final String TAG_CLASS = "c";
    private static final String TAG_ITALIC = "i";
    private static final String TAG_LANG = "lang";
    private static final String TAG_RUBY = "ruby";
    private static final String TAG_RUBY_TEXT = "rt";
    private static final String TAG_UNDERLINE = "u";
    private static final String TAG_VOICE = "v";
    private static final int TEXT_ALIGNMENT_CENTER = 2;
    private static final int TEXT_ALIGNMENT_END = 3;
    private static final int TEXT_ALIGNMENT_LEFT = 4;
    private static final int TEXT_ALIGNMENT_RIGHT = 5;
    private static final int TEXT_ALIGNMENT_START = 1;

    static {
        HashMap hashMap = new HashMap();
        C5436HISPj7KHQ7.OooO0Oo(255, 255, 255, hashMap, "white");
        C5436HISPj7KHQ7.OooO0Oo(0, 255, 0, hashMap, "lime");
        C5436HISPj7KHQ7.OooO0Oo(0, 255, 255, hashMap, "cyan");
        C5436HISPj7KHQ7.OooO0Oo(255, 0, 0, hashMap, "red");
        C5436HISPj7KHQ7.OooO0Oo(255, 255, 0, hashMap, "yellow");
        C5436HISPj7KHQ7.OooO0Oo(255, 0, 255, hashMap, "magenta");
        C5436HISPj7KHQ7.OooO0Oo(0, 0, 255, hashMap, "blue");
        C5436HISPj7KHQ7.OooO0Oo(0, 0, 0, hashMap, "black");
        DEFAULT_TEXT_COLORS = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        C5436HISPj7KHQ7.OooO0Oo(255, 255, 255, hashMap2, "bg_white");
        C5436HISPj7KHQ7.OooO0Oo(0, 255, 0, hashMap2, "bg_lime");
        C5436HISPj7KHQ7.OooO0Oo(0, 255, 255, hashMap2, "bg_cyan");
        C5436HISPj7KHQ7.OooO0Oo(255, 0, 0, hashMap2, "bg_red");
        C5436HISPj7KHQ7.OooO0Oo(255, 255, 0, hashMap2, "bg_yellow");
        C5436HISPj7KHQ7.OooO0Oo(255, 0, 255, hashMap2, "bg_magenta");
        C5436HISPj7KHQ7.OooO0Oo(0, 0, 255, hashMap2, "bg_blue");
        C5436HISPj7KHQ7.OooO0Oo(0, 0, 0, hashMap2, "bg_black");
        DEFAULT_BACKGROUND_COLORS = Collections.unmodifiableMap(hashMap2);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void BsUTWEAMAI(java.lang.String r18, oOOO0O0O.o0o0Oo.SJowARcXwM r19) {
        /*
            r0 = r19
            java.lang.String r1 = "start"
            java.lang.String r2 = "end"
            java.lang.String r3 = "middle"
            java.lang.String r4 = "center"
            r7 = 3
            r8 = 0
            r9 = -1
            r10 = 2
            r11 = 1
            java.lang.String r12 = "WebvttCueParser"
            java.util.regex.Pattern r13 = CUE_SETTING_PATTERN
            r14 = r18
            java.util.regex.Matcher r13 = r13.matcher(r14)
        L_0x0019:
            boolean r14 = r13.find()
            if (r14 == 0) goto L_0x018b
            java.lang.String r14 = r13.group(r11)
            r14.getClass()
            java.lang.String r15 = r13.group(r10)
            r15.getClass()
            java.lang.String r5 = "line"
            boolean r5 = r5.equals(r14)     // Catch:{ NumberFormatException -> 0x0174 }
            if (r5 == 0) goto L_0x0039
            cWbN6pumKk(r15, r0)     // Catch:{ NumberFormatException -> 0x0174 }
            goto L_0x0019
        L_0x0039:
            java.lang.String r5 = "align"
            boolean r5 = r5.equals(r14)     // Catch:{ NumberFormatException -> 0x0174 }
            if (r5 == 0) goto L_0x009c
            int r5 = r15.hashCode()
            switch(r5) {
                case -1364013995: goto L_0x007b;
                case -1074341483: goto L_0x0072;
                case 100571: goto L_0x0069;
                case 3317767: goto L_0x005e;
                case 108511772: goto L_0x0053;
                case 109757538: goto L_0x004a;
                default: goto L_0x0048;
            }
        L_0x0048:
            r5 = r9
            goto L_0x0083
        L_0x004a:
            boolean r5 = r15.equals(r1)
            if (r5 != 0) goto L_0x0051
            goto L_0x0048
        L_0x0051:
            r5 = 5
            goto L_0x0083
        L_0x0053:
            java.lang.String r5 = "right"
            boolean r5 = r15.equals(r5)
            if (r5 != 0) goto L_0x005c
            goto L_0x0048
        L_0x005c:
            r5 = 4
            goto L_0x0083
        L_0x005e:
            java.lang.String r5 = "left"
            boolean r5 = r15.equals(r5)
            if (r5 != 0) goto L_0x0067
            goto L_0x0048
        L_0x0067:
            r5 = r7
            goto L_0x0083
        L_0x0069:
            boolean r5 = r15.equals(r2)
            if (r5 != 0) goto L_0x0070
            goto L_0x0048
        L_0x0070:
            r5 = r10
            goto L_0x0083
        L_0x0072:
            boolean r5 = r15.equals(r3)
            if (r5 != 0) goto L_0x0079
            goto L_0x0048
        L_0x0079:
            r5 = r11
            goto L_0x0083
        L_0x007b:
            boolean r5 = r15.equals(r4)
            if (r5 != 0) goto L_0x0082
            goto L_0x0048
        L_0x0082:
            r5 = r8
        L_0x0083:
            switch(r5) {
                case 0: goto L_0x008f;
                case 1: goto L_0x008f;
                case 2: goto L_0x0097;
                case 3: goto L_0x0095;
                case 4: goto L_0x0093;
                case 5: goto L_0x0091;
                default: goto L_0x0086;
            }
        L_0x0086:
            java.lang.String r5 = "Invalid alignment value: "
            java.lang.String r5 = r5.concat(r15)     // Catch:{ NumberFormatException -> 0x0174 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r12, r5)     // Catch:{ NumberFormatException -> 0x0174 }
        L_0x008f:
            r5 = r10
            goto L_0x0098
        L_0x0091:
            r5 = r11
            goto L_0x0098
        L_0x0093:
            r5 = 5
            goto L_0x0098
        L_0x0095:
            r5 = 4
            goto L_0x0098
        L_0x0097:
            r5 = r7
        L_0x0098:
            r0.DxDJysLV5r = r5     // Catch:{ NumberFormatException -> 0x0174 }
            goto L_0x0019
        L_0x009c:
            java.lang.String r5 = "position"
            boolean r5 = r5.equals(r14)     // Catch:{ NumberFormatException -> 0x0174 }
            r16 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 == 0) goto L_0x011b
            r5 = 44
            int r5 = r15.indexOf(r5)     // Catch:{ NumberFormatException -> 0x0174 }
            if (r5 == r9) goto L_0x0113
            int r14 = r5 + 1
            java.lang.String r14 = r15.substring(r14)     // Catch:{ NumberFormatException -> 0x0174 }
            r14.getClass()     // Catch:{ NumberFormatException -> 0x0174 }
            int r17 = r14.hashCode()
            switch(r17) {
                case -1842484672: goto L_0x00ef;
                case -1364013995: goto L_0x00e6;
                case -1276788989: goto L_0x00db;
                case -1074341483: goto L_0x00d2;
                case 100571: goto L_0x00c9;
                case 109757538: goto L_0x00c0;
                default: goto L_0x00be;
            }
        L_0x00be:
            r6 = r9
            goto L_0x00f9
        L_0x00c0:
            boolean r17 = r14.equals(r1)
            if (r17 != 0) goto L_0x00c7
            goto L_0x00be
        L_0x00c7:
            r6 = 5
            goto L_0x00f9
        L_0x00c9:
            boolean r17 = r14.equals(r2)
            if (r17 != 0) goto L_0x00d0
            goto L_0x00be
        L_0x00d0:
            r6 = 4
            goto L_0x00f9
        L_0x00d2:
            boolean r17 = r14.equals(r3)
            if (r17 != 0) goto L_0x00d9
            goto L_0x00be
        L_0x00d9:
            r6 = r7
            goto L_0x00f9
        L_0x00db:
            java.lang.String r6 = "line-right"
            boolean r6 = r14.equals(r6)
            if (r6 != 0) goto L_0x00e4
            goto L_0x00be
        L_0x00e4:
            r6 = r10
            goto L_0x00f9
        L_0x00e6:
            boolean r6 = r14.equals(r4)
            if (r6 != 0) goto L_0x00ed
            goto L_0x00be
        L_0x00ed:
            r6 = r11
            goto L_0x00f9
        L_0x00ef:
            java.lang.String r6 = "line-left"
            boolean r6 = r14.equals(r6)
            if (r6 != 0) goto L_0x00f8
            goto L_0x00be
        L_0x00f8:
            r6 = r8
        L_0x00f9:
            switch(r6) {
                case 0: goto L_0x010c;
                case 1: goto L_0x010a;
                case 2: goto L_0x0108;
                case 3: goto L_0x010a;
                case 4: goto L_0x0108;
                case 5: goto L_0x010c;
                default: goto L_0x00fc;
            }
        L_0x00fc:
            java.lang.String r6 = "Invalid anchor value: "
            java.lang.String r6 = r6.concat(r14)     // Catch:{ NumberFormatException -> 0x0174 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r12, r6)     // Catch:{ NumberFormatException -> 0x0174 }
            r6 = r16
            goto L_0x010d
        L_0x0108:
            r6 = r10
            goto L_0x010d
        L_0x010a:
            r6 = r11
            goto L_0x010d
        L_0x010c:
            r6 = r8
        L_0x010d:
            r0.OyIbF7L6XB = r6     // Catch:{ NumberFormatException -> 0x0174 }
            java.lang.String r15 = r15.substring(r8, r5)     // Catch:{ NumberFormatException -> 0x0174 }
        L_0x0113:
            float r5 = oOOO0O0O.o0oOo0o0.OooO0OO.HISPj7KHQ7(r15)     // Catch:{ NumberFormatException -> 0x0174 }
            r0.SJowARcXwM = r5     // Catch:{ NumberFormatException -> 0x0174 }
            goto L_0x0019
        L_0x011b:
            java.lang.String r5 = "size"
            boolean r5 = r5.equals(r14)     // Catch:{ NumberFormatException -> 0x0174 }
            if (r5 == 0) goto L_0x012b
            float r5 = oOOO0O0O.o0oOo0o0.OooO0OO.HISPj7KHQ7(r15)     // Catch:{ NumberFormatException -> 0x0174 }
            r0.OooO00o = r5     // Catch:{ NumberFormatException -> 0x0174 }
            goto L_0x0019
        L_0x012b:
            java.lang.String r5 = "vertical"
            boolean r5 = r5.equals(r14)     // Catch:{ NumberFormatException -> 0x0174 }
            if (r5 == 0) goto L_0x0156
            java.lang.String r5 = "lr"
            boolean r5 = r15.equals(r5)
            if (r5 != 0) goto L_0x0151
            java.lang.String r5 = "rl"
            boolean r5 = r15.equals(r5)
            if (r5 != 0) goto L_0x014f
            java.lang.String r5 = "Invalid 'vertical' value: "
            java.lang.String r5 = r5.concat(r15)     // Catch:{ NumberFormatException -> 0x0174 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r12, r5)     // Catch:{ NumberFormatException -> 0x0174 }
            r5 = r16
            goto L_0x0152
        L_0x014f:
            r5 = r11
            goto L_0x0152
        L_0x0151:
            r5 = r10
        L_0x0152:
            r0.OooO0O0 = r5     // Catch:{ NumberFormatException -> 0x0174 }
            goto L_0x0019
        L_0x0156:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0174 }
            r5.<init>()     // Catch:{ NumberFormatException -> 0x0174 }
            java.lang.String r6 = "Unknown cue setting "
            r5.append(r6)     // Catch:{ NumberFormatException -> 0x0174 }
            r5.append(r14)     // Catch:{ NumberFormatException -> 0x0174 }
            java.lang.String r6 = ":"
            r5.append(r6)     // Catch:{ NumberFormatException -> 0x0174 }
            r5.append(r15)     // Catch:{ NumberFormatException -> 0x0174 }
            java.lang.String r5 = r5.toString()     // Catch:{ NumberFormatException -> 0x0174 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r12, r5)     // Catch:{ NumberFormatException -> 0x0174 }
            goto L_0x0019
        L_0x0174:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Skipping bad cue setting: "
            r5.<init>(r6)
            java.lang.String r6 = r13.group()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r12, r5)
            goto L_0x0019
        L_0x018b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo0o0.C4835OooO00o.BsUTWEAMAI(java.lang.String, oOOO0O0O.o0o0Oo.SJowARcXwM):void");
    }

    public static C4832BsUTWEAMAI DxDJysLV5r(String str, Matcher matcher, C4643OooOoo0 oooOoo0, ArrayList arrayList) {
        SJowARcXwM sJowARcXwM = new SJowARcXwM();
        try {
            String group = matcher.group(1);
            group.getClass();
            sJowARcXwM.HISPj7KHQ7 = OooO0OO.Wja3o2vx62(group);
            String group2 = matcher.group(2);
            group2.getClass();
            sJowARcXwM.Wja3o2vx62 = OooO0OO.Wja3o2vx62(group2);
            String group3 = matcher.group(3);
            group3.getClass();
            BsUTWEAMAI(group3, sJowARcXwM);
            StringBuilder sb = new StringBuilder();
            String OooO0OO = oooOoo0.OooO0OO();
            while (!TextUtils.isEmpty(OooO0OO)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(OooO0OO.trim());
                OooO0OO = oooOoo0.OooO0OO();
            }
            sJowARcXwM.eyd3OXAZgV = R7N8DF4OVS(str, sb.toString(), arrayList);
            return new C4832BsUTWEAMAI(sJowARcXwM.Wja3o2vx62().HISPj7KHQ7(), sJowARcXwM.HISPj7KHQ7, sJowARcXwM.Wja3o2vx62);
        } catch (NumberFormatException unused) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(java.lang.String r18, oOOO0O0O.o0oOo0o0.C4840SJowARcXwM r19, java.util.List r20, android.text.SpannableStringBuilder r21, java.util.List r22) {
        /*
            r0 = r18
            r1 = r19
            r2 = r21
            r3 = r22
            int r5 = r1.Wja3o2vx62
            int r6 = r21.length()
            java.lang.String r7 = r1.HISPj7KHQ7
            r7.getClass()
            r9 = -1
            r11 = 1
            r12 = 33
            int r13 = r7.hashCode()
            switch(r13) {
                case 0: goto L_0x006e;
                case 98: goto L_0x0063;
                case 99: goto L_0x0058;
                case 105: goto L_0x004d;
                case 117: goto L_0x0042;
                case 118: goto L_0x0037;
                case 3314158: goto L_0x002c;
                case 3511770: goto L_0x0021;
                default: goto L_0x001e;
            }
        L_0x001e:
            r7 = r9
            goto L_0x0078
        L_0x0021:
            java.lang.String r13 = "ruby"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L_0x002a
            goto L_0x001e
        L_0x002a:
            r7 = 7
            goto L_0x0078
        L_0x002c:
            java.lang.String r13 = "lang"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L_0x0035
            goto L_0x001e
        L_0x0035:
            r7 = 6
            goto L_0x0078
        L_0x0037:
            java.lang.String r13 = "v"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L_0x0040
            goto L_0x001e
        L_0x0040:
            r7 = 5
            goto L_0x0078
        L_0x0042:
            java.lang.String r13 = "u"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L_0x004b
            goto L_0x001e
        L_0x004b:
            r7 = 4
            goto L_0x0078
        L_0x004d:
            java.lang.String r13 = "i"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L_0x0056
            goto L_0x001e
        L_0x0056:
            r7 = 3
            goto L_0x0078
        L_0x0058:
            java.lang.String r13 = "c"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L_0x0061
            goto L_0x001e
        L_0x0061:
            r7 = 2
            goto L_0x0078
        L_0x0063:
            java.lang.String r13 = "b"
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L_0x006c
            goto L_0x001e
        L_0x006c:
            r7 = r11
            goto L_0x0078
        L_0x006e:
            java.lang.String r13 = ""
            boolean r7 = r7.equals(r13)
            if (r7 != 0) goto L_0x0077
            goto L_0x001e
        L_0x0077:
            r7 = 0
        L_0x0078:
            switch(r7) {
                case 0: goto L_0x014a;
                case 1: goto L_0x0147;
                case 2: goto L_0x00ff;
                case 3: goto L_0x00fa;
                case 4: goto L_0x00f6;
                case 5: goto L_0x014a;
                case 6: goto L_0x014a;
                case 7: goto L_0x007c;
                default: goto L_0x007b;
            }
        L_0x007b:
            return
        L_0x007c:
            int r7 = eyd3OXAZgV(r3, r0, r1)
            java.util.ArrayList r13 = new java.util.ArrayList
            int r14 = r20.size()
            r13.<init>(r14)
            r14 = r20
            r13.addAll(r14)
            java.util.Comparator r14 = oOOO0O0O.o0oOo0o0.C4842cWbN6pumKk.BY_START_POSITION_ASC
            java.util.Collections.sort(r13, r14)
            int r14 = r1.Wja3o2vx62
            r15 = 0
            r16 = 0
        L_0x009a:
            int r10 = r13.size()
            if (r15 >= r10) goto L_0x014a
            java.lang.Object r10 = r13.get(r15)
            oOOO0O0O.o0oOo0o0.cWbN6pumKk r10 = (oOOO0O0O.o0oOo0o0.C4842cWbN6pumKk) r10
            oOOO0O0O.o0oOo0o0.SJowARcXwM r10 = r10.startTag
            java.lang.String r10 = r10.HISPj7KHQ7
            java.lang.String r4 = "rt"
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto L_0x00b5
            goto L_0x00f3
        L_0x00b5:
            java.lang.Object r4 = r13.get(r15)
            oOOO0O0O.o0oOo0o0.cWbN6pumKk r4 = (oOOO0O0O.o0oOo0o0.C4842cWbN6pumKk) r4
            oOOO0O0O.o0oOo0o0.SJowARcXwM r10 = r4.startTag
            int r10 = eyd3OXAZgV(r3, r0, r10)
            if (r10 == r9) goto L_0x00c6
            goto L_0x00cb
        L_0x00c6:
            if (r7 == r9) goto L_0x00ca
            r10 = r7
            goto L_0x00cb
        L_0x00ca:
            r10 = r11
        L_0x00cb:
            oOOO0O0O.o0oOo0o0.SJowARcXwM r9 = r4.startTag
            int r9 = r9.Wja3o2vx62
            int r9 = r9 - r16
            int r4 = r4.endPosition
            int r4 = r4 - r16
            java.lang.CharSequence r17 = r2.subSequence(r9, r4)
            r2.delete(r9, r4)
            oOOO0O0O.o0Oo0OO.eyd3OXAZgV r4 = new oOOO0O0O.o0Oo0OO.eyd3OXAZgV
            java.lang.String r8 = r17.toString()
            r4.<init>(r8, r10)
            r2.setSpan(r4, r14, r9, r12)
            int r4 = r17.length()
            int r16 = r4 + r16
            r14 = r9
        L_0x00f3:
            int r15 = r15 + r11
            r9 = -1
            goto L_0x009a
        L_0x00f6:
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO0(r2, r5, r6, r12)
            goto L_0x014a
        L_0x00fa:
            r4 = 2
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0(r4, r2, r5, r6, r12)
            goto L_0x014a
        L_0x00ff:
            java.util.Set r4 = r1.DxDJysLV5r
            java.util.Iterator r4 = r4.iterator()
        L_0x0105:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x014a
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.Map<java.lang.String, java.lang.Integer> r8 = DEFAULT_TEXT_COLORS
            boolean r9 = r8.containsKey(r7)
            if (r9 == 0) goto L_0x012c
            java.lang.Object r7 = r8.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            android.text.style.ForegroundColorSpan r8 = new android.text.style.ForegroundColorSpan
            r8.<init>(r7)
            r2.setSpan(r8, r5, r6, r12)
            goto L_0x0105
        L_0x012c:
            java.util.Map<java.lang.String, java.lang.Integer> r8 = DEFAULT_BACKGROUND_COLORS
            boolean r9 = r8.containsKey(r7)
            if (r9 == 0) goto L_0x0105
            java.lang.Object r7 = r8.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            android.text.style.BackgroundColorSpan r8 = new android.text.style.BackgroundColorSpan
            r8.<init>(r7)
            r2.setSpan(r8, r5, r6, r12)
            goto L_0x0105
        L_0x0147:
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0(r11, r2, r5, r6, r12)
        L_0x014a:
            java.util.ArrayList r0 = Wja3o2vx62(r3, r0, r1)
            r10 = 0
        L_0x014f:
            int r1 = r0.size()
            if (r10 >= r1) goto L_0x020f
            java.lang.Object r1 = r0.get(r10)
            oOOO0O0O.o0oOo0o0.OyIbF7L6XB r1 = (oOOO0O0O.o0oOo0o0.C4838OyIbF7L6XB) r1
            oOOO0O0O.o0oOo0o0.DxDJysLV5r r1 = r1.o0000OO
            if (r1 != 0) goto L_0x0164
            r4 = -1
            r7 = 2
            r8 = 3
            goto L_0x020c
        L_0x0164:
            int r3 = r1.OyIbF7L6XB()
            r4 = -1
            if (r3 == r4) goto L_0x0177
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            int r7 = r1.OyIbF7L6XB()
            r3.<init>(r7)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r2, r3, r5, r6)
        L_0x0177:
            boolean r3 = r1.OooO0OO()
            if (r3 == 0) goto L_0x0185
            android.text.style.StrikethroughSpan r3 = new android.text.style.StrikethroughSpan
            r3.<init>()
            r2.setSpan(r3, r5, r6, r12)
        L_0x0185:
            boolean r3 = r1.OooO0Oo()
            if (r3 == 0) goto L_0x018e
            oOOO0O0O.o000ooo0.OooOOO0.OooOOO0(r2, r5, r6, r12)
        L_0x018e:
            boolean r3 = r1.OooO0O0()
            if (r3 == 0) goto L_0x01a0
            android.text.style.ForegroundColorSpan r3 = new android.text.style.ForegroundColorSpan
            int r7 = r1.eyd3OXAZgV()
            r3.<init>(r7)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r2, r3, r5, r6)
        L_0x01a0:
            boolean r3 = r1.OooO00o()
            if (r3 == 0) goto L_0x01b2
            android.text.style.BackgroundColorSpan r3 = new android.text.style.BackgroundColorSpan
            int r7 = r1.HISPj7KHQ7()
            r3.<init>(r7)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r2, r3, r5, r6)
        L_0x01b2:
            java.lang.String r3 = r1.DxDJysLV5r()
            if (r3 == 0) goto L_0x01c4
            android.text.style.TypefaceSpan r3 = new android.text.style.TypefaceSpan
            java.lang.String r7 = r1.DxDJysLV5r()
            r3.<init>(r7)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r2, r3, r5, r6)
        L_0x01c4:
            int r3 = r1.R7N8DF4OVS()
            if (r3 == r11) goto L_0x01ef
            r7 = 2
            if (r3 == r7) goto L_0x01e1
            r8 = 3
            if (r3 == r8) goto L_0x01d1
            goto L_0x01fe
        L_0x01d1:
            android.text.style.RelativeSizeSpan r3 = new android.text.style.RelativeSizeSpan
            float r9 = r1.BsUTWEAMAI()
            r13 = 1120403456(0x42c80000, float:100.0)
            float r9 = r9 / r13
            r3.<init>(r9)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r2, r3, r5, r6)
            goto L_0x01fe
        L_0x01e1:
            r8 = 3
            android.text.style.RelativeSizeSpan r3 = new android.text.style.RelativeSizeSpan
            float r9 = r1.BsUTWEAMAI()
            r3.<init>(r9)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r2, r3, r5, r6)
            goto L_0x01fe
        L_0x01ef:
            r7 = 2
            r8 = 3
            android.text.style.AbsoluteSizeSpan r3 = new android.text.style.AbsoluteSizeSpan
            float r9 = r1.BsUTWEAMAI()
            int r9 = (int) r9
            r3.<init>(r9, r11)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r2, r3, r5, r6)
        L_0x01fe:
            boolean r1 = r1.Wja3o2vx62()
            if (r1 == 0) goto L_0x020c
            oOOO0O0O.o0Oo0OO.HISPj7KHQ7 r1 = new oOOO0O0O.o0Oo0OO.HISPj7KHQ7
            r1.<init>()
            r2.setSpan(r1, r5, r6, r12)
        L_0x020c:
            int r10 = r10 + r11
            goto L_0x014f
        L_0x020f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo0o0.C4835OooO00o.HISPj7KHQ7(java.lang.String, oOOO0O0O.o0oOo0o0.SJowARcXwM, java.util.List, android.text.SpannableStringBuilder, java.util.List):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.text.SpannedString R7N8DF4OVS(java.lang.String r16, java.lang.String r17, java.util.List r18) {
        /*
            r0 = r16
            r1 = r17
            r2 = r18
            r4 = -1
            r5 = 2
            r6 = 1
            android.text.SpannableStringBuilder r7 = new android.text.SpannableStringBuilder
            r7.<init>()
            java.util.ArrayDeque r8 = new java.util.ArrayDeque
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r11 = 0
        L_0x0019:
            int r12 = r17.length()
            java.lang.String r13 = ""
            if (r11 >= r12) goto L_0x0214
            char r12 = r1.charAt(r11)
            java.lang.String r14 = " "
            r15 = 62
            r3 = 60
            r10 = 38
            if (r12 == r10) goto L_0x0181
            if (r12 == r3) goto L_0x0039
            r7.append(r12)
            int r11 = r11 + r6
        L_0x0035:
            r3 = r6
            r6 = r4
            goto L_0x020f
        L_0x0039:
            int r3 = r11 + 1
            int r10 = r17.length()
            if (r3 < r10) goto L_0x0043
            r11 = r3
            goto L_0x0035
        L_0x0043:
            char r10 = r1.charAt(r3)
            r12 = 47
            if (r10 != r12) goto L_0x004d
            r10 = r6
            goto L_0x004e
        L_0x004d:
            r10 = 0
        L_0x004e:
            int r3 = r1.indexOf(r15, r3)
            if (r3 != r4) goto L_0x0059
            int r3 = r17.length()
            goto L_0x005a
        L_0x0059:
            int r3 = r3 + r6
        L_0x005a:
            int r15 = r3 + -2
            char r4 = r1.charAt(r15)
            if (r4 != r12) goto L_0x0064
            r4 = r6
            goto L_0x0065
        L_0x0064:
            r4 = 0
        L_0x0065:
            if (r10 == 0) goto L_0x0069
            r12 = r5
            goto L_0x006a
        L_0x0069:
            r12 = r6
        L_0x006a:
            int r11 = r11 + r12
            if (r4 == 0) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            int r15 = r3 + -1
        L_0x0070:
            java.lang.String r11 = r1.substring(r11, r15)
            java.lang.String r12 = r11.trim()
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L_0x0080
            goto L_0x00fe
        L_0x0080:
            java.lang.String r12 = r11.trim()
            boolean r15 = r12.isEmpty()
            r15 = r15 ^ r6
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO00o(r15)
            int r15 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.lang.String r15 = "[ \\.]"
            java.lang.String[] r12 = r12.split(r15, r5)
            r15 = 0
            r12 = r12[r15]
            r12.getClass()
            int r15 = r12.hashCode()
            switch(r15) {
                case 98: goto L_0x00f1;
                case 99: goto L_0x00e6;
                case 105: goto L_0x00db;
                case 117: goto L_0x00d0;
                case 118: goto L_0x00c5;
                case 3650: goto L_0x00ba;
                case 3314158: goto L_0x00af;
                case 3511770: goto L_0x00a4;
                default: goto L_0x00a1;
            }
        L_0x00a1:
            r15 = -1
            goto L_0x00fb
        L_0x00a4:
            java.lang.String r15 = "ruby"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00ad
            goto L_0x00a1
        L_0x00ad:
            r15 = 7
            goto L_0x00fb
        L_0x00af:
            java.lang.String r15 = "lang"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00b8
            goto L_0x00a1
        L_0x00b8:
            r15 = 6
            goto L_0x00fb
        L_0x00ba:
            java.lang.String r15 = "rt"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00c3
            goto L_0x00a1
        L_0x00c3:
            r15 = 5
            goto L_0x00fb
        L_0x00c5:
            java.lang.String r15 = "v"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00ce
            goto L_0x00a1
        L_0x00ce:
            r15 = 4
            goto L_0x00fb
        L_0x00d0:
            java.lang.String r15 = "u"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00d9
            goto L_0x00a1
        L_0x00d9:
            r15 = 3
            goto L_0x00fb
        L_0x00db:
            java.lang.String r15 = "i"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00e4
            goto L_0x00a1
        L_0x00e4:
            r15 = r5
            goto L_0x00fb
        L_0x00e6:
            java.lang.String r15 = "c"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00ef
            goto L_0x00a1
        L_0x00ef:
            r15 = r6
            goto L_0x00fb
        L_0x00f1:
            java.lang.String r15 = "b"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00fa
            goto L_0x00a1
        L_0x00fa:
            r15 = 0
        L_0x00fb:
            switch(r15) {
                case 0: goto L_0x0102;
                case 1: goto L_0x0102;
                case 2: goto L_0x0102;
                case 3: goto L_0x0102;
                case 4: goto L_0x0102;
                case 5: goto L_0x0102;
                case 6: goto L_0x0102;
                case 7: goto L_0x0102;
                default: goto L_0x00fe;
            }
        L_0x00fe:
            r11 = r3
            r4 = -1
            goto L_0x0019
        L_0x0102:
            if (r10 == 0) goto L_0x0134
        L_0x0104:
            boolean r4 = r8.isEmpty()
            if (r4 == 0) goto L_0x010c
            goto L_0x017c
        L_0x010c:
            java.lang.Object r4 = r8.pop()
            oOOO0O0O.o0oOo0o0.SJowARcXwM r4 = (oOOO0O0O.o0oOo0o0.C4840SJowARcXwM) r4
            HISPj7KHQ7(r0, r4, r9, r7, r2)
            boolean r10 = r8.isEmpty()
            if (r10 != 0) goto L_0x0128
            oOOO0O0O.o0oOo0o0.cWbN6pumKk r10 = new oOOO0O0O.o0oOo0o0.cWbN6pumKk
            int r11 = r7.length()
            r10.<init>(r4, r11)
            r9.add(r10)
            goto L_0x012b
        L_0x0128:
            r9.clear()
        L_0x012b:
            java.lang.String r4 = r4.HISPj7KHQ7
            boolean r4 = r4.equals(r12)
            if (r4 == 0) goto L_0x0104
            goto L_0x017c
        L_0x0134:
            if (r4 != 0) goto L_0x017c
            int r4 = r7.length()
            java.lang.String r10 = r11.trim()
            boolean r11 = r10.isEmpty()
            r11 = r11 ^ r6
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO00o(r11)
            int r11 = r10.indexOf(r14)
            r12 = -1
            if (r11 != r12) goto L_0x014f
            r14 = 0
            goto L_0x015c
        L_0x014f:
            java.lang.String r13 = r10.substring(r11)
            java.lang.String r13 = r13.trim()
            r14 = 0
            java.lang.String r10 = r10.substring(r14, r11)
        L_0x015c:
            java.lang.String r11 = "\\."
            java.lang.String[] r10 = r10.split(r11, r12)
            r11 = r10[r14]
            java.util.HashSet r12 = new java.util.HashSet
            r12.<init>()
            r14 = r6
        L_0x016a:
            int r15 = r10.length
            if (r14 >= r15) goto L_0x0174
            r15 = r10[r14]
            r12.add(r15)
            int r14 = r14 + r6
            goto L_0x016a
        L_0x0174:
            oOOO0O0O.o0oOo0o0.SJowARcXwM r10 = new oOOO0O0O.o0oOo0o0.SJowARcXwM
            r10.<init>(r11, r4, r13, r12)
            r8.push(r10)
        L_0x017c:
            r11 = r3
            r3 = r6
            r6 = -1
            goto L_0x020f
        L_0x0181:
            int r11 = r11 + r6
            r4 = 59
            int r4 = r1.indexOf(r4, r11)
            r13 = 32
            int r5 = r1.indexOf(r13, r11)
            r6 = -1
            if (r4 != r6) goto L_0x0193
            r4 = r5
            goto L_0x019a
        L_0x0193:
            if (r5 != r6) goto L_0x0196
            goto L_0x019a
        L_0x0196:
            int r4 = java.lang.Math.min(r4, r5)
        L_0x019a:
            if (r4 == r6) goto L_0x020b
            java.lang.String r11 = r1.substring(r11, r4)
            r11.getClass()
            int r12 = r11.hashCode()
            switch(r12) {
                case 3309: goto L_0x01cd;
                case 3464: goto L_0x01c2;
                case 96708: goto L_0x01b7;
                case 3374865: goto L_0x01ac;
                default: goto L_0x01aa;
            }
        L_0x01aa:
            r12 = r6
            goto L_0x01d7
        L_0x01ac:
            java.lang.String r12 = "nbsp"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L_0x01b5
            goto L_0x01aa
        L_0x01b5:
            r12 = 3
            goto L_0x01d7
        L_0x01b7:
            java.lang.String r12 = "amp"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L_0x01c0
            goto L_0x01aa
        L_0x01c0:
            r12 = 2
            goto L_0x01d7
        L_0x01c2:
            java.lang.String r12 = "lt"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L_0x01cb
            goto L_0x01aa
        L_0x01cb:
            r12 = 1
            goto L_0x01d7
        L_0x01cd:
            java.lang.String r12 = "gt"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L_0x01d6
            goto L_0x01aa
        L_0x01d6:
            r12 = 0
        L_0x01d7:
            switch(r12) {
                case 0: goto L_0x01ff;
                case 1: goto L_0x01fb;
                case 2: goto L_0x01f7;
                case 3: goto L_0x01f3;
                default: goto L_0x01da;
            }
        L_0x01da:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r10 = "ignoring unsupported entity: '&"
            r3.<init>(r10)
            r3.append(r11)
            java.lang.String r10 = ";'"
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            java.lang.String r10 = "WebvttCueParser"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r10, r3)
            goto L_0x0202
        L_0x01f3:
            r7.append(r13)
            goto L_0x0202
        L_0x01f7:
            r7.append(r10)
            goto L_0x0202
        L_0x01fb:
            r7.append(r3)
            goto L_0x0202
        L_0x01ff:
            r7.append(r15)
        L_0x0202:
            if (r4 != r5) goto L_0x0207
            r7.append(r14)
        L_0x0207:
            r3 = 1
            int r4 = r4 + r3
            r11 = r4
            goto L_0x020f
        L_0x020b:
            r3 = 1
            r7.append(r12)
        L_0x020f:
            r4 = r6
            r5 = 2
            r6 = r3
            goto L_0x0019
        L_0x0214:
            boolean r1 = r8.isEmpty()
            if (r1 != 0) goto L_0x0224
            java.lang.Object r1 = r8.pop()
            oOOO0O0O.o0oOo0o0.SJowARcXwM r1 = (oOOO0O0O.o0oOo0o0.C4840SJowARcXwM) r1
            HISPj7KHQ7(r0, r1, r9, r7, r2)
            goto L_0x0214
        L_0x0224:
            oOOO0O0O.o0oOo0o0.SJowARcXwM r1 = new oOOO0O0O.o0oOo0o0.SJowARcXwM
            java.util.Set r3 = java.util.Collections.emptySet()
            r4 = 0
            r1.<init>(r13, r4, r13, r3)
            java.util.List r3 = java.util.Collections.emptyList()
            HISPj7KHQ7(r0, r1, r3, r7, r2)
            android.text.SpannedString r0 = android.text.SpannedString.valueOf(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo0o0.C4835OooO00o.R7N8DF4OVS(java.lang.String, java.lang.String, java.util.List):android.text.SpannedString");
    }

    public static ArrayList Wja3o2vx62(List list, String str, C4840SJowARcXwM sJowARcXwM) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            C4833DxDJysLV5r dxDJysLV5r = (C4833DxDJysLV5r) list.get(i);
            int SJowARcXwM = dxDJysLV5r.SJowARcXwM(str, sJowARcXwM.HISPj7KHQ7, sJowARcXwM.DxDJysLV5r, sJowARcXwM.eyd3OXAZgV);
            if (SJowARcXwM > 0) {
                arrayList.add(new C4838OyIbF7L6XB(SJowARcXwM, dxDJysLV5r));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static void cWbN6pumKk(String str, SJowARcXwM sJowARcXwM) {
        int i = 2;
        int indexOf = str.indexOf(44);
        char c = 65535;
        if (indexOf != -1) {
            String substring = str.substring(indexOf + 1);
            substring.getClass();
            switch (substring.hashCode()) {
                case -1364013995:
                    if (substring.equals(TtmlNode.CENTER)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1074341483:
                    if (substring.equals("middle")) {
                        c = 1;
                        break;
                    }
                    break;
                case 100571:
                    if (substring.equals(TtmlNode.END)) {
                        c = 2;
                        break;
                    }
                    break;
                case 109757538:
                    if (substring.equals("start")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    i = 1;
                    break;
                case 2:
                    break;
                case 3:
                    i = 0;
                    break;
                default:
                    C4632OooOOOo.R7N8DF4OVS(TAG, "Invalid anchor value: ".concat(substring));
                    i = Integer.MIN_VALUE;
                    break;
            }
            sJowARcXwM.cWbN6pumKk = i;
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            sJowARcXwM.BsUTWEAMAI = OooO0OO.HISPj7KHQ7(str);
            sJowARcXwM.R7N8DF4OVS = 0;
            return;
        }
        sJowARcXwM.BsUTWEAMAI = (float) Integer.parseInt(str);
        sJowARcXwM.R7N8DF4OVS = 1;
    }

    public static int eyd3OXAZgV(List list, String str, C4840SJowARcXwM sJowARcXwM) {
        ArrayList Wja3o2vx62 = Wja3o2vx62(list, str, sJowARcXwM);
        for (int i = 0; i < Wja3o2vx62.size(); i++) {
            C4833DxDJysLV5r dxDJysLV5r = ((C4838OyIbF7L6XB) Wja3o2vx62.get(i)).o0000OO;
            if (dxDJysLV5r.cWbN6pumKk() != -1) {
                return dxDJysLV5r.cWbN6pumKk();
            }
        }
        return -1;
    }
}
