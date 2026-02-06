package oOOO0O0O.o0Oo0OO0;

import android.graphics.Bitmap;
import java.util.Arrays;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0OO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4581HISPj7KHQ7 {
    private final C4643OooOoo0 bitmapData = new C4643OooOoo0();
    private int bitmapHeight;
    private int bitmapWidth;
    private int bitmapX;
    private int bitmapY;
    private final int[] colors = new int[256];
    private boolean colorsSet;
    private int planeHeight;
    private int planeWidth;

    public static void HISPj7KHQ7(C4581HISPj7KHQ7 hISPj7KHQ7, C4643OooOoo0 oooOoo0, int i) {
        C4581HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        hISPj7KHQ7.getClass();
        if (i % 5 == 2) {
            oooOoo0.OooOoo0(2);
            Arrays.fill(hISPj7KHQ72.colors, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int OooOOOo = oooOoo0.OooOOOo();
                int OooOOOo2 = oooOoo0.OooOOOo();
                int OooOOOo3 = oooOoo0.OooOOOo();
                int OooOOOo4 = oooOoo0.OooOOOo();
                double d = (double) OooOOOo2;
                double d2 = (double) (OooOOOo3 - 128);
                double d3 = (double) (OooOOOo4 - 128);
                hISPj7KHQ72.colors[OooOOOo] = (C4650Oooo0o0.OyIbF7L6XB((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (oooOoo0.OooOOOo() << 24) | (C4650Oooo0o0.OyIbF7L6XB((int) ((1.402d * d2) + d), 0, 255) << 16) | C4650Oooo0o0.OyIbF7L6XB((int) ((d3 * 1.772d) + d), 0, 255);
            }
            hISPj7KHQ72.colorsSet = true;
        }
    }

    public static void Wja3o2vx62(C4581HISPj7KHQ7 hISPj7KHQ7, C4643OooOoo0 oooOoo0, int i) {
        int OooOOoo;
        hISPj7KHQ7.getClass();
        if (i >= 4) {
            oooOoo0.OooOoo0(3);
            int i2 = i - 4;
            if ((oooOoo0.OooOOOo() & 128) != 0) {
                if (i2 >= 7 && (OooOOoo = oooOoo0.OooOOoo()) >= 4) {
                    hISPj7KHQ7.bitmapWidth = oooOoo0.OooOo0O();
                    hISPj7KHQ7.bitmapHeight = oooOoo0.OooOo0O();
                    hISPj7KHQ7.bitmapData.OooOo(OooOOoo - 4);
                    i2 = i - 11;
                } else {
                    return;
                }
            }
            int BsUTWEAMAI = hISPj7KHQ7.bitmapData.BsUTWEAMAI();
            int R7N8DF4OVS = hISPj7KHQ7.bitmapData.R7N8DF4OVS();
            if (BsUTWEAMAI < R7N8DF4OVS && i2 > 0) {
                int min = Math.min(i2, R7N8DF4OVS - BsUTWEAMAI);
                oooOoo0.OyIbF7L6XB(hISPj7KHQ7.bitmapData.DxDJysLV5r(), BsUTWEAMAI, min);
                hISPj7KHQ7.bitmapData.OooOoOO(BsUTWEAMAI + min);
            }
        }
    }

    public static void eyd3OXAZgV(C4581HISPj7KHQ7 hISPj7KHQ7, C4643OooOoo0 oooOoo0, int i) {
        hISPj7KHQ7.getClass();
        if (i >= 19) {
            hISPj7KHQ7.planeWidth = oooOoo0.OooOo0O();
            hISPj7KHQ7.planeHeight = oooOoo0.OooOo0O();
            oooOoo0.OooOoo0(11);
            hISPj7KHQ7.bitmapX = oooOoo0.OooOo0O();
            hISPj7KHQ7.bitmapY = oooOoo0.OooOo0O();
        }
    }

    public final void BsUTWEAMAI() {
        this.planeWidth = 0;
        this.planeHeight = 0;
        this.bitmapX = 0;
        this.bitmapY = 0;
        this.bitmapWidth = 0;
        this.bitmapHeight = 0;
        this.bitmapData.OooOo(0);
        this.colorsSet = false;
    }

    public final C4567Wja3o2vx62 DxDJysLV5r() {
        int OooOOOo;
        if (this.planeWidth == 0 || this.planeHeight == 0 || this.bitmapWidth == 0 || this.bitmapHeight == 0 || this.bitmapData.R7N8DF4OVS() == 0 || this.bitmapData.BsUTWEAMAI() != this.bitmapData.R7N8DF4OVS() || !this.colorsSet) {
            return null;
        }
        this.bitmapData.OooOoOO(0);
        int i = this.bitmapWidth * this.bitmapHeight;
        int[] iArr = new int[i];
        int i2 = 0;
        while (i2 < i) {
            int OooOOOo2 = this.bitmapData.OooOOOo();
            if (OooOOOo2 != 0) {
                OooOOOo = i2 + 1;
                iArr[i2] = this.colors[OooOOOo2];
            } else {
                int OooOOOo3 = this.bitmapData.OooOOOo();
                if (OooOOOo3 != 0) {
                    OooOOOo = ((OooOOOo3 & 64) == 0 ? OooOOOo3 & 63 : ((OooOOOo3 & 63) << 8) | this.bitmapData.OooOOOo()) + i2;
                    Arrays.fill(iArr, i2, OooOOOo, (OooOOOo3 & 128) == 0 ? 0 : this.colors[this.bitmapData.OooOOOo()]);
                }
            }
            i2 = OooOOOo;
        }
        Bitmap createBitmap = Bitmap.createBitmap(iArr, this.bitmapWidth, this.bitmapHeight, Bitmap.Config.ARGB_8888);
        C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7();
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
