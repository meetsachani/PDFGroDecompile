package oOOO0O0O.o00oOO;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOO.OooO00o  reason: case insensitive filesystem */
public abstract class C3075OooO00o {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Paint PAINT = new Paint(3);

    public static Bitmap HISPj7KHQ7(Bitmap bitmap, C3085SJowARcXwM sJowARcXwM) {
        Bitmap bitmap2;
        if (!sJowARcXwM.Wja3o2vx62()) {
            int i = C3077OooO0OO.HISPj7KHQ7;
            if (sJowARcXwM.HISPj7KHQ7() <= 0) {
                return bitmap;
            }
        }
        Matrix matrix = new Matrix();
        float width = ((float) bitmap.getWidth()) / 2.0f;
        float height = ((float) bitmap.getHeight()) / 2.0f;
        if (sJowARcXwM.Wja3o2vx62()) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        int i2 = C3077OooO0OO.HISPj7KHQ7;
        if (sJowARcXwM.HISPj7KHQ7() > 0) {
            matrix.postRotate((float) sJowARcXwM.HISPj7KHQ7(), width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        matrix.mapRect(rectF);
        float f = rectF.left;
        if (!(f == 0.0f && rectF.top == 0.0f)) {
            matrix.postTranslate(-f, -rectF.top);
        }
        if (C3077OooO0OO.HISPj7KHQ7(sJowARcXwM)) {
            int height2 = bitmap.getHeight();
            int width2 = bitmap.getWidth();
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            bitmap2 = Bitmap.createBitmap(height2, width2, config);
            C8255OooO0o0.OooOO0o(bitmap2, "createBitmap(width, height, config)");
        } else {
            int width3 = bitmap.getWidth();
            int height3 = bitmap.getHeight();
            Bitmap.Config config2 = bitmap.getConfig();
            if (config2 == null) {
                config2 = Bitmap.Config.ARGB_8888;
            }
            bitmap2 = Bitmap.createBitmap(width3, height3, config2);
            C8255OooO0o0.OooOO0o(bitmap2, "createBitmap(width, height, config)");
        }
        new Canvas(bitmap2).drawBitmap(bitmap, matrix, PAINT);
        bitmap.recycle();
        return bitmap2;
    }
}
