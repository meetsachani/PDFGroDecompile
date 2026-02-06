package com.fasterxml.jackson.core;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOooO0.C4495Wja3o2vx62;
import oOOO0O0O.o0OoOoO.C4737HISPj7KHQ7;

public final class Base64Variant implements Serializable {
    public static final int BASE64_VALUE_INVALID = -1;
    public static final int BASE64_VALUE_PADDING = -2;
    private static final int INT_SPACE = 32;
    static final char PADDING_CHAR_NONE = '\u0000';
    private static final long serialVersionUID = 1;
    private final transient int[] _asciiToBase64;
    private final transient byte[] _base64ToAsciiB;
    private final transient char[] _base64ToAsciiC;
    protected final transient int _maxLineLength;
    protected final String _name;
    protected final transient char _paddingChar;
    protected final transient boolean _usesPadding;

    public Base64Variant(Base64Variant base64Variant, String str, int i) {
        this(base64Variant, str, base64Variant._usesPadding, base64Variant._paddingChar, i);
    }

    public void _reportBase64EOF() throws IllegalArgumentException {
        throw new IllegalArgumentException("Unexpected end-of-String in base64 content");
    }

    public void _reportInvalidBase64(char c, int i, String str) throws IllegalArgumentException {
        String str2;
        StringBuilder sb;
        String str3;
        if (c <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c) + ") as character #" + (i + 1) + " of 4-char base64 unit: can only used between units";
        } else if (usesPaddingChar(c)) {
            str2 = "Unexpected padding character ('" + getPaddingChar() + "') as character #" + (i + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else {
            if (!Character.isDefined(c) || Character.isISOControl(c)) {
                sb = new StringBuilder();
                str3 = "Illegal character (code 0x";
            } else {
                sb = new StringBuilder();
                sb.append("Illegal character '");
                sb.append(c);
                str3 = "' (code 0x";
            }
            sb.append(str3);
            sb.append(Integer.toHexString(c));
            sb.append(") in base64 content");
            str2 = sb.toString();
        }
        if (str != null) {
            str2 = C0810OooO0o.OooO0oo(str2, ": ", str);
        }
        throw new IllegalArgumentException(str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        _reportBase64EOF();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0025, code lost:
        r4 = r2 + 2;
        r3 = r12.charAt(r3);
        r7 = decodeBase64Char(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        if (r7 >= 0) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        _reportInvalidBase64(r3, 1, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0035, code lost:
        r3 = (r5 << 6) | r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        if (r4 < r0) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003e, code lost:
        if (usesPadding() != false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0040, code lost:
        r13.eyd3OXAZgV(r3 >> 4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0047, code lost:
        _reportBase64EOF();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004a, code lost:
        r5 = r2 + 3;
        r4 = r12.charAt(r4);
        r7 = decodeBase64Char(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0057, code lost:
        if (r7 >= 0) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0059, code lost:
        if (r7 == -2) goto L_0x005e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        _reportInvalidBase64(r4, 2, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (r5 < r0) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0060, code lost:
        _reportBase64EOF();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0063, code lost:
        r2 = r2 + 4;
        r4 = r12.charAt(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006d, code lost:
        if (usesPaddingChar(r4) != false) goto L_0x0089;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006f, code lost:
        _reportInvalidBase64(r4, 3, "expected padding character '" + getPaddingChar() + "'");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0089, code lost:
        r13.eyd3OXAZgV(r3 >> 4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0090, code lost:
        r3 = (r3 << 6) | r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0093, code lost:
        if (r5 < r0) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0099, code lost:
        if (usesPadding() != false) goto L_0x00a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x009b, code lost:
        r13.OyIbF7L6XB(r3 >> 2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a1, code lost:
        _reportBase64EOF();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a4, code lost:
        r4 = r12.charAt(r5);
        r5 = decodeBase64Char(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ac, code lost:
        if (r5 >= 0) goto L_0x00b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ae, code lost:
        if (r5 == -2) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b0, code lost:
        _reportInvalidBase64(r4, 3, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b3, code lost:
        r13.OyIbF7L6XB(r3 >> 2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00b9, code lost:
        r13.DxDJysLV5r((r3 << 6) | r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00bf, code lost:
        r2 = r2 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
        r5 = decodeBase64Char(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r5 >= 0) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        _reportInvalidBase64(r4, 0, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r3 < r0) goto L_0x0025;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(java.lang.String r12, oOOO0O0O.o0OOooO0.C4495Wja3o2vx62 r13) throws java.lang.IllegalArgumentException {
        /*
            r11 = this;
            int r0 = r12.length()
            r1 = 0
            r2 = r1
        L_0x0006:
            if (r2 >= r0) goto L_0x00c6
        L_0x0008:
            int r3 = r2 + 1
            char r4 = r12.charAt(r2)
            if (r3 < r0) goto L_0x0012
            goto L_0x00c6
        L_0x0012:
            r5 = 32
            if (r4 <= r5) goto L_0x00c3
            int r5 = r11.decodeBase64Char((char) r4)
            r6 = 0
            if (r5 >= 0) goto L_0x0020
            r11._reportInvalidBase64(r4, r1, r6)
        L_0x0020:
            if (r3 < r0) goto L_0x0025
            r11._reportBase64EOF()
        L_0x0025:
            int r4 = r2 + 2
            char r3 = r12.charAt(r3)
            int r7 = r11.decodeBase64Char((char) r3)
            if (r7 >= 0) goto L_0x0035
            r8 = 1
            r11._reportInvalidBase64(r3, r8, r6)
        L_0x0035:
            int r3 = r5 << 6
            r3 = r3 | r7
            if (r4 < r0) goto L_0x004a
            boolean r5 = r11.usesPadding()
            if (r5 != 0) goto L_0x0047
            int r12 = r3 >> 4
            r13.eyd3OXAZgV(r12)
            goto L_0x00c6
        L_0x0047:
            r11._reportBase64EOF()
        L_0x004a:
            int r5 = r2 + 3
            char r4 = r12.charAt(r4)
            int r7 = r11.decodeBase64Char((char) r4)
            r8 = -2
            r9 = 3
            r10 = 2
            if (r7 >= 0) goto L_0x0090
            if (r7 == r8) goto L_0x005e
            r11._reportInvalidBase64(r4, r10, r6)
        L_0x005e:
            if (r5 < r0) goto L_0x0063
            r11._reportBase64EOF()
        L_0x0063:
            int r2 = r2 + 4
            char r4 = r12.charAt(r5)
            boolean r5 = r11.usesPaddingChar((char) r4)
            if (r5 != 0) goto L_0x0089
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "expected padding character '"
            r5.<init>(r6)
            char r6 = r11.getPaddingChar()
            r5.append(r6)
            java.lang.String r6 = "'"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r11._reportInvalidBase64(r4, r9, r5)
        L_0x0089:
            int r3 = r3 >> 4
            r13.eyd3OXAZgV(r3)
            goto L_0x0006
        L_0x0090:
            int r3 = r3 << 6
            r3 = r3 | r7
            if (r5 < r0) goto L_0x00a4
            boolean r4 = r11.usesPadding()
            if (r4 != 0) goto L_0x00a1
            int r12 = r3 >> 2
            r13.OyIbF7L6XB(r12)
            goto L_0x00c6
        L_0x00a1:
            r11._reportBase64EOF()
        L_0x00a4:
            char r4 = r12.charAt(r5)
            int r5 = r11.decodeBase64Char((char) r4)
            if (r5 >= 0) goto L_0x00b9
            if (r5 == r8) goto L_0x00b3
            r11._reportInvalidBase64(r4, r9, r6)
        L_0x00b3:
            int r3 = r3 >> 2
            r13.OyIbF7L6XB(r3)
            goto L_0x00bf
        L_0x00b9:
            int r3 = r3 << 6
            r3 = r3 | r5
            r13.DxDJysLV5r(r3)
        L_0x00bf:
            int r2 = r2 + 4
            goto L_0x0006
        L_0x00c3:
            r2 = r3
            goto L_0x0008
        L_0x00c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.Base64Variant.decode(java.lang.String, oOOO0O0O.o0OOooO0.Wja3o2vx62):void");
    }

    public int decodeBase64Byte(byte b2) {
        if (b2 <= Byte.MAX_VALUE) {
            return this._asciiToBase64[b2];
        }
        return -1;
    }

    public int decodeBase64Char(char c) {
        if (c <= 127) {
            return this._asciiToBase64[c];
        }
        return -1;
    }

    public String encode(byte[] bArr) {
        return encode(bArr, false);
    }

    public byte encodeBase64BitsAsByte(int i) {
        return this._base64ToAsciiB[i];
    }

    public char encodeBase64BitsAsChar(int i) {
        return this._base64ToAsciiC[i];
    }

    public int encodeBase64Chunk(int i, byte[] bArr, int i2) {
        byte[] bArr2 = this._base64ToAsciiB;
        bArr[i2] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 18) & 63])));
        bArr[i2 + 1] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 12) & 63])));
        bArr[i2 + 2] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 6) & 63])));
        bArr[i2 + 3] = (byte) ((byte) ((byte) ((byte) bArr2[i & 63])));
        return i2 + 4;
    }

    public int encodeBase64Partial(int i, int i2, byte[] bArr, int i3) {
        byte[] bArr2 = this._base64ToAsciiB;
        bArr[i3] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 18) & 63])));
        int i4 = i3 + 2;
        bArr[i3 + 1] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 12) & 63])));
        if (this._usesPadding) {
            byte b2 = (byte) this._paddingChar;
            int i5 = i3 + 3;
            bArr[i4] = (byte) ((byte) ((byte) ((byte) (i2 == 2 ? bArr2[(i >> 6) & 63] : b2))));
            int i6 = i3 + 4;
            bArr[i5] = (byte) ((byte) ((byte) ((byte) b2)));
            return i6;
        } else if (i2 != 2) {
            return i4;
        } else {
            bArr[i4] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 6) & 63])));
            return i3 + 3;
        }
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int getMaxLineLength() {
        return this._maxLineLength;
    }

    public String getName() {
        return this._name;
    }

    public byte getPaddingByte() {
        return (byte) this._paddingChar;
    }

    public char getPaddingChar() {
        return this._paddingChar;
    }

    public int hashCode() {
        return this._name.hashCode();
    }

    public Object readResolve() {
        String str = this._name;
        Base64Variant base64Variant = C4737HISPj7KHQ7.HISPj7KHQ7;
        if (!base64Variant._name.equals(str)) {
            base64Variant = C4737HISPj7KHQ7.Wja3o2vx62;
            if (!base64Variant._name.equals(str)) {
                base64Variant = C4737HISPj7KHQ7.DxDJysLV5r;
                if (!base64Variant._name.equals(str)) {
                    base64Variant = C4737HISPj7KHQ7.eyd3OXAZgV;
                    if (!base64Variant._name.equals(str)) {
                        String OooO00o = str == null ? "<null>" : OooOOO0.OooO00o("'", str, "'");
                        throw new IllegalArgumentException("No Base64Variant with name " + OooO00o);
                    }
                }
            }
        }
        return base64Variant;
    }

    public String toString() {
        return this._name;
    }

    public boolean usesPadding() {
        return this._usesPadding;
    }

    public boolean usesPaddingChar(char c) {
        return c == this._paddingChar;
    }

    public Base64Variant(Base64Variant base64Variant, String str, boolean z, char c, int i) {
        int[] iArr = new int[128];
        this._asciiToBase64 = iArr;
        char[] cArr = new char[64];
        this._base64ToAsciiC = cArr;
        byte[] bArr = new byte[64];
        this._base64ToAsciiB = bArr;
        this._name = str;
        byte[] bArr2 = base64Variant._base64ToAsciiB;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = base64Variant._base64ToAsciiC;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = base64Variant._asciiToBase64;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this._usesPadding = z;
        this._paddingChar = (char) ((char) ((char) ((char) c)));
        this._maxLineLength = i;
    }

    public byte[] decode(String str) throws IllegalArgumentException {
        C4495Wja3o2vx62 wja3o2vx62 = new C4495Wja3o2vx62();
        decode(str, wja3o2vx62);
        return wja3o2vx62.OooOoOO();
    }

    public int decodeBase64Char(int i) {
        if (i <= 127) {
            return this._asciiToBase64[i];
        }
        return -1;
    }

    public String encode(byte[] bArr, boolean z) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z) {
            sb.append('\"');
        }
        int maxLineLength = getMaxLineLength() >> 2;
        int i = 0;
        while (i <= length - 3) {
            encodeBase64Chunk(sb, (((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[i] << 8)) << 8) | (bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            maxLineLength--;
            if (maxLineLength <= 0) {
                sb.append('\\');
                sb.append('n');
                maxLineLength = getMaxLineLength() >> 2;
            }
            i += 3;
        }
        int i2 = length - i;
        if (i2 > 0) {
            int i3 = bArr[i] << 16;
            if (i2 == 2) {
                i3 |= (bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
            }
            encodeBase64Partial(sb, i3, i2);
        }
        if (z) {
            sb.append('\"');
        }
        return sb.toString();
    }

    public int encodeBase64Chunk(int i, char[] cArr, int i2) {
        char[] cArr2 = this._base64ToAsciiC;
        cArr[i2] = (char) ((char) ((char) ((char) cArr2[(i >> 18) & 63])));
        cArr[i2 + 1] = (char) ((char) ((char) ((char) cArr2[(i >> 12) & 63])));
        cArr[i2 + 2] = (char) ((char) ((char) ((char) cArr2[(i >> 6) & 63])));
        cArr[i2 + 3] = (char) ((char) ((char) ((char) cArr2[i & 63])));
        return i2 + 4;
    }

    public int encodeBase64Partial(int i, int i2, char[] cArr, int i3) {
        char[] cArr2 = this._base64ToAsciiC;
        cArr[i3] = (char) ((char) ((char) ((char) cArr2[(i >> 18) & 63])));
        int i4 = i3 + 2;
        cArr[i3 + 1] = (char) ((char) ((char) ((char) cArr2[(i >> 12) & 63])));
        if (this._usesPadding) {
            int i5 = i3 + 3;
            cArr[i4] = (char) ((char) ((char) ((char) (i2 == 2 ? cArr2[(i >> 6) & 63] : this._paddingChar))));
            int i6 = i3 + 4;
            cArr[i5] = (char) ((char) ((char) ((char) this._paddingChar)));
            return i6;
        } else if (i2 != 2) {
            return i4;
        } else {
            cArr[i4] = (char) ((char) ((char) ((char) cArr2[(i >> 6) & 63])));
            return i3 + 3;
        }
    }

    public boolean usesPaddingChar(int i) {
        return i == this._paddingChar;
    }

    public Base64Variant(String str, String str2, boolean z, char c, int i) {
        int[] iArr = new int[128];
        this._asciiToBase64 = iArr;
        char[] cArr = new char[64];
        this._base64ToAsciiC = cArr;
        this._base64ToAsciiB = new byte[64];
        this._name = str;
        this._usesPadding = z;
        this._paddingChar = (char) ((char) ((char) ((char) c)));
        this._maxLineLength = i;
        int length = str2.length();
        if (length == 64) {
            str2.getChars(0, length, cArr, 0);
            Arrays.fill(iArr, -1);
            for (int i2 = 0; i2 < length; i2++) {
                char c2 = this._base64ToAsciiC[i2];
                this._base64ToAsciiB[i2] = (byte) ((byte) ((byte) ((byte) ((byte) c2))));
                this._asciiToBase64[c2] = i2;
            }
            if (z) {
                this._asciiToBase64[c] = -2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooOO0(length, "Base64Alphabet length must be exactly 64 (was ", ")").toString());
    }

    public void encodeBase64Chunk(StringBuilder sb, int i) {
        sb.append(this._base64ToAsciiC[(i >> 18) & 63]);
        sb.append(this._base64ToAsciiC[(i >> 12) & 63]);
        sb.append(this._base64ToAsciiC[(i >> 6) & 63]);
        sb.append(this._base64ToAsciiC[i & 63]);
    }

    public void encodeBase64Partial(StringBuilder sb, int i, int i2) {
        char c;
        sb.append(this._base64ToAsciiC[(i >> 18) & 63]);
        sb.append(this._base64ToAsciiC[(i >> 12) & 63]);
        if (this._usesPadding) {
            sb.append(i2 == 2 ? this._base64ToAsciiC[(i >> 6) & 63] : this._paddingChar);
            c = this._paddingChar;
        } else if (i2 == 2) {
            c = this._base64ToAsciiC[(i >> 6) & 63];
        } else {
            return;
        }
        sb.append(c);
    }
}
