package com.mbridge.msdk.thrid.okio;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;

final class n implements e {
    public final c a = new c();

    /* renamed from: b  reason: collision with root package name */
    public final s f5998b;
    boolean c;

    public n(s sVar) {
        if (sVar != null) {
            this.f5998b = sVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    public c a() {
        return this.a;
    }

    public long b(c cVar, long j) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
        } else if (!this.c) {
            c cVar2 = this.a;
            if (cVar2.f5991b == 0 && this.f5998b.b(cVar2, 8192) == -1) {
                return -1;
            }
            return this.a.b(cVar, Math.min(j, this.a.f5991b));
        } else {
            throw new IllegalStateException("closed");
        }
    }

    public byte[] c(long j) throws IOException {
        e(j);
        return this.a.c(j);
    }

    public void close() throws IOException {
        if (!this.c) {
            this.c = true;
            this.f5998b.close();
            this.a.k();
        }
    }

    public String d(long j) throws IOException {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            long a2 = a((byte) 10, 0, j2);
            if (a2 != -1) {
                return this.a.h(a2);
            }
            if (j2 < Long.MAX_VALUE && f(j2) && this.a.f(j2 - 1) == 13 && f(1 + j2) && this.a.f(j2) == 10) {
                return this.a.h(j2);
            }
            c cVar = new c();
            c cVar2 = this.a;
            cVar2.a(cVar, 0, Math.min(32, cVar2.size()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.a.size(), j) + " content=" + cVar.o().b() + 8230);
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "limit < 0: "));
    }

    public void e(long j) throws IOException {
        if (!f(j)) {
            throw new EOFException();
        }
    }

    public boolean f() throws IOException {
        if (!this.c) {
            return this.a.f() && this.f5998b.b(this.a, 8192) == -1;
        }
        throw new IllegalStateException("closed");
    }

    public short g() throws IOException {
        e(2);
        return this.a.g();
    }

    public long i() throws IOException {
        e(1);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!f((long) i2)) {
                break;
            }
            byte f = this.a.f((long) i);
            if ((f >= 48 && f <= 57) || ((f >= 97 && f <= 102) || (f >= 65 && f <= 70))) {
                i = i2;
            } else if (i == 0) {
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", new Object[]{Byte.valueOf(f)}));
            }
        }
        return this.a.i();
    }

    public boolean isOpen() {
        return !this.c;
    }

    public InputStream j() {
        return new a();
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        c cVar = this.a;
        if (cVar.f5991b == 0 && this.f5998b.b(cVar, 8192) == -1) {
            return -1;
        }
        return this.a.read(byteBuffer);
    }

    public byte readByte() throws IOException {
        e(1);
        return this.a.readByte();
    }

    public void readFully(byte[] bArr) throws IOException {
        try {
            e((long) bArr.length);
            this.a.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                c cVar = this.a;
                long j = cVar.f5991b;
                if (j > 0) {
                    int read = cVar.read(bArr, i, (int) j);
                    if (read != -1) {
                        i += read;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e;
                }
            }
        }
    }

    public int readInt() throws IOException {
        e(4);
        return this.a.readInt();
    }

    public short readShort() throws IOException {
        e(2);
        return this.a.readShort();
    }

    public void skip(long j) throws IOException {
        if (!this.c) {
            while (j > 0) {
                c cVar = this.a;
                if (cVar.f5991b == 0 && this.f5998b.b(cVar, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.a.size());
                this.a.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public String toString() {
        return "buffer(" + this.f5998b + ")";
    }

    public long a(byte b2) throws IOException {
        return a(b2, 0, Long.MAX_VALUE);
    }

    public int e() throws IOException {
        e(4);
        return this.a.e();
    }

    public long a(byte b2, long j, long j2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || j2 < j) {
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("fromIndex=", " toIndex=", j);
            OooOO0o.append(j2);
            throw new IllegalArgumentException(OooOO0o.toString());
        } else {
            while (j < j2) {
                long a2 = this.a.a(b2, j, j2);
                if (a2 == -1) {
                    c cVar = this.a;
                    long j3 = cVar.f5991b;
                    if (j3 >= j2 || this.f5998b.b(cVar, 8192) == -1) {
                        break;
                    }
                    j = Math.max(j, j3);
                } else {
                    return a2;
                }
            }
            return -1;
        }
    }

    public String c() throws IOException {
        return d(Long.MAX_VALUE);
    }

    public boolean f(long j) throws IOException {
        c cVar;
        if (j < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
        } else if (!this.c) {
            do {
                cVar = this.a;
                if (cVar.f5991b >= j) {
                    return true;
                }
            } while (this.f5998b.b(cVar, 8192) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    public class a extends InputStream {
        public a() {
        }

        public int available() throws IOException {
            n nVar = n.this;
            if (!nVar.c) {
                return (int) Math.min(nVar.a.f5991b, 2147483647L);
            }
            throw new IOException("closed");
        }

        public void close() throws IOException {
            n.this.close();
        }

        public int read() throws IOException {
            n nVar = n.this;
            if (!nVar.c) {
                c cVar = nVar.a;
                if (cVar.f5991b == 0 && nVar.f5998b.b(cVar, 8192) == -1) {
                    return -1;
                }
                return n.this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            throw new IOException("closed");
        }

        public String toString() {
            return n.this + ".inputStream()";
        }

        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!n.this.c) {
                u.a((long) bArr.length, (long) i, (long) i2);
                n nVar = n.this;
                c cVar = nVar.a;
                if (cVar.f5991b == 0 && nVar.f5998b.b(cVar, 8192) == -1) {
                    return -1;
                }
                return n.this.a.read(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    public f b(long j) throws IOException {
        e(j);
        return this.a.b(j);
    }

    public t b() {
        return this.f5998b.b();
    }
}
