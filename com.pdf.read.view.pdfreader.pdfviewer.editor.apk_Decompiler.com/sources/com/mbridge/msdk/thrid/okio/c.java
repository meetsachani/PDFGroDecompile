package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class c implements e, d, Cloneable, ByteChannel {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    @Nullable
    o a;

    /* renamed from: b  reason: collision with root package name */
    long f5991b;

    public class a extends InputStream {
        public a() {
        }

        public int available() {
            return (int) Math.min(c.this.f5991b, 2147483647L);
        }

        public void close() {
        }

        public int read() {
            c cVar = c.this;
            if (cVar.f5991b > 0) {
                return cVar.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        public int read(byte[] bArr, int i, int i2) {
            return c.this.read(bArr, i, i2);
        }
    }

    public c a() {
        return this;
    }

    public f b(long j) throws EOFException {
        return new f(c(j));
    }

    public String c() throws EOFException {
        return d(Long.MAX_VALUE);
    }

    public void close() {
    }

    public String d(long j) throws EOFException {
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            long a2 = a((byte) 10, 0, j2);
            if (a2 != -1) {
                return h(a2);
            }
            if (j2 < size() && f(j2 - 1) == 13 && f(j2) == 10) {
                return h(j2);
            }
            c cVar = new c();
            a(cVar, 0, Math.min(32, size()));
            throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + cVar.o().b() + 8230);
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "limit < 0: "));
    }

    public void e(long j) throws EOFException {
        if (this.f5991b < j) {
            throw new EOFException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.f5991b;
        if (j != cVar.f5991b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        o oVar = this.a;
        o oVar2 = cVar.a;
        int i = oVar.f5999b;
        int i2 = oVar2.f5999b;
        while (j2 < this.f5991b) {
            long min = (long) Math.min(oVar.c - i, oVar2.c - i2);
            int i3 = 0;
            while (((long) i3) < min) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (oVar.a[i] != oVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == oVar.c) {
                oVar = oVar.f;
                i = oVar.f5999b;
            }
            if (i2 == oVar2.c) {
                oVar2 = oVar2.f;
                i2 = oVar2.f5999b;
            }
            j2 += min;
        }
        return true;
    }

    public boolean f() {
        return this.f5991b == 0;
    }

    public void flush() {
    }

    public short g() {
        return u.a(readShort());
    }

    public String h(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (f(j2) == 13) {
                String g = g(j2);
                skip(2);
                return g;
            }
        }
        String g2 = g(j);
        skip(1);
        return g2;
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oVar.c;
            for (int i3 = oVar.f5999b; i3 < i2; i3++) {
                i = (i * 31) + oVar.a[i3];
            }
            oVar = oVar.f;
        } while (oVar != this.a);
        return i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0081, code lost:
        if (r8 != r9) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0083, code lost:
        r14.a = r6.b();
        com.mbridge.msdk.thrid.okio.p.a(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008d, code lost:
        r6.f5999b = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008f, code lost:
        if (r1 != false) goto L_0x0095;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0070 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long i() {
        /*
            r14 = this;
            long r0 = r14.f5991b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x009c
            r0 = 0
            r1 = r0
            r4 = r2
        L_0x000b:
            com.mbridge.msdk.thrid.okio.o r6 = r14.a
            byte[] r7 = r6.a
            int r8 = r6.f5999b
            int r9 = r6.c
        L_0x0013:
            if (r8 >= r9) goto L_0x0081
            byte r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L_0x0022
            r11 = 57
            if (r10 > r11) goto L_0x0022
            int r11 = r10 + -48
            goto L_0x0037
        L_0x0022:
            r11 = 97
            if (r10 < r11) goto L_0x002d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L_0x002d
            int r11 = r10 + -87
            goto L_0x0037
        L_0x002d:
            r11 = 65
            if (r10 < r11) goto L_0x006c
            r11 = 70
            if (r10 > r11) goto L_0x006c
            int r11 = r10 + -55
        L_0x0037:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L_0x0047
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L_0x0013
        L_0x0047:
            com.mbridge.msdk.thrid.okio.c r0 = new com.mbridge.msdk.thrid.okio.c
            r0.<init>()
            com.mbridge.msdk.thrid.okio.c r0 = r0.a(r4)
            com.mbridge.msdk.thrid.okio.c r0 = r0.writeByte((int) r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.p()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x006c:
            if (r0 == 0) goto L_0x0070
            r1 = 1
            goto L_0x0081
        L_0x0070:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.<init>(r2)
            java.lang.String r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OyIbF7L6XB(r10, r1)
            r0.<init>(r1)
            throw r0
        L_0x0081:
            if (r8 != r9) goto L_0x008d
            com.mbridge.msdk.thrid.okio.o r7 = r6.b()
            r14.a = r7
            com.mbridge.msdk.thrid.okio.p.a(r6)
            goto L_0x008f
        L_0x008d:
            r6.f5999b = r8
        L_0x008f:
            if (r1 != 0) goto L_0x0095
            com.mbridge.msdk.thrid.okio.o r6 = r14.a
            if (r6 != 0) goto L_0x000b
        L_0x0095:
            long r1 = r14.f5991b
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.f5991b = r1
            return r4
        L_0x009c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okio.c.i():long");
    }

    public boolean isOpen() {
        return true;
    }

    public InputStream j() {
        return new a();
    }

    public final void k() {
        try {
            skip(this.f5991b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: l */
    public c clone() {
        c cVar = new c();
        if (this.f5991b == 0) {
            return cVar;
        }
        o c2 = this.a.c();
        cVar.a = c2;
        c2.g = c2;
        c2.f = c2;
        for (o oVar = this.a.f; oVar != this.a; oVar = oVar.f) {
            cVar.a.g.a(oVar.c());
        }
        cVar.f5991b = this.f5991b;
        return cVar;
    }

    public final long m() {
        long j = this.f5991b;
        if (j == 0) {
            return 0;
        }
        o oVar = this.a.g;
        int i = oVar.c;
        return (i >= 8192 || !oVar.e) ? j : j - ((long) (i - oVar.f5999b));
    }

    public byte[] n() {
        try {
            return c(this.f5991b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public f o() {
        return new f(n());
    }

    public String p() {
        try {
            return a(this.f5991b, u.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final f q() {
        long j = this.f5991b;
        if (j <= 2147483647L) {
            return a((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f5991b);
    }

    public int read(byte[] bArr, int i, int i2) {
        u.a((long) bArr.length, (long) i, (long) i2);
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(i2, oVar.c - oVar.f5999b);
        System.arraycopy(oVar.a, oVar.f5999b, bArr, i, min);
        int i3 = oVar.f5999b + min;
        oVar.f5999b = i3;
        this.f5991b -= (long) min;
        if (i3 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return min;
    }

    public byte readByte() {
        long j = this.f5991b;
        if (j != 0) {
            o oVar = this.a;
            int i = oVar.f5999b;
            int i2 = oVar.c;
            int i3 = i + 1;
            byte b2 = oVar.a[i];
            this.f5991b = j - 1;
            if (i3 == i2) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.f5999b = i3;
            }
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int read = read(bArr, i, bArr.length - i);
            if (read != -1) {
                i += read;
            } else {
                throw new EOFException();
            }
        }
    }

    public int readInt() {
        long j = this.f5991b;
        if (j >= 4) {
            o oVar = this.a;
            int i = oVar.f5999b;
            int i2 = oVar.c;
            if (i2 - i < 4) {
                return ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            }
            byte[] bArr = oVar.a;
            byte b2 = ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
            int i3 = i + 3;
            int i4 = i + 4;
            byte b3 = (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | b2 | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            this.f5991b = j - 4;
            if (i4 == i2) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.f5999b = i4;
            }
            return b3;
        }
        throw new IllegalStateException("size < 4: " + this.f5991b);
    }

    public short readShort() {
        long j = this.f5991b;
        if (j >= 2) {
            o oVar = this.a;
            int i = oVar.f5999b;
            int i2 = oVar.c;
            if (i2 - i < 2) {
                return (short) (((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            }
            byte[] bArr = oVar.a;
            int i3 = i + 1;
            int i4 = i + 2;
            byte b2 = (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            this.f5991b = j - 2;
            if (i4 == i2) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.f5999b = i4;
            }
            return (short) b2;
        }
        throw new IllegalStateException("size < 2: " + this.f5991b);
    }

    public final long size() {
        return this.f5991b;
    }

    public void skip(long j) throws EOFException {
        while (j > 0) {
            o oVar = this.a;
            if (oVar != null) {
                int min = (int) Math.min(j, (long) (oVar.c - oVar.f5999b));
                long j2 = (long) min;
                this.f5991b -= j2;
                j -= j2;
                o oVar2 = this.a;
                int i = oVar2.f5999b + min;
                oVar2.f5999b = i;
                if (i == oVar2.c) {
                    this.a = oVar2.b();
                    p.a(oVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public String toString() {
        return q().toString();
    }

    /* renamed from: b */
    public c a(String str) {
        return a(str, 0, str.length());
    }

    public byte[] c(long j) throws EOFException {
        u.a(this.f5991b, 0, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[((int) j)];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount > Integer.MAX_VALUE: "));
    }

    public int e() {
        return u.a(readInt());
    }

    public final byte f(long j) {
        u.a(this.f5991b, j, 1);
        long j2 = this.f5991b;
        if (j2 - j > j) {
            o oVar = this.a;
            while (true) {
                int i = oVar.c;
                int i2 = oVar.f5999b;
                long j3 = (long) (i - i2);
                if (j < j3) {
                    return oVar.a[i2 + ((int) j)];
                }
                j -= j3;
                oVar = oVar.f;
            }
        } else {
            long j4 = j - j2;
            o oVar2 = this.a.g;
            while (true) {
                int i3 = oVar2.c;
                int i4 = oVar2.f5999b;
                j4 += (long) (i3 - i4);
                if (j4 >= 0) {
                    return oVar2.a[i4 + ((int) j4)];
                }
                oVar2 = oVar2.g;
            }
        }
    }

    public String g(long j) throws EOFException {
        return a(j, u.a);
    }

    public o b(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        o oVar = this.a;
        if (oVar == null) {
            o a2 = p.a();
            this.a = a2;
            a2.g = a2;
            a2.f = a2;
            return a2;
        }
        o oVar2 = oVar.g;
        return (oVar2.c + i > 8192 || !oVar2.e) ? oVar2.a(p.a()) : oVar2;
    }

    /* renamed from: e */
    public c writeShort(int i) {
        o b2 = b(2);
        byte[] bArr = b2.a;
        int i2 = b2.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        b2.c = i2 + 2;
        this.f5991b += 2;
        return this;
    }

    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                o b2 = b(1);
                int min = Math.min(i, 8192 - b2.c);
                byteBuffer.get(b2.a, b2.c, min);
                i -= min;
                b2.c += min;
            }
            this.f5991b += (long) remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    public final c a(c cVar, long j, long j2) {
        if (cVar != null) {
            u.a(this.f5991b, j, j2);
            if (j2 == 0) {
                return this;
            }
            cVar.f5991b += j2;
            o oVar = this.a;
            while (true) {
                long j3 = (long) (oVar.c - oVar.f5999b);
                if (j < j3) {
                    break;
                }
                j -= j3;
                oVar = oVar.f;
            }
            while (j2 > 0) {
                o c2 = oVar.c();
                int i = (int) (((long) c2.f5999b) + j);
                c2.f5999b = i;
                c2.c = Math.min(i + ((int) j2), c2.c);
                o oVar2 = cVar.a;
                if (oVar2 == null) {
                    c2.g = c2;
                    c2.f = c2;
                    cVar.a = c2;
                } else {
                    oVar2.g.a(c2);
                }
                j2 -= (long) (c2.c - c2.f5999b);
                oVar = oVar.f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    public long b(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.f5991b;
            if (j2 == 0) {
                return -1;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.a(this, j);
            return j;
        } else {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
        }
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), oVar.c - oVar.f5999b);
        byteBuffer.put(oVar.a, oVar.f5999b, min);
        int i = oVar.f5999b + min;
        oVar.f5999b = i;
        this.f5991b -= (long) min;
        if (i == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return min;
    }

    /* renamed from: c */
    public c writeByte(int i) {
        o b2 = b(1);
        byte[] bArr = b2.a;
        int i2 = b2.c;
        b2.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f5991b++;
        return this;
    }

    public c f(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            writeByte((i >> 6) | PsExtractor.AUDIO_STREAM);
            writeByte((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                writeByte((i >> 12) | 224);
                writeByte(((i >> 6) & 63) | 128);
                writeByte((i & 63) | 128);
            } else {
                writeByte(63);
            }
        } else if (i <= 1114111) {
            writeByte((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            writeByte(((i >> 12) & 63) | 128);
            writeByte(((i >> 6) & 63) | 128);
            writeByte((i & 63) | 128);
        } else {
            throw new IllegalArgumentException(C0810OooO0o.OyIbF7L6XB(i, new StringBuilder("Unexpected code point: ")));
        }
        return this;
    }

    public String a(long j, Charset charset) throws EOFException {
        u.a(this.f5991b, 0, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount > Integer.MAX_VALUE: "));
        } else if (j == 0) {
            return "";
        } else {
            o oVar = this.a;
            int i = oVar.f5999b;
            if (((long) i) + j > ((long) oVar.c)) {
                return new String(c(j), charset);
            }
            String str = new String(oVar.a, i, (int) j, charset);
            int i2 = (int) (((long) oVar.f5999b) + j);
            oVar.f5999b = i2;
            this.f5991b -= j;
            if (i2 == oVar.c) {
                this.a = oVar.b();
                p.a(oVar);
            }
            return str;
        }
    }

    /* renamed from: d */
    public c writeInt(int i) {
        o b2 = b(4);
        byte[] bArr = b2.a;
        int i2 = b2.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        b2.c = i2 + 4;
        this.f5991b += 4;
        return this;
    }

    public t b() {
        return t.d;
    }

    /* renamed from: i */
    public c a(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o b2 = b(numberOfTrailingZeros);
        byte[] bArr = b2.a;
        int i = b2.c;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        b2.c += numberOfTrailingZeros;
        this.f5991b += (long) numberOfTrailingZeros;
        return this;
    }

    public c a(f fVar) {
        if (fVar != null) {
            fVar.a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    public c a(String str, int i, int i2) {
        char charAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "beginIndex < 0: "));
        } else if (i2 < i) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i, "endIndex < beginIndex: ", " < "));
        } else if (i2 <= str.length()) {
            while (i < i2) {
                char charAt2 = str.charAt(i);
                if (charAt2 < 128) {
                    o b2 = b(1);
                    byte[] bArr = b2.a;
                    int i3 = b2.c - i;
                    int min = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) charAt2;
                    while (true) {
                        i = i4;
                        if (i >= min || (charAt = str.charAt(i)) >= 128) {
                            int i5 = b2.c;
                            int i6 = (i3 + i) - i5;
                            b2.c = i5 + i6;
                            this.f5991b += (long) i6;
                        } else {
                            i4 = i + 1;
                            bArr[i + i3] = (byte) charAt;
                        }
                    }
                    int i52 = b2.c;
                    int i62 = (i3 + i) - i52;
                    b2.c = i52 + i62;
                    this.f5991b += (long) i62;
                } else {
                    if (charAt2 < 2048) {
                        writeByte((charAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                        writeByte((int) (charAt2 & '?') | 128);
                    } else if (charAt2 < 55296 || charAt2 > 57343) {
                        writeByte((charAt2 >> 12) | 224);
                        writeByte(((charAt2 >> 6) & 63) | 128);
                        writeByte((int) (charAt2 & '?') | 128);
                    } else {
                        int i7 = i + 1;
                        char charAt3 = i7 < i2 ? str.charAt(i7) : 0;
                        if (charAt2 > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            writeByte(63);
                            i = i7;
                        } else {
                            int i8 = (((charAt2 & 10239) << 10) | (9215 & charAt3)) + 0;
                            writeByte((i8 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            writeByte(((i8 >> 12) & 63) | 128);
                            writeByte(((i8 >> 6) & 63) | 128);
                            writeByte((i8 & 63) | 128);
                            i += 2;
                        }
                    }
                    i++;
                }
            }
            return this;
        } else {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "endIndex > string.length: ", " > ");
            OooOO0.append(str.length());
            throw new IllegalArgumentException(OooOO0.toString());
        }
    }

    public c a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalAccessError(C2371HISPj7KHQ7.cWbN6pumKk(i, "beginIndex < 0: "));
        } else if (i2 < i) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i, "endIndex < beginIndex: ", " < "));
        } else if (i2 > str.length()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "endIndex > string.length: ", " > ");
            OooOO0.append(str.length());
            throw new IllegalArgumentException(OooOO0.toString());
        } else if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (charset.equals(u.a)) {
            return a(str, i, i2);
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return write(bytes, 0, bytes.length);
        }
    }

    /* renamed from: a */
    public c write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: a */
    public c write(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = (long) i2;
            u.a((long) bArr.length, (long) i, j);
            int i3 = i2 + i;
            while (i < i3) {
                o b2 = b(1);
                int min = Math.min(i3 - i, 8192 - b2.c);
                System.arraycopy(bArr, i, b2.a, b2.c, min);
                i += min;
                b2.c += min;
            }
            this.f5991b += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public long a(s sVar) throws IOException {
        if (sVar != null) {
            long j = 0;
            while (true) {
                long b2 = sVar.b(this, 8192);
                if (b2 == -1) {
                    return j;
                }
                j += b2;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    public void a(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (cVar != this) {
            u.a(cVar.f5991b, 0, j);
            while (j > 0) {
                o oVar = cVar.a;
                if (j < ((long) (oVar.c - oVar.f5999b))) {
                    o oVar2 = this.a;
                    o oVar3 = oVar2 != null ? oVar2.g : null;
                    if (oVar3 != null && oVar3.e) {
                        if ((((long) oVar3.c) + j) - ((long) (oVar3.d ? 0 : oVar3.f5999b)) <= 8192) {
                            oVar.a(oVar3, (int) j);
                            cVar.f5991b -= j;
                            this.f5991b += j;
                            return;
                        }
                    }
                    cVar.a = oVar.a((int) j);
                }
                o oVar4 = cVar.a;
                long j2 = (long) (oVar4.c - oVar4.f5999b);
                cVar.a = oVar4.b();
                o oVar5 = this.a;
                if (oVar5 == null) {
                    this.a = oVar4;
                    oVar4.g = oVar4;
                    oVar4.f = oVar4;
                } else {
                    oVar5.g.a(oVar4).a();
                }
                cVar.f5991b -= j2;
                this.f5991b += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    public long a(byte b2) {
        return a(b2, 0, Long.MAX_VALUE);
    }

    public long a(byte b2, long j, long j2) {
        o oVar;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (j3 < 0 || j4 < j3) {
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("size=", " fromIndex=", this.f5991b);
            OooOO0o.append(j3);
            OooOO0o.append(" toIndex=");
            OooOO0o.append(j4);
            throw new IllegalArgumentException(OooOO0o.toString());
        }
        long j6 = this.f5991b;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (oVar = this.a) == null) {
            return -1;
        }
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                oVar = oVar.g;
                j6 -= (long) (oVar.c - oVar.f5999b);
            }
        } else {
            while (true) {
                long j7 = ((long) (oVar.c - oVar.f5999b)) + j5;
                if (j7 >= j3) {
                    break;
                }
                oVar = oVar.f;
                j5 = j7;
            }
            j6 = j5;
        }
        while (j6 < j4) {
            byte[] bArr = oVar.a;
            int min = (int) Math.min((long) oVar.c, (((long) oVar.f5999b) + j4) - j6);
            for (int i = (int) ((((long) oVar.f5999b) + j3) - j6); i < min; i++) {
                if (bArr[i] == b2) {
                    return ((long) (i - oVar.f5999b)) + j6;
                }
            }
            byte b3 = b2;
            j6 += (long) (oVar.c - oVar.f5999b);
            oVar = oVar.f;
            j3 = j6;
        }
        return -1;
    }

    public final f a(int i) {
        if (i == 0) {
            return f.e;
        }
        return new q(this, i);
    }
}
