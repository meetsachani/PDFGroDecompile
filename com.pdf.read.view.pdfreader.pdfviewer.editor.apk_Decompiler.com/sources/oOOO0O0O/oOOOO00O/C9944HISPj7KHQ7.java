package oOOO0O0O.ooOOO00O;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.MalformedInputException;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooOOO00O.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9944HISPj7KHQ7 {
    private static final int DECODE_CHAR_BUFFER_SIZE = 8192;
    @NotNull
    private static final ByteBuffer EmptyByteBuffer;
    private static final CharBuffer EmptyCharBuffer = CharBuffer.allocate(0);

    static {
        ByteBuffer allocate = ByteBuffer.allocate(0);
        C8255OooO0o0.OooOO0(allocate);
        EmptyByteBuffer = allocate;
    }

    public static final byte[] BsUTWEAMAI(CharsetEncoder charsetEncoder, CharSequence charSequence, int i) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        if (!(charSequence instanceof String)) {
            ByteBuffer encode = charsetEncoder.encode(CharBuffer.wrap(charSequence, 0, i));
            byte[] bArr = null;
            if (encode.hasArray() && encode.arrayOffset() == 0) {
                byte[] array = encode.array();
                if (array.length == encode.remaining()) {
                    bArr = array;
                }
            }
            if (bArr != null) {
                return bArr;
            }
            byte[] bArr2 = new byte[encode.remaining()];
            encode.get(bArr2);
            return bArr2;
        } else if (i == charSequence.length()) {
            byte[] bytes = ((String) charSequence).getBytes(charsetEncoder.charset());
            C8255OooO0o0.OooOO0o(bytes, "input as java.lang.String).getBytes(charset())");
            return bytes;
        } else {
            String substring = ((String) charSequence).substring(0, i);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            byte[] bytes2 = substring.getBytes(charsetEncoder.charset());
            C8255OooO0o0.OooOO0o(bytes2, "input.substring(fromInde…ring).getBytes(charset())");
            return bytes2;
        }
    }

    public static final int DxDJysLV5r(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, C7750eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        CharBuffer wrap = CharBuffer.wrap(charSequence, i, i2);
        int remaining = wrap.remaining();
        ByteBuffer SJowARcXwM = eyd3oxazgv.SJowARcXwM();
        int OooO0O0 = eyd3oxazgv.OooO0O0();
        int cWbN6pumKk = eyd3oxazgv.cWbN6pumKk() - OooO0O0;
        int i3 = C9763eyd3OXAZgV.HISPj7KHQ7;
        ByteBuffer OoooOOO = Wja3o2vx62.OoooOOO(SJowARcXwM, OooO0O0, cWbN6pumKk);
        CoderResult encode = charsetEncoder.encode(wrap, OoooOOO, false);
        if (encode.isMalformed() || encode.isUnmappable()) {
            cWbN6pumKk(encode);
        }
        if (OoooOOO.limit() == cWbN6pumKk) {
            eyd3oxazgv.HISPj7KHQ7(OoooOOO.position());
            return remaining - wrap.remaining();
        }
        throw new IllegalStateException("Buffer's limit change is not allowed".toString());
    }

    public static final void HISPj7KHQ7(CharsetDecoder charsetDecoder, C7737BsUTWEAMAI bsUTWEAMAI, StringBuilder sb, int i) {
        CoderResult decode;
        C7750eyd3OXAZgV eyd3oxazgv;
        boolean z = true;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "input");
        CharBuffer allocate = CharBuffer.allocate(8192);
        C7750eyd3OXAZgV o00ooo = bsUTWEAMAI.o00ooo(1);
        int i2 = 0;
        if (o00ooo != null) {
            int i3 = 1;
            int i4 = 1;
            int i5 = 0;
            while (true) {
                int OooO0O0 = o00ooo.OooO0O0() - o00ooo.OyIbF7L6XB();
                if (OooO0O0 >= i3) {
                    int i6 = i - i5;
                    if (i6 == 0) {
                        i3 = 0;
                    } else {
                        try {
                            ByteBuffer SJowARcXwM = o00ooo.SJowARcXwM();
                            int OyIbF7L6XB = o00ooo.OyIbF7L6XB();
                            int OooO0O02 = o00ooo.OooO0O0() - OyIbF7L6XB;
                            int i7 = C9763eyd3OXAZgV.HISPj7KHQ7;
                            ByteBuffer OoooOOO = Wja3o2vx62.OoooOOO(SJowARcXwM, OyIbF7L6XB, OooO0O02);
                            allocate.clear();
                            if (i6 < 8192) {
                                allocate.limit(i6);
                            }
                            CoderResult decode2 = charsetDecoder.decode(OoooOOO, allocate, false);
                            allocate.flip();
                            i5 += allocate.remaining();
                            sb.append(allocate);
                            if (decode2.isMalformed() || decode2.isUnmappable()) {
                                cWbN6pumKk(decode2);
                            }
                            i4 = (!decode2.isUnderflow() || !OoooOOO.hasRemaining()) ? 1 : i4 + 1;
                            if (OoooOOO.limit() == OooO0O02) {
                                o00ooo.eyd3OXAZgV(OoooOOO.position());
                                i3 = i4;
                            } else {
                                throw new IllegalStateException("Buffer's limit change is not allowed".toString());
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                    OooO0O0 = o00ooo.OooO0O0() - o00ooo.OyIbF7L6XB();
                }
                if (OooO0O0 == 0) {
                    try {
                        eyd3oxazgv = C7747DxDJysLV5r.eyd3OXAZgV(bsUTWEAMAI, o00ooo);
                    } catch (Throwable th2) {
                        th = th2;
                        z = false;
                        if (z) {
                            C7747DxDJysLV5r.HISPj7KHQ7(bsUTWEAMAI, o00ooo);
                        }
                        throw th;
                    }
                } else {
                    if (OooO0O0 >= i3) {
                        if (o00ooo.R7N8DF4OVS() - o00ooo.cWbN6pumKk() >= 8) {
                            eyd3oxazgv = o00ooo;
                        }
                    }
                    C7747DxDJysLV5r.HISPj7KHQ7(bsUTWEAMAI, o00ooo);
                    eyd3oxazgv = bsUTWEAMAI.o00ooo(i3);
                }
                if (eyd3oxazgv == null) {
                    break;
                } else if (i3 <= 0) {
                    i2 = 1;
                    o00ooo = eyd3oxazgv;
                    break;
                } else {
                    o00ooo = eyd3oxazgv;
                }
            }
            if (i2 != 0) {
                C7747DxDJysLV5r.HISPj7KHQ7(bsUTWEAMAI, o00ooo);
            }
            i2 = i5;
        }
        do {
            allocate.clear();
            int i8 = i - i2;
            if (i8 != 0) {
                if (i8 < 8192) {
                    allocate.limit(i8);
                }
                decode = charsetDecoder.decode(EmptyByteBuffer, allocate, true);
                allocate.flip();
                i2 += allocate.remaining();
                sb.append(allocate);
                if (decode.isUnmappable() || decode.isMalformed()) {
                    cWbN6pumKk(decode);
                }
            } else {
                return;
            }
        } while (decode.isOverflow());
    }

    public static final String R7N8DF4OVS(Charset charset) {
        C8255OooO0o0.OooOOO0(charset, "<this>");
        String name = charset.name();
        C8255OooO0o0.OooOO0o(name, "name()");
        return name;
    }

    /* JADX WARNING: Removed duplicated region for block: B:94:0x01c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String Wja3o2vx62(java.nio.charset.CharsetDecoder r17, oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk r18, int r19) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 1
            java.lang.String r4 = "input"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            if (r2 != 0) goto L_0x0011
            java.lang.String r0 = ""
            return r0
        L_0x0011:
            int r4 = r18.OooOoOO()
            int r5 = r18.Oooo00O()
            int r4 = r4 - r5
            java.lang.String r5 = "cb.toString()"
            if (r4 < r2) goto L_0x0092
            java.nio.ByteBuffer r4 = r18.Oooo000()
            boolean r4 = r4.hasArray()
            if (r4 == 0) goto L_0x0059
            java.nio.ByteBuffer r3 = r18.Oooo000()
            byte[] r4 = r3.array()
            java.lang.String r5 = "bb.array()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
            int r5 = r3.arrayOffset()
            int r3 = r3.position()
            int r3 = r3 + r5
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r5 = r18.OooOo0o()
            int r5 = r5.OyIbF7L6XB()
            int r5 = r5 + r3
            java.nio.charset.Charset r0 = r17.charset()
            java.lang.String r3 = "charset()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            java.lang.String r3 = new java.lang.String
            r3.<init>(r4, r5, r2, r0)
            r18.OooO0O0(r19)
            return r3
        L_0x0059:
            java.nio.CharBuffer r4 = java.nio.CharBuffer.allocate(r19)
            java.nio.ByteBuffer r6 = r18.Oooo000()
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r7 = r18.OooOo0o()
            int r7 = r7.OyIbF7L6XB()
            java.nio.ByteBuffer r2 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOOO(r6, r7, r2)
            java.nio.charset.CoderResult r0 = r0.decode(r2, r4, r3)
            boolean r3 = r0.isMalformed()
            if (r3 != 0) goto L_0x007d
            boolean r3 = r0.isUnmappable()
            if (r3 == 0) goto L_0x0080
        L_0x007d:
            cWbN6pumKk(r0)
        L_0x0080:
            r4.flip()
            int r0 = r2.position()
            r1.OooO0O0(r0)
            java.lang.String r0 = r4.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)
            return r0
        L_0x0092:
            java.nio.CharBuffer r4 = java.nio.CharBuffer.allocate(r19)
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r6 = r1.o00ooo(r3)
            r7 = 0
            if (r6 != 0) goto L_0x00a0
            r9 = r2
            goto L_0x016c
        L_0x00a0:
            r9 = r2
            r8 = r3
            r11 = r8
            r10 = r7
        L_0x00a4:
            int r12 = r6.OooO0O0()     // Catch:{ all -> 0x0137 }
            int r13 = r6.OyIbF7L6XB()     // Catch:{ all -> 0x0137 }
            int r12 = r12 - r13
            if (r12 < r8) goto L_0x013b
            boolean r8 = r4.hasRemaining()     // Catch:{ all -> 0x00e3 }
            if (r8 == 0) goto L_0x012c
            if (r9 != 0) goto L_0x00b9
            goto L_0x012c
        L_0x00b9:
            java.nio.ByteBuffer r8 = r6.SJowARcXwM()     // Catch:{ all -> 0x00e3 }
            int r10 = r6.OyIbF7L6XB()     // Catch:{ all -> 0x00e3 }
            int r12 = r6.OooO0O0()     // Catch:{ all -> 0x00e3 }
            int r12 = r12 - r10
            int r13 = oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV.HISPj7KHQ7     // Catch:{ all -> 0x00e3 }
            java.nio.ByteBuffer r8 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOOO(r8, r10, r12)     // Catch:{ all -> 0x00e3 }
            int r10 = r8.limit()     // Catch:{ all -> 0x00e3 }
            int r13 = r8.position()     // Catch:{ all -> 0x00e3 }
            int r14 = r10 - r13
            if (r14 < r9) goto L_0x00da
            r14 = r3
            goto L_0x00db
        L_0x00da:
            r14 = r7
        L_0x00db:
            if (r14 == 0) goto L_0x00e5
            int r15 = r13 + r9
            r8.limit(r15)     // Catch:{ all -> 0x00e3 }
            goto L_0x00e5
        L_0x00e3:
            r0 = move-exception
            goto L_0x013a
        L_0x00e5:
            java.nio.charset.CoderResult r15 = r0.decode(r8, r4, r14)     // Catch:{ all -> 0x00e3 }
            boolean r16 = r15.isMalformed()     // Catch:{ all -> 0x00e3 }
            if (r16 != 0) goto L_0x00f5
            boolean r16 = r15.isUnmappable()     // Catch:{ all -> 0x00e3 }
            if (r16 == 0) goto L_0x00f8
        L_0x00f5:
            cWbN6pumKk(r15)     // Catch:{ all -> 0x00e3 }
        L_0x00f8:
            boolean r15 = r15.isUnderflow()     // Catch:{ all -> 0x00e3 }
            if (r15 == 0) goto L_0x0106
            boolean r15 = r8.hasRemaining()     // Catch:{ all -> 0x00e3 }
            if (r15 == 0) goto L_0x0106
            int r11 = r11 + r3
            goto L_0x0107
        L_0x0106:
            r11 = r3
        L_0x0107:
            r8.limit(r10)     // Catch:{ all -> 0x00e3 }
            int r10 = r8.position()     // Catch:{ all -> 0x00e3 }
            int r10 = r10 - r13
            int r9 = r9 - r10
            int r10 = r8.limit()     // Catch:{ all -> 0x00e3 }
            if (r10 != r12) goto L_0x0120
            int r8 = r8.position()     // Catch:{ all -> 0x00e3 }
            r6.eyd3OXAZgV(r8)     // Catch:{ all -> 0x00e3 }
            r8 = r11
            r10 = r14
            goto L_0x012d
        L_0x0120:
            java.lang.String r0 = "Buffer's limit change is not allowed"
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00e3 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00e3 }
            r2.<init>(r0)     // Catch:{ all -> 0x00e3 }
            throw r2     // Catch:{ all -> 0x00e3 }
        L_0x012c:
            r8 = r7
        L_0x012d:
            int r12 = r6.OooO0O0()     // Catch:{ all -> 0x0137 }
            int r13 = r6.OyIbF7L6XB()     // Catch:{ all -> 0x0137 }
            int r12 = r12 - r13
            goto L_0x013b
        L_0x0137:
            r0 = move-exception
            goto L_0x01c1
        L_0x013a:
            throw r0     // Catch:{ all -> 0x0137 }
        L_0x013b:
            if (r12 != 0) goto L_0x0146
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r12 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.eyd3OXAZgV(r1, r6)     // Catch:{ all -> 0x0142 }
            goto L_0x015f
        L_0x0142:
            r0 = move-exception
            r3 = r7
            goto L_0x01c1
        L_0x0146:
            if (r12 < r8) goto L_0x0158
            int r12 = r6.R7N8DF4OVS()     // Catch:{ all -> 0x0142 }
            int r13 = r6.cWbN6pumKk()     // Catch:{ all -> 0x0142 }
            int r12 = r12 - r13
            r13 = 8
            if (r12 >= r13) goto L_0x0156
            goto L_0x0158
        L_0x0156:
            r12 = r6
            goto L_0x015f
        L_0x0158:
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r1, r6)     // Catch:{ all -> 0x0142 }
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r12 = r1.o00ooo(r8)     // Catch:{ all -> 0x0142 }
        L_0x015f:
            if (r12 != 0) goto L_0x0162
            goto L_0x0166
        L_0x0162:
            if (r8 > 0) goto L_0x01be
            r7 = r3
            r6 = r12
        L_0x0166:
            if (r7 == 0) goto L_0x016b
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r1, r6)
        L_0x016b:
            r7 = r10
        L_0x016c:
            boolean r1 = r4.hasRemaining()
            if (r1 == 0) goto L_0x0189
            if (r7 != 0) goto L_0x0189
            java.nio.ByteBuffer r1 = EmptyByteBuffer
            java.nio.charset.CoderResult r0 = r0.decode(r1, r4, r3)
            boolean r1 = r0.isMalformed()
            if (r1 != 0) goto L_0x0186
            boolean r1 = r0.isUnmappable()
            if (r1 == 0) goto L_0x0189
        L_0x0186:
            cWbN6pumKk(r0)
        L_0x0189:
            if (r9 > 0) goto L_0x01a0
            if (r9 < 0) goto L_0x0198
            r4.flip()
            java.lang.String r0 = r4.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)
            return r0
        L_0x0198:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "remainingInputBytes < 0"
            r0.<init>(r1)
            throw r0
        L_0x01a0:
            java.io.EOFException r0 = new java.io.EOFException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Not enough bytes available: had only "
            r1.<init>(r3)
            int r3 = r2 - r9
            r1.append(r3)
            java.lang.String r3 = " instead of "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01be:
            r6 = r12
            goto L_0x00a4
        L_0x01c1:
            if (r3 == 0) goto L_0x01c6
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r1, r6)
        L_0x01c6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7.Wja3o2vx62(java.nio.charset.CharsetDecoder, oOOO0O0O.oO0O0ooO.cWbN6pumKk, int):java.lang.String");
    }

    public static final void cWbN6pumKk(CoderResult coderResult) {
        try {
            coderResult.throwException();
        } catch (MalformedInputException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Failed to decode bytes";
            }
            throw new io.ktor.utils.io.charsets.MalformedInputException(message);
        }
    }

    public static final boolean eyd3OXAZgV(CharsetEncoder charsetEncoder, C7750eyd3OXAZgV eyd3oxazgv) {
        ByteBuffer SJowARcXwM = eyd3oxazgv.SJowARcXwM();
        int OooO0O0 = eyd3oxazgv.OooO0O0();
        int cWbN6pumKk = eyd3oxazgv.cWbN6pumKk() - OooO0O0;
        int i = C9763eyd3OXAZgV.HISPj7KHQ7;
        ByteBuffer OoooOOO = Wja3o2vx62.OoooOOO(SJowARcXwM, OooO0O0, cWbN6pumKk);
        CoderResult encode = charsetEncoder.encode(EmptyCharBuffer, OoooOOO, true);
        if (encode.isMalformed() || encode.isUnmappable()) {
            cWbN6pumKk(encode);
        }
        boolean isUnderflow = encode.isUnderflow();
        if (OoooOOO.limit() == cWbN6pumKk) {
            eyd3oxazgv.HISPj7KHQ7(OoooOOO.position());
            return isUnderflow;
        }
        throw new IllegalStateException("Buffer's limit change is not allowed".toString());
    }
}
