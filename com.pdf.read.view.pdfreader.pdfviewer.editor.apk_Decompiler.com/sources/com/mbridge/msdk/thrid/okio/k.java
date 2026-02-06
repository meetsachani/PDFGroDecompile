package com.mbridge.msdk.thrid.okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class k implements s {
    private final e a;

    /* renamed from: b  reason: collision with root package name */
    private final Inflater f5994b;
    private int c;
    private boolean d;

    public k(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.a = eVar;
            this.f5994b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    private void h() throws IOException {
        int i = this.c;
        if (i != 0) {
            int remaining = i - this.f5994b.getRemaining();
            this.c -= remaining;
            this.a.skip((long) remaining);
        }
    }

    public long b(c cVar, long j) throws IOException {
        o b2;
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
        } else if (this.d) {
            throw new IllegalStateException("closed");
        } else if (i == 0) {
            return 0;
        } else {
            while (true) {
                boolean d2 = d();
                try {
                    b2 = cVar.b(1);
                    int inflate = this.f5994b.inflate(b2.a, b2.c, (int) Math.min(j, (long) (8192 - b2.c)));
                    if (inflate > 0) {
                        b2.c += inflate;
                        long j2 = (long) inflate;
                        cVar.f5991b += j2;
                        return j2;
                    } else if (this.f5994b.finished()) {
                        break;
                    } else if (this.f5994b.needsDictionary()) {
                        break;
                    } else if (d2) {
                        throw new EOFException("source exhausted prematurely");
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            h();
            if (b2.f5999b != b2.c) {
                return -1;
            }
            cVar.a = b2.b();
            p.a(b2);
            return -1;
        }
    }

    public void close() throws IOException {
        if (!this.d) {
            this.f5994b.end();
            this.d = true;
            this.a.close();
        }
    }

    public final boolean d() throws IOException {
        if (!this.f5994b.needsInput()) {
            return false;
        }
        h();
        if (this.f5994b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.a.f()) {
            return true;
        } else {
            o oVar = this.a.a().a;
            int i = oVar.c;
            int i2 = oVar.f5999b;
            int i3 = i - i2;
            this.c = i3;
            this.f5994b.setInput(oVar.a, i2, i3);
            return false;
        }
    }

    public t b() {
        return this.a.b();
    }
}
