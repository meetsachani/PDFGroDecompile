package oOOO0O0O.oO0OOo0O;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOo0O.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C7871DxDJysLV5r {
    @NotNull
    private static final String TAG = "RangeSeekBar";

    public static Bitmap DxDJysLV5r(Context context, int i, int i2, int i3) {
        if (context == null || i <= 0 || i2 <= 0 || i3 == 0) {
            return null;
        }
        Drawable drawable = context.getResources().getDrawable(i3, (Resources.Theme) null);
        C8255OooO0o0.OooOO0o(drawable, "getDrawable(...)");
        return eyd3OXAZgV(i, i2, drawable);
    }

    public static int HISPj7KHQ7(float f, float f2) {
        float f3 = (float) 1000000;
        int round = Math.round(f * f3);
        int round2 = Math.round(f2 * f3);
        if (round > round2) {
            return 1;
        }
        return round < round2 ? -1 : 0;
    }

    public static int Wja3o2vx62(Context context, float f) {
        if (context == null || HISPj7KHQ7(0.0f, f) == 0) {
            return 0;
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Bitmap eyd3OXAZgV(int i, int i2, Drawable drawable) {
        Bitmap bitmap;
        try {
            if (!(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.getHeight() <= 0) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                return createBitmap;
            }
            Matrix matrix = new Matrix();
            matrix.postScale((((float) i) * 1.0f) / ((float) bitmap.getWidth()), (((float) i2) * 1.0f) / ((float) bitmap.getHeight()));
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
