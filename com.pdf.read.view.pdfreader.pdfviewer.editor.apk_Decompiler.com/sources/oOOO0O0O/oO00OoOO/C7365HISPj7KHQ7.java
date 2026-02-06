package oOOO0O0O.oO00OoOo;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9555BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9560OooO0O0;
import oOOO0O0O.oOOoOOO0.C9561OooO0OO;
import oOOO0O0O.oOOoOOO0.C9562OooO0Oo;
import oOOO0O0O.oOOoOOO0.C9564OooO0o0;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;
import oOOO0O0O.oOOoOOO0.C9576eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO00OoOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7365HISPj7KHQ7 {
    private static final byte ASCII_NINE = 57;
    private static final byte ASCII_SPACE = 32;
    private static final byte ASCII_ZERO = 48;
    private static final String FALSE = "false";
    private static final long GENERATION_NUMBER_THRESHOLD = 65535;
    private static final String NULL = "null";
    private static final long OBJECT_NUMBER_THRESHOLD = 10000000000L;
    private static final String TRUE = "true";
    public static final int eyd3OXAZgV = Long.toString(Long.MAX_VALUE).length();
    public final C7369OooO0Oo HISPj7KHQ7;
    public C9555BsUTWEAMAI Wja3o2vx62;
    private final CharsetDecoder utf8Decoder = C7421HISPj7KHQ7.R7N8DF4OVS.newDecoder();

    public C7365HISPj7KHQ7(C7369OooO0Oo oooO0Oo) {
        this.HISPj7KHQ7 = oooO0Oo;
    }

    public static boolean BsUTWEAMAI(int i) {
        return i == 32 || i == 13 || i == 10 || i == 9 || i == 62 || i == 60 || i == 91 || i == 47 || i == 93 || i == 41 || i == 40 || i == 0 || i == 12 || i == 37;
    }

    public static boolean DxDJysLV5r(int i) {
        return i >= 48 && i <= 57;
    }

    public static boolean R7N8DF4OVS(char c) {
        return DxDJysLV5r(c) || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
    }

    public static boolean cWbN6pumKk(int i) {
        return i == 0 || i == 9 || i == 12 || i == 10 || i == 13 || i == 32;
    }

    public final int HISPj7KHQ7(int i) {
        byte b2;
        byte[] bArr = new byte[3];
        C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        int read = oooO0Oo.read(bArr);
        if (read == 3 && bArr[0] == 13 && (((b2 = bArr[1]) == 10 && bArr[2] == 47) || bArr[2] == 62 || b2 == 47 || b2 == 62)) {
            i = 0;
        }
        if (read > 0) {
            oooO0Oo.OooOO0O(read, bArr);
        }
        return i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String OooO() {
        /*
            r6 = this;
            r6.OooOO0O()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            oOOO0O0O.oO00OoOo.OooO0Oo r1 = r6.HISPj7KHQ7
            int r2 = r1.read()
        L_0x000e:
            char r3 = (char) r2
            boolean r4 = BsUTWEAMAI(r3)
            r5 = -1
            if (r4 != 0) goto L_0x0020
            if (r2 == r5) goto L_0x0020
            r0.append(r3)
            int r2 = r1.read()
            goto L_0x000e
        L_0x0020:
            if (r2 == r5) goto L_0x0025
            r1.unread((int) r2)
        L_0x0025:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.OooO():java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:111:0x01b1  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x01b6 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOOoOOO0.C9558OooO OooO00o() {
        /*
            r16 = this;
            r1 = r16
            r0 = -1
            oOOO0O0O.oO00OoOo.OooO0Oo r2 = r1.HISPj7KHQ7
            int r3 = r2.read()
            char r3 = (char) r3
            r4 = 60
            r5 = 12
            r6 = 9
            r7 = 48
            r8 = 1
            r9 = 8
            r10 = 13
            r11 = 10
            if (r3 != r4) goto L_0x00cc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        L_0x0020:
            int r3 = r2.read()
            char r4 = (char) r3
            boolean r12 = R7N8DF4OVS(r4)
            if (r12 == 0) goto L_0x002f
            r0.append(r4)
            goto L_0x0020
        L_0x002f:
            r4 = 62
            if (r3 != r4) goto L_0x0034
            goto L_0x0061
        L_0x0034:
            java.lang.String r12 = "Missing closing bracket for hex string. Reached EOS."
            if (r3 < 0) goto L_0x00c6
            r13 = 32
            if (r3 == r13) goto L_0x0020
            if (r3 == r11) goto L_0x0020
            if (r3 == r6) goto L_0x0020
            if (r3 == r10) goto L_0x0020
            if (r3 == r9) goto L_0x0020
            if (r3 != r5) goto L_0x0047
            goto L_0x0020
        L_0x0047:
            int r3 = r0.length()
            int r3 = r3 % 2
            if (r3 == 0) goto L_0x0057
            int r3 = r0.length()
            int r3 = r3 - r8
            r0.deleteCharAt(r3)
        L_0x0057:
            int r3 = r2.read()
            if (r3 == r4) goto L_0x005f
            if (r3 >= 0) goto L_0x0057
        L_0x005f:
            if (r3 < 0) goto L_0x00c0
        L_0x0061:
            java.lang.String r2 = r0.toString()
            boolean r0 = oOOO0O0O.oOOoOOO0.C9558OooO.o0000OO0
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = r2.trim()
            r4.<init>(r0)
            int r0 = r4.length()
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0080
            r4.append(r7)
        L_0x0080:
            int r5 = r4.length()
            r0 = 0
        L_0x0085:
            if (r0 >= r5) goto L_0x00b6
            int r6 = r0 + 2
            java.lang.String r0 = r4.substring(r0, r6)     // Catch:{ NumberFormatException -> 0x0097 }
            r7 = 16
            int r0 = java.lang.Integer.parseInt(r0, r7)     // Catch:{ NumberFormatException -> 0x0097 }
            r3.write(r0)     // Catch:{ NumberFormatException -> 0x0097 }
            goto L_0x00a8
        L_0x0097:
            r0 = move-exception
            boolean r7 = oOOO0O0O.oOOoOOO0.C9558OooO.o0000OO0
            if (r7 == 0) goto L_0x00aa
            java.lang.String r0 = "PdfBox-Android"
            java.lang.String r7 = "Encountered a malformed hex string"
            android.util.Log.w(r0, r7)
            r0 = 63
            r3.write(r0)
        L_0x00a8:
            r0 = r6
            goto L_0x0085
        L_0x00aa:
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r4 = "Invalid hex string: "
            java.lang.String r2 = r4.concat(r2)
            r3.<init>(r2, r0)
            throw r3
        L_0x00b6:
            oOOO0O0O.oOOoOOO0.OooO r0 = new oOOO0O0O.oOOoOOO0.OooO
            byte[] r2 = r3.toByteArray()
            r0.<init>((byte[]) r2)
            return r0
        L_0x00c0:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r12)
            throw r0
        L_0x00c6:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r12)
            throw r0
        L_0x00cc:
            r4 = 40
            if (r3 != r4) goto L_0x01c8
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            int r12 = r2.read()
            r13 = r8
        L_0x00da:
            if (r13 <= 0) goto L_0x01b9
            if (r12 == r0) goto L_0x01b9
            char r12 = (char) r12
            r14 = 41
            if (r12 != r14) goto L_0x00f1
            int r13 = r13 + r0
            int r13 = r1.HISPj7KHQ7(r13)
            if (r13 == 0) goto L_0x00ed
            r3.write(r12)
        L_0x00ed:
            r8 = -2
            r12 = -2
            goto L_0x01ae
        L_0x00f1:
            if (r12 != r4) goto L_0x00f8
            int r13 = r13 + r8
            r3.write(r12)
            goto L_0x00ed
        L_0x00f8:
            r8 = 92
            if (r12 != r8) goto L_0x01a9
            int r12 = r2.read()
            char r12 = (char) r12
            if (r12 == r11) goto L_0x0196
            if (r12 == r10) goto L_0x0196
            if (r12 == r8) goto L_0x0192
            r15 = 98
            if (r12 == r15) goto L_0x018e
            r15 = 102(0x66, float:1.43E-43)
            if (r12 == r15) goto L_0x018a
            r15 = 110(0x6e, float:1.54E-43)
            if (r12 == r15) goto L_0x0186
            r15 = 114(0x72, float:1.6E-43)
            if (r12 == r15) goto L_0x0182
            r15 = 116(0x74, float:1.63E-43)
            if (r12 == r15) goto L_0x017e
            if (r12 == r4) goto L_0x0192
            if (r12 == r14) goto L_0x016f
            switch(r12) {
                case 48: goto L_0x0126;
                case 49: goto L_0x0126;
                case 50: goto L_0x0126;
                case 51: goto L_0x0126;
                case 52: goto L_0x0126;
                case 53: goto L_0x0126;
                case 54: goto L_0x0126;
                case 55: goto L_0x0126;
                default: goto L_0x0122;
            }
        L_0x0122:
            r3.write(r12)
            goto L_0x017c
        L_0x0126:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r12)
            int r12 = r2.read()
            char r14 = (char) r12
            if (r14 < r7) goto L_0x0149
            r15 = 55
            if (r14 > r15) goto L_0x0149
            r8.append(r14)
            int r12 = r2.read()
            char r14 = (char) r12
            if (r14 < r7) goto L_0x0149
            if (r14 > r15) goto L_0x0149
            r8.append(r14)
            r12 = -2
        L_0x0149:
            java.lang.String r14 = r8.toString()     // Catch:{ NumberFormatException -> 0x0155 }
            int r8 = java.lang.Integer.parseInt(r14, r9)     // Catch:{ NumberFormatException -> 0x0155 }
            r3.write(r8)
            goto L_0x01a7
        L_0x0155:
            r0 = move-exception
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Error: Expected octal character, actual='"
            r3.<init>(r4)
            r3.append(r8)
            java.lang.String r4 = "'"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x016f:
            int r13 = r1.HISPj7KHQ7(r13)
            if (r13 == 0) goto L_0x0179
            r3.write(r12)
            goto L_0x017c
        L_0x0179:
            r3.write(r8)
        L_0x017c:
            r12 = -2
            goto L_0x01a7
        L_0x017e:
            r3.write(r6)
            goto L_0x017c
        L_0x0182:
            r3.write(r10)
            goto L_0x017c
        L_0x0186:
            r3.write(r11)
            goto L_0x017c
        L_0x018a:
            r3.write(r5)
            goto L_0x017c
        L_0x018e:
            r3.write(r9)
            goto L_0x017c
        L_0x0192:
            r3.write(r12)
            goto L_0x017c
        L_0x0196:
            int r8 = r2.read()
            r12 = r8
        L_0x019b:
            if (r11 != r12) goto L_0x019e
            goto L_0x01a0
        L_0x019e:
            if (r10 != r12) goto L_0x01a7
        L_0x01a0:
            if (r12 == r0) goto L_0x01a7
            int r12 = r2.read()
            goto L_0x019b
        L_0x01a7:
            r8 = -2
            goto L_0x01ae
        L_0x01a9:
            r3.write(r12)
            goto L_0x00ed
        L_0x01ae:
            if (r12 == r8) goto L_0x01b1
            goto L_0x01b6
        L_0x01b1:
            int r8 = r2.read()
            r12 = r8
        L_0x01b6:
            r8 = 1
            goto L_0x00da
        L_0x01b9:
            if (r12 == r0) goto L_0x01be
            r2.unread((int) r12)
        L_0x01be:
            oOOO0O0O.oOOoOOO0.OooO r0 = new oOOO0O0O.oOOoOOO0.OooO
            byte[] r2 = r3.toByteArray()
            r0.<init>((byte[]) r2)
            return r0
        L_0x01c8:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "parseCOSString string should start with '(' or '<' and not '"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = "' at offset "
            r4.append(r3)
            long r2 = r2.getPosition()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.OooO00o():oOOO0O0O.oOOoOOO0.OooO");
    }

    public final C9574Wja3o2vx62 OooO0O0() {
        OooOO0O();
        C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        char peek = (char) oooO0Oo.peek();
        if (peek == '(') {
            return OooO00o();
        }
        if (peek == '/') {
            return OyIbF7L6XB();
        }
        if (peek == '<') {
            int read = oooO0Oo.read();
            char peek2 = (char) oooO0Oo.peek();
            oooO0Oo.unread(read);
            return peek2 == '<' ? SJowARcXwM() : OooO00o();
        } else if (peek == 'R') {
            oooO0Oo.read();
            return new C9562OooO0Oo((C9574Wja3o2vx62) null);
        } else if (peek == '[') {
            long position = oooO0Oo.getPosition();
            OooO0OO('[');
            C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
            OooOO0O();
            while (true) {
                int peek3 = oooO0Oo.peek();
                if (peek3 <= 0 || ((char) peek3) == ']') {
                    oooO0Oo.read();
                    OooOO0O();
                } else {
                    C9574Wja3o2vx62 OooO0O0 = OooO0O0();
                    if (OooO0O0 instanceof C9562OooO0Oo) {
                        if (hISPj7KHQ7.size() > 0 && (hISPj7KHQ7.Oooo0o0(hISPj7KHQ7.size() - 1) instanceof C9571OyIbF7L6XB)) {
                            C9571OyIbF7L6XB oyIbF7L6XB = (C9571OyIbF7L6XB) hISPj7KHQ7.o0OOO0o(hISPj7KHQ7.size() - 1);
                            if (hISPj7KHQ7.size() > 0 && (hISPj7KHQ7.Oooo0o0(hISPj7KHQ7.size() - 1) instanceof C9571OyIbF7L6XB)) {
                                OooO0O0 = Wja3o2vx62(new C9564OooO0o0(((C9571OyIbF7L6XB) hISPj7KHQ7.o0OOO0o(hISPj7KHQ7.size() - 1)).Oooo000(), oyIbF7L6XB.OooOoOO()));
                            }
                        }
                        OooO0O0 = null;
                    }
                    if (OooO0O0 == null) {
                        Log.w("PdfBox-Android", "Corrupt array element at offset " + oooO0Oo.getPosition() + ", start offset: " + position);
                        String OooO = OooO();
                        if (OooO.isEmpty() && oooO0Oo.peek() == 91) {
                            break;
                        }
                        oooO0Oo.unread(OooO.getBytes(C7421HISPj7KHQ7.DxDJysLV5r));
                        if ("endobj".equals(OooO) || "endstream".equals(OooO)) {
                            break;
                        }
                    } else {
                        hISPj7KHQ7.OooOoOO(OooO0O0);
                    }
                    OooOO0O();
                }
            }
            return hISPj7KHQ7;
        } else if (peek == 'f') {
            String str = new String(oooO0Oo.BsUTWEAMAI(5), C7421HISPj7KHQ7.DxDJysLV5r);
            if (str.equals("false")) {
                return C9576eyd3OXAZgV.o0000OOo;
            }
            throw new IOException("expected false actual='" + str + "' " + oooO0Oo + "' at offset " + oooO0Oo.getPosition());
        } else if (peek == 'n') {
            OooO0Oo(NULL.toCharArray());
            return C9560OooO0O0.o0000OO;
        } else if (peek == 't') {
            String str2 = new String(oooO0Oo.BsUTWEAMAI(4), C7421HISPj7KHQ7.DxDJysLV5r);
            if (str2.equals("true")) {
                return C9576eyd3OXAZgV.o0000OOO;
            }
            throw new IOException("expected true actual='" + str2 + "' " + oooO0Oo + "' at offset " + oooO0Oo.getPosition());
        } else if (peek == 65535) {
            return null;
        } else {
            if (Character.isDigit(peek) || peek == '-' || peek == '+' || peek == '.') {
                StringBuilder sb = new StringBuilder();
                int read2 = oooO0Oo.read();
                while (true) {
                    char c = (char) read2;
                    if (!Character.isDigit(c) && c != '-' && c != '+' && c != '.' && c != 'E' && c != 'e') {
                        break;
                    }
                    sb.append(c);
                    read2 = oooO0Oo.read();
                }
                if (read2 != -1) {
                    oooO0Oo.unread(read2);
                }
                return C9561OooO0OO.OooOo0o(sb.toString());
            }
            long position2 = oooO0Oo.getPosition();
            String OooO2 = OooO();
            if (!OooO2.isEmpty()) {
                if ("endobj".equals(OooO2) || "endstream".equals(OooO2)) {
                    oooO0Oo.unread(OooO2.getBytes(C7421HISPj7KHQ7.DxDJysLV5r));
                } else {
                    StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Skipped unexpected dir object = '", OooO2, "' at offset ");
                    OooOOO0.append(oooO0Oo.getPosition());
                    OooOOO0.append(" (start offset: ");
                    OooOOO0.append(position2);
                    OooOOO0.append(")");
                    Log.w("PdfBox-Android", OooOOO0.toString());
                }
                return null;
            }
            int peek4 = oooO0Oo.peek();
            throw new IOException("Unknown dir object c='" + peek + "' cInt=" + peek + " peek='" + ((char) peek4) + "' peekInt=" + peek4 + " at offset " + oooO0Oo.getPosition() + " (start offset: " + position2 + ")");
        }
    }

    public final void OooO0OO(char c) {
        C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        char read = (char) oooO0Oo.read();
        if (read != c) {
            throw new IOException("expected='" + c + "' actual='" + read + "' at offset " + oooO0Oo.getPosition());
        }
    }

    public final void OooO0Oo(char[] cArr) {
        OooOO0O();
        int length = cArr.length;
        int i = 0;
        while (i < length) {
            char c = cArr[i];
            C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
            if (oooO0Oo.read() == c) {
                i++;
            } else {
                throw new IOException("Expected string '" + new String(cArr) + "' but missed at character '" + c + "' at offset " + oooO0Oo.getPosition());
            }
        }
        OooOO0O();
    }

    public final String OooO0o() {
        C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        if (!oooO0Oo.R7N8DF4OVS()) {
            StringBuilder sb = new StringBuilder(11);
            while (true) {
                int read = oooO0Oo.read();
                if (read != -1 && 10 != read && 13 != read) {
                    sb.append((char) read);
                } else if (13 == read && 10 == oooO0Oo.peek()) {
                    oooO0Oo.read();
                }
            }
            oooO0Oo.read();
            return sb.toString();
        }
        throw new IOException("Error: End-of-File, expected line at offset " + oooO0Oo.getPosition());
    }

    public final int OooO0o0() {
        OooOO0O();
        StringBuilder OooOO0 = OooOO0();
        try {
            int parseInt = Integer.parseInt(OooOO0.toString());
            if (parseInt >= 0 && ((long) parseInt) <= 65535) {
                return parseInt;
            }
            throw new IOException(OooOOO0.SJowARcXwM("Generation Number '", parseInt, "' has more than 5 digits"));
        } catch (NumberFormatException e) {
            byte[] bytes = OooOO0.toString().getBytes(C7421HISPj7KHQ7.DxDJysLV5r);
            C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
            oooO0Oo.unread(bytes);
            throw new IOException("Error: Expected an integer type at offset " + oooO0Oo.getPosition() + ", instead got '" + OooOO0 + "'", e);
        }
    }

    public final long OooO0oO() {
        OooOO0O();
        StringBuilder OooOO0 = OooOO0();
        try {
            return Long.parseLong(OooOO0.toString());
        } catch (NumberFormatException e) {
            byte[] bytes = OooOO0.toString().getBytes(C7421HISPj7KHQ7.DxDJysLV5r);
            C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
            oooO0Oo.unread(bytes);
            throw new IOException("Error: Expected a long type at offset " + oooO0Oo.getPosition() + ", instead got '" + OooOO0 + "'", e);
        }
    }

    public final long OooO0oo() {
        long OooO0oO = OooO0oO();
        if (OooO0oO >= 0 && OooO0oO < 10000000000L) {
            return OooO0oO;
        }
        throw new IOException(C0810OooO0o.OooO0oO("Object Number '", "' has more than 10 digits or is negative", OooO0oO));
    }

    public final StringBuilder OooOO0() {
        C7369OooO0Oo oooO0Oo;
        StringBuilder sb = new StringBuilder();
        do {
            oooO0Oo = this.HISPj7KHQ7;
            int read = oooO0Oo.read();
            if (read < 48 || read > 57) {
                if (read != -1) {
                    oooO0Oo.unread(read);
                }
                return sb;
            }
            sb.append((char) read);
        } while (sb.length() <= eyd3OXAZgV);
        throw new IOException("Number '" + sb + "' is getting too long, stop reading at offset " + oooO0Oo.getPosition());
    }

    public final void OooOO0O() {
        C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        int read = oooO0Oo.read();
        while (true) {
            if (!cWbN6pumKk(read) && read != 37) {
                break;
            } else if (read == 37) {
                read = oooO0Oo.read();
                while (10 != read && 13 != read && read != -1) {
                    read = oooO0Oo.read();
                }
            } else {
                read = oooO0Oo.read();
            }
        }
        if (read != -1) {
            oooO0Oo.unread(read);
        }
    }

    public final void OooOO0o() {
        C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        int read = oooO0Oo.read();
        while (32 == read) {
            read = oooO0Oo.read();
        }
        if (13 == read) {
            int read2 = oooO0Oo.read();
            if (10 != read2) {
                oooO0Oo.unread(read2);
            }
        } else if (10 != read) {
            oooO0Oo.unread(read);
        }
    }

    public final C9559OooO00o OyIbF7L6XB() {
        String str;
        OooO0OO('/');
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        int read = oooO0Oo.read();
        while (true) {
            if (read == -1) {
                break;
            } else if (read == 35) {
                int read2 = oooO0Oo.read();
                int read3 = oooO0Oo.read();
                char c = (char) read2;
                if (R7N8DF4OVS(c)) {
                    char c2 = (char) read3;
                    if (R7N8DF4OVS(c2)) {
                        String str2 = Character.toString(c) + c2;
                        try {
                            byteArrayOutputStream.write(Integer.parseInt(str2, 16));
                            read2 = oooO0Oo.read();
                            read = read2;
                        } catch (NumberFormatException e) {
                            throw new IOException(OooOOO0.OooO00o("Error: expected hex digit, actual='", str2, "'"), e);
                        }
                    }
                }
                if (read3 == -1 || read2 == -1) {
                    Log.e("PdfBox-Android", "Premature EOF in BaseParser#parseCOSName");
                    read = -1;
                } else {
                    oooO0Oo.unread(read3);
                    byteArrayOutputStream.write(read);
                    read = read2;
                }
            } else if (BsUTWEAMAI(read)) {
                break;
            } else {
                byteArrayOutputStream.write(read);
                read = oooO0Oo.read();
            }
        }
        Log.e("PdfBox-Android", "Premature EOF in BaseParser#parseCOSName");
        read = -1;
        if (read != -1) {
            oooO0Oo.unread(read);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            this.utf8Decoder.decode(ByteBuffer.wrap(byteArray));
            str = new String(byteArray, C7421HISPj7KHQ7.R7N8DF4OVS);
        } catch (CharacterCodingException unused) {
            str = new String(byteArray, C7421HISPj7KHQ7.BsUTWEAMAI);
        }
        return C9559OooO00o.OooOo0o(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01d2, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01d2 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r SJowARcXwM() {
        /*
            r18 = this;
            r0 = r18
            r1 = 60
            r0.OooO0OO(r1)
            r0.OooO0OO(r1)
            r18.OooOO0O()
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r1 = new oOOO0O0O.oOOoOOO0.DxDJysLV5r
            r1.<init>()
            r3 = 0
        L_0x0013:
            r4 = 62
            if (r3 != 0) goto L_0x01d8
            r18.OooOO0O()
            oOOO0O0O.oO00OoOo.OooO0Oo r5 = r0.HISPj7KHQ7
            int r6 = r5.peek()
            char r6 = (char) r6
            r7 = 1
            if (r6 != r4) goto L_0x0026
            r3 = r7
            goto L_0x0013
        L_0x0026:
            java.lang.String r8 = "PdfBox-Android"
            r9 = 47
            if (r6 != r9) goto L_0x0140
            oOOO0O0O.oOOoOOO0.OooO00o r4 = r18.OyIbF7L6XB()
            if (r4 == 0) goto L_0x003c
            java.lang.String r6 = r4.OooOOOo()
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0051
        L_0x003c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Empty COSName at offset "
            r6.<init>(r7)
            long r9 = r5.getPosition()
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            android.util.Log.w(r8, r6)
        L_0x0051:
            long r6 = r5.getPosition()
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r9 = r18.OooO0O0()
            r18.OooOO0O()
            boolean r10 = r9 instanceof oOOO0O0O.oOOoOOO0.C9561OooO0OO
            if (r10 == 0) goto L_0x00f9
            boolean r10 = r18.eyd3OXAZgV()
            if (r10 != 0) goto L_0x0068
            goto L_0x00f9
        L_0x0068:
            long r10 = r5.getPosition()
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r12 = r18.OooO0O0()
            r18.OooOO0O()
            r13 = 82
            r0.OooO0OO(r13)
            boolean r13 = r9 instanceof oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB
            oOOO0O0O.oOOoOOO0.OooO0O0 r14 = oOOO0O0O.oOOoOOO0.C9560OooO0O0.o0000OO
            java.lang.String r15 = "expected number, actual="
            java.lang.String r2 = " at offset "
            if (r13 != 0) goto L_0x0099
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r15)
            r10.append(r9)
            r10.append(r2)
            r10.append(r6)
            java.lang.String r2 = r10.toString()
            android.util.Log.e(r8, r2)
        L_0x0097:
            r9 = r14
            goto L_0x00f9
        L_0x0099:
            boolean r13 = r12 instanceof oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB
            if (r13 != 0) goto L_0x00b3
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r15)
            r6.append(r12)
            r6.append(r2)
            r6.append(r10)
            java.lang.String r2 = r6.toString()
            android.util.Log.e(r8, r2)
            goto L_0x0097
        L_0x00b3:
            oOOO0O0O.oOOoOOO0.OyIbF7L6XB r9 = (oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB) r9
            long r9 = r9.Oooo000()
            r16 = 0
            int r11 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r11 > 0) goto L_0x00d0
            java.lang.String r11 = "invalid object number value ="
            java.lang.StringBuilder r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r11, r2, r9)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r8, r2)
            goto L_0x0097
        L_0x00d0:
            oOOO0O0O.oOOoOOO0.OyIbF7L6XB r12 = (oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB) r12
            int r11 = r12.OooOoOO()
            if (r11 >= 0) goto L_0x00f0
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "invalid generation number value ="
            r9.<init>(r10)
            r9.append(r11)
            r9.append(r2)
            r9.append(r6)
            java.lang.String r2 = r9.toString()
            android.util.Log.e(r8, r2)
            goto L_0x0097
        L_0x00f0:
            oOOO0O0O.oOOoOOO0.OooO0o0 r2 = new oOOO0O0O.oOOoOOO0.OooO0o0
            r2.<init>(r9, r11)
            oOOO0O0O.oOOoOOO0.OooO0Oo r9 = r0.Wja3o2vx62(r2)
        L_0x00f9:
            r18.OooOO0O()
            if (r9 != 0) goto L_0x0114
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Bad dictionary declaration at offset "
            r2.<init>(r3)
            long r3 = r5.getPosition()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r8, r2)
            return r1
        L_0x0114:
            boolean r2 = r9 instanceof oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB
            if (r2 == 0) goto L_0x0138
            r2 = r9
            oOOO0O0O.oOOoOOO0.OyIbF7L6XB r2 = (oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB) r2
            boolean r2 = r2.Oooo0o0()
            if (r2 != 0) goto L_0x0138
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Skipped out of range number value at offset "
            r2.<init>(r4)
            long r4 = r5.getPosition()
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r8, r2)
            goto L_0x0013
        L_0x0138:
            r9.OooOOO()
            r1.o000OO(r4, r9)
            goto L_0x0013
        L_0x0140:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r10 = "Invalid dictionary, found: '"
            r2.<init>(r10)
            r2.append(r6)
            java.lang.String r6 = "' but expected: '/' at offset "
            r2.append(r6)
            long r10 = r5.getPosition()
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r8, r2)
            int r2 = r5.read()
        L_0x0161:
            r6 = -1
            if (r2 == r6) goto L_0x01d0
            if (r2 == r9) goto L_0x01d0
            if (r2 == r4) goto L_0x01d0
            r6 = 101(0x65, float:1.42E-43)
            if (r2 != r6) goto L_0x01cb
            int r2 = r5.read()
            r8 = 110(0x6e, float:1.54E-43)
            if (r2 != r8) goto L_0x01cb
            int r2 = r5.read()
            r8 = 100
            if (r2 != r8) goto L_0x01cb
            int r2 = r5.read()
            r8 = 115(0x73, float:1.61E-43)
            if (r2 != r8) goto L_0x01ac
            int r8 = r5.read()
            r10 = 116(0x74, float:1.63E-43)
            if (r8 != r10) goto L_0x01ac
            int r8 = r5.read()
            r10 = 114(0x72, float:1.6E-43)
            if (r8 != r10) goto L_0x01ac
            int r8 = r5.read()
            if (r8 != r6) goto L_0x01ac
            int r6 = r5.read()
            r8 = 97
            if (r6 != r8) goto L_0x01ac
            int r6 = r5.read()
            r8 = 109(0x6d, float:1.53E-43)
            if (r6 != r8) goto L_0x01ac
            r6 = r7
            goto L_0x01ad
        L_0x01ac:
            r6 = 0
        L_0x01ad:
            if (r6 != 0) goto L_0x01c5
            r8 = 111(0x6f, float:1.56E-43)
            if (r2 != r8) goto L_0x01c5
            int r2 = r5.read()
            r8 = 98
            if (r2 != r8) goto L_0x01c5
            int r2 = r5.read()
            r8 = 106(0x6a, float:1.49E-43)
            if (r2 != r8) goto L_0x01c5
            r2 = r7
            goto L_0x01c6
        L_0x01c5:
            r2 = 0
        L_0x01c6:
            if (r6 != 0) goto L_0x01d2
            if (r2 == 0) goto L_0x01cb
            goto L_0x01d2
        L_0x01cb:
            int r2 = r5.read()
            goto L_0x0161
        L_0x01d0:
            if (r2 != r6) goto L_0x01d3
        L_0x01d2:
            return r1
        L_0x01d3:
            r5.unread((int) r2)
            goto L_0x0013
        L_0x01d8:
            r0.OooO0OO(r4)
            r0.OooO0OO(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.SJowARcXwM():oOOO0O0O.oOOoOOO0.DxDJysLV5r");
    }

    public final C9562OooO0Oo Wja3o2vx62(C9564OooO0o0 oooO0o0) {
        C9555BsUTWEAMAI bsUTWEAMAI = this.Wja3o2vx62;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.OoooO00(oooO0o0);
        }
        throw new IOException("object reference " + oooO0o0 + " at offset " + this.HISPj7KHQ7.getPosition() + " in content stream");
    }

    public final boolean eyd3OXAZgV() {
        return DxDJysLV5r(this.HISPj7KHQ7.peek());
    }
}
