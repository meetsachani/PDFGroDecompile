package oOOO0O0O.o0o0O0oO;

/* renamed from: oOOO0O0O.o0o0O0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6251Wja3o2vx62 {
    private int currentLocation = 0;
    private final byte[] row;

    public C6251Wja3o2vx62(int i) {
        this.row = new byte[i];
    }

    public final void HISPj7KHQ7(int i, boolean z) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.currentLocation;
            this.currentLocation = i3 + 1;
            this.row[i3] = z ? (byte) 1 : 0;
        }
    }

    public final byte[] Wja3o2vx62(int i) {
        int length = this.row.length * i;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = this.row[i2 / i];
        }
        return bArr;
    }
}
