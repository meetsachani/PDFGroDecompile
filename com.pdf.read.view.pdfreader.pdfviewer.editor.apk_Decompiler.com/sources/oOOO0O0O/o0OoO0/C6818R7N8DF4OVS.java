package oOOO0O0O.o0ooo0;

import com.itextpdf.text.pdf.hyphenation.Hyphen;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.StringTokenizer;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.o0ooO0oo.C6797eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0ooo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6818R7N8DF4OVS {
    private static final int ATTRIBUTE_EQUAL = 13;
    private static final int ATTRIBUTE_KEY = 12;
    private static final int ATTRIBUTE_VALUE = 14;
    private static final int CDATA = 7;
    private static final int COMMENT = 8;
    private static final int ENTITY = 10;
    private static final int EXAMIN_TAG = 3;
    private static final int IN_CLOSETAG = 5;
    private static final int PI = 9;
    private static final int QUOTE = 11;
    private static final int SINGLE_TAG = 6;
    private static final int TAG_ENCOUNTERED = 2;
    private static final int TAG_EXAMINED = 4;
    private static final int TEXT = 1;
    private static final int UNKNOWN = 0;
    private String attributekey = null;
    private HashMap<String, String> attributes = null;
    private String attributevalue = null;
    private int character = 0;
    private int columns = 0;
    private final C6815BsUTWEAMAI comment;
    private final C6816DxDJysLV5r doc;
    private final StringBuffer entity = new StringBuffer();
    private boolean eol = false;
    private final boolean html;
    private int lines = 1;
    private int nested = 0;
    private C6820eyd3OXAZgV newLineHandler;
    private boolean nowhite = false;
    private int previousCharacter = -1;
    private int quoteCharacter = 34;
    private final Stack<Integer> stack;
    private int state;
    private String tag = null;
    private final StringBuffer text = new StringBuffer();

    public C6818R7N8DF4OVS(C6797eyd3OXAZgV eyd3oxazgv) {
        this.doc = eyd3oxazgv;
        this.html = false;
        this.newLineHandler = new C6668Wja3o2vx62(15);
        this.stack = new Stack<>();
        this.state = 0;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x01b0, code lost:
        r1 = '?';
        r7 = '<';
        r8 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x01b6, code lost:
        r9 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x02c2, code lost:
        r1 = '?';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x02c4, code lost:
        r7 = '<';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x0550, code lost:
        r7 = '<';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:331:0x05e6, code lost:
        r10 = r9;
        r9 = r7;
        r7 = -1;
        r17 = r8;
        r8 = r1;
        r1 = r17;
     */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x011f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void DxDJysLV5r(oOOO0O0O.o0ooO0oo.C6797eyd3OXAZgV r18, java.io.InputStream r19) {
        /*
            r0 = r19
            r1 = 4
            byte[] r2 = new byte[r1]
            int r3 = r0.read(r2)
            r4 = 0
            if (r3 != r1) goto L_0x05f0
            byte r3 = r2[r4]
            r5 = 255(0xff, float:3.57E-43)
            r3 = r3 & r5
            r6 = 1
            byte r7 = r2[r6]
            r7 = r7 & r5
            r8 = 63
            r9 = 60
            r10 = 3
            java.lang.String r11 = "UTF-8"
            r12 = 2
            java.lang.String r13 = "CP037"
            java.lang.String r14 = "UTF-16BE"
            r15 = 254(0xfe, float:3.56E-43)
            if (r3 != r15) goto L_0x0029
            if (r7 != r5) goto L_0x0029
            goto L_0x0091
        L_0x0029:
            java.lang.String r16 = "UTF-16LE"
            if (r3 != r5) goto L_0x0033
            if (r7 != r15) goto L_0x0033
        L_0x002f:
            r14 = r16
            goto L_0x0091
        L_0x0033:
            byte r15 = r2[r12]
            r15 = r15 & r5
            r12 = 239(0xef, float:3.35E-43)
            if (r3 != r12) goto L_0x0044
            r12 = 187(0xbb, float:2.62E-43)
            if (r7 != r12) goto L_0x0044
            r12 = 191(0xbf, float:2.68E-43)
            if (r15 != r12) goto L_0x0044
        L_0x0042:
            r14 = r11
            goto L_0x0091
        L_0x0044:
            byte r2 = r2[r10]
            r2 = r2 & r5
            java.lang.String r5 = "ISO-10646-UCS-4"
            if (r3 != 0) goto L_0x0053
            if (r7 != 0) goto L_0x0053
            if (r15 != 0) goto L_0x0053
            if (r2 != r9) goto L_0x0053
        L_0x0051:
            r14 = r5
            goto L_0x0091
        L_0x0053:
            if (r3 != r9) goto L_0x005c
            if (r7 != 0) goto L_0x005c
            if (r15 != 0) goto L_0x005c
            if (r2 != 0) goto L_0x005c
            goto L_0x0051
        L_0x005c:
            if (r3 != 0) goto L_0x0065
            if (r7 != 0) goto L_0x0065
            if (r15 != r9) goto L_0x0065
            if (r2 != 0) goto L_0x0065
            goto L_0x0051
        L_0x0065:
            if (r3 != 0) goto L_0x006e
            if (r7 != r9) goto L_0x006e
            if (r15 != 0) goto L_0x006e
            if (r2 != 0) goto L_0x006e
            goto L_0x0051
        L_0x006e:
            if (r3 != 0) goto L_0x0077
            if (r7 != r9) goto L_0x0077
            if (r15 != 0) goto L_0x0077
            if (r2 != r8) goto L_0x0077
            goto L_0x0091
        L_0x0077:
            if (r3 != r9) goto L_0x0080
            if (r7 != 0) goto L_0x0080
            if (r15 != r8) goto L_0x0080
            if (r2 != 0) goto L_0x0080
            goto L_0x002f
        L_0x0080:
            r5 = 76
            if (r3 != r5) goto L_0x0042
            r3 = 111(0x6f, float:1.56E-43)
            if (r7 != r3) goto L_0x0042
            r3 = 167(0xa7, float:2.34E-43)
            if (r15 != r3) goto L_0x0042
            r3 = 148(0x94, float:2.07E-43)
            if (r2 != r3) goto L_0x0042
            r14 = r13
        L_0x0091:
            boolean r2 = r14.equals(r11)
            r3 = 0
            r5 = 62
            r7 = -1
            if (r2 == 0) goto L_0x00b3
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
        L_0x00a0:
            int r11 = r19.read()
            if (r11 == r7) goto L_0x00ae
            if (r11 != r5) goto L_0x00a9
            goto L_0x00ae
        L_0x00a9:
            char r11 = (char) r11
            r2.append(r11)
            goto L_0x00a0
        L_0x00ae:
            java.lang.String r2 = r2.toString()
            goto L_0x00d9
        L_0x00b3:
            boolean r2 = r14.equals(r13)
            if (r2 == 0) goto L_0x00d8
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
        L_0x00be:
            int r11 = r19.read()
            if (r11 == r7) goto L_0x00cd
            r12 = 110(0x6e, float:1.54E-43)
            if (r11 != r12) goto L_0x00c9
            goto L_0x00cd
        L_0x00c9:
            r2.write(r11)
            goto L_0x00be
        L_0x00cd:
            java.lang.String r11 = new java.lang.String
            byte[] r2 = r2.toByteArray()
            r11.<init>(r2, r13)
            r2 = r11
            goto L_0x00d9
        L_0x00d8:
            r2 = r3
        L_0x00d9:
            r11 = 39
            r12 = 34
            if (r2 == 0) goto L_0x0120
            java.lang.String r13 = "encoding"
            int r13 = r2.indexOf(r13)
            if (r13 >= 0) goto L_0x00e9
        L_0x00e7:
            r2 = r3
            goto L_0x011d
        L_0x00e9:
            int r15 = r2.indexOf(r12, r13)
            int r13 = r2.indexOf(r11, r13)
            if (r15 != r13) goto L_0x00f4
            goto L_0x00e7
        L_0x00f4:
            if (r15 >= 0) goto L_0x00f8
            if (r13 > 0) goto L_0x00fc
        L_0x00f8:
            if (r13 <= 0) goto L_0x0109
            if (r13 >= r15) goto L_0x0109
        L_0x00fc:
            int r13 = r13 + r6
            int r15 = r2.indexOf(r11, r13)
            if (r15 >= 0) goto L_0x0104
            goto L_0x00e7
        L_0x0104:
            java.lang.String r2 = r2.substring(r13, r15)
            goto L_0x011d
        L_0x0109:
            if (r13 >= 0) goto L_0x010d
            if (r15 > 0) goto L_0x0111
        L_0x010d:
            if (r15 <= 0) goto L_0x00e7
            if (r15 >= r13) goto L_0x00e7
        L_0x0111:
            int r15 = r15 + r6
            int r13 = r2.indexOf(r12, r15)
            if (r13 >= 0) goto L_0x0119
            goto L_0x00e7
        L_0x0119:
            java.lang.String r2 = r2.substring(r15, r13)
        L_0x011d:
            if (r2 == 0) goto L_0x0120
            r14 = r2
        L_0x0120:
            java.io.InputStreamReader r2 = new java.io.InputStreamReader
            java.lang.String r13 = oOOO0O0O.o0ooo0.C6819Wja3o2vx62.HISPj7KHQ7(r14)
            r2.<init>(r0, r13)
            oOOO0O0O.o0ooo0.R7N8DF4OVS r0 = new oOOO0O0O.o0ooo0.R7N8DF4OVS
            r13 = r18
            r0.<init>(r13)
            java.io.BufferedReader r13 = new java.io.BufferedReader
            r13.<init>(r2)
            oOOO0O0O.o0ooo0.DxDJysLV5r r2 = r0.doc
            r2.getClass()
        L_0x013a:
            int r2 = r0.previousCharacter
            if (r2 != r7) goto L_0x0145
            int r2 = r13.read()
            r0.character = r2
            goto L_0x0149
        L_0x0145:
            r0.character = r2
            r0.previousCharacter = r7
        L_0x0149:
            int r2 = r0.character
            if (r2 != r7) goto L_0x016d
            boolean r1 = r0.html
            if (r1 == 0) goto L_0x0161
            if (r1 == 0) goto L_0x015a
            int r1 = r0.state
            if (r1 != r6) goto L_0x015a
            r0.Wja3o2vx62()
        L_0x015a:
            oOOO0O0O.o0ooo0.DxDJysLV5r r0 = r0.doc
            r0.getClass()
            goto L_0x045a
        L_0x0161:
            java.lang.String r1 = "missing.end.tag"
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r1, r2)
            r0.cWbN6pumKk(r1)
            throw r3
        L_0x016d:
            r14 = 10
            if (r2 != r14) goto L_0x0178
            boolean r15 = r0.eol
            if (r15 == 0) goto L_0x0178
            r0.eol = r4
            goto L_0x013a
        L_0x0178:
            boolean r15 = r0.eol
            r7 = 13
            if (r15 == 0) goto L_0x0181
            r0.eol = r4
            goto L_0x019e
        L_0x0181:
            if (r2 != r14) goto L_0x018b
            int r2 = r0.lines
            int r2 = r2 + r6
            r0.lines = r2
            r0.columns = r4
            goto L_0x019e
        L_0x018b:
            if (r2 != r7) goto L_0x0199
            r0.eol = r6
            r0.character = r14
            int r2 = r0.lines
            int r2 = r2 + r6
            r0.lines = r2
            r0.columns = r4
            goto L_0x019e
        L_0x0199:
            int r2 = r0.columns
            int r2 = r2 + r6
            r0.columns = r2
        L_0x019e:
            int r2 = r0.state
            r10 = 12
            r8 = 14
            r15 = 61
            java.lang.String r9 = "error.in.attribute.processing"
            r14 = 6
            r1 = 47
            r7 = 32
            switch(r2) {
                case 0: goto L_0x05ce;
                case 1: goto L_0x0554;
                case 2: goto L_0x052c;
                case 3: goto L_0x04a1;
                case 4: goto L_0x0474;
                case 5: goto L_0x0448;
                case 6: goto L_0x0412;
                case 7: goto L_0x03e0;
                case 8: goto L_0x03ae;
                case 9: goto L_0x039e;
                case 10: goto L_0x031b;
                case 11: goto L_0x028f;
                case 12: goto L_0x0251;
                case 13: goto L_0x0200;
                case 14: goto L_0x01b9;
                default: goto L_0x01b0;
            }
        L_0x01b0:
            r1 = 63
            r2 = 2
            r7 = 60
            r8 = 4
        L_0x01b6:
            r9 = 3
            goto L_0x05e6
        L_0x01b9:
            int r1 = r0.character
            r2 = 11
            if (r1 == r12) goto L_0x01fb
            if (r1 != r11) goto L_0x01c2
            goto L_0x01fb
        L_0x01c2:
            char r1 = (char) r1
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto L_0x01ca
            goto L_0x01b0
        L_0x01ca:
            boolean r1 = r0.html
            if (r1 == 0) goto L_0x01e2
            int r8 = r0.character
            if (r8 != r5) goto L_0x01e2
            r0.Wja3o2vx62()
            r0.BsUTWEAMAI(r6)
            r0.eyd3OXAZgV()
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x01e2:
            if (r1 == 0) goto L_0x01f1
            java.lang.StringBuffer r1 = r0.text
            int r8 = r0.character
            char r8 = (char) r8
            r1.append(r8)
            r0.quoteCharacter = r7
            r0.state = r2
            goto L_0x01b0
        L_0x01f1:
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r9, r1)
            r0.cWbN6pumKk(r1)
            throw r3
        L_0x01fb:
            r0.quoteCharacter = r1
            r0.state = r2
            goto L_0x01b0
        L_0x0200:
            int r2 = r0.character
            if (r2 != r15) goto L_0x0207
            r0.state = r8
            goto L_0x01b0
        L_0x0207:
            char r2 = (char) r2
            boolean r2 = java.lang.Character.isWhitespace(r2)
            if (r2 == 0) goto L_0x020f
            goto L_0x01b0
        L_0x020f:
            boolean r2 = r0.html
            if (r2 == 0) goto L_0x0229
            int r7 = r0.character
            if (r7 != r5) goto L_0x0229
            java.lang.StringBuffer r1 = r0.text
            r1.setLength(r4)
            r0.BsUTWEAMAI(r6)
            r0.eyd3OXAZgV()
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x0229:
            if (r2 == 0) goto L_0x0236
            int r7 = r0.character
            if (r7 != r1) goto L_0x0236
            r0.Wja3o2vx62()
            r0.state = r14
            goto L_0x01b0
        L_0x0236:
            if (r2 == 0) goto L_0x0247
            r0.Wja3o2vx62()
            java.lang.StringBuffer r1 = r0.text
            int r2 = r0.character
            char r2 = (char) r2
            r1.append(r2)
            r0.state = r10
            goto L_0x01b0
        L_0x0247:
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r9, r1)
            r0.cWbN6pumKk(r1)
            throw r3
        L_0x0251:
            int r1 = r0.character
            char r1 = (char) r1
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto L_0x0263
            r0.Wja3o2vx62()
            r1 = 13
            r0.state = r1
            goto L_0x01b0
        L_0x0263:
            int r1 = r0.character
            if (r1 != r15) goto L_0x026e
            r0.Wja3o2vx62()
            r0.state = r8
            goto L_0x01b0
        L_0x026e:
            boolean r2 = r0.html
            if (r2 == 0) goto L_0x0287
            if (r1 != r5) goto L_0x0287
            java.lang.StringBuffer r1 = r0.text
            r1.setLength(r4)
            r0.BsUTWEAMAI(r6)
            r0.eyd3OXAZgV()
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x0287:
            java.lang.StringBuffer r2 = r0.text
            char r1 = (char) r1
            r2.append(r1)
            goto L_0x01b0
        L_0x028f:
            boolean r1 = r0.html
            if (r1 == 0) goto L_0x02ac
            int r2 = r0.quoteCharacter
            if (r2 != r7) goto L_0x02ac
            int r2 = r0.character
            if (r2 != r5) goto L_0x02ac
            r0.Wja3o2vx62()
            r0.BsUTWEAMAI(r6)
            r0.eyd3OXAZgV()
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x02ac:
            if (r1 == 0) goto L_0x02c9
            int r1 = r0.quoteCharacter
            if (r1 != r7) goto L_0x02c9
            int r1 = r0.character
            char r1 = (char) r1
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto L_0x02c9
            r0.Wja3o2vx62()
            r1 = 4
            r0.state = r1
        L_0x02c1:
            r8 = r1
        L_0x02c2:
            r1 = 63
        L_0x02c4:
            r2 = 2
            r7 = 60
            goto L_0x01b6
        L_0x02c9:
            boolean r1 = r0.html
            if (r1 == 0) goto L_0x02db
            int r1 = r0.quoteCharacter
            if (r1 != r7) goto L_0x02db
            java.lang.StringBuffer r1 = r0.text
            int r2 = r0.character
            char r2 = (char) r2
            r1.append(r2)
            goto L_0x01b0
        L_0x02db:
            int r1 = r0.character
            int r2 = r0.quoteCharacter
            if (r1 != r2) goto L_0x02e8
            r0.Wja3o2vx62()
            r1 = 4
            r0.state = r1
            goto L_0x02c1
        L_0x02e8:
            java.lang.String r2 = " \r\n\t"
            int r1 = r2.indexOf(r1)
            if (r1 < 0) goto L_0x02f7
            java.lang.StringBuffer r1 = r0.text
            r1.append(r7)
            goto L_0x01b0
        L_0x02f7:
            int r1 = r0.character
            r2 = 38
            if (r1 != r2) goto L_0x0313
            int r1 = r0.state
            java.util.Stack<java.lang.Integer> r2 = r0.stack
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.push(r1)
            r1 = 10
            r0.state = r1
            java.lang.StringBuffer r1 = r0.entity
            r1.setLength(r4)
            goto L_0x01b0
        L_0x0313:
            java.lang.StringBuffer r2 = r0.text
            char r1 = (char) r1
            r2.append(r1)
            goto L_0x01b0
        L_0x031b:
            int r1 = r0.character
            r2 = 59
            if (r1 != r2) goto L_0x034e
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            java.lang.StringBuffer r1 = r0.entity
            java.lang.String r1 = r1.toString()
            java.lang.StringBuffer r7 = r0.entity
            r7.setLength(r4)
            char r7 = oOOO0O0O.o0ooo0.C6817HISPj7KHQ7.HISPj7KHQ7(r1)
            if (r7 != 0) goto L_0x0347
            java.lang.StringBuffer r7 = r0.text
            r8 = 38
            r7.append(r8)
            r7.append(r1)
            r7.append(r2)
            goto L_0x01b0
        L_0x0347:
            java.lang.StringBuffer r1 = r0.text
            r1.append(r7)
            goto L_0x01b0
        L_0x034e:
            r2 = 35
            if (r1 == r2) goto L_0x036a
            r2 = 48
            if (r1 < r2) goto L_0x035a
            r2 = 57
            if (r1 <= r2) goto L_0x036a
        L_0x035a:
            r2 = 97
            if (r1 < r2) goto L_0x0362
            r2 = 122(0x7a, float:1.71E-43)
            if (r1 <= r2) goto L_0x036a
        L_0x0362:
            r2 = 65
            if (r1 < r2) goto L_0x0373
            r2 = 90
            if (r1 > r2) goto L_0x0373
        L_0x036a:
            java.lang.StringBuffer r1 = r0.entity
            int r1 = r1.length()
            r2 = 7
            if (r1 < r2) goto L_0x0394
        L_0x0373:
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            int r1 = r0.character
            r0.previousCharacter = r1
            java.lang.StringBuffer r1 = r0.text
            r2 = 38
            r1.append(r2)
            java.lang.StringBuffer r2 = r0.entity
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.StringBuffer r1 = r0.entity
            r1.setLength(r4)
            goto L_0x01b0
        L_0x0394:
            java.lang.StringBuffer r1 = r0.entity
            int r2 = r0.character
            char r2 = (char) r2
            r1.append(r2)
            goto L_0x01b0
        L_0x039e:
            int r1 = r0.character
            if (r1 != r5) goto L_0x01b0
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            if (r1 != r6) goto L_0x01b0
            r0.state = r4
            goto L_0x01b0
        L_0x03ae:
            int r1 = r0.character
            if (r1 != r5) goto L_0x03d6
            java.lang.StringBuffer r1 = r0.text
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "--"
            boolean r1 = r1.endsWith(r2)
            if (r1 == 0) goto L_0x03d6
            java.lang.StringBuffer r1 = r0.text
            int r2 = r1.length()
            r7 = 2
            int r2 = r2 - r7
            r1.setLength(r2)
            r0.Wja3o2vx62()
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x03d6:
            java.lang.StringBuffer r1 = r0.text
            int r2 = r0.character
            char r2 = (char) r2
            r1.append(r2)
            goto L_0x01b0
        L_0x03e0:
            int r1 = r0.character
            if (r1 != r5) goto L_0x0408
            java.lang.StringBuffer r1 = r0.text
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "]]"
            boolean r1 = r1.endsWith(r2)
            if (r1 == 0) goto L_0x0408
            java.lang.StringBuffer r1 = r0.text
            int r2 = r1.length()
            r7 = 2
            int r2 = r2 - r7
            r1.setLength(r2)
            r0.Wja3o2vx62()
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x0408:
            java.lang.StringBuffer r1 = r0.text
            int r2 = r0.character
            char r2 = (char) r2
            r1.append(r2)
            goto L_0x01b0
        L_0x0412:
            int r1 = r0.character
            if (r1 != r5) goto L_0x0438
            r0.HISPj7KHQ7()
            r0.BsUTWEAMAI(r6)
            r0.BsUTWEAMAI(r4)
            r0.eyd3OXAZgV()
            boolean r1 = r0.html
            if (r1 != 0) goto L_0x0430
            int r1 = r0.nested
            if (r1 != 0) goto L_0x0430
            oOOO0O0O.o0ooo0.DxDJysLV5r r0 = r0.doc
            r0.getClass()
            goto L_0x045a
        L_0x0430:
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x0438:
            java.lang.String r1 = r0.tag
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "expected.gt.for.tag.lt.1.gt"
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r1)
            r0.cWbN6pumKk(r1)
            throw r3
        L_0x0448:
            int r1 = r0.character
            if (r1 != r5) goto L_0x0463
            r0.HISPj7KHQ7()
            r0.BsUTWEAMAI(r4)
            boolean r1 = r0.html
            if (r1 != 0) goto L_0x045b
            int r1 = r0.nested
            if (r1 != 0) goto L_0x045b
        L_0x045a:
            return
        L_0x045b:
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x0463:
            char r1 = (char) r1
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 != 0) goto L_0x01b0
            java.lang.StringBuffer r1 = r0.text
            int r2 = r0.character
            char r2 = (char) r2
            r1.append(r2)
            goto L_0x01b0
        L_0x0474:
            int r2 = r0.character
            if (r2 != r5) goto L_0x0486
            r0.BsUTWEAMAI(r6)
            r0.eyd3OXAZgV()
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x0486:
            if (r2 != r1) goto L_0x048c
            r0.state = r14
            goto L_0x01b0
        L_0x048c:
            char r1 = (char) r2
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto L_0x0495
            goto L_0x01b0
        L_0x0495:
            java.lang.StringBuffer r1 = r0.text
            int r2 = r0.character
            char r2 = (char) r2
            r1.append(r2)
            r0.state = r10
            goto L_0x01b0
        L_0x04a1:
            int r2 = r0.character
            if (r2 != r5) goto L_0x04b6
            r0.HISPj7KHQ7()
            r0.BsUTWEAMAI(r6)
            r0.eyd3OXAZgV()
            int r1 = r0.R7N8DF4OVS()
            r0.state = r1
            goto L_0x01b0
        L_0x04b6:
            if (r2 != r1) goto L_0x04bc
            r0.state = r14
            goto L_0x01b0
        L_0x04bc:
            r1 = 45
            if (r2 != r1) goto L_0x04d7
            java.lang.StringBuffer r1 = r0.text
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "!-"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x04d7
            r0.Wja3o2vx62()
            r1 = 8
            r0.state = r1
            goto L_0x01b0
        L_0x04d7:
            int r1 = r0.character
            r2 = 91
            if (r1 != r2) goto L_0x04f3
            java.lang.StringBuffer r1 = r0.text
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "![CDATA"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x04f3
            r0.Wja3o2vx62()
            r1 = 7
            r0.state = r1
            goto L_0x01b0
        L_0x04f3:
            int r1 = r0.character
            r2 = 69
            if (r1 != r2) goto L_0x0510
            java.lang.StringBuffer r1 = r0.text
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "!DOCTYP"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0510
            r0.Wja3o2vx62()
            r1 = 9
            r0.state = r1
            goto L_0x01b0
        L_0x0510:
            int r1 = r0.character
            char r1 = (char) r1
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto L_0x0521
            r0.HISPj7KHQ7()
            r8 = 4
            r0.state = r8
            goto L_0x02c2
        L_0x0521:
            r8 = 4
            java.lang.StringBuffer r1 = r0.text
            int r2 = r0.character
            char r2 = (char) r2
            r1.append(r2)
            goto L_0x02c2
        L_0x052c:
            r8 = 4
            r0.eyd3OXAZgV()
            int r2 = r0.character
            if (r2 != r1) goto L_0x0539
            r1 = 5
            r0.state = r1
            goto L_0x02c2
        L_0x0539:
            r1 = 63
            if (r2 != r1) goto L_0x0546
            r0.R7N8DF4OVS()
            r2 = 9
            r0.state = r2
            goto L_0x02c4
        L_0x0546:
            java.lang.StringBuffer r7 = r0.text
            char r2 = (char) r2
            r7.append(r2)
            r9 = 3
            r0.state = r9
        L_0x054f:
            r2 = 2
        L_0x0550:
            r7 = 60
            goto L_0x05e6
        L_0x0554:
            r1 = 63
            r8 = 4
            r9 = 3
            int r10 = r0.character
            r14 = 60
            if (r10 != r14) goto L_0x0570
            r0.Wja3o2vx62()
            int r2 = r0.state
            java.util.Stack<java.lang.Integer> r7 = r0.stack
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r7.push(r2)
            r2 = 2
            r0.state = r2
            goto L_0x0550
        L_0x0570:
            r14 = 38
            if (r10 != r14) goto L_0x0589
            java.util.Stack<java.lang.Integer> r7 = r0.stack
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r7.push(r2)
            java.lang.StringBuffer r2 = r0.entity
            r2.setLength(r4)
            r2 = 10
            r0.state = r2
            r0.nowhite = r6
            goto L_0x054f
        L_0x0589:
            if (r10 != r7) goto L_0x05a8
            boolean r2 = r0.html
            if (r2 == 0) goto L_0x059b
            boolean r2 = r0.nowhite
            if (r2 == 0) goto L_0x059b
            java.lang.StringBuffer r2 = r0.text
            r2.append(r7)
            r0.nowhite = r4
            goto L_0x054f
        L_0x059b:
            boolean r2 = r0.nowhite
            if (r2 == 0) goto L_0x05a5
            java.lang.StringBuffer r2 = r0.text
            char r7 = (char) r10
            r2.append(r7)
        L_0x05a5:
            r0.nowhite = r4
            goto L_0x054f
        L_0x05a8:
            char r2 = (char) r10
            boolean r2 = java.lang.Character.isWhitespace(r2)
            if (r2 == 0) goto L_0x05c3
            boolean r2 = r0.html
            if (r2 == 0) goto L_0x05b4
            goto L_0x054f
        L_0x05b4:
            boolean r2 = r0.nowhite
            if (r2 == 0) goto L_0x05c0
            java.lang.StringBuffer r2 = r0.text
            int r7 = r0.character
            char r7 = (char) r7
            r2.append(r7)
        L_0x05c0:
            r0.nowhite = r4
            goto L_0x054f
        L_0x05c3:
            java.lang.StringBuffer r2 = r0.text
            int r7 = r0.character
            char r7 = (char) r7
            r2.append(r7)
            r0.nowhite = r6
            goto L_0x054f
        L_0x05ce:
            r1 = 63
            r8 = 4
            r9 = 3
            int r2 = r0.character
            r7 = 60
            if (r2 != r7) goto L_0x05e5
            java.util.Stack<java.lang.Integer> r2 = r0.stack
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)
            r2.push(r10)
            r2 = 2
            r0.state = r2
            goto L_0x05e6
        L_0x05e5:
            r2 = 2
        L_0x05e6:
            r10 = r9
            r9 = r7
            r7 = -1
            r17 = r8
            r8 = r1
            r1 = r17
            goto L_0x013a
        L_0x05f0:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "insufficient.length"
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r1, r2)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo0.C6818R7N8DF4OVS.DxDJysLV5r(oOOO0O0O.o0ooO0oo.eyd3OXAZgV, java.io.InputStream):void");
    }

    public final void BsUTWEAMAI(boolean z) {
        if (z) {
            this.nested++;
            C6816DxDJysLV5r dxDJysLV5r = this.doc;
            String str = this.tag;
            HashMap<String, String> hashMap = this.attributes;
            C6797eyd3OXAZgV eyd3oxazgv = (C6797eyd3OXAZgV) dxDJysLV5r;
            eyd3oxazgv.getClass();
            boolean equals = str.equals("hyphen-char");
            StringBuffer stringBuffer = eyd3oxazgv.o0000OOO;
            if (equals) {
                String str2 = hashMap.get("value");
                if (str2 != null && str2.length() == 1) {
                    eyd3oxazgv.o0000Oo0 = str2.charAt(0);
                }
            } else if (str.equals("classes")) {
                eyd3oxazgv.o0000OO0 = 1;
            } else if (str.equals("patterns")) {
                eyd3oxazgv.o0000OO0 = 3;
            } else if (str.equals("exceptions")) {
                eyd3oxazgv.o0000OO0 = 2;
                eyd3oxazgv.o0000OOo = new ArrayList();
            } else if (str.equals("hyphen")) {
                if (stringBuffer.length() > 0) {
                    eyd3oxazgv.o0000OOo.add(stringBuffer.toString());
                }
                eyd3oxazgv.o0000OOo.add(new Hyphen(hashMap.get("pre"), hashMap.get("no"), hashMap.get("post")));
                eyd3oxazgv.o0000OO0 = 4;
            }
            stringBuffer.setLength(0);
            return;
        }
        if (this.newLineHandler.HISPj7KHQ7(this.tag)) {
            this.nowhite = false;
        }
        this.nested--;
        C6797eyd3OXAZgV eyd3oxazgv2 = (C6797eyd3OXAZgV) this.doc;
        StringBuffer stringBuffer2 = eyd3oxazgv2.o0000OOO;
        if (stringBuffer2.length() > 0) {
            String stringBuffer3 = stringBuffer2.toString();
            int i = eyd3oxazgv2.o0000OO0;
            if (i == 1) {
                eyd3oxazgv2.o0000OO.addClass(stringBuffer3);
            } else if (i == 2) {
                eyd3oxazgv2.o0000OOo.add(stringBuffer3);
                ArrayList DxDJysLV5r = eyd3oxazgv2.DxDJysLV5r(eyd3oxazgv2.o0000OOo);
                eyd3oxazgv2.o0000OOo = DxDJysLV5r;
                eyd3oxazgv2.o0000OO.addException(C6797eyd3OXAZgV.HISPj7KHQ7(DxDJysLV5r), (ArrayList) eyd3oxazgv2.o0000OOo.clone());
            } else if (i == 3) {
                eyd3oxazgv2.o0000OO.addPattern(C6797eyd3OXAZgV.eyd3OXAZgV(stringBuffer3), C6797eyd3OXAZgV.Wja3o2vx62(stringBuffer3));
            }
            if (eyd3oxazgv2.o0000OO0 != 4) {
                stringBuffer2.setLength(0);
            }
        }
        if (eyd3oxazgv2.o0000OO0 == 4) {
            eyd3oxazgv2.o0000OO0 = 2;
        } else {
            eyd3oxazgv2.o0000OO0 = 0;
        }
    }

    public final void HISPj7KHQ7() {
        if (this.tag == null) {
            this.tag = this.text.toString();
        }
        if (this.html) {
            this.tag = this.tag.toLowerCase();
        }
        this.text.setLength(0);
    }

    public final int R7N8DF4OVS() {
        if (!this.stack.empty()) {
            return this.stack.pop().intValue();
        }
        return 0;
    }

    public final void Wja3o2vx62() {
        int i = this.state;
        if (i != 1) {
            if (i != 14) {
                if (i != 7) {
                    if (i != 8) {
                        if (i != 11) {
                            if (i == 12) {
                                String stringBuffer = this.text.toString();
                                this.attributekey = stringBuffer;
                                if (this.html) {
                                    this.attributekey = stringBuffer.toLowerCase();
                                }
                            }
                        }
                    }
                    this.text.setLength(0);
                }
            }
            String stringBuffer2 = this.text.toString();
            this.attributevalue = stringBuffer2;
            this.attributes.put(this.attributekey, stringBuffer2);
            this.text.setLength(0);
        }
        if (this.text.length() > 0) {
            C6816DxDJysLV5r dxDJysLV5r = this.doc;
            String stringBuffer3 = this.text.toString();
            C6797eyd3OXAZgV eyd3oxazgv = (C6797eyd3OXAZgV) dxDJysLV5r;
            eyd3oxazgv.getClass();
            StringTokenizer stringTokenizer = new StringTokenizer(stringBuffer3);
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int i2 = eyd3oxazgv.o0000OO0;
                if (i2 == 1) {
                    eyd3oxazgv.o0000OO.addClass(nextToken);
                } else if (i2 == 2) {
                    eyd3oxazgv.o0000OOo.add(nextToken);
                    ArrayList DxDJysLV5r = eyd3oxazgv.DxDJysLV5r(eyd3oxazgv.o0000OOo);
                    eyd3oxazgv.o0000OOo = DxDJysLV5r;
                    eyd3oxazgv.o0000OO.addException(C6797eyd3OXAZgV.HISPj7KHQ7(DxDJysLV5r), (ArrayList) eyd3oxazgv.o0000OOo.clone());
                    eyd3oxazgv.o0000OOo.clear();
                } else if (i2 == 3) {
                    eyd3oxazgv.o0000OO.addPattern(C6797eyd3OXAZgV.eyd3OXAZgV(nextToken), C6797eyd3OXAZgV.Wja3o2vx62(nextToken));
                }
            }
        }
        this.text.setLength(0);
    }

    public final void cWbN6pumKk(String str) {
        throw new IOException(C6665HISPj7KHQ7.Wja3o2vx62("1.near.line.2.column.3", str, String.valueOf(this.lines), String.valueOf(this.columns)));
    }

    public final void eyd3OXAZgV() {
        this.tag = null;
        this.attributes = new HashMap<>();
    }
}
