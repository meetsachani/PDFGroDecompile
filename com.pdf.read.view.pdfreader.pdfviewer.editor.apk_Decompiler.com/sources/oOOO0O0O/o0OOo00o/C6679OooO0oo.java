package oOOO0O0O.o0ooO00o;

/* renamed from: oOOO0O0O.o0ooO00o.OooO0oo  reason: case insensitive filesystem */
public final class C6679OooO0oo implements C6675OooO0Oo {
    private final long length;
    private final long offset;
    private final C6675OooO0Oo source;

    public C6679OooO0oo(C6675OooO0Oo oooO0Oo, long j) {
        this.source = oooO0Oo;
        this.offset = j;
        this.length = oooO0Oo.length() - j;
    }

    public final int HISPj7KHQ7(long j, byte[] bArr, int i, int i2) {
        long j2 = this.length;
        if (j >= j2) {
            return -1;
        }
        return this.source.HISPj7KHQ7(this.offset + j, bArr, i, (int) Math.min((long) i2, j2 - j));
    }

    public final int Wja3o2vx62(long j) {
        if (j >= this.length) {
            return -1;
        }
        return this.source.Wja3o2vx62(this.offset + j);
    }

    public final void close() {
        this.source.close();
    }

    public final long length() {
        return this.length;
    }
}
