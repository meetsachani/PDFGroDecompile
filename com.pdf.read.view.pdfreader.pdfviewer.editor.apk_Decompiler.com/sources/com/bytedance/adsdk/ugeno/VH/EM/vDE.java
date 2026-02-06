package com.bytedance.adsdk.ugeno.VH.EM;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.widget.ImageView;
import java.util.HashSet;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class vDE extends Drawable {
    private boolean Bm;
    private final RectF Da;
    private ColorStateList Dv;
    private final Bitmap EM;
    private final RectF Eq;
    private float ID;
    private final RectF Is = new RectF();
    private final RectF PLq;
    private final Paint VH;
    private final boolean[] YWK;
    private final int bTR;
    private Shader.TileMode eAq;
    private final Paint eV;
    private final Matrix nO;
    private final int rJU;
    private float sWS;
    private boolean uQ;
    private final RectF vDE = new RectF();
    private Shader.TileMode vZ;
    private ImageView.ScaleType ySz;

    /* renamed from: com.bytedance.adsdk.ugeno.VH.EM.vDE$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                android.widget.ImageView$ScaleType[] r0 = android.widget.ImageView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0028 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_INSIDE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0033 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x003e }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_END     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0049 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_START     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0054 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.VH.EM.vDE.AnonymousClass1.<clinit>():void");
        }
    }

    public vDE(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.Eq = rectF;
        this.Da = new RectF();
        this.nO = new Matrix();
        this.PLq = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.eAq = tileMode;
        this.vZ = tileMode;
        this.Bm = true;
        this.sWS = 0.0f;
        this.YWK = new boolean[]{true, true, true, true};
        this.uQ = false;
        this.ID = 0.0f;
        this.Dv = ColorStateList.valueOf(-16777216);
        this.ySz = ImageView.ScaleType.FIT_CENTER;
        this.EM = bitmap;
        int width = bitmap.getWidth();
        this.rJU = width;
        int height = bitmap.getHeight();
        this.bTR = height;
        rectF.set(0.0f, 0.0f, (float) width, (float) height);
        Paint paint = new Paint();
        this.eV = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.VH = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.Dv.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.ID);
    }

    public static vDE Is(Bitmap bitmap) {
        if (bitmap != null) {
            return new vDE(bitmap);
        }
        return null;
    }

    public static Bitmap vDE(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable unused) {
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    public void draw(Canvas canvas) {
        if (this.Bm) {
            BitmapShader bitmapShader = new BitmapShader(this.EM, this.eAq, this.vZ);
            Shader.TileMode tileMode = this.eAq;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.vZ == tileMode2) {
                bitmapShader.setLocalMatrix(this.nO);
            }
            this.eV.setShader(bitmapShader);
            this.Bm = false;
        }
        if (this.uQ) {
            if (this.ID > 0.0f) {
                canvas.drawOval(this.vDE, this.eV);
                canvas.drawOval(this.Da, this.VH);
                return;
            }
            canvas.drawOval(this.vDE, this.eV);
        } else if (Is(this.YWK)) {
            float f = this.sWS;
            if (this.ID > 0.0f) {
                canvas.drawRoundRect(this.vDE, f, f, this.eV);
                canvas.drawRoundRect(this.Da, f, f, this.VH);
                Is(canvas);
                vDE(canvas);
                return;
            }
            canvas.drawRoundRect(this.vDE, f, f, this.eV);
            Is(canvas);
        } else {
            canvas.drawRect(this.vDE, this.eV);
            if (this.ID > 0.0f) {
                canvas.drawRect(this.Da, this.VH);
            }
        }
    }

    public int getAlpha() {
        return this.eV.getAlpha();
    }

    public ColorFilter getColorFilter() {
        return this.eV.getColorFilter();
    }

    public int getIntrinsicHeight() {
        return this.bTR;
    }

    public int getIntrinsicWidth() {
        return this.rJU;
    }

    public int getOpacity() {
        return -3;
    }

    public boolean isStateful() {
        return this.Dv.isStateful();
    }

    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.Is.set(rect);
        Is();
    }

    public boolean onStateChange(int[] iArr) {
        int colorForState = this.Dv.getColorForState(iArr, 0);
        if (this.VH.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.VH.setColor(colorForState);
        return true;
    }

    public void setAlpha(int i) {
        this.eV.setAlpha(i);
        invalidateSelf();
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.eV.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setDither(boolean z) {
        this.eV.setDither(z);
        invalidateSelf();
    }

    public void setFilterBitmap(boolean z) {
        this.eV.setFilterBitmap(z);
        invalidateSelf();
    }

    public static Drawable Is(Drawable drawable) {
        if (drawable != null) {
            if ((drawable instanceof vDE) || (drawable instanceof AnimatedImageDrawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), Is(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
        }
        Bitmap vDE2 = vDE(drawable);
        return vDE2 != null ? new vDE(vDE2) : drawable;
    }

    private void vDE(Canvas canvas) {
        float f;
        if (!vDE(this.YWK) && this.sWS != 0.0f) {
            RectF rectF = this.vDE;
            float f2 = rectF.left;
            float f3 = rectF.top;
            float width = rectF.width() + f2;
            float height = this.vDE.height() + f3;
            float f4 = this.sWS;
            float f5 = this.ID / 2.0f;
            if (!this.YWK[0]) {
                Canvas canvas2 = canvas;
                canvas2.drawLine(f2 - f5, f3, f2 + f4, f3, this.VH);
                canvas2.drawLine(f2, f3 - f5, f2, f3 + f4, this.VH);
            }
            if (!this.YWK[1]) {
                Canvas canvas3 = canvas;
                float f6 = width;
                canvas3.drawLine((width - f4) - f5, f3, f6, f3, this.VH);
                canvas3.drawLine(width, f3 - f5, f6, f3 + f4, this.VH);
            }
            if (!this.YWK[2]) {
                f = f4;
                canvas.drawLine((width - f4) - f5, height, width + f5, height, this.VH);
                canvas.drawLine(width, height - f, width, height, this.VH);
            } else {
                f = f4;
            }
            if (!this.YWK[3]) {
                canvas.drawLine(f2 - f5, height, f2 + f, height, this.VH);
                canvas.drawLine(f2, height - f, f2, height, this.VH);
            }
        }
    }

    private void Is() {
        float f;
        float f2;
        float f3;
        int i = AnonymousClass1.Is[this.ySz.ordinal()];
        if (i == 1) {
            this.Da.set(this.Is);
            RectF rectF = this.Da;
            float f4 = this.ID;
            rectF.inset(f4 / 2.0f, f4 / 2.0f);
            this.nO.reset();
            this.nO.setTranslate((float) ((int) C2371HISPj7KHQ7.Wja3o2vx62(this.Da.width(), (float) this.rJU, 0.5f, 0.5f)), (float) ((int) C2371HISPj7KHQ7.Wja3o2vx62(this.Da.height(), (float) this.bTR, 0.5f, 0.5f)));
        } else if (i == 2) {
            this.Da.set(this.Is);
            RectF rectF2 = this.Da;
            float f5 = this.ID;
            rectF2.inset(f5 / 2.0f, f5 / 2.0f);
            this.nO.reset();
            float f6 = 0.0f;
            if (this.Da.height() * ((float) this.rJU) > this.Da.width() * ((float) this.bTR)) {
                f2 = this.Da.height() / ((float) this.bTR);
                f = 0.0f;
                f6 = (this.Da.width() - (((float) this.rJU) * f2)) * 0.5f;
            } else {
                f2 = this.Da.width() / ((float) this.rJU);
                f = (this.Da.height() - (((float) this.bTR) * f2)) * 0.5f;
            }
            this.nO.setScale(f2, f2);
            Matrix matrix = this.nO;
            float f7 = this.ID;
            matrix.postTranslate((f7 / 2.0f) + ((float) ((int) (f6 + 0.5f))), (f7 / 2.0f) + ((float) ((int) (f + 0.5f))));
        } else if (i == 3) {
            this.nO.reset();
            if (((float) this.rJU) > this.Is.width() || ((float) this.bTR) > this.Is.height()) {
                f3 = Math.min(this.Is.width() / ((float) this.rJU), this.Is.height() / ((float) this.bTR));
            } else {
                f3 = 1.0f;
            }
            this.nO.setScale(f3, f3);
            this.nO.postTranslate((float) ((int) (((this.Is.width() - (((float) this.rJU) * f3)) * 0.5f) + 0.5f)), (float) ((int) (((this.Is.height() - (((float) this.bTR) * f3)) * 0.5f) + 0.5f)));
            this.Da.set(this.Eq);
            this.nO.mapRect(this.Da);
            RectF rectF3 = this.Da;
            float f8 = this.ID;
            rectF3.inset(f8 / 2.0f, f8 / 2.0f);
            this.nO.setRectToRect(this.Eq, this.Da, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.Da.set(this.Eq);
            this.nO.setRectToRect(this.Eq, this.Is, Matrix.ScaleToFit.END);
            this.nO.mapRect(this.Da);
            RectF rectF4 = this.Da;
            float f9 = this.ID;
            rectF4.inset(f9 / 2.0f, f9 / 2.0f);
            this.nO.setRectToRect(this.Eq, this.Da, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.Da.set(this.Eq);
            this.nO.setRectToRect(this.Eq, this.Is, Matrix.ScaleToFit.START);
            this.nO.mapRect(this.Da);
            RectF rectF5 = this.Da;
            float f10 = this.ID;
            rectF5.inset(f10 / 2.0f, f10 / 2.0f);
            this.nO.setRectToRect(this.Eq, this.Da, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.Da.set(this.Eq);
            this.nO.setRectToRect(this.Eq, this.Is, Matrix.ScaleToFit.CENTER);
            this.nO.mapRect(this.Da);
            RectF rectF6 = this.Da;
            float f11 = this.ID;
            rectF6.inset(f11 / 2.0f, f11 / 2.0f);
            this.nO.setRectToRect(this.Eq, this.Da, Matrix.ScaleToFit.FILL);
        } else {
            this.Da.set(this.Is);
            RectF rectF7 = this.Da;
            float f12 = this.ID;
            rectF7.inset(f12 / 2.0f, f12 / 2.0f);
            this.nO.reset();
            this.nO.setRectToRect(this.Eq, this.Da, Matrix.ScaleToFit.FILL);
        }
        this.vDE.set(this.Da);
        this.Bm = true;
    }

    public vDE vDE(Shader.TileMode tileMode) {
        if (this.vZ != tileMode) {
            this.vZ = tileMode;
            this.Bm = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean vDE(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }

    private void Is(Canvas canvas) {
        if (!vDE(this.YWK) && this.sWS != 0.0f) {
            RectF rectF = this.vDE;
            float f = rectF.left;
            float f2 = rectF.top;
            float width = rectF.width() + f;
            float height = this.vDE.height() + f2;
            float f3 = this.sWS;
            if (!this.YWK[0]) {
                this.PLq.set(f, f2, f + f3, f2 + f3);
                canvas.drawRect(this.PLq, this.eV);
            }
            if (!this.YWK[1]) {
                this.PLq.set(width - f3, f2, width, f3);
                canvas.drawRect(this.PLq, this.eV);
            }
            if (!this.YWK[2]) {
                this.PLq.set(width - f3, height - f3, width, height);
                canvas.drawRect(this.PLq, this.eV);
            }
            if (!this.YWK[3]) {
                this.PLq.set(f, height - f3, f3 + f, height);
                canvas.drawRect(this.PLq, this.eV);
            }
        }
    }

    public vDE Is(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        boolean z = true;
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float floatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (Float.isInfinite(floatValue) || Float.isNaN(floatValue) || floatValue < 0.0f) {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(floatValue)));
                }
                this.sWS = floatValue;
            } else {
                this.sWS = 0.0f;
            }
            boolean[] zArr = this.YWK;
            zArr[0] = f > 0.0f;
            zArr[1] = f2 > 0.0f;
            zArr[2] = f3 > 0.0f;
            if (f4 <= 0.0f) {
                z = false;
            }
            zArr[3] = z;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public vDE Is(float f) {
        this.ID = f;
        this.VH.setStrokeWidth(f);
        return this;
    }

    public vDE Is(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.Dv = colorStateList;
        this.VH.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    public vDE Is(boolean z) {
        this.uQ = z;
        return this;
    }

    public vDE Is(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.ySz != scaleType) {
            this.ySz = scaleType;
            Is();
        }
        return this;
    }

    public vDE Is(Shader.TileMode tileMode) {
        if (this.eAq != tileMode) {
            this.eAq = tileMode;
            this.Bm = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean Is(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }
}
