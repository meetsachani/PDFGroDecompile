package com.mbridge.msdk.thrid.okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class j implements s {
    private int a = 0;

    /* renamed from: b  reason: collision with root package name */
    private final e f5993b;
    private final Inflater c;
    private final k d;
    private final CRC32 e = new CRC32();

    public j(s sVar) {
        if (sVar != null) {
            Inflater inflater = new Inflater(true);
            this.c = inflater;
            e a2 = l.a(sVar);
            this.f5993b = a2;
            this.d = new k(a2, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    private void a(c cVar, long j, long j2) {
        o oVar = cVar.a;
        while (true) {
            long j3 = (long) (oVar.c - oVar.f5999b);
            if (j < j3) {
                break;
            }
            j -= j3;
            oVar = oVar.f;
        }
        while (j2 > 0) {
            int i = (int) (((long) oVar.f5999b) + j);
            int min = (int) Math.min((long) (oVar.c - i), j2);
            this.e.update(oVar.a, i, min);
            j2 -= (long) min;
            oVar = oVar.f;
            j = 0;
        }
    }

    private void d() throws IOException {
        this.f5993b.e(10);
        byte f = this.f5993b.a().f(3);
        boolean z = ((f >> 1) & 1) == 1;
        if (z) {
            a(this.f5993b.a(), 0, 10);
        }
        a("ID1ID2", 8075, (int) this.f5993b.readShort());
        this.f5993b.skip(8);
        if (((f >> 2) & 1) == 1) {
            this.f5993b.e(2);
            if (z) {
                a(this.f5993b.a(), 0, 2);
            }
            long g = (long) this.f5993b.a().g();
            this.f5993b.e(g);
            if (z) {
                a(this.f5993b.a(), 0, g);
            }
            this.f5993b.skip(g);
        }
        if (((f >> 3) & 1) == 1) {
            long a2 = this.f5993b.a((byte) 0);
            if (a2 != -1) {
                if (z) {
                    a(this.f5993b.a(), 0, a2 + 1);
                }
                this.f5993b.skip(a2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((f >> 4) & 1) == 1) {
            long a3 = this.f5993b.a((byte) 0);
            if (a3 != -1) {
                if (z) {
                    a(this.f5993b.a(), 0, a3 + 1);
                }
                this.f5993b.skip(a3 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            a("FHCRC", (int) this.f5993b.g(), (int) (short) ((int) this.e.getValue()));
            this.e.reset();
        }
    }

    private void h() throws IOException {
        a("CRC", this.f5993b.e(), (int) this.e.getValue());
        a("ISIZE", this.f5993b.e(), (int) this.c.getBytesWritten());
    }

    public long b(c cVar, long j) throws IOException {
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
        } else if (i == 0) {
            return 0;
        } else {
            if (this.a == 0) {
                d();
                this.a = 1;
            }
            if (this.a == 1) {
                long j2 = cVar.f5991b;
                long b2 = this.d.b(cVar, j);
                if (b2 != -1) {
                    a(cVar, j2, b2);
                    return b2;
                }
                this.a = 2;
            }
            if (this.a == 2) {
                h();
                this.a = 3;
                if (!this.f5993b.f()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1;
        }
    }

    public void close() throws IOException {
        this.d.close();
    }

    private void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}));
        }
    }

    public t b() {
        return this.f5993b.b();
    }
}
