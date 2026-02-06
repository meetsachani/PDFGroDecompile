package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import oOOO0O0O.o0o00oo0.o000;

/* renamed from: com.google.protobuf.OoooOoo  reason: case insensitive filesystem */
public final class C5725OoooOoo extends C5723OoooOo0 {
    public static boolean isAvailable() {
        return C5722OoooOOo.hasUnsafeArrayOperations() && C5722OoooOOo.hasUnsafeByteBufferOperations();
    }

    private static int unsafeEstimateConsecutiveAscii(byte[] bArr, long j, int i) {
        int i2 = 0;
        if (i < 16) {
            return 0;
        }
        int i3 = 8 - (((int) j) & 7);
        while (i2 < i3) {
            long j2 = 1 + j;
            if (C5722OoooOOo.getByte(bArr, j) < 0) {
                return i2;
            }
            i2++;
            j = j2;
        }
        while (true) {
            int i4 = i2 + 8;
            if (i4 <= i && (C5722OoooOOo.getLong((Object) bArr, C5722OoooOOo.BYTE_ARRAY_BASE_OFFSET + j) & -9187201950435737472L) == 0) {
                j += 8;
                i2 = i4;
            }
        }
        while (i2 < i) {
            long j3 = j + 1;
            if (C5722OoooOOo.getByte(bArr, j) < 0) {
                return i2;
            }
            i2++;
            j = j3;
        }
        return i;
    }

