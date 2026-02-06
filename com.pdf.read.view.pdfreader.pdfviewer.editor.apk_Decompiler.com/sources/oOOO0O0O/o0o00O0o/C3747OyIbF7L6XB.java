package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.security.MessageDigest;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0O00o0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3747OyIbF7L6XB extends C3748R7N8DF4OVS {
    private static final String ID = "com.bumptech.glide.load.resource.bitmap.CenterCrop";
    private static final byte[] ID_BYTES = ID.getBytes(C4724BsUTWEAMAI.HISPj7KHQ7);

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
    }

    public final boolean equals(Object obj) {
        return obj instanceof C3747OyIbF7L6XB;
    }

    public final Bitmap eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, Bitmap bitmap, int i, int i2) {
        float f;
        float f2;
        int i3 = C3742OooOoo0.HISPj7KHQ7;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f3 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            f2 = ((float) i2) / ((float) bitmap.getHeight());
            f3 = (((float) i) - (((float) bitmap.getWidth()) * f2)) * 0.5f;
            f = 0.0f;
        } else {
            f2 = ((float) i) / ((float) bitmap.getWidth());
            f = (((float) i2) - (((float) bitmap.getHeight()) * f2)) * 0.5f;
        }
        matrix.setScale(f2, f2);
        matrix.postTranslate((float) ((int) (f3 + 0.5f)), (float) ((int) (f + 0.5f)));
        Bitmap R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS(i, i2, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        R7N8DF4OVS.setHasAlpha(bitmap.hasAlpha());
        C3742OooOoo0.HISPj7KHQ7(bitmap, R7N8DF4OVS, matrix);
        return R7N8DF4OVS;
    }

    public final int hashCode() {
        return -599754482;
    }
}
