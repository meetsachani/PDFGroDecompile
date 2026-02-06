package oOOO0O0O.o0oOo0O0;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.o0oOo0O0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4826BsUTWEAMAI extends OutputStream {
    private int a = 0;

    /* renamed from: b  reason: collision with root package name */
    private OutputStream f4134b;
    private C4831eyd3OXAZgV c;

    public C4826BsUTWEAMAI(OutputStream outputStream) {
        this.f4134b = outputStream;
    }

    public final void close() {
        this.f4134b.close();
    }

    public final void flush() {
        this.f4134b.flush();
    }

    public final void write(int i) {
        this.f4134b.write(i);
        this.a++;
    }

    public final void write(byte[] bArr) {
        this.f4134b.write(bArr);
        this.a += bArr.length;
    }

    public final void write(byte[] bArr, int i, int i2) {
        this.f4134b.write(bArr, i, i2);
        this.a += i2;
    }
}
