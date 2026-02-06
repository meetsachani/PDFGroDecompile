package com.airbnb.lottie.parser.moshi;

import com.artifex.sonui.editor.R;
import java.io.EOFException;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okio.ByteString;

public final class Wja3o2vx62 extends HISPj7KHQ7 {
    private static final ByteString CLOSING_BLOCK_COMMENT = ByteString.encodeUtf8("*/");
    private static final ByteString DOUBLE_QUOTE_OR_SLASH = ByteString.encodeUtf8("\"\\");
    private static final ByteString LINEFEED_OR_CARRIAGE_RETURN = ByteString.encodeUtf8("\n\r");
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_BUFFERED_NAME = 15;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 18;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 16;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 17;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private static final ByteString SINGLE_QUOTE_OR_SLASH = ByteString.encodeUtf8("'\\");
    private static final ByteString UNQUOTED_STRING_TERMINALS = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    private final C8803OyIbF7L6XB buffer;
    private int peeked = 0;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private final C8770OooO0O0 source;

    public Wja3o2vx62(C8794OooOoOO oooOoOO) {
        this.o0000OO = new int[32];
        this.o0000OOO = new String[32];
        this.o0000OOo = new int[32];
        this.source = oooOoOO;
        this.buffer = oooOoOO.o0000OO;
        Oooo000(6);
    }

