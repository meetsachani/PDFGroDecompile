package com.bytedance.adsdk.vDE.rJU;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import com.bytedance.adsdk.vDE.Is.Is.feP;
import com.bytedance.adsdk.vDE.Is.vDE.EM;
import com.bytedance.adsdk.vDE.eV;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

public final class rJU {
    private static final ThreadLocal<float[]> EM = new ThreadLocal<float[]>() {
        /* renamed from: Is */
        public float[] initialValue() {
            return new float[4];
        }
    };
    private static final ThreadLocal<Path> Eq = new ThreadLocal<Path>() {
        /* renamed from: Is */
        public Path initialValue() {
            return new Path();
        }
    };
    private static final ThreadLocal<PathMeasure> Is = new ThreadLocal<PathMeasure>() {
        /* renamed from: Is */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    };
    private static final float eV = ((float) (Math.sqrt(2.0d) / 2.0d));
    private static final ThreadLocal<Path> vDE = new ThreadLocal<Path>() {
        /* renamed from: Is */
        public Path initialValue() {
            return new Path();
        }
    };

    public static int Is(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (f * 527.0f) : 17;
        if (f2 != 0.0f) {
            i = (int) (((float) (i * 31)) * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (((float) (i * 31)) * f3);
        }
        return f4 != 0.0f ? (int) (((float) (i * 31)) * f4) : i;
    }

    public static boolean vDE(Matrix matrix) {
        float[] fArr = EM.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static boolean Is(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    public static Path Is(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF.x;
            float f2 = pointF2.x;
            float f3 = pointF2.y;
            path.cubicTo(pointF3.x + f, pointF.y + pointF3.y, f2 + pointF4.x, f3 + pointF4.y, f2, f3);
        }
        return path;
    }

    public static void Is(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static float Is(Matrix matrix) {
        float[] fArr = EM.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = eV;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return (float) Math.hypot((double) (fArr[2] - fArr[0]), (double) (fArr[3] - fArr[1]));
    }

    public static void Is(Path path, feP fep) {
        if (fep != null && !fep.rJU()) {
            Is(path, ((EM) fep.Eq()).VH() / 100.0f, ((EM) fep.EM()).VH() / 100.0f, ((EM) fep.eV()).VH() / 360.0f);
        }
    }

    public static void Is(Path path, float f, float f2, float f3) {
        eV.Is("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = Is.get();
        Path path2 = vDE.get();
        Path path3 = Eq.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            eV.vDE("applyTrimPathIfNeeded");
        } else if (length < 1.0f || ((double) Math.abs((f2 - f) - 1.0f)) < 0.01d) {
            eV.vDE("applyTrimPathIfNeeded");
        } else {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float min = Math.min(f4, f5) + f6;
            float max = Math.max(f4, f5) + f6;
            if (min >= length && max >= length) {
                min = (float) eV.Is(min, length);
                max = (float) eV.Is(max, length);
            }
            if (min < 0.0f) {
                min = (float) eV.Is(min, length);
            }
            if (max < 0.0f) {
                max = (float) eV.Is(max, length);
            }
            int i = (min > max ? 1 : (min == max ? 0 : -1));
            if (i == 0) {
                path.reset();
                eV.vDE("applyTrimPathIfNeeded");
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
            eV.vDE("applyTrimPathIfNeeded");
        }
    }

    public static float Is() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float Is(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static Bitmap Is(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return createScaledBitmap;
    }

    public static boolean Is(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    public static void Is(Canvas canvas, RectF rectF, Paint paint) {
        Is(canvas, rectF, paint, 31);
    }

    public static void Is(Canvas canvas, RectF rectF, Paint paint, int i) {
        eV.Is("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        eV.vDE("Utils#saveLayer");
    }
}
