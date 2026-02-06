package oOOO0O0O.o0oo0oo;

import com.itextpdf.awt.geom.AffineTransform;
import com.itextpdf.awt.geom.IllegalPathStateException;
import oOOO0O0O.o0oo0ooO.C6634Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oo0oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6628Wja3o2vx62 implements C6624OooO0OO, Cloneable {
    private static final int BUFFER_CAPACITY = 10;
    private static final int BUFFER_SIZE = 10;
    public static final int[] o0000Oo = {2, 2, 4, 6, 0};
    public float[] o0000OO;
    public byte[] o0000OO0;
    public int o0000OOO;
    public int o0000OOo;
    public int o0000Oo0;

    public final void HISPj7KHQ7(int i, boolean z) {
        if (!z || this.o0000OOO != 0) {
            int i2 = this.o0000OOO;
            byte[] bArr = this.o0000OO0;
            if (i2 == bArr.length) {
                byte[] bArr2 = new byte[(i2 + 10)];
                System.arraycopy(bArr, 0, bArr2, 0, i2);
                this.o0000OO0 = bArr2;
            }
            int i3 = this.o0000OOo;
            if (i3 + i > this.o0000OO.length) {
                float[] fArr = new float[(Math.max(20, i) + i3)];
                System.arraycopy(this.o0000OO, 0, fArr, 0, this.o0000OOo);
                this.o0000OO = fArr;
                return;
            }
            return;
        }
        throw new IllegalPathStateException(C6634Wja3o2vx62.HISPj7KHQ7("awt.20A"));
    }

    public final Object clone() {
        try {
            C6628Wja3o2vx62 wja3o2vx62 = (C6628Wja3o2vx62) super.clone();
            wja3o2vx62.o0000OO0 = (byte[]) this.o0000OO0.clone();
            wja3o2vx62.o0000OO = (float[]) this.o0000OO.clone();
            return wja3o2vx62;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00OO0O.cWbN6pumKk, oOOO0O0O.o0oo0oo.DxDJysLV5r, java.lang.Object] */
    public final C6620DxDJysLV5r getPathIterator(AffineTransform affineTransform) {
        ? obj = new Object();
        obj.eyd3OXAZgV = this;
        obj.DxDJysLV5r = affineTransform;
        return obj;
    }
}
