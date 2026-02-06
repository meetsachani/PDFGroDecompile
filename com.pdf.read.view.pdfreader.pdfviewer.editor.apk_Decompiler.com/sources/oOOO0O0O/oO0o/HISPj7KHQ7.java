package oOOO0O0O.oo0O;

import android.graphics.Bitmap;
import java.util.Arrays;
import oOOO0O0O.o00O00.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class HISPj7KHQ7 {
    private final C1913OooOOOo bitmapData = new C1913OooOOOo();
    private int bitmapHeight;
    private int bitmapWidth;
    private int bitmapX;
    private int bitmapY;
    private final int[] colors = new int[256];
    private boolean colorsSet;
    private int planeHeight;
    private int planeWidth;

    public static void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, C1913OooOOOo oooOOOo, int i) {
        HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        hISPj7KHQ7.getClass();
        if (i % 5 == 2) {
            oooOOOo.OooOooo(2);
            Arrays.fill(hISPj7KHQ72.colors, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int OooOOo = oooOOOo.OooOOo();
                int OooOOo2 = oooOOOo.OooOOo();
                int OooOOo3 = oooOOOo.OooOOo();
                int OooOOo4 = oooOOOo.OooOOo();
                double d = (double) OooOOo2;
                double d2 = (double) (OooOOo3 - 128);
                double d3 = (double) (OooOOo4 - 128);
                hISPj7KHQ72.colors[OooOOo] = (C1919OooOo0o.SJowARcXwM((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (oooOOOo.OooOOo() << 24) | (C1919OooOo0o.SJowARcXwM((int) ((1.402d * d2) + d), 0, 255) << 16) | C1919OooOo0o.SJowARcXwM((int) ((d3 * 1.772d) + d), 0, 255);
            }
            hISPj7KHQ72.colorsSet = true;
        }
    }

    public static void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, C1913OooOOOo oooOOOo, int i) {
        int OooOo0;
        hISPj7KHQ7.getClass();
        if (i >= 4) {
            oooOOOo.OooOooo(3);
            int i2 = i - 4;
            if ((oooOOOo.OooOOo() & 128) != 0) {
                if (i2 >= 7 && (OooOo0 = oooOOOo.OooOo0()) >= 4) {
                    hISPj7KHQ7.bitmapWidth = oooOOOo.OooOo();
                    hISPj7KHQ7.bitmapHeight = oooOOOo.OooOo();
                    hISPj7KHQ7.bitmapData.OooOoOO(OooOo0 - 4);
                    i2 = i - 11;
                } else {
                    return;
                }
            }
            int BsUTWEAMAI = hISPj7KHQ7.bitmapData.BsUTWEAMAI();
            int R7N8DF4OVS = hISPj7KHQ7.bitmapData.R7N8DF4OVS();
            if (BsUTWEAMAI < R7N8DF4OVS && i2 > 0) {
                int min = Math.min(i2, R7N8DF4OVS - BsUTWEAMAI);
                oooOOOo.OooO00o(hISPj7KHQ7.bitmapData.DxDJysLV5r(), BsUTWEAMAI, min);
                hISPj7KHQ7.bitmapData.OooOooO(BsUTWEAMAI + min);
            }
        }
    }

    public static void eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, C1913OooOOOo oooOOOo, int i) {
        hISPj7KHQ7.getClass();
        if (i >= 19) {
            hISPj7KHQ7.planeWidth = oooOOOo.OooOo();
            hISPj7KHQ7.planeHeight = oooOOOo.OooOo();
            oooOOOo.OooOooo(11);
            hISPj7KHQ7.bitmapX = oooOOOo.OooOo();
            hISPj7KHQ7.bitmapY = oooOOOo.OooOo();
        }
    }

    public final void BsUTWEAMAI() {
        this.planeWidth = 0;
        this.planeHeight = 0;
        this.bitmapX = 0;
        this.bitmapY = 0;
        this.bitmapWidth = 0;
        this.bitmapHeight = 0;
        this.bitmapData.OooOoOO(0);
        this.colorsSet = false;
    }

    public final Wja3o2vx62 DxDJysLV5r() {
        int OooOOo;
        if (this.planeWidth == 0 || this.planeHeight == 0 || this.bitmapWidth == 0 || this.bitmapHeight == 0 || this.bitmapData.R7N8DF4OVS() == 0 || this.bitmapData.BsUTWEAMAI() != this.bitmapData.R7N8DF4OVS() || !this.colorsSet) {
            return null;
        }
        this.bitmapData.OooOooO(0);
        int i = this.bitmapWidth * this.bitmapHeight;
        int[] iArr = new int[i];
        int i2 = 0;
        while (i2 < i) {
            int OooOOo2 = this.bitmapData.OooOOo();
            if (OooOOo2 != 0) {
                OooOOo = i2 + 1;
                iArr[i2] = this.colors[OooOOo2];
            } else {
                int OooOOo3 = this.bitmapData.OooOOo();
                if (OooOOo3 != 0) {
                    OooOOo = ((OooOOo3 & 64) == 0 ? OooOOo3 & 63 : ((OooOOo3 & 63) << 8) | this.bitmapData.OooOOo()) + i2;
                    Arrays.fill(iArr, i2, OooOOo, (OooOOo3 & 128) == 0 ? this.colors[0] : this.colors[this.bitmapData.OooOOo()]);
                }
            }
            i2 = OooOOo;
        }
        Bitmap createBitmap = Bitmap.createBitmap(iArr, this.bitmapWidth, this.bitmapHeight, Bitmap.Config.ARGB_8888);
        oOOO0O0O.o00O00.HISPj7KHQ7 hISPj7KHQ7 = new oOOO0O0O.o00O00.HISPj7KHQ7();
        hISPj7KHQ7.R7N8DF4OVS(createBitmap);
        hISPj7KHQ7.OooO0O0(((float) this.bitmapX) / ((float) this.planeWidth));
        hISPj7KHQ7.OooO0OO(0);
        hISPj7KHQ7.SJowARcXwM(((float) this.bitmapY) / ((float) this.planeHeight), 0);
        hISPj7KHQ7.OyIbF7L6XB(0);
        hISPj7KHQ7.OooO0o0(((float) this.bitmapWidth) / ((float) this.planeWidth));
        hISPj7KHQ7.cWbN6pumKk(((float) this.bitmapHeight) / ((float) this.planeHeight));
        return hISPj7KHQ7.HISPj7KHQ7();
    }
}
