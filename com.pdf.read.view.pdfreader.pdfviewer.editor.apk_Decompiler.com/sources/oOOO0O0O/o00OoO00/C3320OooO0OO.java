package oOOO0O0O.o00ooO00;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.io.Closeable;
import oOOO0O0O.o0000Oo0.C1229OooOo0;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00ooO00.OooO0OO  reason: case insensitive filesystem */
public abstract class C3320OooO0OO {
    public static final Matrix HISPj7KHQ7 = new Matrix();
    private static final float INV_SQRT_2 = ((float) (Math.sqrt(2.0d) / 2.0d));
    private static final ThreadLocal<PathMeasure> threadLocalPathMeasure = new C1229OooOo0(1);
    private static final ThreadLocal<float[]> threadLocalPoints = new C1229OooOo0(4);
    private static final ThreadLocal<Path> threadLocalTempPath = new C1229OooOo0(2);
    private static final ThreadLocal<Path> threadLocalTempPath2 = new C1229OooOo0(3);

    public static boolean BsUTWEAMAI(Matrix matrix) {
        float[] fArr = threadLocalPoints.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static void DxDJysLV5r(Matrix matrix) {
        float[] fArr = threadLocalPoints.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = INV_SQRT_2;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        Math.hypot((double) (fArr[2] - fArr[0]), (double) (fArr[3] - fArr[1]));
    }

    public static void HISPj7KHQ7(Path path, float f, float f2, float f3) {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("applyTrimPathIfNeeded");
        }
        PathMeasure pathMeasure = threadLocalPathMeasure.get();
        Path path2 = threadLocalTempPath.get();
        Path path3 = threadLocalTempPath2.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("applyTrimPathIfNeeded");
            }
        } else if (length >= 1.0f && ((double) Math.abs((f2 - f) - 1.0f)) >= 0.01d) {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float min = Math.min(f4, f5) + f6;
            float max = Math.max(f4, f5) + f6;
            if (min >= length && max >= length) {
                min = (float) C3321OyIbF7L6XB.DxDJysLV5r(min, length);
                max = (float) C3321OyIbF7L6XB.DxDJysLV5r(max, length);
            }
            if (min < 0.0f) {
                min = (float) C3321OyIbF7L6XB.DxDJysLV5r(min, length);
            }
            if (max < 0.0f) {
                max = (float) C3321OyIbF7L6XB.DxDJysLV5r(max, length);
            }
            int i = (min > max ? 1 : (min == max ? 0 : -1));
            if (i == 0) {
                path.reset();
                if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                    C3204eyd3OXAZgV.Wja3o2vx62("applyTrimPathIfNeeded");
                    return;
                }
                return;
            }
            if (i >= 0) {
                min -= length;
            }
            path2.reset();
            pathMeasure.getSegment(min, max, path2, true);
            if (max > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, max % length, path3, true);
                path2.addPath(path3);
            } else if (min < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(min + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("applyTrimPathIfNeeded");
            }
        } else if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("applyTrimPathIfNeeded");
        }
    }

    public static Bitmap R7N8DF4OVS(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return createScaledBitmap;
    }

    public static void Wja3o2vx62(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static void cWbN6pumKk(Canvas canvas, RectF rectF, Paint paint) {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("Utils#saveLayer");
        }
        canvas.saveLayer(rectF, paint);
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("Utils#saveLayer");
        }
    }

    public static float eyd3OXAZgV() {
        return Resources.getSystem().getDisplayMetrics().density;
    }
}
