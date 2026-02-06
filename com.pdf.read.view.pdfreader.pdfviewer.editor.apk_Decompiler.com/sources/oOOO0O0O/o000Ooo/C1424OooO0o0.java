package oOOO0O0O.o000OOO;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000OOO.OooO0o0  reason: case insensitive filesystem */
public final class C1424OooO0o0 extends C0501eyd3OXAZgV {
    private static final String TEMPLATE_CLASS_NAME = "androidx.core.app.NotificationCompat$BigPictureStyle";
    private IconCompat mBigLargeIcon;
    private boolean mBigLargeIconSet;
    private CharSequence mPictureContentDescription;
    private IconCompat mPictureIcon;
    private boolean mShowBigPictureWhenCollapsed;

    public final String OooO0oO() {
        return TEMPLATE_CLASS_NAME;
    }

    public final void OooOOoo(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.Wja3o2vx62 = bitmap;
            iconCompat = iconCompat2;
        }
        this.mBigLargeIcon = iconCompat;
        this.mBigLargeIconSet = true;
    }

    public final void OooOo00(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.Wja3o2vx62 = bitmap;
            iconCompat = iconCompat2;
        }
        this.mPictureIcon = iconCompat;
    }

    public final void cWbN6pumKk(OooOOO0 oooOOO0) {
        Bitmap bitmap;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(oooOOO0.Wja3o2vx62()).setBigContentTitle((CharSequence) null);
        IconCompat iconCompat = this.mPictureIcon;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                C1423OooO0Oo.HISPj7KHQ7(bigContentTitle, this.mPictureIcon.DxDJysLV5r(oooOOO0.eyd3OXAZgV()));
            } else {
                int i = iconCompat.HISPj7KHQ7;
                if (i == -1) {
                    i = ((Icon) iconCompat.Wja3o2vx62).getType();
                }
                if (i == 1) {
                    IconCompat iconCompat2 = this.mPictureIcon;
                    int i2 = iconCompat2.HISPj7KHQ7;
                    if (i2 == -1) {
                        Object obj = iconCompat2.Wja3o2vx62;
                        bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                    } else if (i2 == 1) {
                        bitmap = (Bitmap) iconCompat2.Wja3o2vx62;
                    } else if (i2 == 5) {
                        Bitmap bitmap2 = (Bitmap) iconCompat2.Wja3o2vx62;
                        int min = (int) (((float) Math.min(bitmap2.getWidth(), bitmap2.getHeight())) * 0.6666667f);
                        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        float f = (float) min;
                        float f2 = 0.5f * f;
                        float f3 = 0.9166667f * f2;
                        float f4 = 0.010416667f * f;
                        paint.setColor(0);
                        paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
                        canvas.drawCircle(f2, f2, f3, paint);
                        paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
                        canvas.drawCircle(f2, f2, f3, paint);
                        paint.clearShadowLayer();
                        paint.setColor(-16777216);
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                        Matrix matrix = new Matrix();
                        matrix.setTranslate(((float) (-(bitmap2.getWidth() - min))) / 2.0f, ((float) (-(bitmap2.getHeight() - min))) / 2.0f);
                        bitmapShader.setLocalMatrix(matrix);
                        paint.setShader(bitmapShader);
                        canvas.drawCircle(f2, f2, f3, paint);
                        canvas.setBitmap((Bitmap) null);
                        bitmap = createBitmap;
                    } else {
                        throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                    }
                    bigContentTitle = bigContentTitle.bigPicture(bitmap);
                }
            }
        }
        if (this.mBigLargeIconSet) {
            if (this.mBigLargeIcon == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                OooO0OO.HISPj7KHQ7(bigContentTitle, this.mBigLargeIcon.DxDJysLV5r(oooOOO0.eyd3OXAZgV()));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            C1423OooO0Oo.eyd3OXAZgV(bigContentTitle, this.mShowBigPictureWhenCollapsed);
            C1423OooO0Oo.Wja3o2vx62(bigContentTitle, this.mPictureContentDescription);
        }
    }
}
