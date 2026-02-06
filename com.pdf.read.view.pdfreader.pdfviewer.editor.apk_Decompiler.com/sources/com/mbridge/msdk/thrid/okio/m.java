package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.nio.ByteBuffer;

final class m implements d {
    public final c a = new c();

    /* renamed from: b  reason: collision with root package name */
    public final r f5997b;
    boolean c;

    public m(r rVar) {
        if (rVar != null) {
            this.f5997b = rVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    public c a() {
        return this.a;
    }

    public t b() {
        return this.f5997b.b();
    }

    public void close() throws IOException {
        if (!this.c) {
            try {
                c cVar = this.a;
                long j = cVar.f5991b;
                if (j > 0) {
                    this.f5997b.a(cVar, j);
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f5997b.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.c = true;
            if (th != null) {
                u.a(th);
            }
        }
    }

    public d d() throws IOException {
        if (!this.c) {
            long m = this.a.m();
            if (m > 0) {
                this.f5997b.a(this.a, m);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public void flush() throws IOException {
        if (!this.c) {
            c cVar = this.a;
            long j = cVar.f5991b;
            if (j > 0) {
                this.f5997b.a(cVar, j);
            }
            this.f5997b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public boolean isOpen() {
        return !this.c;
    }

    public String toString() {
        return "buffer(" + this.f5997b + ")";
    }

    public d write(byte[] bArr) throws IOException {
        if (!this.c) {
            this.a.write(bArr);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    public d writeByte(int i) throws IOException {
        if (!this.c) {
            this.a.writeByte(i);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    public d writeInt(int i) throws IOException {
        if (!this.c) {
            this.a.writeInt(i);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    public d writeShort(int i) throws IOException {
        if (!this.c) {
            this.a.writeShort(i);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    public void a(c cVar, long j) throws IOException {
        if (!this.c) {
            this.a.a(cVar, j);
            d();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public d write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.c) {
            this.a.write(bArr, i, i2);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    public d a(String str) throws IOException {
        if (!this.c) {
            this.a.a(str);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.c) {
            int write = this.a.write(byteBuffer);
            d();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    public d a(long j) throws IOException {
        if (!this.c) {
            this.a.a(j);
            return d();
        }
        throw new IllegalStateException("closed");
    }
}
