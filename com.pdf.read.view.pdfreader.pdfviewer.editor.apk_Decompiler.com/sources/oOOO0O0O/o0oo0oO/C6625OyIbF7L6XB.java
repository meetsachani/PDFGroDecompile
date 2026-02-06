package oOOO0O0O.o0oo0oo;

import com.itextpdf.awt.geom.AffineTransform;
import java.util.NoSuchElementException;
import oOOO0O0O.o0oo0ooO.C6634Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oo0oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C6625OyIbF7L6XB implements C6620DxDJysLV5r {
    public final AffineTransform BsUTWEAMAI;
    public final double DxDJysLV5r;
    public final double HISPj7KHQ7;
    public int R7N8DF4OVS;
    public final double Wja3o2vx62;
    public final double eyd3OXAZgV;

    public C6625OyIbF7L6XB(C6622OooO00o oooO00o, AffineTransform affineTransform) {
        this.HISPj7KHQ7 = oooO00o.getX();
        this.Wja3o2vx62 = oooO00o.getY();
        double width = oooO00o.getWidth();
        this.eyd3OXAZgV = width;
        double height = oooO00o.getHeight();
        this.DxDJysLV5r = height;
        this.BsUTWEAMAI = affineTransform;
        if (width < 0.0d || height < 0.0d) {
            this.R7N8DF4OVS = 6;
        }
    }

    public final int HISPj7KHQ7() {
        return 1;
    }

    public final int Wja3o2vx62(float[] fArr) {
        if (!isDone()) {
            int i = this.R7N8DF4OVS;
            if (i == 5) {
                return 4;
            }
            double d = this.Wja3o2vx62;
            double d2 = this.HISPj7KHQ7;
            int i2 = 0;
            if (i == 0) {
                fArr[0] = (float) d2;
                fArr[1] = (float) d;
            } else {
                double d3 = this.eyd3OXAZgV;
                if (i != 1) {
                    double d4 = this.DxDJysLV5r;
                    if (i == 2) {
                        fArr[0] = (float) (d2 + d3);
                        fArr[1] = (float) (d + d4);
                    } else if (i == 3) {
                        fArr[0] = (float) d2;
                        fArr[1] = (float) (d + d4);
                    } else if (i == 4) {
                        fArr[0] = (float) d2;
                        fArr[1] = (float) d;
                    }
                } else {
                    fArr[0] = (float) (d2 + d3);
                    fArr[1] = (float) d;
                }
                i2 = 1;
            }
            AffineTransform affineTransform = this.BsUTWEAMAI;
            if (affineTransform != null) {
                affineTransform.transform(fArr, 0, fArr, 0, 1);
            }
            return i2;
        }
        throw new NoSuchElementException(C6634Wja3o2vx62.HISPj7KHQ7("awt.4B"));
    }

    public final boolean isDone() {
        return this.R7N8DF4OVS > 5;
    }

    public final void next() {
        this.R7N8DF4OVS++;
    }
}
