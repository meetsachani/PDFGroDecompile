package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;

/* renamed from: oOOO0O0O.o0O00o0o.OooOO0o  reason: case insensitive filesystem */
public abstract class C3730OooOO0o {
    private static final DxDJysLV5r NO_RECYCLE_BITMAP_POOL = new C2264OooO0o0(24);
    private static final String TAG = "DrawableToBitmap";

    /* JADX INFO: finally extract failed */
    public static C3718BsUTWEAMAI HISPj7KHQ7(DxDJysLV5r dxDJysLV5r, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            if (i != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i2 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i2 = current.getIntrinsicHeight();
                    }
                    Lock eyd3OXAZgV = C3742OooOoo0.eyd3OXAZgV();
                    eyd3OXAZgV.lock();
                    Bitmap R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS(i, i2, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(R7N8DF4OVS);
                        current.setBounds(0, 0, i, i2);
                        current.draw(canvas);
                        canvas.setBitmap((Bitmap) null);
                        eyd3OXAZgV.unlock();
                        bitmap = R7N8DF4OVS;
                        z = true;
                    } catch (Throwable th) {
                        eyd3OXAZgV.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable(TAG, 5)) {
                    Log.w(TAG, "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
                }
            } else if (Log.isLoggable(TAG, 5)) {
                Log.w(TAG, "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            bitmap = null;
            z = true;
        } else {
            bitmap = null;
        }
        if (!z) {
            dxDJysLV5r = NO_RECYCLE_BITMAP_POOL;
        }
        return C3718BsUTWEAMAI.Wja3o2vx62(bitmap, dxDJysLV5r);
    }
}
