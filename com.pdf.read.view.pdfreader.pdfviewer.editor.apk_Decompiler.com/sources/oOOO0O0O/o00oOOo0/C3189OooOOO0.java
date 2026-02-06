package oOOO0O0O.o00oOoo0;

import android.graphics.Bitmap;

/* renamed from: oOOO0O0O.o00oOoo0.OooOOO0  reason: case insensitive filesystem */
public final class C3189OooOOO0 {
    private Bitmap bitmap;
    private final String dirName;
    private final String fileName;
    private final int height;
    private final String id;
    private final int width;

    public C3189OooOOO0(int i, int i2, String str, String str2, String str3) {
        this.width = i;
        this.height = i2;
        this.id = str;
        this.fileName = str2;
        this.dirName = str3;
    }

    public final String BsUTWEAMAI() {
        return this.id;
    }

    public final int DxDJysLV5r() {
        return this.height;
    }

    public final C3189OooOOO0 HISPj7KHQ7(float f) {
        C3189OooOOO0 oooOOO0 = new C3189OooOOO0((int) (((float) this.width) * f), (int) (((float) this.height) * f), this.id, this.fileName, this.dirName);
        Bitmap bitmap2 = this.bitmap;
        if (bitmap2 != null) {
            oooOOO0.bitmap = Bitmap.createScaledBitmap(bitmap2, oooOOO0.width, oooOOO0.height, true);
        }
        return oooOOO0;
    }

    public final int R7N8DF4OVS() {
        return this.width;
    }

    public final Bitmap Wja3o2vx62() {
        return this.bitmap;
    }

    public final void cWbN6pumKk(Bitmap bitmap2) {
        this.bitmap = bitmap2;
    }

    public final String eyd3OXAZgV() {
        return this.fileName;
    }
}
