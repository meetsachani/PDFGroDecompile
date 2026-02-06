package com.pgl.ssdk;

import com.pgl.ssdk.d;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class h {
    private static final char[] a = "0123456789abcdef".toCharArray();

    public static i a(q qVar, t tVar, int i) throws IOException, j {
        try {
            d.a a2 = d.a(qVar, tVar);
            long b2 = a2.b();
            q a3 = a2.a();
            ByteBuffer a4 = a3.a(0, (int) a3.a());
            a4.order(ByteOrder.LITTLE_ENDIAN);
            return new i(a(a4, i), b2, tVar.a(), tVar.e(), tVar.d());
        } catch (b e) {
            throw new j(e.getMessage(), e);
        }
    }

    private static ByteBuffer b(ByteBuffer byteBuffer, int i) {
        if (i >= 0) {
            int limit = byteBuffer.limit();
            int position = byteBuffer.position();
            int i2 = i + position;
            if (i2 < position || i2 > limit) {
                throw new BufferUnderflowException();
            }
            byteBuffer.limit(i2);
            try {
                ByteBuffer slice = byteBuffer.slice();
                slice.order(byteBuffer.order());
                byteBuffer.position(i2);
                return slice;
            } finally {
                byteBuffer.limit(limit);
            }
        } else {
            throw new IllegalArgumentException("size: ".concat(String.valueOf(i)));
        }
    }

    public static byte[] c(ByteBuffer byteBuffer) throws a {
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new a("Negative length");
        } else if (i <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        } else {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Underflow while reading length-prefixed value. Length: ", ", available: ");
            OooOO0.append(byteBuffer.remaining());
            throw new a(OooOO0.toString());
        }
    }

    public static ByteBuffer b(ByteBuffer byteBuffer) throws a {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i < 0) {
                throw new IllegalArgumentException("Negative length");
            } else if (i <= byteBuffer.remaining()) {
                return b(byteBuffer, i);
            } else {
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: ");
                OooOO0.append(byteBuffer.remaining());
                throw new a(OooOO0.toString());
            }
        } else {
            throw new a("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
    }

    public static ByteBuffer a(ByteBuffer byteBuffer, int i) throws j {
        a(byteBuffer);
        ByteBuffer a2 = a(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i2 = 0;
        while (a2.hasRemaining()) {
            i2++;
            if (a2.remaining() >= 8) {
                long j = a2.getLong();
                if (j < 4 || j > 2147483647L) {
                    throw new j("APK Signing Block entry #" + i2 + " size out of range: " + j);
                }
                int i3 = (int) j;
                int position = a2.position() + i3;
                if (i3 > a2.remaining()) {
                    StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i2, i3, "APK Signing Block entry #", " size out of range: ", ", available: ");
                    BsUTWEAMAI.append(a2.remaining());
                    throw new j(BsUTWEAMAI.toString());
                } else if (a2.getInt() == i) {
                    return b(a2, i3 - 4);
                } else {
                    a2.position(position);
                }
            } else {
                throw new j("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i2)));
            }
        }
        throw new j("No APK Signature Scheme block in APK Signing Block with ID: ".concat(String.valueOf(i)));
    }

    public static void a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: finally extract failed */
    private static ByteBuffer a(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("start: ".concat(String.valueOf(i)));
        } else if (i2 >= i) {
            int capacity = byteBuffer.capacity();
            if (i2 <= byteBuffer.capacity()) {
                int limit = byteBuffer.limit();
                int position = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i2);
                    byteBuffer.position(i);
                    ByteBuffer slice = byteBuffer.slice();
                    slice.order(byteBuffer.order());
                    byteBuffer.position(0);
                    byteBuffer.limit(limit);
                    byteBuffer.position(position);
                    return slice;
                } catch (Throwable th) {
                    byteBuffer.position(0);
                    byteBuffer.limit(limit);
                    byteBuffer.position(position);
                    throw th;
                }
            } else {
                throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, capacity, "end > capacity: ", " > "));
            }
        } else {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i, "end < start: ", " < "));
        }
    }
}
