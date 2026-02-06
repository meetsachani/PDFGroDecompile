package com.google.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.nio.ByteBuffer;
import oOOO0O0O.o0o00oo0.o000;

/* renamed from: com.google.protobuf.OoooOoO  reason: case insensitive filesystem */
public final class C5724OoooOoO extends C5723OoooOo0 {
    private static int partialIsValidUtf8NonAscii(byte[] bArr, int i, int i2) {
        while (i < i2) {
            int i3 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                i = i3;
            } else if (b2 < -32) {
                if (i3 >= i2) {
                    return b2;
                }
                if (b2 >= -62) {
                    i += 2;
                    if (bArr[i3] > -65) {
                    }
                }
                return -1;
            } else if (b2 < -16) {
                if (i3 >= i2 - 1) {
                    return C5726Ooooo00.incompleteStateFor(bArr, i3, i2);
                }
                int i4 = i + 2;
                byte b3 = bArr[i3];
                if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                    i += 3;
                    if (bArr[i4] > -65) {
                    }
                }
                return -1;
            } else if (i3 >= i2 - 2) {
                return C5726Ooooo00.incompleteStateFor(bArr, i3, i2);
            } else {
                int i5 = i + 2;
                byte b4 = bArr[i3];
                if (b4 <= -65) {
                    if ((((b4 + 112) + (b2 << 28)) >> 30) == 0) {
                        int i6 = i + 3;
                        if (bArr[i5] <= -65) {
                            i += 4;
                            if (bArr[i6] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
        }
        return 0;
    }

    public String decodeUtf8(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        if ((i | i2 | ((bArr.length - i) - i2)) >= 0) {
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (r11 < i3) {
                byte b2 = bArr[r11];
                if (!o000.isOneByte(b2)) {
                    break;
                }
                i = r11 + 1;
                o000.handleOneByte(b2, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (r11 < i3) {
                int i6 = r11 + 1;
                byte b3 = bArr[r11];
                if (o000.isOneByte(b3)) {
                    int i7 = i5 + 1;
                    o000.handleOneByte(b3, cArr, i5);
                    while (i6 < i3) {
                        byte b4 = bArr[i6];
                        if (!o000.isOneByte(b4)) {
                            break;
                        }
                        i6++;
                        o000.handleOneByte(b4, cArr, i7);
                        i7++;
                    }
                    i5 = i7;
                    r11 = i6;
                } else if (o000.isTwoBytes(b3)) {
                    if (i6 < i3) {
                        r11 += 2;
                        o000.handleTwoBytes(b3, bArr[i6], cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                } else if (o000.isThreeBytes(b3)) {
                    if (i6 < i3 - 1) {
                        int i8 = r11 + 2;
                        r11 += 3;
                        o000.handleThreeBytes(b3, bArr[i6], bArr[i8], cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                } else if (i6 < i3 - 2) {
                    byte b5 = bArr[i6];
                    int i9 = r11 + 3;
                    byte b6 = bArr[r11 + 2];
                    r11 += 4;
                    o000.handleFourBytes(b3, b5, b6, bArr[i9], cArr, i5);
                    i5 += 2;
                } else {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)}));
    }

    public String decodeUtf8Direct(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
        return decodeUtf8Default(byteBuffer, i, i2);
    }

    public int encodeUtf8(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char charAt;
        int length = charSequence.length();
        int i5 = i2 + i;
        int i6 = 0;
        while (i6 < length && (i4 = i6 + i) < i5 && (charAt = charSequence.charAt(i6)) < 128) {
            bArr[i4] = (byte) charAt;
            i6++;
        }
        if (i6 == length) {
            return i + length;
        }
        int i7 = i + i6;
        while (i6 < length) {
            char charAt2 = charSequence.charAt(i6);
            if (charAt2 < 128 && i7 < i5) {
                bArr[i7] = (byte) charAt2;
                i7++;
            } else if (charAt2 < 2048 && i7 <= i5 - 2) {
                int i8 = i7 + 1;
                bArr[i7] = (byte) ((charAt2 >>> 6) | 960);
                i7 += 2;
                bArr[i8] = (byte) ((charAt2 & '?') | 128);
            } else if ((charAt2 < 55296 || 57343 < charAt2) && i7 <= i5 - 3) {
                bArr[i7] = (byte) ((charAt2 >>> 12) | 480);
                int i9 = i7 + 2;
                bArr[i7 + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                i7 += 3;
                bArr[i9] = (byte) ((charAt2 & '?') | 128);
            } else if (i7 <= i5 - 4) {
                int i10 = i6 + 1;
                if (i10 != charSequence.length()) {
                    char charAt3 = charSequence.charAt(i10);
                    if (Character.isSurrogatePair(charAt2, charAt3)) {
                        int codePoint = Character.toCodePoint(charAt2, charAt3);
                        bArr[i7] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                        int i11 = i7 + 3;
                        bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                        i7 += 4;
                        bArr[i11] = (byte) ((codePoint & 63) | 128);
                        i6 = i10;
                    } else {
                        i6 = i10;
                    }
                }
                throw new Utf8$UnpairedSurrogateException(i6 - 1, length);
            } else if (55296 > charAt2 || charAt2 > 57343 || ((i3 = i6 + 1) != charSequence.length() && Character.isSurrogatePair(charAt2, charSequence.charAt(i3)))) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i7);
            } else {
                throw new Utf8$UnpairedSurrogateException(i6, length);
            }
            i6++;
        }
        return i7;
    }

    public void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer) {
        encodeUtf8Default(charSequence, byteBuffer);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0046, code lost:
        if (r8[r9] > -65) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0083, code lost:
        if (r8[r7] > -65) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        if (r8[r9] > -65) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int partialIsValidUtf8(int r7, byte[] r8, int r9, int r10) {
        /*
            r6 = this;
            if (r7 == 0) goto L_0x0086
            if (r9 < r10) goto L_0x0005
            return r7
        L_0x0005:
            byte r0 = (byte) r7
            r1 = -32
            r2 = -1
            r3 = -65
            if (r0 >= r1) goto L_0x001c
            r7 = -62
            if (r0 < r7) goto L_0x001b
            int r7 = r9 + 1
            byte r9 = r8[r9]
            if (r9 <= r3) goto L_0x0018
            goto L_0x001b
        L_0x0018:
            r9 = r7
            goto L_0x0086
        L_0x001b:
            return r2
        L_0x001c:
            r4 = -16
            if (r0 >= r4) goto L_0x0049
            int r7 = r7 >> 8
            int r7 = ~r7
            byte r7 = (byte) r7
            if (r7 != 0) goto L_0x0034
            int r7 = r9 + 1
            byte r9 = r8[r9]
            if (r7 < r10) goto L_0x0031
            int r7 = com.google.protobuf.C5726Ooooo00.incompleteStateFor(r0, r9)
            return r7
        L_0x0031:
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x0034:
            if (r7 > r3) goto L_0x0048
            r4 = -96
            if (r0 != r1) goto L_0x003c
            if (r7 < r4) goto L_0x0048
        L_0x003c:
            r1 = -19
            if (r0 != r1) goto L_0x0042
            if (r7 >= r4) goto L_0x0048
        L_0x0042:
            int r7 = r9 + 1
            byte r9 = r8[r9]
            if (r9 <= r3) goto L_0x0018
        L_0x0048:
            return r2
        L_0x0049:
            int r1 = r7 >> 8
            int r1 = ~r1
            byte r1 = (byte) r1
            if (r1 != 0) goto L_0x005c
            int r7 = r9 + 1
            byte r1 = r8[r9]
            if (r7 < r10) goto L_0x005a
            int r7 = com.google.protobuf.C5726Ooooo00.incompleteStateFor(r0, r1)
            return r7
        L_0x005a:
            r9 = 0
            goto L_0x0062
        L_0x005c:
            int r7 = r7 >> 16
            byte r7 = (byte) r7
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x0062:
            if (r9 != 0) goto L_0x0072
            int r9 = r7 + 1
            byte r7 = r8[r7]
            if (r9 < r10) goto L_0x006f
            int r7 = com.google.protobuf.C5726Ooooo00.incompleteStateFor((int) r0, (int) r1, (int) r7)
            return r7
        L_0x006f:
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x0072:
            if (r1 > r3) goto L_0x0085
            int r0 = r0 << 28
            int r1 = r1 + 112
            int r1 = r1 + r0
            int r0 = r1 >> 30
            if (r0 != 0) goto L_0x0085
            if (r9 > r3) goto L_0x0085
            int r9 = r7 + 1
            byte r7 = r8[r7]
            if (r7 <= r3) goto L_0x0086
        L_0x0085:
            return r2
        L_0x0086:
            int r7 = partialIsValidUtf8(r8, r9, r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5724OoooOoO.partialIsValidUtf8(int, byte[], int, int):int");
    }

    public int partialIsValidUtf8Direct(int i, ByteBuffer byteBuffer, int i2, int i3) {
        return partialIsValidUtf8Default(i, byteBuffer, i2, i3);
    }

    private static int partialIsValidUtf8(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return 0;
        }
        return partialIsValidUtf8NonAscii(bArr, i, i2);
    }
}
