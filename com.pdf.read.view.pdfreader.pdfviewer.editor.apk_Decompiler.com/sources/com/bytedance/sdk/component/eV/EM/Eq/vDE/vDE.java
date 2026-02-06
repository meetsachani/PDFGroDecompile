package com.bytedance.sdk.component.eV.EM.Eq.vDE;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

public class vDE {
    public static final ImageView.ScaleType Is = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config vDE = Bitmap.Config.ARGB_4444;
    private final ImageView.ScaleType Da;
    private int EM;
    private final Bitmap.Config Eq;
    private final int VH = 1280;
    private final int bTR;
    private int eV;
    private final int nO = 83886080;
    private final int rJU;

    public vDE(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.Eq = config;
        this.EM = i;
        this.eV = i2;
        this.Da = scaleType;
        this.rJU = i3;
        this.bTR = i4;
        Is(i, i2);
    }

    private static int Is(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        } else if (i2 == 0) {
            return i;
        } else {
            double d = ((double) i4) / ((double) i3);
            double d2 = (double) i2;
            return ((double) i) * d > d2 ? (int) (d2 / d) : i;
        }
    }

    public static int Is(int i, int i2, int i3, int i4, int i5, int i6) {
        double min = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        if (i5 > 0 && i6 > 0) {
            min = Math.max(min, Math.min(((double) Math.max(i, i2)) / ((double) Math.max(i5, i6)), ((double) Math.min(i, i2)) / ((double) Math.min(i5, i6))));
        }
        return Integer.highestOneBit((int) min);
    }

    public Bitmap Is(byte[] bArr) {
        Bitmap bitmap;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.EM == 0 && this.eV == 0) {
            options.inPreferredConfig = this.Eq;
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int Is2 = Is(this.EM, this.eV, i, i2);
            int Is3 = Is(this.eV, this.EM, i2, i);
            options.inJustDecodeBounds = false;
            options.inSampleSize = Is(i, i2, Is2, Is3, this.rJU, this.bTR);
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmap != null && (bitmap.getWidth() > Is2 || bitmap.getHeight() > Is3)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Is2, Is3, true);
                if (createScaledBitmap != bitmap) {
                    bitmap.recycle();
                }
                bitmap = createScaledBitmap;
            }
        }
        if (bitmap != null && bitmap.getByteCount() > 83886080) {
            int width = bitmap.getWidth() / 2;
            int height = bitmap.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, width, height, true);
                if (createScaledBitmap2 != bitmap) {
                    bitmap.recycle();
                }
                return createScaledBitmap2;
            }
        }
        return bitmap;
    }

    private void Is(int i, int i2) {
        if (i <= 1280 || i2 <= 1280) {
            if (i > 1280) {
                this.EM = 1280;
                this.eV = (i2 * 1280) / i;
            } else if (i2 > 1280) {
                this.EM = (i * 1280) / i2;
                this.eV = 1280;
            }
        } else if (i > i2) {
            this.EM = 1280;
            this.eV = (i2 * 1280) / i;
        } else {
            this.EM = (i * 1280) / i2;
            this.eV = 1280;
        }
    }
}
