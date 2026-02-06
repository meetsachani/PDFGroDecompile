package oOOO0O0O.o0O000o;

import java.io.OutputStream;
import oOOO0O0O.o0OoOoOo.C4749Wja3o2vx62;

public final class OooOO0 extends OutputStream {
    private final OutputStream a;

    /* renamed from: b  reason: collision with root package name */
    private final C4749Wja3o2vx62 f4095b;
    private long c;
    private long d;

    public OooOO0(OutputStream outputStream, C4749Wja3o2vx62 wja3o2vx62, long j) {
        this.a = outputStream;
        this.f4095b = wja3o2vx62;
        this.c = j;
    }

    public final void close() {
        this.a.close();
        super.close();
    }

    public final void flush() {
        this.a.flush();
        super.flush();
    }

    public final void write(int i) {
        this.a.write(i);
        long j = this.d + 1;
        this.d = j;
        this.f4095b.a(j, this.c);
    }

    public final void write(byte[] bArr) {
        this.a.write(bArr);
        long length = this.d + ((long) bArr.length);
        this.d = length;
        this.f4095b.a(length, this.c);
    }

    public final void write(byte[] bArr, int i, int i2) {
        this.a.write(bArr, i, i2);
        if (i2 < bArr.length) {
            this.d += (long) i2;
        } else {
            this.d += (long) bArr.length;
        }
        this.f4095b.a(this.d, this.c);
    }
}
