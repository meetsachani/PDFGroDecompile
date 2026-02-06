package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;

/* renamed from: oOOO0O0O.o000oOoo.o0ooOO0  reason: case insensitive filesystem */
public abstract class C1749o0ooOO0 {
    public static String Wja3o2vx62(ByteBuffer byteBuffer, int i, int i2) {
        if ((i | i2 | ((byteBuffer.limit() - i) - i2)) >= 0) {
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (r10 < i3) {
                byte b2 = byteBuffer.get(r10);
                if (!C3595DxDJysLV5r.cWbN6pumKk(b2)) {
                    break;
                }
                i = r10 + 1;
                cArr[i4] = (char) b2;
                i4++;
            }
            int i5 = i4;
            while (r10 < i3) {
                int i6 = r10 + 1;
                byte b3 = byteBuffer.get(r10);
                if (C3595DxDJysLV5r.cWbN6pumKk(b3)) {
                    int i7 = i5 + 1;
                    cArr[i5] = (char) b3;
                    while (i6 < i3) {
                        byte b4 = byteBuffer.get(i6);
                        if (!C3595DxDJysLV5r.cWbN6pumKk(b4)) {
                            break;
                        }
                        i6++;
                        cArr[i7] = (char) b4;
                        i7++;
                    }
                    i5 = i7;
                    r10 = i6;
                } else if (b3 < -32) {
                    if (i6 < i3) {
                        r10 += 2;
                        C3595DxDJysLV5r.SJowARcXwM(b3, byteBuffer.get(i6), cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                } else if (b3 < -16) {
                    if (i6 < i3 - 1) {
                        int i8 = r10 + 2;
                        r10 += 3;
                        C3595DxDJysLV5r.OyIbF7L6XB(b3, byteBuffer.get(i6), byteBuffer.get(i8), cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                } else if (i6 < i3 - 2) {
                    byte b5 = byteBuffer.get(i6);
                    int i9 = r10 + 3;
                    byte b6 = byteBuffer.get(r10 + 2);
                    r10 += 4;
                    C3595DxDJysLV5r.R7N8DF4OVS(b3, b5, b6, byteBuffer.get(i9), cArr, i5);
                    i5 += 2;
                } else {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)}));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0057, code lost:
        if (r1.get(r0) > -65) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x009e, code lost:
        if (r1.get(r0) > -65) goto L_0x00a0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int cWbN6pumKk(int r18, java.nio.ByteBuffer r19, int r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = 0
            r5 = -19
            r6 = -16
            r7 = -62
            r8 = -96
            r9 = -32
            r10 = -1
            r11 = -65
            if (r0 == 0) goto L_0x00a1
            if (r2 < r3) goto L_0x001b
            return r0
        L_0x001b:
            byte r12 = (byte) r0
            if (r12 >= r9) goto L_0x002d
            if (r12 < r7) goto L_0x002c
            int r0 = r2 + 1
            byte r2 = r19.get(r20)
            if (r2 <= r11) goto L_0x0029
            goto L_0x002c
        L_0x0029:
            r2 = r0
            goto L_0x00a1
        L_0x002c:
            return r10
        L_0x002d:
            if (r12 >= r6) goto L_0x005a
            int r0 = r0 >> 8
            int r0 = ~r0
            byte r0 = (byte) r0
            if (r0 != 0) goto L_0x0042
            int r0 = r2 + 1
            byte r2 = r19.get(r20)
            if (r0 < r3) goto L_0x0047
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.cWbN6pumKk(r12, r2)
            return r0
        L_0x0042:
            r17 = r2
            r2 = r0
            r0 = r17
        L_0x0047:
            if (r2 > r11) goto L_0x0059
            if (r12 != r9) goto L_0x004d
            if (r2 < r8) goto L_0x0059
        L_0x004d:
            if (r12 != r5) goto L_0x0051
            if (r2 >= r8) goto L_0x0059
        L_0x0051:
            int r2 = r0 + 1
            byte r0 = r1.get(r0)
            if (r0 <= r11) goto L_0x00a1
        L_0x0059:
            return r10
        L_0x005a:
            int r13 = r0 >> 8
            int r13 = ~r13
            byte r13 = (byte) r13
            if (r13 != 0) goto L_0x006f
            int r0 = r2 + 1
            byte r13 = r19.get(r20)
            if (r0 < r3) goto L_0x006d
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.cWbN6pumKk(r12, r13)
            return r0
        L_0x006d:
            r2 = r4
            goto L_0x0077
        L_0x006f:
            int r0 = r0 >> 16
            byte r0 = (byte) r0
            r17 = r2
            r2 = r0
            r0 = r17
        L_0x0077:
            if (r2 != 0) goto L_0x008b
            int r2 = r0 + 1
            byte r0 = r1.get(r0)
            if (r2 < r3) goto L_0x0086
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.SJowARcXwM(r12, r13, r0)
            return r0
        L_0x0086:
            r17 = r2
            r2 = r0
            r0 = r17
        L_0x008b:
            if (r13 > r11) goto L_0x00a0
            int r12 = r12 << 28
            int r13 = r13 + 112
            int r13 = r13 + r12
            int r12 = r13 >> 30
            if (r12 != 0) goto L_0x00a0
            if (r2 > r11) goto L_0x00a0
            int r2 = r0 + 1
            byte r0 = r1.get(r0)
            if (r0 <= r11) goto L_0x00a1
        L_0x00a0:
            return r10
        L_0x00a1:
            int r0 = androidx.datastore.preferences.protobuf.C0359OooOOo0.HISPj7KHQ7
            int r0 = r3 + -7
            r12 = r2
        L_0x00a6:
            if (r12 >= r0) goto L_0x00bb
            long r13 = r1.getLong(r12)
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            r15 = 0
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 != 0) goto L_0x00bb
            int r12 = r12 + 8
            goto L_0x00a6
        L_0x00bb:
            int r12 = r12 - r2
            int r12 = r12 + r2
        L_0x00bd:
            if (r12 < r3) goto L_0x00c1
            goto L_0x0130
        L_0x00c1:
            int r0 = r12 + 1
            byte r2 = r1.get(r12)
            if (r2 >= 0) goto L_0x0131
            if (r2 >= r9) goto L_0x00de
            if (r0 < r3) goto L_0x00d0
            r4 = r2
            goto L_0x0130
        L_0x00d0:
            if (r2 < r7) goto L_0x00dc
            byte r0 = r1.get(r0)
            if (r0 <= r11) goto L_0x00d9
            goto L_0x00dc
        L_0x00d9:
            int r12 = r12 + 2
            goto L_0x00bd
        L_0x00dc:
            r4 = r10
            goto L_0x0130
        L_0x00de:
            if (r2 >= r6) goto L_0x0104
            int r13 = r3 + -1
            if (r0 < r13) goto L_0x00ea
            int r3 = r3 - r0
            int r4 = androidx.datastore.preferences.protobuf.C0359OooOOo0.Wja3o2vx62(r1, r2, r0, r3)
            goto L_0x0130
        L_0x00ea:
            int r13 = r12 + 2
            byte r0 = r1.get(r0)
            if (r0 > r11) goto L_0x00dc
            if (r2 != r9) goto L_0x00f6
            if (r0 < r8) goto L_0x00dc
        L_0x00f6:
            if (r2 != r5) goto L_0x00fa
            if (r0 >= r8) goto L_0x00dc
        L_0x00fa:
            byte r0 = r1.get(r13)
            if (r0 <= r11) goto L_0x0101
            goto L_0x00dc
        L_0x0101:
            int r12 = r12 + 3
            goto L_0x00bd
        L_0x0104:
            int r13 = r3 + -2
            if (r0 < r13) goto L_0x010e
            int r3 = r3 - r0
            int r4 = androidx.datastore.preferences.protobuf.C0359OooOOo0.Wja3o2vx62(r1, r2, r0, r3)
            goto L_0x0130
        L_0x010e:
            int r13 = r12 + 2
            byte r0 = r1.get(r0)
            if (r0 > r11) goto L_0x00dc
            int r2 = r2 << 28
            int r0 = r0 + 112
            int r0 = r0 + r2
            int r0 = r0 >> 30
            if (r0 != 0) goto L_0x00dc
            int r0 = r12 + 3
            byte r2 = r1.get(r13)
            if (r2 > r11) goto L_0x00dc
            int r12 = r12 + 4
            byte r0 = r1.get(r0)
            if (r0 <= r11) goto L_0x00bd
            goto L_0x00dc
        L_0x0130:
            return r4
        L_0x0131:
            r12 = r0
            goto L_0x00bd
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oOoo.C1749o0ooOO0.cWbN6pumKk(int, java.nio.ByteBuffer, int, int):int");
    }

    public final int BsUTWEAMAI(int i, ByteBuffer byteBuffer, int i2, int i3) {
        if (!byteBuffer.hasArray()) {
            return byteBuffer.isDirect() ? SJowARcXwM(i, byteBuffer, i2, i3) : cWbN6pumKk(i, byteBuffer, i2, i3);
        }
        int arrayOffset = byteBuffer.arrayOffset();
        return R7N8DF4OVS(i, byteBuffer.array(), i2 + arrayOffset, arrayOffset + i3);
    }

    public abstract int DxDJysLV5r(String str, byte[] bArr, int i, int i2);

    public abstract String HISPj7KHQ7(byte[] bArr, int i, int i2);

    public abstract int R7N8DF4OVS(int i, byte[] bArr, int i2, int i3);

    public abstract int SJowARcXwM(int i, ByteBuffer byteBuffer, int i2, int i3);

    public abstract String eyd3OXAZgV(ByteBuffer byteBuffer, int i, int i2);
}