    private static int unsafeIncompleteStateFor(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return C5726Ooooo00.incompleteStateFor(i);
        }
        if (i2 == 1) {
            return C5726Ooooo00.incompleteStateFor(i, C5722OoooOOo.getByte(bArr, j));
        }
        if (i2 == 2) {
            return C5726Ooooo00.incompleteStateFor(i, (int) C5722OoooOOo.getByte(bArr, j), (int) C5722OoooOOo.getByte(bArr, j + 1));
        }
        throw new AssertionError();
    }

    public String decodeUtf8(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        Charset charset = C5706OooOooo.UTF_8;
        String str = new String(bArr, i, i2, charset);
        if (!str.contains("�") || Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
            return str;
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public String decodeUtf8Direct(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
        long j;
        int i3 = i;
        int i4 = i2;
        if ((i3 | i4 | ((byteBuffer.limit() - i3) - i4)) >= 0) {
            long addressOffset = C5722OoooOOo.addressOffset(byteBuffer) + ((long) i3);
            long j2 = ((long) i4) + addressOffset;
            char[] cArr = new char[i4];
            int i5 = 0;
            while (j < j2) {
                byte b2 = C5722OoooOOo.getByte(j);
                if (!o000.isOneByte(b2)) {
                    break;
                }
                addressOffset = j + 1;
                o000.handleOneByte(b2, cArr, i5);
                i5++;
            }
            int i6 = i5;
            while (j < j2) {
                long j3 = j + 1;
                byte b3 = C5722OoooOOo.getByte(j);
                if (o000.isOneByte(b3)) {
                    int i7 = i6 + 1;
                    o000.handleOneByte(b3, cArr, i6);
                    while (j3 < j2) {
                        byte b4 = C5722OoooOOo.getByte(j3);
                        if (!o000.isOneByte(b4)) {
                            break;
                        }
                        j3++;
                        o000.handleOneByte(b4, cArr, i7);
                        i7++;
                    }
                    i6 = i7;
                    j = j3;
                } else if (o000.isTwoBytes(b3)) {
                    if (j3 < j2) {
                        j += 2;
                        o000.handleTwoBytes(b3, C5722OoooOOo.getByte(j3), cArr, i6);
                        i6++;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                } else if (o000.isThreeBytes(b3)) {
                    if (j3 < j2 - 1) {
                        long j4 = 2 + j;
                        j += 3;
                        o000.handleThreeBytes(b3, C5722OoooOOo.getByte(j3), C5722OoooOOo.getByte(j4), cArr, i6);
                        i6++;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                } else if (j3 < j2 - 2) {
                    byte b5 = C5722OoooOOo.getByte(j3);
                    long j5 = 3 + j;
                    byte b6 = C5722OoooOOo.getByte(2 + j);
                    j += 4;
                    o000.handleFourBytes(b3, b5, b6, C5722OoooOOo.getByte(j5), cArr, i6);
                    i6 += 2;
                } else {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            return new String(cArr, 0, i6);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)}));
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033 A[LOOP:1: B:13:0x0033->B:38:0x00f8, LOOP_START, PHI: r2 r4 r6 r9 r10 r11 
      PHI: (r2v3 int) = (r2v2 int), (r2v5 int) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r4v3 long) = (r4v2 long), (r4v4 long) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r6v3 long) = (r6v1 long), (r6v4 long) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v2 java.lang.String) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v2 java.lang.String) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v3 long) = (r11v2 long), (r11v4 long) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int encodeUtf8(java.lang.CharSequence r25, byte[] r26, int r27, int r28) {
        /*
            r24 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = r28
            long r4 = (long) r2
            long r6 = (long) r3
            long r6 = r6 + r4
            int r8 = r25.length()
            java.lang.String r9 = " at index "
            java.lang.String r10 = "Failed writing "
            if (r8 > r3) goto L_0x0141
            int r11 = r1.length
            int r11 = r11 - r3
            if (r11 < r2) goto L_0x0141
            r2 = 0
        L_0x001a:
            r11 = 1
            r3 = 128(0x80, float:1.794E-43)
            if (r2 >= r8) goto L_0x002f
            char r13 = r0.charAt(r2)
            if (r13 >= r3) goto L_0x002f
            long r11 = r11 + r4
            byte r3 = (byte) r13
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r4, (byte) r3)
            int r2 = r2 + 1
            r4 = r11
            goto L_0x001a
        L_0x002f:
            if (r2 != r8) goto L_0x0033
            int r0 = (int) r4
            return r0
        L_0x0033:
            if (r2 >= r8) goto L_0x013f
            char r13 = r0.charAt(r2)
            if (r13 >= r3) goto L_0x004f
            int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r14 >= 0) goto L_0x004f
            long r14 = r4 + r11
            byte r13 = (byte) r13
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r4, (byte) r13)
            r22 = r6
            r17 = r10
            r20 = r11
            r4 = r14
            r14 = r9
            goto L_0x00f8
        L_0x004f:
            r14 = 2048(0x800, float:2.87E-42)
            r15 = 2
            if (r13 >= r14) goto L_0x0076
            long r17 = r6 - r15
            int r14 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r14 > 0) goto L_0x0076
            r14 = r9
            r17 = r10
            long r9 = r4 + r11
            int r11 = r13 >>> 6
            r11 = r11 | 960(0x3c0, float:1.345E-42)
            byte r11 = (byte) r11
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r4, (byte) r11)
            long r4 = r4 + r15
            r11 = r13 & 63
            r11 = r11 | r3
            byte r11 = (byte) r11
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r9, (byte) r11)
        L_0x0070:
            r22 = r6
            r20 = 1
            goto L_0x00f8
        L_0x0076:
            r14 = r9
            r17 = r10
            r9 = 57343(0xdfff, float:8.0355E-41)
            r10 = 55296(0xd800, float:7.7486E-41)
            r11 = 3
            if (r13 < r10) goto L_0x0085
            if (r9 >= r13) goto L_0x00ad
        L_0x0085:
            long r18 = r6 - r11
            int r18 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r18 > 0) goto L_0x00ad
            r18 = 1
            long r9 = r4 + r18
            int r11 = r13 >>> 12
            r11 = r11 | 480(0x1e0, float:6.73E-43)
            byte r11 = (byte) r11
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r4, (byte) r11)
            long r11 = r4 + r15
            int r15 = r13 >>> 6
            r15 = r15 & 63
            r15 = r15 | r3
            byte r15 = (byte) r15
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r9, (byte) r15)
            r9 = 3
            long r4 = r4 + r9
            r9 = r13 & 63
            r9 = r9 | r3
            byte r9 = (byte) r9
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r11, (byte) r9)
            goto L_0x0070
        L_0x00ad:
            r11 = 4
            long r20 = r6 - r11
            int r20 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r20 > 0) goto L_0x010c
            int r9 = r2 + 1
            if (r9 == r8) goto L_0x0104
            char r2 = r0.charAt(r9)
            boolean r10 = java.lang.Character.isSurrogatePair(r13, r2)
            if (r10 == 0) goto L_0x0103
            int r2 = java.lang.Character.toCodePoint(r13, r2)
            r20 = 1
            long r11 = r4 + r20
            int r10 = r2 >>> 18
            r10 = r10 | 240(0xf0, float:3.36E-43)
            byte r10 = (byte) r10
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r4, (byte) r10)
            r22 = r6
            long r6 = r4 + r15
            int r10 = r2 >>> 12
            r10 = r10 & 63
            r10 = r10 | r3
            byte r10 = (byte) r10
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r11, (byte) r10)
            r10 = 3
            long r11 = r4 + r10
            int r10 = r2 >>> 6
            r10 = r10 & 63
            r10 = r10 | r3
            byte r10 = (byte) r10
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r6, (byte) r10)
            r6 = 4
            long r4 = r4 + r6
            r2 = r2 & 63
            r2 = r2 | r3
            byte r2 = (byte) r2
            com.google.protobuf.C5722OoooOOo.putByte((byte[]) r1, (long) r11, (byte) r2)
            r2 = r9
        L_0x00f8:
            int r2 = r2 + 1
            r9 = r14
            r10 = r17
            r11 = r20
            r6 = r22
            goto L_0x0033
        L_0x0103:
            r2 = r9
        L_0x0104:
            com.google.protobuf.Utf8$UnpairedSurrogateException r0 = new com.google.protobuf.Utf8$UnpairedSurrogateException
            int r2 = r2 + -1
            r0.<init>(r2, r8)
            throw r0
        L_0x010c:
            if (r10 > r13) goto L_0x0124
            if (r13 > r9) goto L_0x0124
            int r1 = r2 + 1
            if (r1 == r8) goto L_0x011e
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r13, r0)
            if (r0 != 0) goto L_0x0124
        L_0x011e:
            com.google.protobuf.Utf8$UnpairedSurrogateException r0 = new com.google.protobuf.Utf8$UnpairedSurrogateException
            r0.<init>(r2, r8)
            throw r0
        L_0x0124:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r6 = r17
            r1.<init>(r6)
            r1.append(r13)
            r7 = r14
            r1.append(r7)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x013f:
            int r0 = (int) r4
            return r0
        L_0x0141:
            r7 = r9
            r6 = r10
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r6)
            int r8 = r8 + -1
            char r0 = r0.charAt(r8)
            r4.append(r0)
            r4.append(r7)
            int r0 = r2 + r3
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5725OoooOoo.encodeUtf8(java.lang.CharSequence, byte[], int, int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0041 A[LOOP:1: B:11:0x0041->B:36:0x0100, LOOP_START, PHI: r2 r4 r9 r12 r14 
      PHI: (r2v2 long) = (r2v0 long), (r2v3 long) binds: [B:8:0x0039, B:36:0x0100] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r4v4 long) = (r4v3 long), (r4v6 long) binds: [B:8:0x0039, B:36:0x0100] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v4 int) = (r9v3 int), (r9v6 int) binds: [B:8:0x0039, B:36:0x0100] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r12v1 long) = (r12v0 long), (r12v2 long) binds: [B:8:0x0039, B:36:0x0100] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r14v1 char) = (r14v0 char), (r14v2 char) binds: [B:8:0x0039, B:36:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void encodeUtf8Direct(java.lang.CharSequence r28, java.nio.ByteBuffer r29) {
        /*
            r27 = this;
            r0 = r28
            r1 = r29
            long r2 = com.google.protobuf.C5722OoooOOo.addressOffset(r29)
            int r4 = r29.position()
            long r4 = (long) r4
            long r4 = r4 + r2
            int r6 = r29.limit()
            long r6 = (long) r6
            long r6 = r6 + r2
            int r8 = r28.length()
            long r9 = (long) r8
            long r11 = r6 - r4
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            java.lang.String r10 = " at index "
            java.lang.String r11 = "Failed writing "
            if (r9 > 0) goto L_0x0150
            r9 = 0
        L_0x0024:
            r12 = 1
            r14 = 128(0x80, float:1.794E-43)
            if (r9 >= r8) goto L_0x0039
            char r15 = r0.charAt(r9)
            if (r15 >= r14) goto L_0x0039
            long r12 = r12 + r4
            byte r14 = (byte) r15
            com.google.protobuf.C5722OoooOOo.putByte(r4, r14)
            int r9 = r9 + 1
            r4 = r12
            goto L_0x0024
        L_0x0039:
            if (r9 != r8) goto L_0x0041
            long r4 = r4 - r2
            int r0 = (int) r4
            oOOO0O0O.o0o00oo0.C6149OoooOoO.position(r1, r0)
            return
        L_0x0041:
            if (r9 >= r8) goto L_0x0145
            char r15 = r0.charAt(r9)
            if (r15 >= r14) goto L_0x005b
            int r16 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r16 >= 0) goto L_0x005b
            long r16 = r4 + r12
            byte r15 = (byte) r15
            com.google.protobuf.C5722OoooOOo.putByte(r4, r15)
            r19 = r2
            r1 = r9
            r9 = r14
            r4 = r16
            goto L_0x0100
        L_0x005b:
            r14 = 2048(0x800, float:2.87E-42)
            r17 = 2
            if (r15 >= r14) goto L_0x0083
            long r19 = r6 - r17
            int r14 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r14 > 0) goto L_0x0083
            r19 = r2
            long r1 = r4 + r12
            int r3 = r15 >>> 6
            r3 = r3 | 960(0x3c0, float:1.345E-42)
            byte r3 = (byte) r3
            com.google.protobuf.C5722OoooOOo.putByte(r4, r3)
            long r4 = r4 + r17
            r3 = r15 & 63
            r14 = 128(0x80, float:1.794E-43)
            r3 = r3 | r14
            byte r3 = (byte) r3
            com.google.protobuf.C5722OoooOOo.putByte(r1, r3)
        L_0x007e:
            r1 = r9
            r9 = 128(0x80, float:1.794E-43)
            goto L_0x0100
        L_0x0083:
            r19 = r2
            r1 = 57343(0xdfff, float:8.0355E-41)
            r2 = 55296(0xd800, float:7.7486E-41)
            r21 = 3
            if (r15 < r2) goto L_0x0091
            if (r1 >= r15) goto L_0x00b8
        L_0x0091:
            long r23 = r6 - r21
            int r3 = (r4 > r23 ? 1 : (r4 == r23 ? 0 : -1))
            if (r3 > 0) goto L_0x00b8
            long r1 = r4 + r12
            int r3 = r15 >>> 12
            r3 = r3 | 480(0x1e0, float:6.73E-43)
            byte r3 = (byte) r3
            com.google.protobuf.C5722OoooOOo.putByte(r4, r3)
            long r12 = r4 + r17
            int r3 = r15 >>> 6
            r3 = r3 & 63
            r14 = 128(0x80, float:1.794E-43)
            r3 = r3 | r14
            byte r3 = (byte) r3
            com.google.protobuf.C5722OoooOOo.putByte(r1, r3)
            long r4 = r4 + r21
            r1 = r15 & 63
            r1 = r1 | r14
            byte r1 = (byte) r1
            com.google.protobuf.C5722OoooOOo.putByte(r12, r1)
            goto L_0x007e
        L_0x00b8:
            r12 = 4
            long r25 = r6 - r12
            int r3 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r3 > 0) goto L_0x0115
            int r1 = r9 + 1
            if (r1 == r8) goto L_0x010d
            char r2 = r0.charAt(r1)
            boolean r3 = java.lang.Character.isSurrogatePair(r15, r2)
            if (r3 == 0) goto L_0x010c
            int r2 = java.lang.Character.toCodePoint(r15, r2)
            r14 = 1
            long r12 = r4 + r14
            int r3 = r2 >>> 18
            r3 = r3 | 240(0xf0, float:3.36E-43)
            byte r3 = (byte) r3
            com.google.protobuf.C5722OoooOOo.putByte(r4, r3)
            long r14 = r4 + r17
            int r3 = r2 >>> 12
            r3 = r3 & 63
            r9 = 128(0x80, float:1.794E-43)
            r3 = r3 | r9
            byte r3 = (byte) r3
            com.google.protobuf.C5722OoooOOo.putByte(r12, r3)
            long r12 = r4 + r21
            int r3 = r2 >>> 6
            r3 = r3 & 63
            r3 = r3 | r9
            byte r3 = (byte) r3
            com.google.protobuf.C5722OoooOOo.putByte(r14, r3)
            r14 = 4
            long r4 = r4 + r14
            r2 = r2 & 63
            r2 = r2 | r9
            byte r2 = (byte) r2
            com.google.protobuf.C5722OoooOOo.putByte(r12, r2)
        L_0x0100:
            int r1 = r1 + 1
            r14 = r9
            r2 = r19
            r12 = 1
            r9 = r1
            r1 = r29
            goto L_0x0041
        L_0x010c:
            r9 = r1
        L_0x010d:
            com.google.protobuf.Utf8$UnpairedSurrogateException r0 = new com.google.protobuf.Utf8$UnpairedSurrogateException
            int r9 = r9 + -1
            r0.<init>(r9, r8)
            throw r0
        L_0x0115:
            if (r2 > r15) goto L_0x012d
            if (r15 > r1) goto L_0x012d
            int r1 = r9 + 1
            if (r1 == r8) goto L_0x0127
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r15, r0)
            if (r0 != 0) goto L_0x012d
        L_0x0127:
            com.google.protobuf.Utf8$UnpairedSurrogateException r0 = new com.google.protobuf.Utf8$UnpairedSurrogateException
            r0.<init>(r9, r8)
            throw r0
        L_0x012d:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r11)
            r1.append(r15)
            r1.append(r10)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0145:
            r19 = r2
            long r4 = r4 - r19
            int r0 = (int) r4
            r1 = r29
            oOOO0O0O.o0o00oo0.C6149OoooOoO.position(r1, r0)
            return
        L_0x0150:
            java.lang.ArrayIndexOutOfBoundsException r2 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            int r8 = r8 + -1
            char r0 = r0.charAt(r8)
            r3.append(r0)
            r3.append(r10)
            int r0 = r29.limit()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5725OoooOoo.encodeUtf8Direct(java.lang.CharSequence, java.nio.ByteBuffer):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0058, code lost:
        if (com.google.protobuf.C5722OoooOOo.getByte(r12, r0) > -65) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x009e, code lost:
        if (com.google.protobuf.C5722OoooOOo.getByte(r12, r0) > -65) goto L_0x00a0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int partialIsValidUtf8(int r11, byte[] r12, int r13, int r14) {
        /*
            r10 = this;
            r0 = r13 | r14
            int r1 = r12.length
            int r1 = r1 - r14
            r0 = r0 | r1
            if (r0 < 0) goto L_0x00a8
            long r0 = (long) r13
            long r13 = (long) r14
            if (r11 == 0) goto L_0x00a1
            int r2 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r2 < 0) goto L_0x0010
            return r11
        L_0x0010:
            byte r2 = (byte) r11
            r3 = -32
            r4 = -1
            r5 = -65
            r6 = 1
            if (r2 >= r3) goto L_0x002a
            r11 = -62
            if (r2 < r11) goto L_0x0029
            long r6 = r6 + r0
            byte r11 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r12, (long) r0)
            if (r11 <= r5) goto L_0x0026
            goto L_0x0029
        L_0x0026:
            r0 = r6
            goto L_0x00a1
        L_0x0029:
            return r4
        L_0x002a:
            r8 = -16
            if (r2 >= r8) goto L_0x005e
            int r11 = r11 >> 8
            int r11 = ~r11
            byte r11 = (byte) r11
            if (r11 != 0) goto L_0x0044
            long r8 = r0 + r6
            byte r11 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r12, (long) r0)
            int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r0 < 0) goto L_0x0043
            int r11 = com.google.protobuf.C5726Ooooo00.incompleteStateFor(r2, r11)
            return r11
        L_0x0043:
            r0 = r8
        L_0x0044:
            if (r11 > r5) goto L_0x005d
            r8 = -96
            if (r2 != r3) goto L_0x004c
            if (r11 < r8) goto L_0x005d
        L_0x004c:
            r3 = -19
            if (r2 != r3) goto L_0x0052
            if (r11 >= r8) goto L_0x005d
        L_0x0052:
            long r2 = r0 + r6
            byte r11 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r12, (long) r0)
            if (r11 <= r5) goto L_0x005b
            goto L_0x005d
        L_0x005b:
            r0 = r2
            goto L_0x00a1
        L_0x005d:
            return r4
        L_0x005e:
            int r3 = r11 >> 8
            int r3 = ~r3
            byte r3 = (byte) r3
            if (r3 != 0) goto L_0x0076
            long r8 = r0 + r6
            byte r3 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r12, (long) r0)
            int r11 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r11 < 0) goto L_0x0073
            int r11 = com.google.protobuf.C5726Ooooo00.incompleteStateFor(r2, r3)
            return r11
        L_0x0073:
            r11 = 0
            r0 = r8
            goto L_0x0079
        L_0x0076:
            int r11 = r11 >> 16
            byte r11 = (byte) r11
        L_0x0079:
            if (r11 != 0) goto L_0x008b
            long r8 = r0 + r6
            byte r11 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r12, (long) r0)
            int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r0 < 0) goto L_0x008a
            int r11 = com.google.protobuf.C5726Ooooo00.incompleteStateFor((int) r2, (int) r3, (int) r11)
            return r11
        L_0x008a:
            r0 = r8
        L_0x008b:
            if (r3 > r5) goto L_0x00a0
            int r2 = r2 << 28
            int r3 = r3 + 112
            int r3 = r3 + r2
            int r2 = r3 >> 30
            if (r2 != 0) goto L_0x00a0
            if (r11 > r5) goto L_0x00a0
            long r2 = r0 + r6
            byte r11 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r12, (long) r0)
            if (r11 <= r5) goto L_0x005b
        L_0x00a0:
            return r4
        L_0x00a1:
            long r13 = r13 - r0
            int r11 = (int) r13
            int r11 = partialIsValidUtf8(r12, r0, r11)
            return r11
        L_0x00a8:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
            int r12 = r12.length
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r14}
            java.lang.String r13 = "Array length=%d, index=%d, limit=%d"
            java.lang.String r12 = java.lang.String.format(r13, r12)
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5725OoooOoo.partialIsValidUtf8(int, byte[], int, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (com.google.protobuf.C5722OoooOOo.getByte(r0) > -65) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0061, code lost:
        if (com.google.protobuf.C5722OoooOOo.getByte(r0) > -65) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00a3, code lost:
        if (com.google.protobuf.C5722OoooOOo.getByte(r0) > -65) goto L_0x00a5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int partialIsValidUtf8Direct(int r10, java.nio.ByteBuffer r11, int r12, int r13) {
        /*
            r9 = this;
            r0 = r12 | r13
            int r1 = r11.limit()
            int r1 = r1 - r13
            r0 = r0 | r1
            if (r0 < 0) goto L_0x00ad
            long r0 = com.google.protobuf.C5722OoooOOo.addressOffset(r11)
            long r2 = (long) r12
            long r0 = r0 + r2
            int r13 = r13 - r12
            long r11 = (long) r13
            long r11 = r11 + r0
            if (r10 == 0) goto L_0x00a6
            int r13 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r13 < 0) goto L_0x001a
            return r10
        L_0x001a:
            byte r13 = (byte) r10
            r2 = -32
            r3 = -1
            r4 = -65
            r5 = 1
            if (r13 >= r2) goto L_0x0034
            r10 = -62
            if (r13 < r10) goto L_0x0033
            long r5 = r5 + r0
            byte r10 = com.google.protobuf.C5722OoooOOo.getByte(r0)
            if (r10 <= r4) goto L_0x0030
            goto L_0x0033
        L_0x0030:
            r0 = r5
            goto L_0x00a6
        L_0x0033:
            return r3
        L_0x0034:
            r7 = -16
            if (r13 >= r7) goto L_0x0064
            int r10 = r10 >> 8
            int r10 = ~r10
            byte r10 = (byte) r10
            if (r10 != 0) goto L_0x004e
            long r7 = r0 + r5
            byte r10 = com.google.protobuf.C5722OoooOOo.getByte(r0)
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 < 0) goto L_0x004d
            int r10 = com.google.protobuf.C5726Ooooo00.incompleteStateFor(r13, r10)
            return r10
        L_0x004d:
            r0 = r7
        L_0x004e:
            if (r10 > r4) goto L_0x0063
            r7 = -96
            if (r13 != r2) goto L_0x0056
            if (r10 < r7) goto L_0x0063
        L_0x0056:
            r2 = -19
            if (r13 != r2) goto L_0x005c
            if (r10 >= r7) goto L_0x0063
        L_0x005c:
            long r5 = r5 + r0
            byte r10 = com.google.protobuf.C5722OoooOOo.getByte(r0)
            if (r10 <= r4) goto L_0x0030
        L_0x0063:
            return r3
        L_0x0064:
            int r2 = r10 >> 8
            int r2 = ~r2
            byte r2 = (byte) r2
            if (r2 != 0) goto L_0x007c
            long r7 = r0 + r5
            byte r2 = com.google.protobuf.C5722OoooOOo.getByte(r0)
            int r10 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r10 < 0) goto L_0x0079
            int r10 = com.google.protobuf.C5726Ooooo00.incompleteStateFor(r13, r2)
            return r10
        L_0x0079:
            r10 = 0
            r0 = r7
            goto L_0x007f
        L_0x007c:
            int r10 = r10 >> 16
            byte r10 = (byte) r10
        L_0x007f:
            if (r10 != 0) goto L_0x0091
            long r7 = r0 + r5
            byte r10 = com.google.protobuf.C5722OoooOOo.getByte(r0)
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 < 0) goto L_0x0090
            int r10 = com.google.protobuf.C5726Ooooo00.incompleteStateFor((int) r13, (int) r2, (int) r10)
            return r10
        L_0x0090:
            r0 = r7
        L_0x0091:
            if (r2 > r4) goto L_0x00a5
            int r13 = r13 << 28
            int r2 = r2 + 112
            int r2 = r2 + r13
            int r13 = r2 >> 30
            if (r13 != 0) goto L_0x00a5
            if (r10 > r4) goto L_0x00a5
            long r5 = r5 + r0
            byte r10 = com.google.protobuf.C5722OoooOOo.getByte(r0)
            if (r10 <= r4) goto L_0x0030
        L_0x00a5:
            return r3
        L_0x00a6:
            long r11 = r11 - r0
            int r10 = (int) r11
            int r10 = partialIsValidUtf8(r0, r10)
            return r10
        L_0x00ad:
            java.lang.ArrayIndexOutOfBoundsException r10 = new java.lang.ArrayIndexOutOfBoundsException
            int r11 = r11.limit()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12, r13}
            java.lang.String r12 = "buffer limit=%d, index=%d, limit=%d"
            java.lang.String r11 = java.lang.String.format(r12, r11)
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5725OoooOoo.partialIsValidUtf8Direct(int, java.nio.ByteBuffer, int, int):int");
    }

    private static int unsafeEstimateConsecutiveAscii(long j, int i) {
        if (i < 16) {
            return 0;
        }
        int i2 = (int) ((-j) & 7);
        int i3 = i2;
        while (i3 > 0) {
            long j2 = 1 + j;
            if (C5722OoooOOo.getByte(j) < 0) {
                return i2 - i3;
            }
            i3--;
            j = j2;
        }
        int i4 = i - i2;
        while (i4 >= 8 && (C5722OoooOOo.getLong(j) & -9187201950435737472L) == 0) {
            j += 8;
            i4 -= 8;
        }
        return i - i4;
    }

    private static int unsafeIncompleteStateFor(long j, int i, int i2) {
        if (i2 == 0) {
            return C5726Ooooo00.incompleteStateFor(i);
        }
        if (i2 == 1) {
            return C5726Ooooo00.incompleteStateFor(i, C5722OoooOOo.getByte(j));
        }
        if (i2 == 2) {
            return C5726Ooooo00.incompleteStateFor(i, (int) C5722OoooOOo.getByte(j), (int) C5722OoooOOo.getByte(j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0064, code lost:
        return -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int partialIsValidUtf8(byte[] r10, long r11, int r13) {
        /*
            int r0 = unsafeEstimateConsecutiveAscii(r10, r11, r13)
            int r13 = r13 - r0
            long r0 = (long) r0
            long r11 = r11 + r0
        L_0x0007:
            r0 = 0
            r1 = r0
        L_0x0009:
            r2 = 1
            if (r13 <= 0) goto L_0x001a
            long r4 = r11 + r2
            byte r1 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r10, (long) r11)
            if (r1 < 0) goto L_0x0019
            int r13 = r13 + -1
            r11 = r4
            goto L_0x0009
        L_0x0019:
            r11 = r4
        L_0x001a:
            if (r13 != 0) goto L_0x001d
            return r0
        L_0x001d:
            int r0 = r13 + -1
            r4 = -32
            r5 = -1
            r6 = -65
            if (r1 >= r4) goto L_0x003a
            if (r0 != 0) goto L_0x0029
            return r1
        L_0x0029:
            int r13 = r13 + -2
            r0 = -62
            if (r1 < r0) goto L_0x0039
            long r2 = r2 + r11
            byte r11 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r10, (long) r11)
            if (r11 <= r6) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r11 = r2
            goto L_0x0007
        L_0x0039:
            return r5
        L_0x003a:
            r7 = -16
            r8 = 2
            if (r1 >= r7) goto L_0x0065
            r7 = 2
            if (r0 >= r7) goto L_0x0048
            int r10 = unsafeIncompleteStateFor(r10, r1, r11, r0)
            return r10
        L_0x0048:
            int r13 = r13 + -3
            long r2 = r2 + r11
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r10, (long) r11)
            if (r0 > r6) goto L_0x0064
            r7 = -96
            if (r1 != r4) goto L_0x0057
            if (r0 < r7) goto L_0x0064
        L_0x0057:
            r4 = -19
            if (r1 != r4) goto L_0x005d
            if (r0 >= r7) goto L_0x0064
        L_0x005d:
            long r11 = r11 + r8
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r10, (long) r2)
            if (r0 <= r6) goto L_0x0007
        L_0x0064:
            return r5
        L_0x0065:
            r4 = 3
            if (r0 >= r4) goto L_0x006d
            int r10 = unsafeIncompleteStateFor(r10, r1, r11, r0)
            return r10
        L_0x006d:
            int r13 = r13 + -4
            long r2 = r2 + r11
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r10, (long) r11)
            if (r0 > r6) goto L_0x008f
            int r1 = r1 << 28
            int r0 = r0 + 112
            int r0 = r0 + r1
            int r0 = r0 >> 30
            if (r0 != 0) goto L_0x008f
            long r8 = r8 + r11
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r10, (long) r2)
            if (r0 > r6) goto L_0x008f
            r0 = 3
            long r11 = r11 + r0
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte((byte[]) r10, (long) r8)
            if (r0 <= r6) goto L_0x0007
        L_0x008f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5725OoooOoo.partialIsValidUtf8(byte[], long, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0064, code lost:
        return -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int partialIsValidUtf8(long r10, int r12) {
        /*
            int r0 = unsafeEstimateConsecutiveAscii(r10, r12)
            long r1 = (long) r0
            long r10 = r10 + r1
            int r12 = r12 - r0
        L_0x0007:
            r0 = 0
            r1 = r0
        L_0x0009:
            r2 = 1
            if (r12 <= 0) goto L_0x001a
            long r4 = r10 + r2
            byte r1 = com.google.protobuf.C5722OoooOOo.getByte(r10)
            if (r1 < 0) goto L_0x0019
            int r12 = r12 + -1
            r10 = r4
            goto L_0x0009
        L_0x0019:
            r10 = r4
        L_0x001a:
            if (r12 != 0) goto L_0x001d
            return r0
        L_0x001d:
            int r0 = r12 + -1
            r4 = -32
            r5 = -1
            r6 = -65
            if (r1 >= r4) goto L_0x003a
            if (r0 != 0) goto L_0x0029
            return r1
        L_0x0029:
            int r12 = r12 + -2
            r0 = -62
            if (r1 < r0) goto L_0x0039
            long r2 = r2 + r10
            byte r10 = com.google.protobuf.C5722OoooOOo.getByte(r10)
            if (r10 <= r6) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r10 = r2
            goto L_0x0007
        L_0x0039:
            return r5
        L_0x003a:
            r7 = -16
            r8 = 2
            if (r1 >= r7) goto L_0x0065
            r7 = 2
            if (r0 >= r7) goto L_0x0048
            int r10 = unsafeIncompleteStateFor(r10, r1, r0)
            return r10
        L_0x0048:
            int r12 = r12 + -3
            long r2 = r2 + r10
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte(r10)
            if (r0 > r6) goto L_0x0064
            r7 = -96
            if (r1 != r4) goto L_0x0057
            if (r0 < r7) goto L_0x0064
        L_0x0057:
            r4 = -19
            if (r1 != r4) goto L_0x005d
            if (r0 >= r7) goto L_0x0064
        L_0x005d:
            long r10 = r10 + r8
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte(r2)
            if (r0 <= r6) goto L_0x0007
        L_0x0064:
            return r5
        L_0x0065:
            r4 = 3
            if (r0 >= r4) goto L_0x006d
            int r10 = unsafeIncompleteStateFor(r10, r1, r0)
            return r10
        L_0x006d:
            int r12 = r12 + -4
            long r2 = r2 + r10
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte(r10)
            if (r0 > r6) goto L_0x008f
            int r1 = r1 << 28
            int r0 = r0 + 112
            int r0 = r0 + r1
            int r0 = r0 >> 30
            if (r0 != 0) goto L_0x008f
            long r8 = r8 + r10
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte(r2)
            if (r0 > r6) goto L_0x008f
            r0 = 3
            long r10 = r10 + r0
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte(r8)
            if (r0 <= r6) goto L_0x0007
        L_0x008f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C5725OoooOoo.partialIsValidUtf8(long, int):int");
    }
}
