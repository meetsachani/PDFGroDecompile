package oOOO0O0O.oO0o;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import it.sephiroth.android.library.imagezoom.ImageViewTouchBase$DisplayType;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;

public abstract class OyIbF7L6XB extends ImageView {
    public static final /* synthetic */ int o000O00O = 0;
    private Animator mCurrentAnimation;
    private cWbN6pumKk mDrawableChangeListener;
    private SJowARcXwM mOnLayoutChangeListener;
    public final int o000;
    public Matrix o0000OO = new Matrix();
    public final Matrix o0000OO0 = new Matrix();
    public Matrix o0000OOO;
    public C4815DxDJysLV5r o0000OOo = null;
    public float o0000Oo = -1.0f;
    public boolean o0000Oo0 = false;
    public float o0000OoO = -1.0f;
    public final float[] o0000o = new float[9];
    public boolean o0000o0;
    public boolean o0000o0O;
    public final Matrix o0000o0o = new Matrix();
    public ImageViewTouchBase$DisplayType o0000oO0 = ImageViewTouchBase$DisplayType.FIT_IF_BIGGER;
    public boolean o0000oOO;
    public boolean o0000oOo;
    public final int o0000oo0;
    public final int o0000ooO;
    public final RectF o000O00 = new RectF();
    public final PointF o000O000 = new PointF();
    public final PointF o000O0O = new PointF();
    public final RectF o000O0o = new RectF();
    public final RectF o000Oo0 = new RectF();
    public final RectF o000OoO = new RectF();
    public final RectF o000Ooo = new RectF();

    public OyIbF7L6XB(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ImageViewTouch imageViewTouch = (ImageViewTouch) this;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        imageViewTouch.o0000ooO = viewConfiguration.getScaledMinimumFlingVelocity();
        imageViewTouch.o000 = viewConfiguration.getScaledMaximumFlingVelocity();
        imageViewTouch.o0000oo0 = imageViewTouch.getResources().getInteger(17694720);
        imageViewTouch.setScaleType(ImageView.ScaleType.MATRIX);
        ViewConfiguration.get(imageViewTouch.getContext()).getScaledTouchSlop();
        imageViewTouch.o000OO0O = imageViewTouch.getGestureListener();
        imageViewTouch.o000O0O0 = imageViewTouch.getScaleListener();
        imageViewTouch.o000O0 = new ScaleGestureDetector(imageViewTouch.getContext(), imageViewTouch.o000O0O0);
        imageViewTouch.o000O0Oo = new GestureDetector(imageViewTouch.getContext(), imageViewTouch.o000OO0O, (Handler) null, true);
        imageViewTouch.setQuickScaleEnabled(false);
    }

    public abstract void BsUTWEAMAI();

    public final float DxDJysLV5r(Matrix matrix, int i) {
        float[] fArr = this.o0000o;
        matrix.getValues(fArr);
        return fArr[i];
    }

    public final void HISPj7KHQ7() {
        if (getDrawable() != null) {
            RectF Wja3o2vx62 = Wja3o2vx62(this.o0000OO);
            float f = Wja3o2vx62.left;
            if (f != 0.0f || Wja3o2vx62.top != 0.0f) {
                cWbN6pumKk(f, Wja3o2vx62.top);
            }
        }
    }

    public final void OooO00o() {
        Animator animator = this.mCurrentAnimation;
        if (animator != null) {
            animator.cancel();
            this.mCurrentAnimation = null;
        }
    }

