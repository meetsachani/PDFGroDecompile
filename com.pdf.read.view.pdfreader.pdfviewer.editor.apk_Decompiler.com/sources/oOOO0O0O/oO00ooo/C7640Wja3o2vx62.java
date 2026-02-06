package oOOO0O0O.oO00ooo;

import com.artifex.sonui.editor.R;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import javax.security.auth.x500.X500Principal;

/* renamed from: oOOO0O0O.oO00ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7640Wja3o2vx62 {
    private int beg;
    private char[] chars;
    private int cur;
    private final String dn;
    private int end;
    private final int length;
    private int pos;

    public C7640Wja3o2vx62(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.dn = name;
        this.length = name.length();
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0015 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String DxDJysLV5r() {
        /*
            r6 = this;
        L_0x0000:
            int r0 = r6.pos
            int r1 = r6.length
            r2 = 32
            if (r0 >= r1) goto L_0x0013
            char[] r3 = r6.chars
            char r3 = r3[r0]
            if (r3 != r2) goto L_0x0013
            int r0 = r0 + 1
            r6.pos = r0
            goto L_0x0000
        L_0x0013:
            if (r0 != r1) goto L_0x0017
            r0 = 0
            return r0
        L_0x0017:
            r6.beg = r0
            int r0 = r0 + 1
            r6.pos = r0
        L_0x001d:
            int r0 = r6.pos
            int r1 = r6.length
            r3 = 61
            if (r0 >= r1) goto L_0x0032
            char[] r4 = r6.chars
            char r4 = r4[r0]
            if (r4 == r3) goto L_0x0032
            if (r4 == r2) goto L_0x0032
            int r0 = r0 + 1
            r6.pos = r0
            goto L_0x001d
        L_0x0032:
            java.lang.String r4 = "Unexpected end of DN: "
            if (r0 >= r1) goto L_0x00d0
            r6.end = r0
            char[] r1 = r6.chars
            char r0 = r1[r0]
            if (r0 != r2) goto L_0x006e
        L_0x003e:
            int r0 = r6.pos
            int r1 = r6.length
            if (r0 >= r1) goto L_0x0051
            char[] r5 = r6.chars
            char r5 = r5[r0]
            if (r5 == r3) goto L_0x0051
            if (r5 != r2) goto L_0x0051
            int r0 = r0 + 1
            r6.pos = r0
            goto L_0x003e
        L_0x0051:
            char[] r5 = r6.chars
            char r5 = r5[r0]
            if (r5 != r3) goto L_0x005a
            if (r0 == r1) goto L_0x005a
            goto L_0x006e
        L_0x005a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            java.lang.String r2 = r6.dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x006e:
            int r0 = r6.pos
            int r0 = r0 + 1
            r6.pos = r0
        L_0x0074:
            int r0 = r6.pos
            int r1 = r6.length
            if (r0 >= r1) goto L_0x0085
            char[] r1 = r6.chars
            char r1 = r1[r0]
            if (r1 != r2) goto L_0x0085
            int r0 = r0 + 1
            r6.pos = r0
            goto L_0x0074
        L_0x0085:
            int r0 = r6.end
            int r1 = r6.beg
            int r2 = r0 - r1
            r3 = 4
            if (r2 <= r3) goto L_0x00c5
            char[] r2 = r6.chars
            int r4 = r1 + 3
            char r4 = r2[r4]
            r5 = 46
            if (r4 != r5) goto L_0x00c5
            char r4 = r2[r1]
            r5 = 79
            if (r4 == r5) goto L_0x00a2
            r5 = 111(0x6f, float:1.56E-43)
            if (r4 != r5) goto L_0x00c5
        L_0x00a2:
            int r4 = r1 + 1
            char r4 = r2[r4]
            r5 = 73
            if (r4 == r5) goto L_0x00b2
            int r4 = r1 + 1
            char r4 = r2[r4]
            r5 = 105(0x69, float:1.47E-43)
            if (r4 != r5) goto L_0x00c5
        L_0x00b2:
            int r4 = r1 + 2
            char r4 = r2[r4]
            r5 = 68
            if (r4 == r5) goto L_0x00c2
            int r4 = r1 + 2
            char r2 = r2[r4]
            r4 = 100
            if (r2 != r4) goto L_0x00c5
        L_0x00c2:
            int r1 = r1 + r3
            r6.beg = r1
        L_0x00c5:
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.chars
            int r3 = r6.beg
            int r0 = r0 - r3
            r1.<init>(r2, r3, r0)
            return r1
        L_0x00d0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            java.lang.String r2 = r6.dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo.C7640Wja3o2vx62.DxDJysLV5r():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0084, code lost:
        r5 = r13.beg;
        r3 = new java.lang.String(r4, r5, r13.end - r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String HISPj7KHQ7() {
        /*
            r13 = this;
            r0 = 0
            r13.pos = r0
            r13.beg = r0
            r13.end = r0
            r13.cur = r0
            java.lang.String r1 = r13.dn
            char[] r1 = r1.toCharArray()
            r13.chars = r1
            java.lang.String r1 = r13.DxDJysLV5r()
            r2 = 0
            if (r1 != 0) goto L_0x0019
            return r2
        L_0x0019:
            int r3 = r13.pos
            int r4 = r13.length
            if (r3 != r4) goto L_0x0020
            return r2
        L_0x0020:
            char[] r5 = r13.chars
            char r5 = r5[r3]
            r6 = 32
            java.lang.String r7 = "Unexpected end of DN: "
            r8 = 92
            r9 = 34
            r10 = 59
            r11 = 44
            r12 = 43
            if (r5 == r9) goto L_0x0171
            r9 = 35
            if (r5 == r9) goto L_0x00d5
            if (r5 == r12) goto L_0x00d1
            if (r5 == r11) goto L_0x00d1
            if (r5 == r10) goto L_0x00d1
            r13.beg = r3
            r13.end = r3
        L_0x0042:
            int r3 = r13.pos
            int r4 = r13.length
            if (r3 < r4) goto L_0x0056
            java.lang.String r3 = new java.lang.String
            char[] r4 = r13.chars
            int r5 = r13.beg
            int r6 = r13.end
            int r6 = r6 - r5
            r3.<init>(r4, r5, r6)
            goto L_0x01a6
        L_0x0056:
            char[] r4 = r13.chars
            char r5 = r4[r3]
            if (r5 == r6) goto L_0x0090
            if (r5 == r10) goto L_0x0084
            if (r5 == r8) goto L_0x0071
            if (r5 == r12) goto L_0x0084
            if (r5 == r11) goto L_0x0084
            int r7 = r13.end
            int r9 = r7 + 1
            r13.end = r9
            r4[r7] = r5
            int r3 = r3 + 1
            r13.pos = r3
            goto L_0x0042
        L_0x0071:
            int r3 = r13.end
            int r5 = r3 + 1
            r13.end = r5
            char r5 = r13.eyd3OXAZgV()
            r4[r3] = r5
            int r3 = r13.pos
            int r3 = r3 + 1
            r13.pos = r3
            goto L_0x0042
        L_0x0084:
            java.lang.String r3 = new java.lang.String
            int r5 = r13.beg
            int r6 = r13.end
            int r6 = r6 - r5
            r3.<init>(r4, r5, r6)
            goto L_0x01a6
        L_0x0090:
            int r5 = r13.end
            r13.cur = r5
            int r3 = r3 + 1
            r13.pos = r3
            int r3 = r5 + 1
            r13.end = r3
            r4[r5] = r6
        L_0x009e:
            int r3 = r13.pos
            int r4 = r13.length
            if (r3 >= r4) goto L_0x00b7
            char[] r5 = r13.chars
            char r7 = r5[r3]
            if (r7 != r6) goto L_0x00b7
            int r4 = r13.end
            int r7 = r4 + 1
            r13.end = r7
            r5[r4] = r6
            int r3 = r3 + 1
            r13.pos = r3
            goto L_0x009e
        L_0x00b7:
            if (r3 == r4) goto L_0x00c3
            char[] r4 = r13.chars
            char r3 = r4[r3]
            if (r3 == r11) goto L_0x00c3
            if (r3 == r12) goto L_0x00c3
            if (r3 != r10) goto L_0x0042
        L_0x00c3:
            java.lang.String r3 = new java.lang.String
            char[] r4 = r13.chars
            int r5 = r13.beg
            int r6 = r13.cur
            int r6 = r6 - r5
            r3.<init>(r4, r5, r6)
            goto L_0x01a6
        L_0x00d1:
            java.lang.String r3 = ""
            goto L_0x01a6
        L_0x00d5:
            int r5 = r3 + 4
            if (r5 >= r4) goto L_0x015d
            r13.beg = r3
            int r3 = r3 + 1
            r13.pos = r3
        L_0x00df:
            int r3 = r13.pos
            int r4 = r13.length
            if (r3 == r4) goto L_0x011b
            char[] r4 = r13.chars
            char r5 = r4[r3]
            if (r5 == r12) goto L_0x011b
            if (r5 == r11) goto L_0x011b
            if (r5 != r10) goto L_0x00f0
            goto L_0x011b
        L_0x00f0:
            if (r5 != r6) goto L_0x0109
            r13.end = r3
            int r3 = r3 + 1
            r13.pos = r3
        L_0x00f8:
            int r3 = r13.pos
            int r4 = r13.length
            if (r3 >= r4) goto L_0x011d
            char[] r4 = r13.chars
            char r4 = r4[r3]
            if (r4 != r6) goto L_0x011d
            int r3 = r3 + 1
            r13.pos = r3
            goto L_0x00f8
        L_0x0109:
            r8 = 65
            if (r5 < r8) goto L_0x0116
            r8 = 70
            if (r5 > r8) goto L_0x0116
            int r5 = r5 + 32
            char r5 = (char) r5
            r4[r3] = r5
        L_0x0116:
            int r3 = r3 + 1
            r13.pos = r3
            goto L_0x00df
        L_0x011b:
            r13.end = r3
        L_0x011d:
            int r3 = r13.end
            int r4 = r13.beg
            int r3 = r3 - r4
            r5 = 5
            if (r3 < r5) goto L_0x0149
            r5 = r3 & 1
            if (r5 == 0) goto L_0x0149
            int r5 = r3 / 2
            byte[] r6 = new byte[r5]
            int r4 = r4 + 1
            r7 = r0
        L_0x0130:
            if (r7 >= r5) goto L_0x013e
            int r8 = r13.Wja3o2vx62(r4)
            byte r8 = (byte) r8
            r6[r7] = r8
            int r4 = r4 + 2
            int r7 = r7 + 1
            goto L_0x0130
        L_0x013e:
            java.lang.String r4 = new java.lang.String
            char[] r5 = r13.chars
            int r6 = r13.beg
            r4.<init>(r5, r6, r3)
            r3 = r4
            goto L_0x01a6
        L_0x0149:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            java.lang.String r2 = r13.dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x015d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            java.lang.String r2 = r13.dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0171:
            int r3 = r3 + 1
            r13.pos = r3
            r13.beg = r3
            r13.end = r3
        L_0x0179:
            int r3 = r13.pos
            int r4 = r13.length
            if (r3 == r4) goto L_0x0215
            char[] r4 = r13.chars
            char r5 = r4[r3]
            if (r5 != r9) goto L_0x01f8
            int r3 = r3 + 1
            r13.pos = r3
        L_0x0189:
            int r3 = r13.pos
            int r4 = r13.length
            if (r3 >= r4) goto L_0x019a
            char[] r4 = r13.chars
            char r4 = r4[r3]
            if (r4 != r6) goto L_0x019a
            int r3 = r3 + 1
            r13.pos = r3
            goto L_0x0189
        L_0x019a:
            java.lang.String r3 = new java.lang.String
            char[] r4 = r13.chars
            int r5 = r13.beg
            int r6 = r13.end
            int r6 = r6 - r5
            r3.<init>(r4, r5, r6)
        L_0x01a6:
            java.lang.String r4 = "cn"
            boolean r1 = r4.equalsIgnoreCase(r1)
            if (r1 == 0) goto L_0x01af
            return r3
        L_0x01af:
            int r1 = r13.pos
            int r3 = r13.length
            if (r1 < r3) goto L_0x01b6
            return r2
        L_0x01b6:
            char[] r3 = r13.chars
            char r3 = r3[r1]
            java.lang.String r4 = "Malformed DN: "
            if (r3 == r11) goto L_0x01d8
            if (r3 != r10) goto L_0x01c1
            goto L_0x01d8
        L_0x01c1:
            if (r3 != r12) goto L_0x01c4
            goto L_0x01d8
        L_0x01c4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            java.lang.String r2 = r13.dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01d8:
            int r1 = r1 + 1
            r13.pos = r1
            java.lang.String r1 = r13.DxDJysLV5r()
            if (r1 == 0) goto L_0x01e4
            goto L_0x0019
        L_0x01e4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            java.lang.String r2 = r13.dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01f8:
            if (r5 != r8) goto L_0x0203
            int r3 = r13.end
            char r5 = r13.eyd3OXAZgV()
            r4[r3] = r5
            goto L_0x0207
        L_0x0203:
            int r3 = r13.end
            r4[r3] = r5
        L_0x0207:
            int r3 = r13.pos
            int r3 = r3 + 1
            r13.pos = r3
            int r3 = r13.end
            int r3 = r3 + 1
            r13.end = r3
            goto L_0x0179
        L_0x0215:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            java.lang.String r2 = r13.dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo.C7640Wja3o2vx62.HISPj7KHQ7():java.lang.String");
    }

    public final int Wja3o2vx62(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.length) {
            char[] cArr = this.chars;
            char c = cArr[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.dn);
            } else {
                i2 = c - '7';
            }
            char c2 = cArr[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.dn);
            } else {
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.dn);
    }

    public final char eyd3OXAZgV() {
        int i;
        int i2 = this.pos + 1;
        this.pos = i2;
        if (i2 != this.length) {
            char c = this.chars[i2];
            if (!(c == ' ' || c == '%' || c == '\\' || c == '_' || c == '\"' || c == '#')) {
                switch (c) {
                    case '*':
                    case '+':
                    case ',':
                        break;
                    default:
                        switch (c) {
                            case R.styleable.AppCompatTheme_dialogCornerRadius:
                            case '<':
                            case R.styleable.AppCompatTheme_dialogTheme:
                            case '>':
                                break;
                            default:
                                int Wja3o2vx62 = Wja3o2vx62(i2);
                                this.pos++;
                                if (Wja3o2vx62 >= 128) {
                                    if (Wja3o2vx62 >= 192 && Wja3o2vx62 <= 247) {
                                        if (Wja3o2vx62 <= 223) {
                                            Wja3o2vx62 &= 31;
                                            i = 1;
                                        } else if (Wja3o2vx62 <= 239) {
                                            Wja3o2vx62 &= 15;
                                            i = 2;
                                        } else {
                                            Wja3o2vx62 &= 7;
                                            i = 3;
                                        }
                                        int i3 = 0;
                                        while (i3 < i) {
                                            int i4 = this.pos;
                                            int i5 = i4 + 1;
                                            this.pos = i5;
                                            if (i5 != this.length && this.chars[i5] == '\\') {
                                                int i6 = i4 + 2;
                                                this.pos = i6;
                                                int Wja3o2vx622 = Wja3o2vx62(i6);
                                                this.pos++;
                                                if ((Wja3o2vx622 & PsExtractor.AUDIO_STREAM) == 128) {
                                                    Wja3o2vx62 = (Wja3o2vx62 << 6) + (Wja3o2vx622 & 63);
                                                    i3++;
                                                }
                                            }
                                        }
                                    }
                                    return '?';
                                }
                                return (char) Wja3o2vx62;
                        }
                }
            }
            return c;
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    }
}
