package oOOO0O0O.o00OO0O;

import com.itextpdf.awt.geom.AffineTransform;
import java.util.NoSuchElementException;
import oOOO0O0O.o0oo0oo.C6620DxDJysLV5r;
import oOOO0O0O.o0oo0oo.C6628Wja3o2vx62;
import oOOO0O0O.o0oo0ooO.C6634Wja3o2vx62;

public final class cWbN6pumKk implements C6620DxDJysLV5r {
    public Object DxDJysLV5r;
    public int HISPj7KHQ7;
    public int Wja3o2vx62;
    public Cloneable eyd3OXAZgV;

    public int HISPj7KHQ7() {
        return ((C6628Wja3o2vx62) this.eyd3OXAZgV).o0000Oo0;
    }

    public int Wja3o2vx62(float[] fArr) {
        if (!isDone()) {
            C6628Wja3o2vx62 wja3o2vx62 = (C6628Wja3o2vx62) this.eyd3OXAZgV;
            byte b2 = wja3o2vx62.o0000OO0[this.HISPj7KHQ7];
            int i = C6628Wja3o2vx62.o0000Oo[b2];
            System.arraycopy(wja3o2vx62.o0000OO, this.Wja3o2vx62, fArr, 0, i);
            AffineTransform affineTransform = (AffineTransform) this.DxDJysLV5r;
            if (affineTransform != null) {
                affineTransform.transform(fArr, 0, fArr, 0, i / 2);
            }
            this.Wja3o2vx62 += i;
            return b2;
        }
        throw new NoSuchElementException(C6634Wja3o2vx62.HISPj7KHQ7("awt.4B"));
    }

    public boolean isDone() {
        return this.HISPj7KHQ7 >= ((C6628Wja3o2vx62) this.eyd3OXAZgV).o0000OOO;
    }

    public void next() {
        this.HISPj7KHQ7++;
    }
}
