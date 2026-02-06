package androidx.datastore.preferences.protobuf;

import oOOO0O0O.o000oOoo.C1745o00oO0O;
import oOOO0O0O.o000oOoo.C1749o0ooOO0;

/* renamed from: androidx.datastore.preferences.protobuf.OooOOOo  reason: case insensitive filesystem */
public final class C0358OooOOOo extends C1749o0ooOO0 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C0358OooOOOo(int i) {
        this.HISPj7KHQ7 = i;
    }

    public static int OooO00o(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            int i3 = C0359OooOOo0.HISPj7KHQ7;
            if (i > -12) {
                return -1;
            }
            return i;
        } else if (i2 == 1) {
            return C0359OooOOo0.cWbN6pumKk(i, C1745o00oO0O.OooO0O0(bArr, j));
        } else {
            if (i2 == 2) {
                return C0359OooOOo0.SJowARcXwM(i, C1745o00oO0O.OooO0O0(bArr, j), C1745o00oO0O.OooO0O0(bArr, j + 1));
            }
            throw new AssertionError();
        }
    }

    public static int OyIbF7L6XB(long j, int i, int i2) {
        if (i2 == 0) {
            int i3 = C0359OooOOo0.HISPj7KHQ7;
            if (i > -12) {
                return -1;
            }
            return i;
        } else if (i2 == 1) {
            return C0359OooOOo0.cWbN6pumKk(i, C1745o00oO0O.OooO00o(j));
        } else {
            if (i2 == 2) {
                return C0359OooOOo0.SJowARcXwM(i, C1745o00oO0O.OooO00o(j), C1745o00oO0O.OooO00o(j + 1));
            }
            throw new AssertionError();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003b A[LOOP:1: B:14:0x003b->B:38:0x00f6, LOOP_START, PHI: r2 r5 r10 r11 r12 
      PHI: (r2v10 int) = (r2v9 int), (r2v12 int) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r5v19 long) = (r5v18 long), (r5v20 long) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v15 java.lang.String) = (r10v14 java.lang.String), (r10v16 java.lang.String) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v2 java.lang.String) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r12v3 long) = (r12v2 long), (r12v4 long) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int DxDJysLV5r(java.lang.String r24, byte[] r25, int r26, int r27) {
        /*
            r23 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r23
            r4 = r27
            int r5 = r3.HISPj7KHQ7
            switch(r5) {
                case 0: goto L_0x0160;
                default: goto L_0x000f;
            }
        L_0x000f:
            long r5 = (long) r2
            long r7 = (long) r4
            long r7 = r7 + r5
            int r9 = r24.length()
            java.lang.String r10 = " at index "
            java.lang.String r11 = "Failed writing "
            if (r9 > r4) goto L_0x013e
            int r12 = r1.length
            int r12 = r12 - r4
            if (r12 < r2) goto L_0x013e
            r2 = 0
        L_0x0021:
            r12 = 1
            r4 = 128(0x80, float:1.794E-43)
            if (r2 >= r9) goto L_0x0036
            char r14 = r0.charAt(r2)
            if (r14 >= r4) goto L_0x0036
            long r12 = r12 + r5
            byte r4 = (byte) r14
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r5, r4)
            int r2 = r2 + 1
            r5 = r12
            goto L_0x0021
        L_0x0036:
            if (r2 != r9) goto L_0x003b
        L_0x0038:
            int r0 = (int) r5
            goto L_0x013d
        L_0x003b:
            if (r2 >= r9) goto L_0x0038
            char r14 = r0.charAt(r2)
            if (r14 >= r4) goto L_0x0053
            int r15 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r15 >= 0) goto L_0x0053
            long r15 = r5 + r12
            byte r14 = (byte) r14
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r5, r14)
            r18 = r11
            r5 = r15
            r15 = r10
            goto L_0x00f6
        L_0x0053:
            r15 = 2048(0x800, float:2.87E-42)
            r16 = 2
            if (r14 >= r15) goto L_0x0077
            long r18 = r7 - r16
            int r15 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r15 > 0) goto L_0x0077
            r15 = r10
            r18 = r11
            long r10 = r5 + r12
            int r12 = r14 >>> 6
            r12 = r12 | 960(0x3c0, float:1.345E-42)
            byte r12 = (byte) r12
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r5, r12)
            long r5 = r5 + r16
            r12 = r14 & 63
            r12 = r12 | r4
            byte r12 = (byte) r12
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r10, r12)
            goto L_0x00f6
        L_0x0077:
            r15 = r10
            r18 = r11
            r10 = 57343(0xdfff, float:8.0355E-41)
            r11 = 55296(0xd800, float:7.7486E-41)
            r12 = 3
            if (r14 < r11) goto L_0x0086
            if (r10 >= r14) goto L_0x00ae
        L_0x0086:
            long r19 = r7 - r12
            int r19 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r19 > 0) goto L_0x00ae
            r19 = 1
            long r10 = r5 + r19
            int r12 = r14 >>> 12
            r12 = r12 | 480(0x1e0, float:6.73E-43)
            byte r12 = (byte) r12
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r5, r12)
            long r12 = r5 + r16
            int r16 = r14 >>> 6
            r3 = r16 & 63
            r3 = r3 | r4
            byte r3 = (byte) r3
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r10, r3)
            r10 = 3
            long r5 = r5 + r10
            r3 = r14 & 63
            r3 = r3 | r4
            byte r3 = (byte) r3
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r12, r3)
            goto L_0x00f6
        L_0x00ae:
            r12 = 4
            long r21 = r7 - r12
            int r3 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            if (r3 > 0) goto L_0x010a
            int r3 = r2 + 1
            if (r3 == r9) goto L_0x0102
            char r2 = r0.charAt(r3)
            boolean r10 = java.lang.Character.isSurrogatePair(r14, r2)
            if (r10 == 0) goto L_0x0101
            int r2 = java.lang.Character.toCodePoint(r14, r2)
            r10 = 1
            long r12 = r5 + r10
            int r14 = r2 >>> 18
            r14 = r14 | 240(0xf0, float:3.36E-43)
            byte r14 = (byte) r14
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r5, r14)
            long r10 = r5 + r16
            int r14 = r2 >>> 12
            r14 = r14 & 63
            r14 = r14 | r4
            byte r14 = (byte) r14
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r12, r14)
            r12 = 3
            long r12 = r12 + r5
            int r14 = r2 >>> 6
            r14 = r14 & 63
            r14 = r14 | r4
            byte r14 = (byte) r14
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r10, r14)
            r10 = 4
            long r5 = r5 + r10
            r2 = r2 & 63
            r2 = r2 | r4
            byte r2 = (byte) r2
            oOOO0O0O.o000oOoo.C1745o00oO0O.OooOOOo(r1, r12, r2)
            r2 = r3
        L_0x00f6:
            int r2 = r2 + 1
            r3 = r23
            r10 = r15
            r11 = r18
            r12 = 1
            goto L_0x003b
        L_0x0101:
            r2 = r3
        L_0x0102:
            androidx.datastore.preferences.protobuf.Utf8$UnpairedSurrogateException r0 = new androidx.datastore.preferences.protobuf.Utf8$UnpairedSurrogateException
            int r2 = r2 + -1
            r0.<init>(r2, r9)
            throw r0
        L_0x010a:
            if (r11 > r14) goto L_0x0122
            if (r14 > r10) goto L_0x0122
            int r1 = r2 + 1
            if (r1 == r9) goto L_0x011c
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r14, r0)
            if (r0 != 0) goto L_0x0122
        L_0x011c:
            androidx.datastore.preferences.protobuf.Utf8$UnpairedSurrogateException r0 = new androidx.datastore.preferences.protobuf.Utf8$UnpairedSurrogateException
            r0.<init>(r2, r9)
            throw r0
        L_0x0122:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r3 = r18
            r1.<init>(r3)
            r1.append(r14)
            r7 = r15
            r1.append(r7)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x013d:
            return r0
        L_0x013e:
            r7 = r10
            r3 = r11
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            int r9 = r9 + -1
            char r0 = r0.charAt(r9)
            r5.append(r0)
            r5.append(r7)
            int r0 = r2 + r4
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r1.<init>(r0)
            throw r1
        L_0x0160:
            int r3 = r24.length()
            int r4 = r4 + r2
            r5 = 0
        L_0x0166:
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r3) goto L_0x017a
            int r7 = r5 + r2
            if (r7 >= r4) goto L_0x017a
            char r8 = r0.charAt(r5)
            if (r8 >= r6) goto L_0x017a
            byte r6 = (byte) r8
            r1[r7] = r6
            int r5 = r5 + 1
            goto L_0x0166
        L_0x017a:
            if (r5 != r3) goto L_0x0180
            int r0 = r2 + r3
            goto L_0x025d
        L_0x0180:
            int r2 = r2 + r5
        L_0x0181:
            if (r5 >= r3) goto L_0x025c
            char r7 = r0.charAt(r5)
            if (r7 >= r6) goto L_0x0193
            if (r2 >= r4) goto L_0x0193
            int r8 = r2 + 1
            byte r7 = (byte) r7
            r1[r2] = r7
            r2 = r8
            goto L_0x0217
        L_0x0193:
            r8 = 2048(0x800, float:2.87E-42)
            if (r7 >= r8) goto L_0x01ad
            int r8 = r4 + -2
            if (r2 > r8) goto L_0x01ad
            int r8 = r2 + 1
            int r9 = r7 >>> 6
            r9 = r9 | 960(0x3c0, float:1.345E-42)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r2 = r2 + 2
            r7 = r7 & 63
            r7 = r7 | r6
            byte r7 = (byte) r7
            r1[r8] = r7
            goto L_0x0217
        L_0x01ad:
            r8 = 57343(0xdfff, float:8.0355E-41)
            r9 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r9) goto L_0x01b7
            if (r8 >= r7) goto L_0x01d7
        L_0x01b7:
            int r10 = r4 + -3
            if (r2 > r10) goto L_0x01d7
            int r8 = r2 + 1
            int r9 = r7 >>> 12
            r9 = r9 | 480(0x1e0, float:6.73E-43)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r9 = r2 + 2
            int r10 = r7 >>> 6
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r8] = r10
            int r2 = r2 + 3
            r7 = r7 & 63
            r7 = r7 | r6
            byte r7 = (byte) r7
            r1[r9] = r7
            goto L_0x0217
        L_0x01d7:
            int r10 = r4 + -4
            if (r2 > r10) goto L_0x0224
            int r8 = r5 + 1
            int r9 = r24.length()
            if (r8 == r9) goto L_0x021c
            char r5 = r0.charAt(r8)
            boolean r9 = java.lang.Character.isSurrogatePair(r7, r5)
            if (r9 == 0) goto L_0x021b
            int r5 = java.lang.Character.toCodePoint(r7, r5)
            int r7 = r2 + 1
            int r9 = r5 >>> 18
            r9 = r9 | 240(0xf0, float:3.36E-43)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r9 = r2 + 2
            int r10 = r5 >>> 12
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r7] = r10
            int r7 = r2 + 3
            int r10 = r5 >>> 6
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r9] = r10
            int r2 = r2 + 4
            r5 = r5 & 63
            r5 = r5 | r6
            byte r5 = (byte) r5
            r1[r7] = r5
            r5 = r8
        L_0x0217:
            int r5 = r5 + 1
            goto L_0x0181
        L_0x021b:
            r5 = r8
        L_0x021c:
            androidx.datastore.preferences.protobuf.Utf8$UnpairedSurrogateException r0 = new androidx.datastore.preferences.protobuf.Utf8$UnpairedSurrogateException
            int r5 = r5 + -1
            r0.<init>(r5, r3)
            throw r0
        L_0x0224:
            if (r9 > r7) goto L_0x0240
            if (r7 > r8) goto L_0x0240
            int r1 = r5 + 1
            int r4 = r24.length()
            if (r1 == r4) goto L_0x023a
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r7, r0)
            if (r0 != 0) goto L_0x0240
        L_0x023a:
            androidx.datastore.preferences.protobuf.Utf8$UnpairedSurrogateException r0 = new androidx.datastore.preferences.protobuf.Utf8$UnpairedSurrogateException
            r0.<init>(r5, r3)
            throw r0
        L_0x0240:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed writing "
            r1.<init>(r3)
            r1.append(r7)
            java.lang.String r3 = " at index "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x025c:
            r0 = r2
        L_0x025d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0358OooOOOo.DxDJysLV5r(java.lang.String, byte[], int, int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String HISPj7KHQ7(byte[] r10, int r11, int r12) {
        /*
            r9 = this;
            int r0 = r9.HISPj7KHQ7
            switch(r0) {
                case 0: goto L_0x002b;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = oOOO0O0O.o000oOoo.C1703OooOooo.HISPj7KHQ7
            r0.<init>(r10, r11, r12, r1)
            r2 = 65533(0xfffd, float:9.1831E-41)
            int r2 = r0.indexOf(r2)
            if (r2 >= 0) goto L_0x0016
            goto L_0x0025
        L_0x0016:
            byte[] r1 = r0.getBytes(r1)
            int r12 = r12 + r11
            byte[] r10 = java.util.Arrays.copyOfRange(r10, r11, r12)
            boolean r10 = java.util.Arrays.equals(r1, r10)
            if (r10 == 0) goto L_0x0026
        L_0x0025:
            return r0
        L_0x0026:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r10 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r10
        L_0x002b:
            r0 = r11 | r12
            int r1 = r10.length
            int r1 = r1 - r11
            int r1 = r1 - r12
            r0 = r0 | r1
            if (r0 < 0) goto L_0x00ce
            int r0 = r11 + r12
            char[] r12 = new char[r12]
            r7 = 0
            r1 = r7
        L_0x0039:
            if (r11 >= r0) goto L_0x004d
            byte r2 = r10[r11]
            boolean r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.cWbN6pumKk(r2)
            if (r3 != 0) goto L_0x0044
            goto L_0x004d
        L_0x0044:
            int r11 = r11 + 1
            int r3 = r1 + 1
            char r2 = (char) r2
            r12[r1] = r2
            r1 = r3
            goto L_0x0039
        L_0x004d:
            r8 = r1
        L_0x004e:
            if (r11 >= r0) goto L_0x00c8
            int r1 = r11 + 1
            byte r2 = r10[r11]
            boolean r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.cWbN6pumKk(r2)
            if (r3 == 0) goto L_0x0076
            int r11 = r8 + 1
            char r2 = (char) r2
            r12[r8] = r2
        L_0x005f:
            if (r1 >= r0) goto L_0x0073
            byte r2 = r10[r1]
            boolean r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.cWbN6pumKk(r2)
            if (r3 != 0) goto L_0x006a
            goto L_0x0073
        L_0x006a:
            int r1 = r1 + 1
            int r3 = r11 + 1
            char r2 = (char) r2
            r12[r11] = r2
            r11 = r3
            goto L_0x005f
        L_0x0073:
            r8 = r11
            r11 = r1
            goto L_0x004e
        L_0x0076:
            r3 = -32
            if (r2 >= r3) goto L_0x008c
            if (r1 >= r0) goto L_0x0087
            int r11 = r11 + 2
            byte r1 = r10[r1]
            int r3 = r8 + 1
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.SJowARcXwM(r2, r1, r12, r8)
            r8 = r3
            goto L_0x004e
        L_0x0087:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r10 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r10
        L_0x008c:
            r3 = -16
            if (r2 >= r3) goto L_0x00a8
            int r3 = r0 + -1
            if (r1 >= r3) goto L_0x00a3
            int r3 = r11 + 2
            byte r1 = r10[r1]
            int r11 = r11 + 3
            byte r3 = r10[r3]
            int r4 = r8 + 1
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OyIbF7L6XB(r2, r1, r3, r12, r8)
            r8 = r4
            goto L_0x004e
        L_0x00a3:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r10 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r10
        L_0x00a8:
            int r3 = r0 + -2
            if (r1 >= r3) goto L_0x00c3
            int r3 = r11 + 2
            byte r4 = r10[r1]
            int r1 = r11 + 3
            byte r3 = r10[r3]
            int r11 = r11 + 4
            byte r5 = r10[r1]
            r1 = r2
            r2 = r4
            r4 = r5
            r5 = r12
            r6 = r8
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.R7N8DF4OVS(r1, r2, r3, r4, r5, r6)
            int r8 = r8 + 2
            goto L_0x004e
        L_0x00c3:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r10 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r10
        L_0x00c8:
            java.lang.String r10 = new java.lang.String
            r10.<init>(r12, r7, r8)
            return r10
        L_0x00ce:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            int r10 = r10.length
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11, r12}
            java.lang.String r11 = "buffer length=%d, index=%d, size=%d"
            java.lang.String r10 = java.lang.String.format(r11, r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0358OooOOOo.HISPj7KHQ7(byte[], int, int):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003b, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5) > -65) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0200, code lost:
        if (r1[r0] > -65) goto L_0x01d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0243, code lost:
        if (r1[r0] > -65) goto L_0x01d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006f, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5) > -65) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b5, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5) > -65) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int R7N8DF4OVS(int r22, byte[] r23, int r24, int r25) {
        /*
            r21 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r21
            r4 = r25
            int r5 = r3.HISPj7KHQ7
            switch(r5) {
                case 0: goto L_0x01b3;
                default: goto L_0x000f;
            }
        L_0x000f:
            r5 = r2 | r4
            int r6 = r1.length
            int r6 = r6 - r4
            r5 = r5 | r6
            if (r5 < 0) goto L_0x0196
            long r5 = (long) r2
            long r7 = (long) r4
            r2 = 16
            r9 = -19
            r10 = -16
            r11 = -62
            r12 = -96
            r13 = -32
            r15 = -65
            r16 = 1
            if (r0 == 0) goto L_0x00b8
            int r18 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r18 < 0) goto L_0x0030
            goto L_0x0195
        L_0x0030:
            byte r4 = (byte) r0
            if (r4 >= r13) goto L_0x0045
            if (r4 < r11) goto L_0x0042
            long r18 = r5 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            if (r0 <= r15) goto L_0x003e
            goto L_0x0042
        L_0x003e:
            r5 = r18
            goto L_0x00b8
        L_0x0042:
            r0 = -1
            goto L_0x0195
        L_0x0045:
            if (r4 >= r10) goto L_0x0072
            int r0 = r0 >> 8
            int r0 = ~r0
            byte r0 = (byte) r0
            if (r0 != 0) goto L_0x005f
            long r18 = r5 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            int r5 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r5 < 0) goto L_0x005d
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.cWbN6pumKk(r4, r0)
            goto L_0x0195
        L_0x005d:
            r5 = r18
        L_0x005f:
            if (r0 > r15) goto L_0x0042
            if (r4 != r13) goto L_0x0065
            if (r0 < r12) goto L_0x0042
        L_0x0065:
            if (r4 != r9) goto L_0x0069
            if (r0 >= r12) goto L_0x0042
        L_0x0069:
            long r18 = r5 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            if (r0 <= r15) goto L_0x003e
            goto L_0x0042
        L_0x0072:
            int r14 = r0 >> 8
            int r14 = ~r14
            byte r14 = (byte) r14
            if (r14 != 0) goto L_0x008c
            long r18 = r5 + r16
            byte r14 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            int r0 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r0 < 0) goto L_0x0088
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.cWbN6pumKk(r4, r14)
            goto L_0x0195
        L_0x0088:
            r5 = r18
            r0 = 0
            goto L_0x008e
        L_0x008c:
            int r0 = r0 >> r2
            byte r0 = (byte) r0
        L_0x008e:
            if (r0 != 0) goto L_0x00a2
            long r18 = r5 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            int r5 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r5 < 0) goto L_0x00a0
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.SJowARcXwM(r4, r14, r0)
            goto L_0x0195
        L_0x00a0:
            r5 = r18
        L_0x00a2:
            if (r14 > r15) goto L_0x0042
            int r4 = r4 << 28
            int r14 = r14 + 112
            int r14 = r14 + r4
            int r4 = r14 >> 30
            if (r4 != 0) goto L_0x0042
            if (r0 > r15) goto L_0x0042
            long r18 = r5 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            if (r0 <= r15) goto L_0x003e
            goto L_0x0042
        L_0x00b8:
            long r7 = r7 - r5
            int r0 = (int) r7
            if (r0 >= r2) goto L_0x00be
            r4 = 0
            goto L_0x0108
        L_0x00be:
            int r2 = (int) r5
            r2 = r2 & 7
            int r2 = 8 - r2
            r7 = r5
            r4 = 0
        L_0x00c5:
            if (r4 >= r2) goto L_0x00d5
            long r18 = r7 + r16
            byte r7 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r7)
            if (r7 >= 0) goto L_0x00d0
            goto L_0x0108
        L_0x00d0:
            int r4 = r4 + 1
            r7 = r18
            goto L_0x00c5
        L_0x00d5:
            int r2 = r4 + 8
            if (r2 > r0) goto L_0x00f8
            long r18 = oOOO0O0O.o000oOoo.C1745o00oO0O.HISPj7KHQ7
            long r9 = r18 + r7
            long r9 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO(r1, r9)
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r18
            r18 = 0
            int r9 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r9 == 0) goto L_0x00ef
            goto L_0x00f8
        L_0x00ef:
            r9 = 8
            long r7 = r7 + r9
            r4 = r2
            r9 = -19
            r10 = -16
            goto L_0x00d5
        L_0x00f8:
            if (r4 >= r0) goto L_0x0107
            long r9 = r7 + r16
            byte r2 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r7)
            if (r2 >= 0) goto L_0x0103
            goto L_0x0108
        L_0x0103:
            int r4 = r4 + 1
            r7 = r9
            goto L_0x00f8
        L_0x0107:
            r4 = r0
        L_0x0108:
            int r0 = r0 - r4
            long r7 = (long) r4
            long r5 = r5 + r7
        L_0x010b:
            r2 = 0
        L_0x010c:
            if (r0 <= 0) goto L_0x011b
            long r7 = r5 + r16
            byte r2 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            if (r2 < 0) goto L_0x011a
            int r0 = r0 + -1
            r5 = r7
            goto L_0x010c
        L_0x011a:
            r5 = r7
        L_0x011b:
            if (r0 != 0) goto L_0x0120
            r0 = 0
            goto L_0x0195
        L_0x0120:
            int r4 = r0 + -1
            if (r2 >= r13) goto L_0x013b
            if (r4 != 0) goto L_0x0129
            r0 = r2
            goto L_0x0195
        L_0x0129:
            int r0 = r0 + -2
            if (r2 < r11) goto L_0x0042
            long r7 = r5 + r16
            byte r2 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            if (r2 <= r15) goto L_0x0137
            goto L_0x0042
        L_0x0137:
            r5 = r7
            r14 = -19
            goto L_0x010b
        L_0x013b:
            r7 = 2
            r9 = -16
            if (r2 >= r9) goto L_0x0166
            r10 = 2
            if (r4 >= r10) goto L_0x0149
            int r0 = OooO00o(r1, r2, r5, r4)
            goto L_0x0195
        L_0x0149:
            int r0 = r0 + -3
            long r9 = r5 + r16
            byte r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            if (r4 > r15) goto L_0x0042
            if (r2 != r13) goto L_0x0157
            if (r4 < r12) goto L_0x0042
        L_0x0157:
            r14 = -19
            if (r2 != r14) goto L_0x015d
            if (r4 >= r12) goto L_0x0042
        L_0x015d:
            long r5 = r5 + r7
            byte r2 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r9)
            if (r2 <= r15) goto L_0x010b
            goto L_0x0042
        L_0x0166:
            r14 = -19
            r9 = 3
            if (r4 >= r9) goto L_0x0170
            int r0 = OooO00o(r1, r2, r5, r4)
            goto L_0x0195
        L_0x0170:
            int r0 = r0 + -4
            long r9 = r5 + r16
            byte r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r5)
            if (r4 > r15) goto L_0x0042
            int r2 = r2 << 28
            int r4 = r4 + 112
            int r4 = r4 + r2
            int r2 = r4 >> 30
            if (r2 != 0) goto L_0x0042
            long r7 = r7 + r5
            byte r2 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r9)
            if (r2 > r15) goto L_0x0042
            r9 = 3
            long r5 = r5 + r9
            byte r2 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0O0(r1, r7)
            if (r2 <= r15) goto L_0x010b
            goto L_0x0042
        L_0x0195:
            return r0
        L_0x0196:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            int r1 = r1.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r24)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r25)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r4}
            java.lang.String r2 = "Array length=%d, index=%d, limit=%d"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1)
            throw r0
        L_0x01b3:
            r5 = 0
            r6 = -19
            r7 = -16
            r8 = -62
            r9 = -96
            r10 = -32
            r11 = -1
            r12 = -65
            if (r0 == 0) goto L_0x0246
            if (r2 < r4) goto L_0x01c7
            goto L_0x02b3
        L_0x01c7:
            byte r13 = (byte) r0
            if (r13 >= r10) goto L_0x01d9
            if (r13 < r8) goto L_0x01d6
            int r0 = r2 + 1
            byte r2 = r1[r2]
            if (r2 <= r12) goto L_0x01d3
            goto L_0x01d6
        L_0x01d3:
            r2 = r0
            goto L_0x0246
        L_0x01d6:
            r0 = r11
            goto L_0x02b3
        L_0x01d9:
            if (r13 >= r7) goto L_0x0203
            int r0 = r0 >> 8
            int r0 = ~r0
            byte r0 = (byte) r0
            if (r0 != 0) goto L_0x01ed
            int r0 = r2 + 1
            byte r2 = r1[r2]
            if (r0 < r4) goto L_0x01f2
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.cWbN6pumKk(r13, r2)
            goto L_0x02b3
        L_0x01ed:
            r20 = r2
            r2 = r0
            r0 = r20
        L_0x01f2:
            if (r2 > r12) goto L_0x01d6
            if (r13 != r10) goto L_0x01f8
            if (r2 < r9) goto L_0x01d6
        L_0x01f8:
            if (r13 != r6) goto L_0x01fc
            if (r2 >= r9) goto L_0x01d6
        L_0x01fc:
            int r2 = r0 + 1
            byte r0 = r1[r0]
            if (r0 <= r12) goto L_0x0246
            goto L_0x01d6
        L_0x0203:
            int r14 = r0 >> 8
            int r14 = ~r14
            byte r14 = (byte) r14
            if (r14 != 0) goto L_0x0217
            int r0 = r2 + 1
            byte r14 = r1[r2]
            if (r0 < r4) goto L_0x0215
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.cWbN6pumKk(r13, r14)
            goto L_0x02b3
        L_0x0215:
            r2 = r5
            goto L_0x021f
        L_0x0217:
            int r0 = r0 >> 16
            byte r0 = (byte) r0
            r20 = r2
            r2 = r0
            r0 = r20
        L_0x021f:
            if (r2 != 0) goto L_0x0232
            int r2 = r0 + 1
            byte r0 = r1[r0]
            if (r2 < r4) goto L_0x022d
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.SJowARcXwM(r13, r14, r0)
            goto L_0x02b3
        L_0x022d:
            r20 = r2
            r2 = r0
            r0 = r20
        L_0x0232:
            if (r14 > r12) goto L_0x01d6
            int r13 = r13 << 28
            int r14 = r14 + 112
            int r14 = r14 + r13
            int r13 = r14 >> 30
            if (r13 != 0) goto L_0x01d6
            if (r2 > r12) goto L_0x01d6
            int r2 = r0 + 1
            byte r0 = r1[r0]
            if (r0 <= r12) goto L_0x0246
            goto L_0x01d6
        L_0x0246:
            if (r2 >= r4) goto L_0x024f
            byte r0 = r1[r2]
            if (r0 < 0) goto L_0x024f
            int r2 = r2 + 1
            goto L_0x0246
        L_0x024f:
            if (r2 < r4) goto L_0x0253
            goto L_0x02b2
        L_0x0253:
            if (r2 < r4) goto L_0x0257
            goto L_0x02b2
        L_0x0257:
            int r0 = r2 + 1
            byte r13 = r1[r2]
            if (r13 >= 0) goto L_0x02b4
            if (r13 >= r10) goto L_0x026d
            if (r0 < r4) goto L_0x0263
            r5 = r13
            goto L_0x02b2
        L_0x0263:
            if (r13 < r8) goto L_0x026b
            int r2 = r2 + 2
            byte r0 = r1[r0]
            if (r0 <= r12) goto L_0x0253
        L_0x026b:
            r5 = r11
            goto L_0x02b2
        L_0x026d:
            if (r13 >= r7) goto L_0x028d
            int r14 = r4 + -1
            if (r0 < r14) goto L_0x0278
            int r5 = androidx.datastore.preferences.protobuf.C0359OooOOo0.HISPj7KHQ7(r1, r0, r4)
            goto L_0x02b2
        L_0x0278:
            int r14 = r2 + 2
            byte r0 = r1[r0]
            if (r0 > r12) goto L_0x026b
            if (r13 != r10) goto L_0x0282
            if (r0 < r9) goto L_0x026b
        L_0x0282:
            if (r13 != r6) goto L_0x0286
            if (r0 >= r9) goto L_0x026b
        L_0x0286:
            int r2 = r2 + 3
            byte r0 = r1[r14]
            if (r0 <= r12) goto L_0x0253
            goto L_0x026b
        L_0x028d:
            int r14 = r4 + -2
            if (r0 < r14) goto L_0x0296
            int r5 = androidx.datastore.preferences.protobuf.C0359OooOOo0.HISPj7KHQ7(r1, r0, r4)
            goto L_0x02b2
        L_0x0296:
            int r14 = r2 + 2
            byte r0 = r1[r0]
            if (r0 > r12) goto L_0x026b
            int r13 = r13 << 28
            int r0 = r0 + 112
            int r0 = r0 + r13
            int r0 = r0 >> 30
            if (r0 != 0) goto L_0x026b
            int r0 = r2 + 3
            byte r13 = r1[r14]
            if (r13 > r12) goto L_0x026b
            int r2 = r2 + 4
            byte r0 = r1[r0]
            if (r0 <= r12) goto L_0x0253
            goto L_0x026b
        L_0x02b2:
            r0 = r5
        L_0x02b3:
            return r0
        L_0x02b4:
            r2 = r0
            goto L_0x0253
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0358OooOOOo.R7N8DF4OVS(int, byte[], int, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0045, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3) > -65) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0078, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3) > -65) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00be, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3) > -65) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int SJowARcXwM(int r23, java.nio.ByteBuffer r24, int r25, int r26) {
        /*
            r22 = this;
            r0 = r23
            r1 = r25
            r2 = r22
            int r3 = r2.HISPj7KHQ7
            switch(r3) {
                case 0: goto L_0x01a5;
                default: goto L_0x000b;
            }
        L_0x000b:
            r3 = r1 | r26
            int r4 = r24.limit()
            int r4 = r4 - r26
            r3 = r3 | r4
            if (r3 < 0) goto L_0x0185
            long r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.Wja3o2vx62(r24)
            long r5 = (long) r1
            long r3 = r3 + r5
            int r1 = r26 - r1
            long r5 = (long) r1
            long r5 = r5 + r3
            r1 = 16
            r8 = -19
            r9 = -16
            r10 = -62
            r11 = -96
            r12 = 8
            r13 = -32
            r15 = -65
            r16 = 1
            if (r0 == 0) goto L_0x00c1
            int r18 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r18 < 0) goto L_0x003a
            goto L_0x0184
        L_0x003a:
            byte r7 = (byte) r0
            if (r7 >= r13) goto L_0x004f
            if (r7 < r10) goto L_0x004c
            long r18 = r3 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r0 <= r15) goto L_0x0048
            goto L_0x004c
        L_0x0048:
            r3 = r18
            goto L_0x00c1
        L_0x004c:
            r0 = -1
            goto L_0x0184
        L_0x004f:
            if (r7 >= r9) goto L_0x007b
            int r0 = r0 >> r12
            int r0 = ~r0
            byte r0 = (byte) r0
            if (r0 != 0) goto L_0x0068
            long r18 = r3 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            int r3 = (r18 > r5 ? 1 : (r18 == r5 ? 0 : -1))
            if (r3 < 0) goto L_0x0066
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.cWbN6pumKk(r7, r0)
            goto L_0x0184
        L_0x0066:
            r3 = r18
        L_0x0068:
            if (r0 > r15) goto L_0x004c
            if (r7 != r13) goto L_0x006e
            if (r0 < r11) goto L_0x004c
        L_0x006e:
            if (r7 != r8) goto L_0x0072
            if (r0 >= r11) goto L_0x004c
        L_0x0072:
            long r18 = r3 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r0 <= r15) goto L_0x0048
            goto L_0x004c
        L_0x007b:
            int r14 = r0 >> 8
            int r14 = ~r14
            byte r14 = (byte) r14
            if (r14 != 0) goto L_0x0095
            long r18 = r3 + r16
            byte r14 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            int r0 = (r18 > r5 ? 1 : (r18 == r5 ? 0 : -1))
            if (r0 < 0) goto L_0x0091
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.cWbN6pumKk(r7, r14)
            goto L_0x0184
        L_0x0091:
            r3 = r18
            r0 = 0
            goto L_0x0097
        L_0x0095:
            int r0 = r0 >> r1
            byte r0 = (byte) r0
        L_0x0097:
            if (r0 != 0) goto L_0x00ab
            long r18 = r3 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            int r3 = (r18 > r5 ? 1 : (r18 == r5 ? 0 : -1))
            if (r3 < 0) goto L_0x00a9
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.SJowARcXwM(r7, r14, r0)
            goto L_0x0184
        L_0x00a9:
            r3 = r18
        L_0x00ab:
            if (r14 > r15) goto L_0x004c
            int r7 = r7 << 28
            int r14 = r14 + 112
            int r14 = r14 + r7
            int r7 = r14 >> 30
            if (r7 != 0) goto L_0x004c
            if (r0 > r15) goto L_0x004c
            long r18 = r3 + r16
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r0 <= r15) goto L_0x0048
            goto L_0x004c
        L_0x00c1:
            long r5 = r5 - r3
            int r0 = (int) r5
            if (r0 >= r1) goto L_0x00c7
            r1 = 0
            goto L_0x00fe
        L_0x00c7:
            long r5 = -r3
            r18 = 7
            long r5 = r5 & r18
            int r1 = (int) r5
            r5 = r1
            r6 = r3
        L_0x00cf:
            if (r5 <= 0) goto L_0x00e0
            long r18 = r6 + r16
            byte r6 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r6)
            if (r6 >= 0) goto L_0x00db
            int r1 = r1 - r5
            goto L_0x00fe
        L_0x00db:
            int r5 = r5 + -1
            r6 = r18
            goto L_0x00cf
        L_0x00e0:
            int r1 = r0 - r1
        L_0x00e2:
            if (r1 < r12) goto L_0x00fc
            long r18 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO0oo(r6)
            r20 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r18 = r18 & r20
            r20 = 0
            int r5 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r5 != 0) goto L_0x00fc
            r18 = 8
            long r6 = r6 + r18
            int r1 = r1 + -8
            goto L_0x00e2
        L_0x00fc:
            int r1 = r0 - r1
        L_0x00fe:
            long r5 = (long) r1
            long r3 = r3 + r5
            int r0 = r0 - r1
        L_0x0101:
            r1 = 0
        L_0x0102:
            if (r0 <= 0) goto L_0x0111
            long r5 = r3 + r16
            byte r1 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r1 < 0) goto L_0x0110
            int r0 = r0 + -1
            r3 = r5
            goto L_0x0102
        L_0x0110:
            r3 = r5
        L_0x0111:
            if (r0 != 0) goto L_0x0116
            r0 = 0
            goto L_0x0184
        L_0x0116:
            int r5 = r0 + -1
            if (r1 >= r13) goto L_0x012f
            if (r5 != 0) goto L_0x011f
            r0 = r1
            goto L_0x0184
        L_0x011f:
            int r0 = r0 + -2
            if (r1 < r10) goto L_0x004c
            long r5 = r3 + r16
            byte r1 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r1 <= r15) goto L_0x012d
            goto L_0x004c
        L_0x012d:
            r3 = r5
            goto L_0x0101
        L_0x012f:
            r6 = 2
            if (r1 >= r9) goto L_0x0156
            r12 = 2
            if (r5 >= r12) goto L_0x013b
            int r0 = OyIbF7L6XB(r3, r1, r5)
            goto L_0x0184
        L_0x013b:
            int r0 = r0 + -3
            long r18 = r3 + r16
            byte r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r5 > r15) goto L_0x004c
            if (r1 != r13) goto L_0x0149
            if (r5 < r11) goto L_0x004c
        L_0x0149:
            if (r1 != r8) goto L_0x014d
            if (r5 >= r11) goto L_0x004c
        L_0x014d:
            long r3 = r3 + r6
            byte r1 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r18)
            if (r1 <= r15) goto L_0x0101
            goto L_0x004c
        L_0x0156:
            r12 = 3
            if (r5 >= r12) goto L_0x015e
            int r0 = OyIbF7L6XB(r3, r1, r5)
            goto L_0x0184
        L_0x015e:
            int r0 = r0 + -4
            long r18 = r3 + r16
            byte r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r5 > r15) goto L_0x004c
            int r1 = r1 << 28
            int r5 = r5 + 112
            int r5 = r5 + r1
            int r1 = r5 >> 30
            if (r1 != 0) goto L_0x004c
            long r6 = r6 + r3
            byte r1 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r18)
            if (r1 > r15) goto L_0x004c
            r18 = 3
            long r3 = r3 + r18
            byte r1 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r6)
            if (r1 <= r15) goto L_0x0101
            goto L_0x004c
        L_0x0184:
            return r0
        L_0x0185:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            int r3 = r24.limit()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r25)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r26)
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1, r4}
            java.lang.String r3 = "buffer limit=%d, index=%d, limit=%d"
            java.lang.String r1 = java.lang.String.format(r3, r1)
            r0.<init>(r1)
            throw r0
        L_0x01a5:
            int r0 = oOOO0O0O.o000oOoo.C1749o0ooOO0.cWbN6pumKk(r23, r24, r25, r26)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0358OooOOOo.SJowARcXwM(int, java.nio.ByteBuffer, int, int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String eyd3OXAZgV(java.nio.ByteBuffer r21, int r22, int r23) {
        /*
            r20 = this;
            r0 = r22
            r1 = r20
            r2 = r23
            int r3 = r1.HISPj7KHQ7
            switch(r3) {
                case 0: goto L_0x0105;
                default: goto L_0x000b;
            }
        L_0x000b:
            r3 = r0 | r2
            int r4 = r21.limit()
            int r4 = r4 - r0
            int r4 = r4 - r2
            r3 = r3 | r4
            if (r3 < 0) goto L_0x00e5
            long r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.Wja3o2vx62(r21)
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = (long) r2
            long r5 = r5 + r3
            char[] r0 = new char[r2]
            r2 = 0
            r7 = r2
        L_0x0022:
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r13 = 1
            if (r8 >= 0) goto L_0x003b
            byte r8 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            boolean r9 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.cWbN6pumKk(r8)
            if (r9 != 0) goto L_0x0033
            goto L_0x003b
        L_0x0033:
            long r3 = r3 + r13
            int r9 = r7 + 1
            char r8 = (char) r8
            r0[r7] = r8
            r7 = r9
            goto L_0x0022
        L_0x003b:
            r15 = r7
        L_0x003c:
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x00df
            long r7 = r3 + r13
            byte r9 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            boolean r10 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.cWbN6pumKk(r9)
            if (r10 == 0) goto L_0x006b
            int r3 = r15 + 1
            char r4 = (char) r9
            r0[r15] = r4
        L_0x0051:
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x0068
            byte r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r7)
            boolean r9 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.cWbN6pumKk(r4)
            if (r9 != 0) goto L_0x0060
            goto L_0x0068
        L_0x0060:
            long r7 = r7 + r13
            int r9 = r3 + 1
            char r4 = (char) r4
            r0[r3] = r4
            r3 = r9
            goto L_0x0051
        L_0x0068:
            r15 = r3
            r3 = r7
            goto L_0x003c
        L_0x006b:
            r10 = -32
            r11 = 1
            if (r9 >= r10) goto L_0x0072
            r10 = r11
            goto L_0x0073
        L_0x0072:
            r10 = r2
        L_0x0073:
            r16 = 2
            if (r10 == 0) goto L_0x008d
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 >= 0) goto L_0x0088
            long r3 = r3 + r16
            byte r7 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r7)
            int r8 = r15 + 1
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.SJowARcXwM(r9, r7, r0, r15)
            r15 = r8
            goto L_0x003c
        L_0x0088:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r0
        L_0x008d:
            r10 = -16
            if (r9 >= r10) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r11 = r2
        L_0x0093:
            r18 = 3
            if (r11 == 0) goto L_0x00b5
            long r10 = r5 - r13
            int r10 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r10 >= 0) goto L_0x00b0
            long r16 = r3 + r16
            byte r7 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r7)
            long r3 = r3 + r18
            byte r8 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r16)
            int r10 = r15 + 1
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OyIbF7L6XB(r9, r7, r8, r0, r15)
            r15 = r10
            goto L_0x003c
        L_0x00b0:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r0
        L_0x00b5:
            long r10 = r5 - r16
            int r10 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r10 >= 0) goto L_0x00da
            long r16 = r3 + r16
            byte r8 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r7)
            long r18 = r3 + r18
            byte r10 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r16)
            r11 = 4
            long r3 = r3 + r11
            byte r11 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r18)
            r7 = r9
            r9 = r10
            r10 = r11
            r11 = r0
            r12 = r15
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.R7N8DF4OVS(r7, r8, r9, r10, r11, r12)
            int r15 = r15 + 2
            goto L_0x003c
        L_0x00da:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r0
        L_0x00df:
            java.lang.String r3 = new java.lang.String
            r3.<init>(r0, r2, r15)
            return r3
        L_0x00e5:
            java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
            int r4 = r21.limit()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r22)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r23)
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r0, r2}
            java.lang.String r2 = "buffer limit=%d, index=%d, limit=%d"
            java.lang.String r0 = java.lang.String.format(r2, r0)
            r3.<init>(r0)
            throw r3
        L_0x0105:
            java.lang.String r0 = oOOO0O0O.o000oOoo.C1749o0ooOO0.Wja3o2vx62(r21, r22, r23)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0358OooOOOo.eyd3OXAZgV(java.nio.ByteBuffer, int, int):java.lang.String");
    }
}
