package com.bytedance.adsdk.ugeno.VH.EM;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.Is.Da;
import com.bytedance.adsdk.ugeno.Is.bTR;
import com.bytedance.adsdk.ugeno.core.IAnimation;

public class Is extends ImageView implements bTR, IAnimation {
    private static final ImageView.ScaleType[] EM = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public static final Shader.TileMode Is = Shader.TileMode.CLAMP;
    static final /* synthetic */ boolean vDE = true;
    private boolean Bm = false;
    private float Da = 0.0f;
    private Shader.TileMode Dv;
    private float Eq;
    private Shader.TileMode ID;
    private Drawable PLq;
    private ColorFilter VH = null;
    private int YWK;
    private ColorStateList bTR = ColorStateList.valueOf(-16777216);
    private boolean eAq = false;
    private final float[] eV = {0.0f, 0.0f, 0.0f, 0.0f};
    private Da feP;
    private boolean nO = false;
    private Drawable rJU;
    private int sWS;
    private ImageView.ScaleType uQ;
    private boolean vZ = false;
    private EM ySz;

    /* renamed from: com.bytedance.adsdk.ugeno.VH.EM.Is$1  reason: invalid class name */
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
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_START     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0028 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_END     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0033 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x003e }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0049 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0054 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_INSIDE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.VH.EM.Is.AnonymousClass1.<clinit>():void");
        }
    }

    public Is(Context context) {
        super(context);
        Shader.TileMode tileMode = Is;
        this.ID = tileMode;
        this.Dv = tileMode;
        this.feP = new Da(this);
    }

    private void EM() {
        Drawable drawable = this.PLq;
        if (drawable != null && this.nO) {
            Drawable mutate = drawable.mutate();
            this.PLq = mutate;
            if (this.eAq) {
                mutate.setColorFilter(this.VH);
            }
        }
    }

    private void Eq() {
        Is(this.PLq, this.uQ);
    }

    private Drawable Is() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.sWS;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.sWS, e);
                this.sWS = 0;
            }
        }
        return vDE.Is(drawable);
    }

    private Drawable vDE() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.YWK;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.YWK, e);
                this.YWK = 0;
            }
        }
        return vDE.Is(drawable);
    }

    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        EM em = this.ySz;
        if (em != null) {
            em.vDE(canvas);
        }
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.bTR.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.bTR;
    }

    public float getBorderRadius() {
        return this.feP.Is();
    }

    public float getBorderWidth() {
        return this.Da;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float f = 0.0f;
        for (float max : this.eV) {
            f = Math.max(max, f);
        }
        return f;
    }

    public float getRipple() {
        return this.Eq;
    }

    public float getRubIn() {
        return this.feP.getRubIn();
    }

    public ImageView.ScaleType getScaleType() {
        return this.uQ;
    }

    public float getShine() {
        return this.feP.getShine();
    }

    public float getStretch() {
        return this.feP.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.ID;
    }

    public Shader.TileMode getTileModeY() {
        return this.Dv;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EM em = this.ySz;
        if (em != null) {
            em.bTR();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EM em = this.ySz;
        if (em != null) {
            em.Da();
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        EM em = this.ySz;
        if (em != null) {
            em.Is(canvas, (IAnimation) this);
            this.ySz.Is(canvas);
        }
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EM em = this.ySz;
        if (em != null) {
            em.Is(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    public void onMeasure(int i, int i2) {
        EM em = this.ySz;
        if (em != null) {
            int[] Is2 = em.Is(i, i2);
            super.onMeasure(Is2[0], Is2[1]);
            return;
        }
        super.onMeasure(i, i2);
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        EM em = this.ySz;
        if (em != null) {
            em.vDE(i, i2, i3, i3);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.rJU = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.rJU = drawable;
        Is(true);
        super.setBackgroundDrawable(this.rJU);
    }

    public void setBackgroundResource(int i) {
        if (this.YWK != i) {
            this.YWK = i;
            Drawable vDE2 = vDE();
            this.rJU = vDE2;
            setBackgroundDrawable(vDE2);
        }
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderRadius(float f) {
        Da da = this.feP;
        if (da != null) {
            da.Is(f);
        }
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    public void setColorFilter(ColorFilter colorFilter) {
        if (this.VH != colorFilter) {
            this.VH = colorFilter;
            this.eAq = true;
            this.nO = true;
            EM();
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        Is(f, f, f, f);
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        Is(dimension, dimension, dimension, dimension);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.sWS = 0;
        this.PLq = vDE.Is(bitmap);
        Eq();
        super.setImageDrawable(this.PLq);
    }

    public void setImageDrawable(Drawable drawable) {
        this.sWS = 0;
        this.PLq = vDE.Is(drawable);
        Eq();
        super.setImageDrawable(drawable);
    }

    public void setImageResource(int i) {
        if (this.sWS != i) {
            this.sWS = i;
            this.PLq = Is();
            Eq();
            super.setImageDrawable(this.PLq);
        }
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z) {
        this.vZ = z;
        Eq();
        Is(false);
        invalidate();
    }

    public void setRipple(float f) {
        this.Eq = f;
        Da da = this.feP;
        if (da != null) {
            da.vDE(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        Da da = this.feP;
        if (da != null) {
            da.eV(f);
        }
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!vDE && scaleType == null) {
            throw new AssertionError();
        } else if (this.uQ != scaleType) {
            this.uQ = scaleType;
            int i = AnonymousClass1.Is[scaleType.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                super.setScaleType(scaleType);
            } else {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            Eq();
            Is(false);
            invalidate();
        }
    }

    public void setShine(float f) {
        Da da = this.feP;
        if (da != null) {
            da.Eq(f);
        }
    }

    public void setStretch(float f) {
        Da da = this.feP;
        if (da != null) {
            da.EM(f);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.ID != tileMode) {
            this.ID = tileMode;
            Eq();
            Is(false);
            invalidate();
        }
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.Dv != tileMode) {
            this.Dv = tileMode;
            Eq();
            Is(false);
            invalidate();
        }
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (!this.bTR.equals(colorStateList)) {
            if (colorStateList == null) {
                colorStateList = ColorStateList.valueOf(-16777216);
            }
            this.bTR = colorStateList;
            Eq();
            Is(false);
            if (this.Da > 0.0f) {
                invalidate();
            }
        }
    }

    public void setBorderWidth(float f) {
        if (this.Da != f) {
            this.Da = f;
            Eq();
            Is(false);
            invalidate();
        }
    }

    private void Is(boolean z) {
        if (this.Bm) {
            if (z) {
                this.rJU = vDE.Is(this.rJU);
            }
            Is(this.rJU, ImageView.ScaleType.FIT_XY);
        }
    }

    private void Is(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable != null) {
            if (drawable instanceof vDE) {
                vDE vde = (vDE) drawable;
                vde.Is(scaleType).Is(this.Da).Is(this.bTR).Is(this.vZ).Is(this.ID).vDE(this.Dv);
                float[] fArr = this.eV;
                if (fArr != null) {
                    vde.Is(fArr[0], fArr[1], fArr[2], fArr[3]);
                }
                EM();
            } else if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    Is(layerDrawable.getDrawable(i), scaleType);
                }
            }
        }
    }

    public void Is(float f, float f2, float f3, float f4) {
        float[] fArr = this.eV;
        if (fArr[0] != f || fArr[1] != f2 || fArr[2] != f4 || fArr[3] != f3) {
            fArr[0] = f;
            fArr[1] = f2;
            fArr[3] = f3;
            fArr[2] = f4;
            Eq();
            Is(false);
            invalidate();
        }
    }

    public void Is(EM em) {
        this.ySz = em;
    }
}
