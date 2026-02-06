package com.google.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.nio.ByteBuffer;
import oOOO0O0O.o0o00oo0.C6149OoooOoO;
import oOOO0O0O.o0o00oo0.o000;

/* renamed from: com.google.protobuf.OoooOo0  reason: case insensitive filesystem */
public abstract class C5723OoooOo0 {
    public final String decodeUtf8(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
        if (byteBuffer.hasArray()) {
            return decodeUtf8(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
        } else if (byteBuffer.isDirect()) {
            return decodeUtf8Direct(byteBuffer, i, i2);
        } else {
            return decodeUtf8Default(byteBuffer, i, i2);
        }
    }

    public abstract String decodeUtf8(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException;

    public final String decodeUtf8Default(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
        if ((i | i2 | ((byteBuffer.limit() - i) - i2)) >= 0) {
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (r11 < i3) {
                byte b2 = byteBuffer.get(r11);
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
                byte b3 = byteBuffer.get(r11);
                if (o000.isOneByte(b3)) {
                    int i7 = i5 + 1;
                    o000.handleOneByte(b3, cArr, i5);
                    while (i6 < i3) {
                        byte b4 = byteBuffer.get(i6);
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
                        o000.handleTwoBytes(b3, byteBuffer.get(i6), cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                } else if (o000.isThreeBytes(b3)) {
                    if (i6 < i3 - 1) {
                        int i8 = r11 + 2;
                        r11 += 3;
                        o000.handleThreeBytes(b3, byteBuffer.get(i6), byteBuffer.get(i8), cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                } else if (i6 < i3 - 2) {
                    byte b5 = byteBuffer.get(i6);
                    int i9 = r11 + 3;
                    byte b6 = byteBuffer.get(r11 + 2);
                    r11 += 4;
                    o000.handleFourBytes(b3, b5, b6, byteBuffer.get(i9), cArr, i5);
                    i5 += 2;
                } else {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)}));
    }

    public abstract String decodeUtf8Direct(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException;

    public abstract int encodeUtf8(CharSequence charSequence, byte[] bArr, int i, int i2);

    public final void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int arrayOffset = byteBuffer.arrayOffset();
            C6149OoooOoO.position(byteBuffer, C5726Ooooo00.encode(charSequence, byteBuffer.array(), byteBuffer.position() + arrayOffset, byteBuffer.remaining()) - arrayOffset);
        } else if (byteBuffer.isDirect()) {
            encodeUtf8Direct(charSequence, byteBuffer);
        } else {
            encodeUtf8Default(charSequence, byteBuffer);
        }
    }

    public final void encodeUtf8Default(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        int length = charSequence.length();
        int position = byteBuffer.position();
        int i2 = 0;
        while (i2 < length) {
            try {
                char charAt = charSequence.charAt(i2);
                if (charAt >= 128) {
                    break;
                }
                byteBuffer.put(position + i2, (byte) charAt);
                i2++;
            } catch (IndexOutOfBoundsException unused) {
                int position2 = byteBuffer.position();
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i2) + " at index " + (Math.max(i2, (position - byteBuffer.position()) + 1) + position2));
            }
        }
        if (i2 == length) {
            C6149OoooOoO.position(byteBuffer, position + i2);
            return;
        }
        position += i2;
        while (i2 < length) {
            char charAt2 = charSequence.charAt(i2);
            if (charAt2 < 128) {
                byteBuffer.put(position, (byte) charAt2);
            } else if (charAt2 < 2048) {
                i = position + 1;
                try {
                    byteBuffer.put(position, (byte) ((charAt2 >>> 6) | PsExtractor.AUDIO_STREAM));
                    byteBuffer.put(i, (byte) ((charAt2 & '?') | 128));
                    position = i;
                } catch (IndexOutOfBoundsException unused2) {
                    position = i;
                    int position22 = byteBuffer.position();
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i2) + " at index " + (Math.max(i2, (position - byteBuffer.position()) + 1) + position22));
                }
            } else if (charAt2 < 55296 || 57343 < charAt2) {
                i = position + 1;
                byteBuffer.put(position, (byte) ((charAt2 >>> 12) | 224));
                position += 2;
                byteBuffer.put(i, (byte) (((charAt2 >>> 6) & 63) | 128));
                byteBuffer.put(position, (byte) ((charAt2 & '?') | 128));
            } else {
                int i3 = i2 + 1;
                if (i3 != length) {
                    try {
                        char charAt3 = charSequence.charAt(i3);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
                            int i4 = position + 1;
                            try {
                                byteBuffer.put(position, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                int i5 = position + 2;
                                try {
                                    byteBuffer.put(i4, (byte) (((codePoint >>> 12) & 63) | 128));
                                    position += 3;
                                    byteBuffer.put(i5, (byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put(position, (byte) ((codePoint & 63) | 128));
                                    i2 = i3;
                                } catch (IndexOutOfBoundsException unused3) {
                                    i2 = i3;
                                    position = i5;
                                    int position222 = byteBuffer.position();
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i2) + " at index " + (Math.max(i2, (position - byteBuffer.position()) + 1) + position222));
                                }
                            } catch (IndexOutOfBoundsException unused4) {
                                position = i4;
                                i2 = i3;
                                int position2222 = byteBuffer.position();
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i2) + " at index " + (Math.max(i2, (position - byteBuffer.position()) + 1) + position2222));
                            }
                        } else {
                            i2 = i3;
                        }
                    } catch (IndexOutOfBoundsException unused5) {
                        i2 = i3;
                        int position22222 = byteBuffer.position();
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i2) + " at index " + (Math.max(i2, (position - byteBuffer.position()) + 1) + position22222));
                    }
                }
                throw new Utf8$UnpairedSurrogateException(i2, length);
            }
            i2++;
            position++;
        }
        C6149OoooOoO.position(byteBuffer, position);
    }

    public abstract void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer);

    public final boolean isValidUtf8(byte[] bArr, int i, int i2) {
        return partialIsValidUtf8(0, bArr, i, i2) == 0;
    }

    public final int partialIsValidUtf8(int i, ByteBuffer byteBuffer, int i2, int i3) {
        if (byteBuffer.hasArray()) {
            int arrayOffset = byteBuffer.arrayOffset();
            return partialIsValidUtf8(i, byteBuffer.array(), i2 + arrayOffset, arrayOffset + i3);
        } else if (byteBuffer.isDirect()) {
            return partialIsValidUtf8Direct(i, byteBuffer, i2, i3);
        } else {
            return partialIsValidUtf8Default(i, byteBuffer, i2, i3);
        }
    }

    public abstract int partialIsValidUtf8(int i, byte[] bArr, int i2, int i3);

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004c, code lost:
        if (r8.get(r9) > -65) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x008f, code lost:
        if (r8.get(r7) > -65) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r8.get(r9) > -65) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int partialIsValidUtf8Default(int r7, java.nio.ByteBuffer r8, int r9, int r10) {
        /*
            r6 = this;
            if (r7 == 0) goto L_0x0092
            if (r9 < r10) goto L_0x0005
            return r7
        L_0x0005:
            byte r0 = (byte) r7
            r1 = -32
            r2 = -1
            r3 = -65
            if (r0 >= r1) goto L_0x001e
            r7 = -62
            if (r0 < r7) goto L_0x001d
            int r7 = r9 + 1
            byte r9 = r8.get(r9)
            if (r9 <= r3) goto L_0x001a
            goto L_0x001d
        L_0x001a:
            r9 = r7
            goto L_0x0092
        L_0x001d:
            return r2
        L_0x001e:
            r4 = -16
            if (r0 >= r4) goto L_0x004f
            int r7 = r7 >> 8
            int r7 = ~r7
            byte r7 = (byte) r7
            if (r7 != 0) goto L_0x0038
            int r7 = r9 + 1
            byte r9 = r8.get(r9)
            if (r7 < r10) goto L_0x0035
            int r7 = com.google.protobuf.C5726Ooooo00.incompleteStateFor(r0, r9)
            return r7
        L_0x0035:
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x0038:
            if (r7 > r3) goto L_0x004e
            r4 = -96
            if (r0 != r1) goto L_0x0040
            if (r7 < r4) goto L_0x004e
        L_0x0040:
            r1 = -19
            if (r0 != r1) goto L_0x0046
            if (r7 >= r4) goto L_0x004e
        L_0x0046:
            int r7 = r9 + 1
            byte r9 = r8.get(r9)
            if (r9 <= r3) goto L_0x001a
        L_0x004e:
            return r2
        L_0x004f:
            int r1 = r7 >> 8
            int r1 = ~r1
            byte r1 = (byte) r1
            if (r1 != 0) goto L_0x0064
            int r7 = r9 + 1
            byte r1 = r8.get(r9)
            if (r7 < r10) goto L_0x0062
            int r7 = com.google.protobuf.C5726Ooooo00.incompleteStateFor(r0, r1)
            return r7
        L_0x0062:
            r9 = 0
            goto L_0x006a
        L_0x0064:
            int r7 = r7 >> 16
            byte r7 = (byte) r7
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x006a:
            if (r9 != 0) goto L_0x007c
            int r9 = r7 + 1
            byte r7 = r8.get(r7)
            if (r9 < r10) goto L_0x0079
            int r7 = com.google.protobuf.C5726Ooooo00.incompleteStateFor((int) r0, (int) r1, (int) r7)
            return r7
        L_0x0079:
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x007c:
            if (r1 > r3) goto L_0x0091
            int r0 = r0 << 28
            int r1 = r1 + 112
            int r1 = r1 + r0
            int r0 = r1 >> 30
            if (r0 != 0) goto L_0x0091
            if (r9 > r3) goto L_0x0091
            int r9 = r7 + 1
            byte r7 = r8.get(r7)
            if (r7 <= r3) goto L_0x0092
        L_0x0091:
            return r2
        L_0x0092:
            int r7 = partialIsValidUtf8(r8, r9, r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5723OoooOo0.partialIsValidUtf8Default(int, java.nio.ByteBuffer, int, int):int");
    }

    public abstract int partialIsValidUtf8Direct(int i, ByteBuffer byteBuffer, int i2, int i3);

    public final boolean isValidUtf8(ByteBuffer byteBuffer, int i, int i2) {
        return partialIsValidUtf8(0, byteBuffer, i, i2) == 0;
    }

    private static int partialIsValidUtf8(ByteBuffer byteBuffer, int i, int i2) {
        int access$200 = C5726Ooooo00.estimateConsecutiveAscii(byteBuffer, i, i2) + i;
        while (access$200 < i2) {
            int i3 = access$200 + 1;
            byte b2 = byteBuffer.get(access$200);
            if (b2 >= 0) {
                access$200 = i3;
            } else if (b2 < -32) {
                if (i3 >= i2) {
                    return b2;
                }
                if (b2 < -62 || byteBuffer.get(i3) > -65) {
                    return -1;
                }
                access$200 += 2;
            } else if (b2 < -16) {
                if (i3 >= i2 - 1) {
                    return C5726Ooooo00.incompleteStateFor(byteBuffer, b2, i3, i2 - i3);
                }
                int i4 = access$200 + 2;
                byte b3 = byteBuffer.get(i3);
                if (b3 > -65 || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || byteBuffer.get(i4) > -65))) {
                    return -1;
                }
                access$200 += 3;
            } else if (i3 >= i2 - 2) {
                return C5726Ooooo00.incompleteStateFor(byteBuffer, b2, i3, i2 - i3);
            } else {
                int i5 = access$200 + 2;
                byte b4 = byteBuffer.get(i3);
                if (b4 <= -65) {
                    if ((((b4 + 112) + (b2 << 28)) >> 30) == 0) {
                        int i6 = access$200 + 3;
                        if (byteBuffer.get(i5) <= -65) {
                            access$200 += 4;
                            if (byteBuffer.get(i6) > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
        }
        return 0;
    }
}