    public final void DxDJysLV5r() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 1) {
            Oooo000(3);
            this.peeked = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + OooOoOO() + " at path " + getPath());
    }

    public final void OooO0O0() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 2) {
            int i2 = this.o0000OO0;
            int i3 = i2 - 1;
            this.o0000OO0 = i3;
            this.o0000OOO[i3] = null;
            int[] iArr = this.o0000OOo;
            int i4 = i2 - 2;
            iArr[i4] = iArr[i4] + 1;
            this.peeked = 0;
            return;
        }
        throw new JsonDataException("Expected END_OBJECT but was " + OooOoOO() + " at path " + getPath());
    }

    public final boolean OooO0oo() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        return (i == 2 || i == 4 || i == 18) ? false : true;
    }

    public final boolean OooOOO() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 5) {
            this.peeked = 0;
            int[] iArr = this.o0000OOo;
            int i2 = this.o0000OO0 - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.peeked = 0;
            int[] iArr2 = this.o0000OOo;
            int i3 = this.o0000OO0 - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new JsonDataException("Expected a boolean but was " + OooOoOO() + " at path " + getPath());
        }
    }

    public final double OooOOOo() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 16) {
            this.peeked = 0;
            int[] iArr = this.o0000OOo;
            int i2 = this.o0000OO0 - 1;
            iArr[i2] = iArr[i2] + 1;
            return (double) this.peekedLong;
        }
        if (i == 17) {
            C8803OyIbF7L6XB oyIbF7L6XB = this.buffer;
            oyIbF7L6XB.getClass();
            this.peekedString = oyIbF7L6XB.OooOoOO((long) this.peekedNumberLength, eyd3OXAZgV.HISPj7KHQ7);
        } else if (i == 9) {
            this.peekedString = o000000(DOUBLE_QUOTE_OR_SLASH);
        } else if (i == 8) {
            this.peekedString = o000000(SINGLE_QUOTE_OR_SLASH);
        } else if (i == 10) {
            this.peekedString = o00000o0();
        } else if (i != 11) {
            throw new JsonDataException("Expected a double but was " + OooOoOO() + " at path " + getPath());
        }
        this.peeked = 11;
        try {
            double parseDouble = Double.parseDouble(this.peekedString);
            if (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + parseDouble + " at path " + getPath());
            }
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr2 = this.o0000OOo;
            int i3 = this.o0000OO0 - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.peekedString + " at path " + getPath());
        }
    }

    public final int OooOOoo() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 16) {
            long j = this.peekedLong;
            int i2 = (int) j;
            if (j == ((long) i2)) {
                this.peeked = 0;
                int[] iArr = this.o0000OOo;
                int i3 = this.o0000OO0 - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new JsonDataException("Expected an int but was " + this.peekedLong + " at path " + getPath());
        }
        if (i == 17) {
            C8803OyIbF7L6XB oyIbF7L6XB = this.buffer;
            oyIbF7L6XB.getClass();
            this.peekedString = oyIbF7L6XB.OooOoOO((long) this.peekedNumberLength, eyd3OXAZgV.HISPj7KHQ7);
        } else if (i == 9 || i == 8) {
            String o000000 = i == 9 ? o000000(DOUBLE_QUOTE_OR_SLASH) : o000000(SINGLE_QUOTE_OR_SLASH);
            this.peekedString = o000000;
            try {
                int parseInt = Integer.parseInt(o000000);
                this.peeked = 0;
                int[] iArr2 = this.o0000OOo;
                int i4 = this.o0000OO0 - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i != 11) {
            throw new JsonDataException("Expected an int but was " + OooOoOO() + " at path " + getPath());
        }
        this.peeked = 11;
        try {
            double parseDouble = Double.parseDouble(this.peekedString);
            int i5 = (int) parseDouble;
            if (((double) i5) == parseDouble) {
                this.peekedString = null;
                this.peeked = 0;
                int[] iArr3 = this.o0000OOo;
                int i6 = this.o0000OO0 - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new JsonDataException("Expected an int but was " + this.peekedString + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.peekedString + " at path " + getPath());
        }
    }

    public final String OooOo0o() {
        String str;
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 10) {
            str = o00000o0();
        } else if (i == 9) {
            str = o000000(DOUBLE_QUOTE_OR_SLASH);
        } else if (i == 8) {
            str = o000000(SINGLE_QUOTE_OR_SLASH);
        } else if (i == 11) {
            str = this.peekedString;
            this.peekedString = null;
        } else if (i == 16) {
            str = Long.toString(this.peekedLong);
        } else if (i == 17) {
            C8803OyIbF7L6XB oyIbF7L6XB = this.buffer;
            oyIbF7L6XB.getClass();
            str = oyIbF7L6XB.OooOoOO((long) this.peekedNumberLength, eyd3OXAZgV.HISPj7KHQ7);
        } else {
            throw new JsonDataException("Expected a string but was " + OooOoOO() + " at path " + getPath());
        }
        this.peeked = 0;
        int[] iArr = this.o0000OOo;
        int i2 = this.o0000OO0 - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public final JsonReader$Token OooOoOO() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        switch (i) {
            case 1:
                return JsonReader$Token.BEGIN_OBJECT;
            case 2:
                return JsonReader$Token.END_OBJECT;
            case 3:
                return JsonReader$Token.BEGIN_ARRAY;
            case 4:
                return JsonReader$Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader$Token.BOOLEAN;
            case 7:
                return JsonReader$Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader$Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader$Token.NAME;
            case 16:
            case 17:
                return JsonReader$Token.NUMBER;
            case 18:
                return JsonReader$Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final int Oooo00O(C3214HISPj7KHQ7 hISPj7KHQ7) {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i < 12 || i > 15) {
            return -1;
        }
        if (i == 15) {
            return o00ooo(this.peekedString, hISPj7KHQ7);
        }
        int OooOO0o = this.source.OooOO0o(hISPj7KHQ7.Wja3o2vx62);
        if (OooOO0o != -1) {
            this.peeked = 0;
            this.o0000OOO[this.o0000OO0 - 1] = hISPj7KHQ7.HISPj7KHQ7[OooOO0o];
            return OooOO0o;
        }
        String str = this.o0000OOO[this.o0000OO0 - 1];
        String o0Oo0oo = o0Oo0oo();
        int o00ooo = o00ooo(o0Oo0oo, hISPj7KHQ7);
        if (o00ooo == -1) {
            this.peeked = 15;
            this.peekedString = o0Oo0oo;
            this.o0000OOO[this.o0000OO0 - 1] = str;
        }
        return o00ooo;
    }

    public final void Oooo0o() {
        int i = 0;
        do {
            int i2 = this.peeked;
            if (i2 == 0) {
                i2 = OoooOoO();
            }
            if (i2 == 3) {
                Oooo000(1);
            } else if (i2 == 1) {
                Oooo000(3);
            } else {
                if (i2 == 4) {
                    i--;
                    if (i >= 0) {
                        this.o0000OO0--;
                    } else {
                        throw new JsonDataException("Expected a value but was " + OooOoOO() + " at path " + getPath());
                    }
                } else if (i2 == 2) {
                    i--;
                    if (i >= 0) {
                        this.o0000OO0--;
                    } else {
                        throw new JsonDataException("Expected a value but was " + OooOoOO() + " at path " + getPath());
                    }
                } else if (i2 == 14 || i2 == 10) {
                    long OooOOo0 = this.source.OooOOo0(UNQUOTED_STRING_TERMINALS);
                    C8803OyIbF7L6XB oyIbF7L6XB = this.buffer;
                    if (OooOOo0 == -1) {
                        OooOOo0 = oyIbF7L6XB.o000oOoO();
                    }
                    oyIbF7L6XB.skip(OooOOo0);
                } else if (i2 == 9 || i2 == 13) {
                    o0000O0(DOUBLE_QUOTE_OR_SLASH);
                } else if (i2 == 8 || i2 == 12) {
                    o0000O0(SINGLE_QUOTE_OR_SLASH);
                } else if (i2 == 17) {
                    this.buffer.skip((long) this.peekedNumberLength);
                } else if (i2 == 18) {
                    throw new JsonDataException("Expected a value but was " + OooOoOO() + " at path " + getPath());
                }
                this.peeked = 0;
            }
            i++;
            this.peeked = 0;
        } while (i != 0);
        int[] iArr = this.o0000OOo;
        int i3 = this.o0000OO0 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.o0000OOO[i3] = "null";
    }

    public final void Oooo0o0() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 14) {
            long OooOOo0 = this.source.OooOOo0(UNQUOTED_STRING_TERMINALS);
            C8803OyIbF7L6XB oyIbF7L6XB = this.buffer;
            if (OooOOo0 == -1) {
                OooOOo0 = oyIbF7L6XB.o000oOoO();
            }
            oyIbF7L6XB.skip(OooOOo0);
        } else if (i == 13) {
            o0000O0(DOUBLE_QUOTE_OR_SLASH);
        } else if (i == 12) {
            o0000O0(SINGLE_QUOTE_OR_SLASH);
        } else if (i != 15) {
            throw new JsonDataException("Expected a name but was " + OooOoOO() + " at path " + getPath());
        }
        this.peeked = 0;
        this.o0000OOO[this.o0000OO0 - 1] = "null";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:124:0x019c, code lost:
        if (o0OOO0o(r10) != false) goto L_0x0162;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x019e, code lost:
        r3 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x019f, code lost:
        if (r2 != r3) goto L_0x01c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x01a1, code lost:
        if (r4 == false) goto L_0x01ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x01a7, code lost:
        if (r8 != Long.MIN_VALUE) goto L_0x01ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x01a9, code lost:
        if (r5 == false) goto L_0x01ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x01ae, code lost:
        r3 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x01b2, code lost:
        if (r8 != 0) goto L_0x01b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x01b4, code lost:
        if (r5 != false) goto L_0x01ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x01b6, code lost:
        if (r5 == false) goto L_0x01b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x01b9, code lost:
        r8 = -r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x01ba, code lost:
        r0.peekedLong = r8;
        r0.buffer.skip((long) r1);
        r9 = 16;
        r0.peeked = 16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x01c7, code lost:
        if (r2 == r3) goto L_0x01ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x01c9, code lost:
        if (r2 == 4) goto L_0x01ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x01cc, code lost:
        if (r2 != 7) goto L_0x0162;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x01ce, code lost:
        r0.peekedNumberLength = r1;
        r9 = 17;
        r0.peeked = 17;
     */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x011c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OoooOoO() {
        /*
            r16 = this;
            r0 = r16
            int[] r1 = r0.o0000OO
            int r2 = r0.o0000OO0
            r3 = 1
            int r2 = r2 - r3
            r4 = r1[r2]
            r5 = 0
            r8 = 93
            r9 = 0
            r10 = 6
            r11 = 3
            r12 = 59
            r13 = 44
            r14 = 7
            r15 = 4
            r6 = 5
            r7 = 2
            if (r4 != r3) goto L_0x001d
            r1[r2] = r7
            goto L_0x007b
        L_0x001d:
            if (r4 != r7) goto L_0x003b
            int r1 = r0.o0O0O00(r3)
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r2 = r0.buffer
            r2.readByte()
            if (r1 == r13) goto L_0x007b
            if (r1 == r12) goto L_0x0037
            if (r1 != r8) goto L_0x0031
            r0.peeked = r15
            return r15
        L_0x0031:
            java.lang.String r1 = "Unterminated array"
            r0.OoooO00(r1)
            throw r5
        L_0x0037:
            r16.o000oOoO()
            throw r5
        L_0x003b:
            if (r4 == r11) goto L_0x0261
            if (r4 != r6) goto L_0x0041
            goto L_0x0261
        L_0x0041:
            if (r4 != r15) goto L_0x0060
            r1[r2] = r6
            int r1 = r0.o0O0O00(r3)
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r2 = r0.buffer
            r2.readByte()
            r2 = 58
            if (r1 == r2) goto L_0x007b
            r2 = 61
            if (r1 == r2) goto L_0x005c
            java.lang.String r1 = "Expected ':'"
            r0.OoooO00(r1)
            throw r5
        L_0x005c:
            r16.o000oOoO()
            throw r5
        L_0x0060:
            if (r4 != r10) goto L_0x0065
            r1[r2] = r14
            goto L_0x007b
        L_0x0065:
            if (r4 != r14) goto L_0x0077
            int r1 = r0.o0O0O00(r9)
            r2 = -1
            if (r1 != r2) goto L_0x0073
            r1 = 18
            r0.peeked = r1
            return r1
        L_0x0073:
            r16.o000oOoO()
            throw r5
        L_0x0077:
            r1 = 8
            if (r4 == r1) goto L_0x0259
        L_0x007b:
            int r1 = r0.o0O0O00(r3)
            r2 = 34
            if (r1 == r2) goto L_0x024f
            r2 = 39
            if (r1 == r2) goto L_0x024a
            if (r1 == r13) goto L_0x0238
            if (r1 == r12) goto L_0x0238
            r2 = 91
            if (r1 == r2) goto L_0x022f
            if (r1 == r8) goto L_0x0225
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L_0x021d
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            r12 = 0
            byte r1 = r1.OooO0O0(r12)
            r2 = 116(0x74, float:1.63E-43)
            if (r1 == r2) goto L_0x00c6
            r2 = 84
            if (r1 != r2) goto L_0x00a6
            goto L_0x00c6
        L_0x00a6:
            r2 = 102(0x66, float:1.43E-43)
            if (r1 == r2) goto L_0x00c0
            r2 = 70
            if (r1 != r2) goto L_0x00af
            goto L_0x00c0
        L_0x00af:
            r2 = 110(0x6e, float:1.54E-43)
            if (r1 == r2) goto L_0x00ba
            r2 = 78
            if (r1 != r2) goto L_0x00b8
            goto L_0x00ba
        L_0x00b8:
            r4 = r9
            goto L_0x011a
        L_0x00ba:
            java.lang.String r1 = "null"
            java.lang.String r2 = "NULL"
            r4 = r14
            goto L_0x00cb
        L_0x00c0:
            java.lang.String r1 = "false"
            java.lang.String r2 = "FALSE"
            r4 = r10
            goto L_0x00cb
        L_0x00c6:
            java.lang.String r1 = "true"
            java.lang.String r2 = "TRUE"
            r4 = r6
        L_0x00cb:
            int r8 = r1.length()
            r9 = r3
        L_0x00d0:
            if (r9 >= r8) goto L_0x00f9
            oOOO0O0O.oO0oooOO.OooO0O0 r5 = r0.source
            int r14 = r9 + 1
            long r10 = (long) r14
            boolean r5 = r5.request(r10)
            if (r5 != 0) goto L_0x00df
        L_0x00dd:
            r4 = 0
            goto L_0x011a
        L_0x00df:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r5 = r0.buffer
            long r10 = (long) r9
            byte r5 = r5.OooO0O0(r10)
            char r10 = r1.charAt(r9)
            if (r5 == r10) goto L_0x00f3
            char r9 = r2.charAt(r9)
            if (r5 == r9) goto L_0x00f3
            goto L_0x00dd
        L_0x00f3:
            r9 = r14
            r5 = 0
            r10 = 6
            r11 = 3
            r14 = 7
            goto L_0x00d0
        L_0x00f9:
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r0.source
            int r2 = r8 + 1
            long r9 = (long) r2
            boolean r1 = r1.request(r9)
            if (r1 == 0) goto L_0x0112
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            long r9 = (long) r8
            byte r1 = r1.OooO0O0(r9)
            boolean r1 = r0.o0OOO0o(r1)
            if (r1 == 0) goto L_0x0112
            goto L_0x00dd
        L_0x0112:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            long r8 = (long) r8
            r1.skip(r8)
            r0.peeked = r4
        L_0x011a:
            if (r4 == 0) goto L_0x011d
            return r4
        L_0x011d:
            r4 = r3
            r8 = r12
            r1 = 0
            r2 = 0
            r5 = 0
        L_0x0122:
            oOOO0O0O.oO0oooOO.OooO0O0 r10 = r0.source
            int r11 = r1 + 1
            long r12 = (long) r11
            boolean r10 = r10.request(r12)
            if (r10 != 0) goto L_0x0130
            r3 = r7
            goto L_0x019f
        L_0x0130:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r10 = r0.buffer
            long r12 = (long) r1
            byte r10 = r10.OooO0O0(r12)
            r12 = 43
            if (r10 == r12) goto L_0x01f3
            r12 = 69
            if (r10 == r12) goto L_0x01e9
            r12 = 101(0x65, float:1.42E-43)
            if (r10 == r12) goto L_0x01e9
            r12 = 45
            if (r10 == r12) goto L_0x01dc
            r12 = 46
            if (r10 == r12) goto L_0x01d5
            r12 = 48
            if (r10 < r12) goto L_0x0198
            r12 = 57
            if (r10 <= r12) goto L_0x0154
            goto L_0x0198
        L_0x0154:
            if (r2 == r3) goto L_0x0158
            if (r2 != 0) goto L_0x015a
        L_0x0158:
            r6 = 6
            goto L_0x0192
        L_0x015a:
            if (r2 != r7) goto L_0x0185
            r12 = 0
            int r1 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r1 != 0) goto L_0x0165
        L_0x0162:
            r9 = 0
            goto L_0x0200
        L_0x0165:
            r12 = 10
            long r12 = r12 * r8
            int r10 = r10 + -48
            long r6 = (long) r10
            long r12 = r12 - r6
            r6 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 > 0) goto L_0x017e
            if (r1 != 0) goto L_0x017c
            int r1 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r1 >= 0) goto L_0x017c
            goto L_0x017e
        L_0x017c:
            r1 = 0
            goto L_0x017f
        L_0x017e:
            r1 = r3
        L_0x017f:
            r4 = r4 & r1
            r8 = r12
        L_0x0181:
            r6 = 6
        L_0x0182:
            r7 = 7
            goto L_0x01f9
        L_0x0185:
            r1 = 3
            if (r2 != r1) goto L_0x018a
            r2 = r15
            goto L_0x0181
        L_0x018a:
            r1 = 5
            r6 = 6
            if (r2 == r1) goto L_0x0190
            if (r2 != r6) goto L_0x0182
        L_0x0190:
            r2 = 7
            goto L_0x0182
        L_0x0192:
            int r10 = r10 + -48
            int r1 = -r10
            long r8 = (long) r1
            r2 = 2
            goto L_0x0182
        L_0x0198:
            boolean r3 = r0.o0OOO0o(r10)
            if (r3 != 0) goto L_0x0162
            r3 = 2
        L_0x019f:
            if (r2 != r3) goto L_0x01c7
            if (r4 == 0) goto L_0x01ae
            r3 = -9223372036854775808
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x01ab
            if (r5 == 0) goto L_0x01ae
        L_0x01ab:
            r3 = 0
            goto L_0x01b0
        L_0x01ae:
            r3 = 2
            goto L_0x01c7
        L_0x01b0:
            int r6 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r6 != 0) goto L_0x01b6
            if (r5 != 0) goto L_0x01ae
        L_0x01b6:
            if (r5 == 0) goto L_0x01b9
            goto L_0x01ba
        L_0x01b9:
            long r8 = -r8
        L_0x01ba:
            r0.peekedLong = r8
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r2 = r0.buffer
            long r3 = (long) r1
            r2.skip(r3)
            r9 = 16
            r0.peeked = r9
            goto L_0x0200
        L_0x01c7:
            if (r2 == r3) goto L_0x01ce
            if (r2 == r15) goto L_0x01ce
            r7 = 7
            if (r2 != r7) goto L_0x0162
        L_0x01ce:
            r0.peekedNumberLength = r1
            r9 = 17
            r0.peeked = r9
            goto L_0x0200
        L_0x01d5:
            r1 = r7
            r6 = 6
            r7 = 7
            if (r2 != r1) goto L_0x0162
            r2 = 3
            goto L_0x01f9
        L_0x01dc:
            r1 = r7
            r6 = 6
            r7 = 7
            if (r2 != 0) goto L_0x01e4
            r2 = r3
            r5 = r2
            goto L_0x01f9
        L_0x01e4:
            r10 = 5
            if (r2 != r10) goto L_0x0162
        L_0x01e7:
            r2 = r6
            goto L_0x01f9
        L_0x01e9:
            r10 = r6
            r1 = r7
            r6 = 6
            r7 = 7
            if (r2 == r1) goto L_0x01f1
            if (r2 != r15) goto L_0x0162
        L_0x01f1:
            r2 = r10
            goto L_0x01f9
        L_0x01f3:
            r10 = r6
            r6 = 6
            r7 = 7
            if (r2 != r10) goto L_0x0162
            goto L_0x01e7
        L_0x01f9:
            r1 = r11
            r6 = 5
            r7 = 2
            r12 = 0
            goto L_0x0122
        L_0x0200:
            if (r9 == 0) goto L_0x0203
            return r9
        L_0x0203:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            r2 = 0
            byte r1 = r1.OooO0O0(r2)
            boolean r1 = r0.o0OOO0o(r1)
            if (r1 != 0) goto L_0x0218
            java.lang.String r1 = "Expected value"
            r0.OoooO00(r1)
            r1 = 0
            throw r1
        L_0x0218:
            r1 = 0
            r16.o000oOoO()
            throw r1
        L_0x021d:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            r1.readByte()
            r0.peeked = r3
            return r3
        L_0x0225:
            if (r4 != r3) goto L_0x0238
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            r1.readByte()
            r0.peeked = r15
            return r15
        L_0x022f:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            r1.readByte()
            r1 = 3
            r0.peeked = r1
            return r1
        L_0x0238:
            if (r4 == r3) goto L_0x023d
            r1 = 2
            if (r4 != r1) goto L_0x023f
        L_0x023d:
            r1 = 0
            goto L_0x0246
        L_0x023f:
            java.lang.String r1 = "Unexpected value"
            r0.OoooO00(r1)
            r1 = 0
            throw r1
        L_0x0246:
            r16.o000oOoO()
            throw r1
        L_0x024a:
            r1 = r5
            r16.o000oOoO()
            throw r1
        L_0x024f:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            r1.readByte()
            r1 = 9
            r0.peeked = r1
            return r1
        L_0x0259:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "JsonReader is closed"
            r1.<init>(r2)
            throw r1
        L_0x0261:
            r1[r2] = r15
            r1 = 125(0x7d, float:1.75E-43)
            r2 = 5
            if (r4 != r2) goto L_0x0287
            int r2 = r0.o0O0O00(r3)
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r5 = r0.buffer
            r5.readByte()
            if (r2 == r13) goto L_0x0287
            if (r2 == r12) goto L_0x0282
            if (r2 != r1) goto L_0x027b
            r1 = 2
            r0.peeked = r1
            return r1
        L_0x027b:
            java.lang.String r1 = "Unterminated object"
            r0.OoooO00(r1)
            r1 = 0
            throw r1
        L_0x0282:
            r1 = 0
            r16.o000oOoO()
            throw r1
        L_0x0287:
            int r2 = r0.o0O0O00(r3)
            r3 = 34
            if (r2 == r3) goto L_0x02b7
            r3 = 39
            if (r2 == r3) goto L_0x02ad
            if (r2 != r1) goto L_0x02a8
            r1 = 5
            if (r4 == r1) goto L_0x02a1
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            r1.readByte()
            r1 = 2
            r0.peeked = r1
            return r1
        L_0x02a1:
            java.lang.String r1 = "Expected name"
            r0.OoooO00(r1)
            r1 = 0
            throw r1
        L_0x02a8:
            r1 = 0
            r16.o000oOoO()
            throw r1
        L_0x02ad:
            r1 = 0
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r2 = r0.buffer
            r2.readByte()
            r16.o000oOoO()
            throw r1
        L_0x02b7:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r0.buffer
            r1.readByte()
            r1 = 13
            r0.peeked = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.Wja3o2vx62.OoooOoO():int");
    }

    public final void OyIbF7L6XB() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 4) {
            int i2 = this.o0000OO0;
            this.o0000OO0 = i2 - 1;
            int[] iArr = this.o0000OOo;
            int i3 = i2 - 2;
            iArr[i3] = iArr[i3] + 1;
            this.peeked = 0;
            return;
        }
        throw new JsonDataException("Expected END_ARRAY but was " + OooOoOO() + " at path " + getPath());
    }

    public final void close() {
        this.peeked = 0;
        this.o0000OO[0] = 8;
        this.o0000OO0 = 1;
        this.buffer.Wja3o2vx62();
        this.source.close();
    }

    public final void eyd3OXAZgV() {
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 3) {
            Oooo000(1);
            this.o0000OOo[this.o0000OO0 - 1] = 0;
            this.peeked = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_ARRAY but was " + OooOoOO() + " at path " + getPath());
    }

    public final String o000000(ByteString byteString) {
        StringBuilder sb = null;
        while (true) {
            long OooOOo0 = this.source.OooOOo0(byteString);
            if (OooOOo0 == -1) {
                OoooO00("Unterminated string");
                throw null;
            } else if (this.buffer.OooO0O0(OooOOo0) == 92) {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                C8803OyIbF7L6XB oyIbF7L6XB = this.buffer;
                oyIbF7L6XB.getClass();
                sb.append(oyIbF7L6XB.OooOoOO(OooOOo0, eyd3OXAZgV.HISPj7KHQ7));
                this.buffer.readByte();
                sb.append(o0000oO());
            } else if (sb == null) {
                C8803OyIbF7L6XB oyIbF7L6XB2 = this.buffer;
                oyIbF7L6XB2.getClass();
                String OooOoOO = oyIbF7L6XB2.OooOoOO(OooOOo0, eyd3OXAZgV.HISPj7KHQ7);
                this.buffer.readByte();
                return OooOoOO;
            } else {
                C8803OyIbF7L6XB oyIbF7L6XB3 = this.buffer;
                oyIbF7L6XB3.getClass();
                sb.append(oyIbF7L6XB3.OooOoOO(OooOOo0, eyd3OXAZgV.HISPj7KHQ7));
                this.buffer.readByte();
                return sb.toString();
            }
        }
    }

    public final String o00000o0() {
        long OooOOo0 = this.source.OooOOo0(UNQUOTED_STRING_TERMINALS);
        if (OooOOo0 == -1) {
            return this.buffer.Oooo0o0();
        }
        C8803OyIbF7L6XB oyIbF7L6XB = this.buffer;
        oyIbF7L6XB.getClass();
        return oyIbF7L6XB.OooOoOO(OooOOo0, eyd3OXAZgV.HISPj7KHQ7);
    }

    public final void o0000O0(ByteString byteString) {
        while (true) {
            long OooOOo0 = this.source.OooOOo0(byteString);
            if (OooOOo0 == -1) {
                OoooO00("Unterminated string");
                throw null;
            } else if (this.buffer.OooO0O0(OooOOo0) == 92) {
                this.buffer.skip(OooOOo0 + 1);
                o0000oO();
            } else {
                this.buffer.skip(OooOOo0 + 1);
                return;
            }
        }
    }

    public final char o0000oO() {
        int i;
        if (this.source.request(1)) {
            byte readByte = this.buffer.readByte();
            if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
                return (char) readByte;
            }
            if (readByte == 98) {
                return 8;
            }
            if (readByte == 102) {
                return 12;
            }
            if (readByte == 110) {
                return 10;
            }
            if (readByte == 114) {
                return 13;
            }
            if (readByte == 116) {
                return 9;
            }
            if (readByte != 117) {
                OoooO00("Invalid escape sequence: \\" + ((char) readByte));
                throw null;
            } else if (this.source.request(4)) {
                char c = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    byte OooO0O0 = this.buffer.OooO0O0((long) i2);
                    char c2 = (char) (c << 4);
                    if (OooO0O0 >= 48 && OooO0O0 <= 57) {
                        i = OooO0O0 - 48;
                    } else if (OooO0O0 >= 97 && OooO0O0 <= 102) {
                        i = OooO0O0 - 87;
                    } else if (OooO0O0 < 65 || OooO0O0 > 70) {
                        C8803OyIbF7L6XB oyIbF7L6XB = this.buffer;
                        oyIbF7L6XB.getClass();
                        OoooO00("\\u".concat(oyIbF7L6XB.OooOoOO(4, eyd3OXAZgV.HISPj7KHQ7)));
                        throw null;
                    } else {
                        i = OooO0O0 - 55;
                    }
                    c = (char) (i + c2);
                }
                this.buffer.skip(4);
                return c;
            } else {
                throw new EOFException("Unterminated escape sequence at path " + getPath());
            }
        } else {
            OoooO00("Unterminated escape sequence");
            throw null;
        }
    }

    public final void o000oOoO() {
        OoooO00("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final int o00ooo(String str, C3214HISPj7KHQ7 hISPj7KHQ7) {
        int length = hISPj7KHQ7.HISPj7KHQ7.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(hISPj7KHQ7.HISPj7KHQ7[i])) {
                this.peeked = 0;
                this.o0000OOO[this.o0000OO0 - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final int o0O0O00(boolean z) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (this.source.request((long) i2)) {
                long j = (long) i;
                byte OooO0O0 = this.buffer.OooO0O0(j);
                if (OooO0O0 == 10 || OooO0O0 == 32 || OooO0O0 == 13 || OooO0O0 == 9) {
                    i = i2;
                } else {
                    this.buffer.skip(j);
                    if (OooO0O0 == 47) {
                        if (!this.source.request(2)) {
                            return OooO0O0;
                        }
                        o000oOoO();
                        throw null;
                    } else if (OooO0O0 != 35) {
                        return OooO0O0;
                    } else {
                        o000oOoO();
                        throw null;
                    }
                }
            } else if (!z) {
                return -1;
            } else {
                throw new EOFException("End of input");
            }
        }
    }

    public final boolean o0OOO0o(int i) {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (!(i == 47 || i == 61)) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case R.styleable.AppCompatTheme_selectableItemBackground /*91*/:
                        case R.styleable.AppCompatTheme_spinnerDropDownItemStyle /*93*/:
                            return false;
                        case R.styleable.AppCompatTheme_selectableItemBackgroundBorderless /*92*/:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        o000oOoO();
        throw null;
    }

    public final String o0Oo0oo() {
        String str;
        int i = this.peeked;
        if (i == 0) {
            i = OoooOoO();
        }
        if (i == 14) {
            str = o00000o0();
        } else if (i == 13) {
            str = o000000(DOUBLE_QUOTE_OR_SLASH);
        } else if (i == 12) {
            str = o000000(SINGLE_QUOTE_OR_SLASH);
        } else if (i == 15) {
            str = this.peekedString;
        } else {
            throw new JsonDataException("Expected a name but was " + OooOoOO() + " at path " + getPath());
        }
        this.peeked = 0;
        this.o0000OOO[this.o0000OO0 - 1] = str;
        return str;
    }

    public final String toString() {
        return "JsonReader(" + this.source + ")";
    }
}
