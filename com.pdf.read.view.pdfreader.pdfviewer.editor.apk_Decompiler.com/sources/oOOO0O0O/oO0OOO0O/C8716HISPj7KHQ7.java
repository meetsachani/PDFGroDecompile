package oOOO0O0O.oO0ooO0O;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0ooO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8716HISPj7KHQ7 {
    public int HISPj7KHQ7;
    public final C8717OooO Wja3o2vx62 = new C8717OooO();
    @NotNull
    private StringBuilder escapedString = new StringBuilder();
    @Nullable
    private String peekedString;

    public static /* synthetic */ void OooO0oO(C8716HISPj7KHQ7 hISPj7KHQ7, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = hISPj7KHQ7.HISPj7KHQ7;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        hISPj7KHQ7.OooO0o(i, str, str2);
        throw null;
    }

    public abstract byte BsUTWEAMAI();

    public abstract String DxDJysLV5r();

    public final int HISPj7KHQ7(int i, String str) {
        int i2 = i + 4;
        if (i2 >= str.length()) {
            this.HISPj7KHQ7 = i;
            if (i2 < str.length()) {
                return HISPj7KHQ7(this.HISPj7KHQ7, str);
            }
            OooO0oO(this, "Unexpected EOF during unicode escape", 0, (String) null, 6);
            throw null;
        }
        this.escapedString.append((char) (OooO(i + 3, str) + (OooO(i, str) << 12) + (OooO(i + 1, str) << 8) + (OooO(i + 2, str) << 4)));
        return i2;
    }

    public final int OooO(int i, String str) {
        char charAt = str.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        OooO0oO(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, (String) null, 6);
        throw null;
    }

    public final String OooO00o(int i, int i2, CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "source");
        char charAt = charSequence.charAt(i2);
        boolean z = false;
        while (charAt != '\"') {
            if (charAt == '\\') {
                this.escapedString.append(OooOO0(), i, i2);
                int OooOOO = OooOOO(i2 + 1);
                if (OooOOO != -1) {
                    int i3 = OooOOO + 1;
                    char charAt2 = OooOO0().charAt(OooOOO);
                    if (charAt2 == 'u') {
                        i3 = HISPj7KHQ7(i3, OooOO0());
                    } else {
                        char c = charAt2 < 'u' ? C8743OyIbF7L6XB.HISPj7KHQ7[charAt2] : 0;
                        if (c != 0) {
                            this.escapedString.append(c);
                        } else {
                            OooO0oO(this, "Invalid escaped char '" + charAt2 + '\'', 0, (String) null, 6);
                            throw null;
                        }
                    }
                    i = OooOOO(i3);
                    if (i == -1) {
                        OooO0oO(this, "Unexpected EOF", i, (String) null, 4);
                        throw null;
                    }
                } else {
                    OooO0oO(this, "Expected escape sequence to continue, got EOF", 0, (String) null, 6);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    this.escapedString.append(OooOO0(), i, i2);
                    i = OooOOO(i2);
                    if (i == -1) {
                        OooO0oO(this, "Unexpected EOF", i, (String) null, 4);
                        throw null;
                    }
                } else {
                    continue;
                    charAt = charSequence.charAt(i2);
                }
            }
            i2 = i;
            z = true;
            charAt = charSequence.charAt(i2);
        }
        String obj = !z ? OooOO0().subSequence(i, i2).toString() : OooO0Oo(i, i2);
        this.HISPj7KHQ7 = i2 + 1;
        return obj;
    }

    public final String OooO0O0() {
        String str;
        String str2 = this.peekedString;
        if (str2 != null) {
            C8255OooO0o0.OooOO0(str2);
            this.peekedString = null;
            return str2;
        }
        int OooOOOO = OooOOOO();
        if (OooOOOO >= OooOO0().length() || OooOOOO == -1) {
            OooO0oO(this, "EOF", OooOOOO, (String) null, 4);
            throw null;
        }
        byte HISPj7KHQ72 = C8746Wja3o2vx62.HISPj7KHQ7(OooOO0().charAt(OooOOOO));
        if (HISPj7KHQ72 == 1) {
            return OyIbF7L6XB();
        }
        if (HISPj7KHQ72 == 0) {
            boolean z = false;
            while (C8746Wja3o2vx62.HISPj7KHQ7(OooOO0().charAt(OooOOOO)) == 0) {
                OooOOOO++;
                if (OooOOOO >= OooOO0().length()) {
                    this.escapedString.append(OooOO0(), this.HISPj7KHQ7, OooOOOO);
                    int OooOOO = OooOOO(OooOOOO);
                    if (OooOOO == -1) {
                        this.HISPj7KHQ7 = OooOOOO;
                        return OooO0Oo(0, 0);
                    }
                    OooOOOO = OooOOO;
                    z = true;
                }
            }
            if (!z) {
                str = OooOO0().subSequence(this.HISPj7KHQ7, OooOOOO).toString();
            } else {
                str = OooO0Oo(this.HISPj7KHQ7, OooOOOO);
            }
            this.HISPj7KHQ7 = OooOOOO;
            return str;
        }
        OooO0oO(this, "Expected beginning of the string, but got " + OooOO0().charAt(OooOOOO), 0, (String) null, 6);
        throw null;
    }

    public final String OooO0OO() {
        String OooO0O0 = OooO0O0();
        if (!C8255OooO0o0.OooO0o(OooO0O0, "null") || OooOO0().charAt(this.HISPj7KHQ7 - 1) == '\"') {
            return OooO0O0;
        }
        OooO0oO(this, "Unexpected 'null' value instead of string literal", 0, (String) null, 6);
        throw null;
    }

    public final String OooO0Oo(int i, int i2) {
        this.escapedString.append(OooOO0(), i, i2);
        String sb = this.escapedString.toString();
        C8255OooO0o0.OooOO0o(sb, "toString(...)");
        this.escapedString.setLength(0);
        return sb;
    }

    public final void OooO0o(int i, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(str2, ViewHierarchyConstants.HINT_KEY);
        String concat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " at path: ");
        OooOO0o.append(this.Wja3o2vx62.HISPj7KHQ7());
        OooOO0o.append(concat);
        throw Wja3o2vx62.DxDJysLV5r(i, OooOO0o.toString(), OooOO0());
    }

    public final void OooO0o0() {
        this.peekedString = null;
    }

    public final void OooO0oo(byte b2, boolean z) {
        String Wja3o2vx622 = C8746Wja3o2vx62.Wja3o2vx62(b2);
        int i = z ? this.HISPj7KHQ7 - 1 : this.HISPj7KHQ7;
        OooO0oO(this, C2371HISPj7KHQ7.OooO00o("Expected ", Wja3o2vx622, ", but had '", (this.HISPj7KHQ7 == OooOO0().length() || i < 0) ? "EOF" : String.valueOf(OooOO0().charAt(i)), "' instead"), i, (String) null, 4);
        throw null;
    }

    public abstract String OooOO0();

    public abstract String OooOO0O(String str, boolean z);

    public final byte OooOO0o() {
        String OooOO0 = OooOO0();
        int i = this.HISPj7KHQ7;
        while (true) {
            int OooOOO = OooOOO(i);
            if (OooOOO != -1) {
                char charAt = OooOO0.charAt(OooOOO);
                if (charAt == ' ' || charAt == 10 || charAt == 13 || charAt == 9) {
                    i = OooOOO + 1;
                } else {
                    this.HISPj7KHQ7 = OooOOO;
                    return C8746Wja3o2vx62.HISPj7KHQ7(charAt);
                }
            } else {
                this.HISPj7KHQ7 = OooOOO;
                return 10;
            }
        }
    }

    public abstract int OooOOO(int i);

    public final String OooOOO0(boolean z) {
        String str;
        byte OooOO0o = OooOO0o();
        if (z) {
            if (OooOO0o != 1 && OooOO0o != 0) {
                return null;
            }
            str = OooO0O0();
        } else if (OooOO0o != 1) {
            return null;
        } else {
            str = OyIbF7L6XB();
        }
        this.peekedString = str;
        return str;
    }

    public abstract int OooOOOO();

    public abstract boolean OooOOOo();

    /* JADX INFO: finally extract failed */
    public final void OooOOo(char c) {
        int i = this.HISPj7KHQ7;
        if (i > 0 && c == '\"') {
            try {
                this.HISPj7KHQ7 = i - 1;
                String OooO0O0 = OooO0O0();
                this.HISPj7KHQ7 = i;
                if (C8255OooO0o0.OooO0o(OooO0O0, "null")) {
                    OooO0o(this.HISPj7KHQ7 - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.HISPj7KHQ7 = i;
                throw th;
            }
        }
        OooO0oo(C8746Wja3o2vx62.HISPj7KHQ7(c), true);
        throw null;
    }

    public final boolean OooOOo0(boolean z) {
        int OooOOO = OooOOO(OooOOOO());
        int length = OooOO0().length() - OooOOO;
        if (length < 4 || OooOOO == -1) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != OooOO0().charAt(OooOOO + i)) {
                return false;
            }
        }
        if (length > 4 && C8746Wja3o2vx62.HISPj7KHQ7(OooOO0().charAt(OooOOO + 4)) == 0) {
            return false;
        }
        if (!z) {
            return true;
        }
        this.HISPj7KHQ7 = OooOOO + 4;
        return true;
    }

    public final String OyIbF7L6XB() {
        String str = this.peekedString;
        if (str == null) {
            return DxDJysLV5r();
        }
        C8255OooO0o0.OooOO0(str);
        this.peekedString = null;
        return str;
    }

    public final byte R7N8DF4OVS(byte b2) {
        byte BsUTWEAMAI = BsUTWEAMAI();
        if (BsUTWEAMAI == b2) {
            return BsUTWEAMAI;
        }
        OooO0oo(b2, true);
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x019f, code lost:
        if (r14 == Long.MIN_VALUE) goto L_0x01a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x01a3, code lost:
        OooO0oO(r0, "Numeric value overflow", 0, (java.lang.String) null, 6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01a8, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01a9, code lost:
        OooO0oO(r0, "Expected numeric literal", 0, (java.lang.String) null, 6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01ae, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:?, code lost:
        return -r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:?, code lost:
        return r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x010d, code lost:
        if (r11 == r1) goto L_0x0111;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x010f, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0111, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0112, code lost:
        if (r1 == r11) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0114, code lost:
        if (r13 == false) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0118, code lost:
        if (r1 == (r11 - 1)) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x011f, code lost:
        if (r2 == false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0121, code lost:
        if (r3 == false) goto L_0x013a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x012d, code lost:
        if (OooOO0().charAt(r11) != '\"') goto L_0x0132;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x012f, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0132, code lost:
        OooO0oO(r0, "Expected closing quotation mark", 0, (java.lang.String) null, 6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0139, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x013a, code lost:
        OooO0oO(r0, r18, 0, (java.lang.String) null, 6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0141, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0142, code lost:
        r0.HISPj7KHQ7 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0144, code lost:
        if (r12 == false) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0146, code lost:
        r1 = (double) r14;
        r5 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x014b, code lost:
        if (r5 != false) goto L_0x0154;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x014d, code lost:
        r3 = java.lang.Math.pow(10.0d, -((double) r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0155, code lost:
        if (r5 != true) goto L_0x0192;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0157, code lost:
        r3 = java.lang.Math.pow(10.0d, (double) r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x015c, code lost:
        r1 = r1 * r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0161, code lost:
        if (r1 > 9.223372036854776E18d) goto L_0x018c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0167, code lost:
        if (r1 < -9.223372036854776E18d) goto L_0x018c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x016f, code lost:
        if (java.lang.Math.floor(r1) != r1) goto L_0x0173;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0171, code lost:
        r14 = (long) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0173, code lost:
        OooO0oO(r0, "Can't convert " + r1 + " to Long", 0, (java.lang.String) null, 6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x018b, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x018c, code lost:
        OooO0oO(r0, "Numeric value overflow", 0, (java.lang.String) null, 6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0191, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0197, code lost:
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0198, code lost:
        if (r13 == false) goto L_0x019b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long SJowARcXwM() {
        /*
            r19 = this;
            r0 = r19
            int r1 = r19.OooOOOO()
            int r1 = r0.OooOOO(r1)
            java.lang.String r2 = r19.OooOO0()
            int r2 = r2.length()
            java.lang.String r3 = "EOF"
            r4 = 6
            r5 = 0
            r6 = 0
            if (r1 >= r2) goto L_0x01af
            r2 = -1
            if (r1 == r2) goto L_0x01af
            java.lang.String r2 = r19.OooOO0()
            char r2 = r2.charAt(r1)
            r8 = 34
            if (r2 != r8) goto L_0x003a
            int r1 = r1 + 1
            java.lang.String r2 = r19.OooOO0()
            int r2 = r2.length()
            if (r1 == r2) goto L_0x0036
            r2 = 1
            goto L_0x003b
        L_0x0036:
            OooO0oO(r0, r3, r5, r6, r4)
            throw r6
        L_0x003a:
            r2 = r5
        L_0x003b:
            r11 = r1
            r12 = r5
            r13 = r12
            r16 = r13
            r7 = 0
            r14 = 0
        L_0x0044:
            java.lang.String r17 = r19.OooOO0()
            int r9 = r17.length()
            java.lang.String r10 = "Numeric value overflow"
            if (r11 == r9) goto L_0x010b
            java.lang.String r9 = r19.OooOO0()
            char r9 = r9.charAt(r11)
            r4 = 101(0x65, float:1.42E-43)
            if (r9 == r4) goto L_0x0060
            r4 = 69
            if (r9 != r4) goto L_0x0083
        L_0x0060:
            if (r12 != 0) goto L_0x0083
            if (r11 == r1) goto L_0x006b
            int r11 = r11 + 1
            r4 = 6
            r12 = 1
        L_0x0068:
            r16 = 1
            goto L_0x0044
        L_0x006b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected symbol "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r2 = " in numeric literal"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r4 = 6
            OooO0oO(r0, r1, r5, r6, r4)
            throw r6
        L_0x0083:
            java.lang.String r4 = "Unexpected symbol '-' in numeric literal"
            r5 = 45
            if (r9 != r5) goto L_0x009a
            if (r12 == 0) goto L_0x009a
            if (r11 == r1) goto L_0x0094
            int r11 = r11 + 1
            r4 = 6
            r5 = 0
            r16 = 0
            goto L_0x0044
        L_0x0094:
            r5 = 6
            r7 = 0
            OooO0oO(r0, r4, r7, r6, r5)
            throw r6
        L_0x009a:
            r5 = 43
            if (r9 != r5) goto L_0x00af
            if (r12 == 0) goto L_0x00af
            if (r11 == r1) goto L_0x00a7
            int r11 = r11 + 1
            r4 = 6
            r5 = 0
            goto L_0x0068
        L_0x00a7:
            java.lang.String r1 = "Unexpected symbol '+' in numeric literal"
            r2 = 0
            r5 = 6
            OooO0oO(r0, r1, r2, r6, r5)
            throw r6
        L_0x00af:
            r18 = r3
            r5 = 6
            r3 = 45
            if (r9 != r3) goto L_0x00c5
            if (r11 != r1) goto L_0x00c0
            int r11 = r11 + 1
            r4 = r5
            r3 = r18
            r5 = 0
            r13 = 1
            goto L_0x0044
        L_0x00c0:
            r3 = 0
            OooO0oO(r0, r4, r3, r6, r5)
            throw r6
        L_0x00c5:
            byte r3 = oOOO0O0O.oO0ooO0O.C8746Wja3o2vx62.HISPj7KHQ7(r9)
            if (r3 != 0) goto L_0x010d
            int r11 = r11 + 1
            int r3 = r9 + -48
            if (r3 < 0) goto L_0x00f2
            r4 = 10
            if (r3 >= r4) goto L_0x00f2
            if (r12 == 0) goto L_0x00e1
            long r4 = (long) r4
            long r7 = r7 * r4
            long r3 = (long) r3
            long r7 = r7 + r3
        L_0x00db:
            r3 = r18
            r4 = 6
            r5 = 0
            goto L_0x0044
        L_0x00e1:
            long r4 = (long) r4
            long r14 = r14 * r4
            long r3 = (long) r3
            long r14 = r14 - r3
            r3 = 0
            int r5 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x00ec
            goto L_0x00db
        L_0x00ec:
            r5 = 6
            r7 = 0
            OooO0oO(r0, r10, r7, r6, r5)
            throw r6
        L_0x00f2:
            r5 = 6
            r7 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected symbol '"
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r2 = "' in numeric literal"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            OooO0oO(r0, r1, r7, r6, r5)
            throw r6
        L_0x010b:
            r18 = r3
        L_0x010d:
            if (r11 == r1) goto L_0x0111
            r3 = 1
            goto L_0x0112
        L_0x0111:
            r3 = 0
        L_0x0112:
            if (r1 == r11) goto L_0x011b
            if (r13 == 0) goto L_0x011f
            int r4 = r11 + -1
            if (r1 == r4) goto L_0x011b
            goto L_0x011f
        L_0x011b:
            r2 = 6
            r3 = 0
            goto L_0x01a9
        L_0x011f:
            if (r2 == 0) goto L_0x0142
            if (r3 == 0) goto L_0x013a
            java.lang.String r1 = r19.OooOO0()
            char r1 = r1.charAt(r11)
            r2 = 34
            if (r1 != r2) goto L_0x0132
            int r11 = r11 + 1
            goto L_0x0142
        L_0x0132:
            java.lang.String r1 = "Expected closing quotation mark"
            r2 = 6
            r3 = 0
            OooO0oO(r0, r1, r3, r6, r2)
            throw r6
        L_0x013a:
            r1 = r18
            r2 = 6
            r3 = 0
            OooO0oO(r0, r1, r3, r6, r2)
            throw r6
        L_0x0142:
            r0.HISPj7KHQ7 = r11
            if (r12 == 0) goto L_0x0198
            double r1 = (double) r14
            r3 = 4621819117588971520(0x4024000000000000, double:10.0)
            r5 = r16
            if (r5 != 0) goto L_0x0154
            double r7 = (double) r7
            double r7 = -r7
            double r3 = java.lang.Math.pow(r3, r7)
            goto L_0x015c
        L_0x0154:
            r9 = 1
            if (r5 != r9) goto L_0x0192
            double r7 = (double) r7
            double r3 = java.lang.Math.pow(r3, r7)
        L_0x015c:
            double r1 = r1 * r3
            r3 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x018c
            r3 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x018c
            double r3 = java.lang.Math.floor(r1)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x0173
            long r14 = (long) r1
            goto L_0x0198
        L_0x0173:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Can't convert "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = " to Long"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2 = 6
            r3 = 0
            OooO0oO(r0, r1, r3, r6, r2)
            throw r6
        L_0x018c:
            r2 = 6
            r3 = 0
            OooO0oO(r0, r10, r3, r6, r2)
            throw r6
        L_0x0192:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L_0x0198:
            if (r13 == 0) goto L_0x019b
            goto L_0x01a2
        L_0x019b:
            r1 = -9223372036854775808
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x01a3
            long r14 = -r14
        L_0x01a2:
            return r14
        L_0x01a3:
            r2 = 6
            r3 = 0
            OooO0oO(r0, r10, r3, r6, r2)
            throw r6
        L_0x01a9:
            java.lang.String r1 = "Expected numeric literal"
            OooO0oO(r0, r1, r3, r6, r2)
            throw r6
        L_0x01af:
            r1 = r3
            r2 = r4
            r3 = r5
            OooO0oO(r0, r1, r3, r6, r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.SJowARcXwM():long");
    }

    public abstract boolean Wja3o2vx62();

    public abstract void cWbN6pumKk(char c);

    public final void eyd3OXAZgV(int i, String str) {
        if (OooOO0().length() - i >= str.length()) {
            int length = str.length();
            int i2 = 0;
            while (i2 < length) {
                if (str.charAt(i2) == (OooOO0().charAt(i + i2) | ' ')) {
                    i2++;
                } else {
                    OooO0oO(this, "Expected valid boolean literal prefix, but had '" + OooO0O0() + '\'', 0, (String) null, 6);
                    throw null;
                }
            }
            this.HISPj7KHQ7 = str.length() + i;
            return;
        }
        OooO0oO(this, "Unexpected end of boolean literal", 0, (String) null, 6);
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(source='");
        sb.append(OooOO0());
        sb.append("', currentPosition=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.HISPj7KHQ7, ')');
    }
}
