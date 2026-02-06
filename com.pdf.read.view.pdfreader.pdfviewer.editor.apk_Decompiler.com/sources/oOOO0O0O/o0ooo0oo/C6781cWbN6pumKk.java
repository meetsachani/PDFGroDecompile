package oOOO0O0O.o0ooO0Oo;

/* renamed from: oOOO0O0O.o0ooO0Oo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6781cWbN6pumKk extends C6779SJowARcXwM {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6781cWbN6pumKk(int i, int i2, int i3) {
        super(i, 4, 1);
        switch (i3) {
            case 4:
                super(i, 3, 1);
                byte[] bArr = new byte[2];
                this.HISPj7KHQ7 = bArr;
                bArr[0] = (byte) 0;
                bArr[1] = (byte) i2;
                return;
            default:
                byte[] bArr2 = new byte[4];
                this.HISPj7KHQ7 = bArr2;
                bArr2[0] = (byte) (i2 >> 24);
                bArr2[1] = (byte) (i2 >> 16);
                bArr2[2] = (byte) (i2 >> 8);
                bArr2[3] = (byte) i2;
                return;
        }
    }

    public C6781cWbN6pumKk(int i, int[] iArr) {
        super(i, 5, 1);
        byte[] bArr = new byte[8];
        this.HISPj7KHQ7 = bArr;
        int[] iArr2 = new int[][]{iArr}[0];
        int i2 = iArr2[0];
        bArr[0] = (byte) (i2 >> 24);
        bArr[1] = (byte) (i2 >> 16);
        bArr[2] = (byte) (i2 >> 8);
        bArr[3] = (byte) i2;
        int i3 = iArr2[1];
        bArr[4] = (byte) (i3 >> 24);
        bArr[5] = (byte) (i3 >> 16);
        bArr[6] = (byte) (i3 >> 8);
        bArr[7] = (byte) i3;
    }
}