    public final void OooO0O0(float f) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        if (f < getMinScale()) {
            f = getMinScale();
        }
        PointF center = getCenter();
        OooO0OO(f, center.x, center.y);
    }

    public final void OooO0OO(float f, float f2, float f3) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float scale = f / getScale();
        this.o0000OO.postScale(scale, scale, f2, f3);
        setImageMatrix(getImageViewMatrix());
        getScale();
        HISPj7KHQ7();
    }

    public final void OooO0Oo(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float scale = getScale();
        Matrix matrix = new Matrix(this.o0000OO);
        matrix.postScale(f, f, f2, f3);
        RectF Wja3o2vx62 = Wja3o2vx62(matrix);
        float f4 = (Wja3o2vx62.left * f) + f2;
        float f5 = (Wja3o2vx62.top * f) + f3;
        OooO00o();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{scale, f});
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        ofFloat.addUpdateListener(new C8071R7N8DF4OVS(this, f4, f5));
        ofFloat.start();
    }

    public final void OyIbF7L6XB(Drawable drawable) {
        if (getWidth() <= 0) {
            this.o0000OOo = new C4815DxDJysLV5r(8, this, drawable);
            return;
        }
        this.o0000OO0.reset();
        super.setImageDrawable(drawable);
        this.o0000OoO = -1.0f;
        this.o0000Oo = -1.0f;
        this.o0000o0O = false;
        this.o0000o0 = false;
        this.o0000oOo = true;
        RectF rectF = this.o000OoO;
        if (drawable != null) {
            rectF.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
        } else {
            rectF.setEmpty();
        }
        requestLayout();
    }

    public final void R7N8DF4OVS(double d, double d2) {
        getBitmapRect();
        PointF pointF = this.o000O0O;
        pointF.set((float) d, (float) d2);
        float f = pointF.x;
        if (f != 0.0f || pointF.y != 0.0f) {
            cWbN6pumKk(f, pointF.y);
            HISPj7KHQ7();
        }
    }

    public final void SJowARcXwM(float f, float f2, long j) {
        ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, f}).setDuration(j);
        ValueAnimator duration2 = ValueAnimator.ofFloat(new float[]{0.0f, f2}).setDuration(j);
        OooO00o();
        AnimatorSet animatorSet = new AnimatorSet();
        this.mCurrentAnimation = animatorSet;
        animatorSet.playTogether(new Animator[]{duration, duration2});
        this.mCurrentAnimation.setDuration(j);
        this.mCurrentAnimation.setInterpolator(new DecelerateInterpolator());
        this.mCurrentAnimation.start();
        ImageViewTouch imageViewTouch = (ImageViewTouch) this;
        duration2.addUpdateListener(new C8069DxDJysLV5r(imageViewTouch, duration, duration2));
        this.mCurrentAnimation.addListener(new C8068BsUTWEAMAI(imageViewTouch));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.RectF Wja3o2vx62(android.graphics.Matrix r9) {
        /*
            r8 = this;
            android.graphics.drawable.Drawable r0 = r8.getDrawable()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            android.graphics.RectF r9 = new android.graphics.RectF
            r9.<init>(r1, r1, r1, r1)
            return r9
        L_0x000d:
            android.graphics.RectF r0 = r8.o000Ooo
            r0.set(r1, r1, r1, r1)
            android.graphics.Matrix r2 = r8.o0000o0o
            android.graphics.Matrix r3 = r8.o0000OO0
            r2.set(r3)
            r2.postConcat(r9)
            android.graphics.RectF r9 = r8.o000O0o
            android.graphics.RectF r3 = r8.o000OoO
            r2.mapRect(r9, r3)
            float r2 = r9.height()
            float r3 = r9.width()
            android.graphics.RectF r4 = r8.o000Oo0
            float r5 = r4.height()
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r6 = 1073741824(0x40000000, float:2.0)
            if (r5 >= 0) goto L_0x0044
            float r5 = r4.height()
            float r5 = r5 - r2
            float r5 = r5 / r6
            float r2 = r9.top
            float r7 = r4.top
            float r2 = r2 - r7
        L_0x0042:
            float r5 = r5 - r2
            goto L_0x0059
        L_0x0044:
            float r2 = r9.top
            float r5 = r4.top
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 <= 0) goto L_0x004f
            float r2 = r2 - r5
            float r5 = -r2
            goto L_0x0059
        L_0x004f:
            float r2 = r9.bottom
            float r5 = r4.bottom
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x0058
            goto L_0x0042
        L_0x0058:
            r5 = r1
        L_0x0059:
            float r2 = r4.width()
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x006e
            float r2 = r4.width()
            float r2 = r2 - r3
            float r2 = r2 / r6
            float r9 = r9.left
            float r3 = r4.left
            float r9 = r9 - r3
        L_0x006c:
            float r2 = r2 - r9
            goto L_0x0083
        L_0x006e:
            float r2 = r9.left
            float r3 = r4.left
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 <= 0) goto L_0x0079
            float r2 = r2 - r3
            float r2 = -r2
            goto L_0x0083
        L_0x0079:
            float r9 = r9.right
            float r2 = r4.right
            int r3 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r3 >= 0) goto L_0x0082
            goto L_0x006c
        L_0x0082:
            r2 = r1
        L_0x0083:
            r0.set(r2, r5, r1, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0o.OyIbF7L6XB.Wja3o2vx62(android.graphics.Matrix):android.graphics.RectF");
    }

    public final void cWbN6pumKk(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.o0000OO.postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public final float eyd3OXAZgV(ImageViewTouchBase$DisplayType imageViewTouchBase$DisplayType) {
        if (imageViewTouchBase$DisplayType == ImageViewTouchBase$DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        ImageViewTouchBase$DisplayType imageViewTouchBase$DisplayType2 = ImageViewTouchBase$DisplayType.FIT_IF_BIGGER;
        Matrix matrix = this.o0000OO0;
        if (imageViewTouchBase$DisplayType == imageViewTouchBase$DisplayType2) {
            return Math.min(1.0f, 1.0f / DxDJysLV5r(matrix, 0));
        }
        ImageViewTouchBase$DisplayType imageViewTouchBase$DisplayType3 = ImageViewTouchBase$DisplayType.FIT_HEIGHT;
        RectF rectF = this.o000OoO;
        if (imageViewTouchBase$DisplayType == imageViewTouchBase$DisplayType3) {
            return ((float) getHeight()) / (rectF.height() * DxDJysLV5r(matrix, 4));
        } else if (imageViewTouchBase$DisplayType != ImageViewTouchBase$DisplayType.FIT_WIDTH) {
            return 1.0f / DxDJysLV5r(matrix, 0);
        } else {
            return ((float) getWidth()) / (rectF.width() * DxDJysLV5r(matrix, 0));
        }
    }

    public float getBaseScale() {
        return DxDJysLV5r(this.o0000OO0, 0);
    }

    public boolean getBitmapChanged() {
        return this.o0000oOo;
    }

    public RectF getBitmapRect() {
        Matrix matrix = this.o0000OO;
        Matrix matrix2 = this.o0000o0o;
        matrix2.set(this.o0000OO0);
        matrix2.postConcat(matrix);
        RectF rectF = this.o000O0o;
        matrix2.mapRect(rectF, this.o000OoO);
        return rectF;
    }

    public PointF getCenter() {
        return this.o000O000;
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.o0000OO);
    }

    public ImageViewTouchBase$DisplayType getDisplayType() {
        return this.o0000oO0;
    }

    public Matrix getImageViewMatrix() {
        Matrix matrix = this.o0000OO;
        Matrix matrix2 = this.o0000o0o;
        matrix2.set(this.o0000OO0);
        matrix2.postConcat(matrix);
        return matrix2;
    }

    public float getMaxScale() {
        float f;
        if (this.o0000Oo == -1.0f) {
            if (getDrawable() == null) {
                f = 1.0f;
            } else {
                RectF rectF = this.o000OoO;
                float width = rectF.width();
                RectF rectF2 = this.o000Oo0;
                f = Math.max(width / rectF2.width(), rectF.height() / rectF2.height()) * 4.0f;
            }
            this.o0000Oo = f;
        }
        return this.o0000Oo;
    }

    public float getMinScale() {
        if (this.o0000OoO == -1.0f) {
            float f = 1.0f;
            if (getDrawable() != null) {
                f = Math.min(1.0f, 1.0f / DxDJysLV5r(this.o0000OO0, 0));
            }
            this.o0000OoO = f;
        }
        return this.o0000OoO;
    }

    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return DxDJysLV5r(this.o0000OO, 0);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.o0000Oo0) {
            this.o0000Oo0 = Math.abs(getScale() - getMinScale()) > 0.1f;
        }
    }

    public final void onDraw(Canvas canvas) {
        if (getScaleType() == ImageView.ScaleType.FIT_XY) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float eyd3OXAZgV;
        RectF rectF = this.o000Oo0;
        if (z) {
            RectF rectF2 = this.o000O00;
            rectF2.set(rectF);
            rectF.set((float) i, (float) i2, (float) i3, (float) i4);
            PointF pointF = this.o000O000;
            pointF.x = rectF.centerX();
            pointF.y = rectF.centerY();
            f2 = rectF.width() - rectF2.width();
            f = rectF.height() - rectF2.height();
        } else {
            int i5 = i;
            int i6 = i2;
            int i7 = i3;
            int i8 = i4;
            f2 = 0.0f;
            f = 0.0f;
        }
        super.onLayout(z, i, i2, i3, i4);
        C4815DxDJysLV5r dxDJysLV5r = this.o0000OOo;
        if (dxDJysLV5r != null) {
            this.o0000OOo = null;
            dxDJysLV5r.run();
        }
        if (getDrawable() == null) {
            boolean z2 = this.o0000oOo;
            if (z || z2 || this.o0000oOO) {
                BsUTWEAMAI();
            }
            if (this.o0000oOo) {
                this.o0000oOo = false;
            }
            if (this.o0000oOO) {
                this.o0000oOO = false;
            }
        } else if (z || this.o0000oOO || this.o0000oOo) {
            boolean z3 = this.o0000oOo;
            Matrix matrix = this.o0000OO0;
            if (z3) {
                this.o0000Oo0 = false;
                matrix.reset();
                if (!this.o0000o0O) {
                    this.o0000OoO = -1.0f;
                }
                if (!this.o0000o0) {
                    this.o0000Oo = -1.0f;
                }
            }
            eyd3OXAZgV(getDisplayType());
            float DxDJysLV5r = DxDJysLV5r(matrix, 0);
            float scale = getScale();
            float min = Math.min(1.0f, 1.0f / DxDJysLV5r);
            RectF rectF3 = this.o000OoO;
            float width = rectF3.width();
            float height = rectF3.height();
            matrix.reset();
            float min2 = Math.min(rectF.width() / width, rectF.height() / height);
            matrix.postScale(min2, min2);
            matrix.postTranslate(rectF.left, rectF.top);
            matrix.postTranslate((rectF.width() - (width * min2)) / 2.0f, (rectF.height() - (height * min2)) / 2.0f);
            float[] fArr = this.o0000o;
            matrix.getValues(fArr);
            float f4 = fArr[0];
            matrix.getValues(fArr);
            float f5 = fArr[4];
            matrix.getValues(fArr);
            float f6 = fArr[2];
            matrix.getValues(fArr);
            Log.d("ImageViewTouchBase", "matrix: { x: " + f6 + ", y: " + fArr[5] + ", scalex: " + f4 + ", scaley: " + f5 + " }");
            matrix.getValues(fArr);
            float f7 = fArr[0];
            if (this.o0000oOo || this.o0000oOO) {
                Matrix matrix2 = this.o0000OOO;
                if (matrix2 != null) {
                    this.o0000OO.set(matrix2);
                    this.o0000OOO = null;
                    eyd3OXAZgV = getScale();
                } else {
                    this.o0000OO.reset();
                    eyd3OXAZgV = eyd3OXAZgV(getDisplayType());
                }
                f3 = eyd3OXAZgV;
                setImageMatrix(getImageViewMatrix());
                if (f3 != getScale()) {
                    OooO0O0(f3);
                }
            } else if (z) {
                if (!this.o0000o0O) {
                    this.o0000OoO = -1.0f;
                }
                if (!this.o0000o0) {
                    this.o0000Oo = -1.0f;
                }
                setImageMatrix(getImageViewMatrix());
                cWbN6pumKk(-f2, -f);
                if (!this.o0000Oo0) {
                    float eyd3OXAZgV2 = eyd3OXAZgV(getDisplayType());
                    OooO0O0(eyd3OXAZgV2);
                    f3 = eyd3OXAZgV2;
                } else {
                    f3 = Math.abs(scale - min) > 0.1f ? (DxDJysLV5r / f7) * scale : 1.0f;
                    OooO0O0(f3);
                }
            } else {
                f3 = 1.0f;
            }
            if (f3 > getMaxScale() || f3 < getMinScale()) {
                OooO0O0(f3);
            }
            HISPj7KHQ7();
            boolean z4 = this.o0000oOo;
            if (z || z4 || this.o0000oOO) {
                BsUTWEAMAI();
            }
            if (this.o0000oOO) {
                this.o0000oOO = false;
            }
            if (this.o0000oOo) {
                this.o0000oOo = false;
            }
        }
    }

    public void setDisplayType(ImageViewTouchBase$DisplayType imageViewTouchBase$DisplayType) {
        if (imageViewTouchBase$DisplayType != this.o0000oO0) {
            this.o0000Oo0 = false;
            this.o0000oO0 = imageViewTouchBase$DisplayType;
            this.o0000oOO = true;
            requestLayout();
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oO000.HISPj7KHQ7, android.graphics.drawable.Drawable] */
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            ? drawable = new Drawable();
            drawable.HISPj7KHQ7 = bitmap;
            drawable.eyd3OXAZgV = bitmap.getWidth();
            drawable.DxDJysLV5r = bitmap.getHeight();
            Paint paint = new Paint();
            drawable.Wja3o2vx62 = paint;
            paint.setDither(true);
            paint.setFilterBitmap(true);
            OyIbF7L6XB(drawable);
            return;
        }
        OyIbF7L6XB((Drawable) null);
    }

    public void setImageDrawable(Drawable drawable) {
        OyIbF7L6XB(drawable);
    }

    public void setImageMatrix(Matrix matrix) {
        Matrix imageMatrix = getImageMatrix();
        if ((matrix != null || imageMatrix.isIdentity()) && matrix != null) {
            imageMatrix.equals(matrix);
        }
        super.setImageMatrix(matrix);
    }

    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    public void setMaxScale(float f) {
        this.o0000Oo = f;
    }

    public void setMinScale(float f) {
        this.o0000OoO = f;
    }

    public void setOnDrawableChangedListener(cWbN6pumKk cwbn6pumkk) {
    }

    public void setOnLayoutChangeListener(SJowARcXwM sJowARcXwM) {
    }
}
