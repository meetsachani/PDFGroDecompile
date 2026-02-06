package oOOO0O0O.o00O0OoO;

/* renamed from: oOOO0O0O.o00O0OoO.OooOoO0  reason: case insensitive filesystem */
public abstract class C2193OooOoO0 implements C2187OooOOo0 {
    private final C2187OooOOo0 input;

    public C2193OooOoO0(C2187OooOOo0 oooOOo0) {
        this.input = oooOOo0;
    }

    public final int HISPj7KHQ7(int i, int i2, byte[] bArr) {
        return this.input.HISPj7KHQ7(i, i2, bArr);
    }

    public final boolean advancePeekPosition(int i, boolean z) {
        return this.input.advancePeekPosition(i, true);
    }

    public long getLength() {
        return this.input.getLength();
    }

    public long getPeekPosition() {
        return this.input.getPeekPosition();
    }

    public long getPosition() {
        return this.input.getPosition();
    }

    public final boolean peekFully(byte[] bArr, int i, int i2, boolean z) {
        return this.input.peekFully(bArr, 0, i2, z);
    }

    public final int read(byte[] bArr, int i, int i2) {
        return this.input.read(bArr, i, i2);
    }

    public final boolean readFully(byte[] bArr, int i, int i2, boolean z) {
        return this.input.readFully(bArr, 0, i2, z);
    }

    public final void resetPeekPosition() {
        this.input.resetPeekPosition();
    }

    public final int skip(int i) {
        return this.input.skip(i);
    }

    public final void skipFully(int i) {
        this.input.skipFully(i);
    }

    public final void advancePeekPosition(int i) {
        this.input.advancePeekPosition(i);
    }

    public final void peekFully(byte[] bArr, int i, int i2) {
        this.input.peekFully(bArr, i, i2);
    }

    public final void readFully(byte[] bArr, int i, int i2) {
        this.input.readFully(bArr, i, i2);
    }
}
