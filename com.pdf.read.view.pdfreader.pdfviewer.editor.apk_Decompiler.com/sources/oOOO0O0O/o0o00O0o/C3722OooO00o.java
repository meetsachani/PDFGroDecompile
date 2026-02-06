package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.util.Log;
import java.security.MessageDigest;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0O00o0o.OooO00o  reason: case insensitive filesystem */
public final class C3722OooO00o extends C3748R7N8DF4OVS {
    private static final String ID = "com.bumptech.glide.load.resource.bitmap.CenterInside";
    private static final byte[] ID_BYTES = ID.getBytes(C4724BsUTWEAMAI.HISPj7KHQ7);

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
    }

    public final boolean equals(Object obj) {
        return obj instanceof C3722OooO00o;
    }

    public final Bitmap eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, Bitmap bitmap, int i, int i2) {
        int i3 = C3742OooOoo0.HISPj7KHQ7;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return C3742OooOoo0.Wja3o2vx62(dxDJysLV5r, bitmap, i, i2);
        } else if (!Log.isLoggable("TransformationUtils", 2)) {
            return bitmap;
        } else {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
            return bitmap;
        }
    }

    public final int hashCode() {
        return -670243078;
    }
}
