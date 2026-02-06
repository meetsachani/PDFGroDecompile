package oOOO0O0O.o0OOo0oO;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOOOO  reason: case insensitive filesystem */
public abstract class C4325OooOOOO implements C4318OooO0oO {
    private final C4318OooO0oO input;

    public C4325OooOOOO(C4318OooO0oO oooO0oO) {
        this.input = oooO0oO;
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
