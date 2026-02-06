package com.google.android.material.timepicker;

import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0Ooo0.C5301Wja3o2vx62;
import oOOO0O0O.o0Ooo0.C5302eyd3OXAZgV;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

class ClockHandView extends View {
    private static final int DEFAULT_ANIMATION_DURATION = 200;
    public static final /* synthetic */ int o0000OO0 = 0;
    private boolean animatingOnTouchUp;
    private final int animationDuration;
    private final TimeInterpolator animationInterpolator;
    private final float centerDotRadius;
    private boolean changedDuringTouch;
    private int circleRadius;
    private int currentLevel;
    private double degRad;
    private float downX;
    private float downY;
    private boolean isInTapRegion;
    private boolean isMultiLevel;
    private final List<C5302eyd3OXAZgV> listeners = new ArrayList();
    private C5301Wja3o2vx62 onActionUpListener;
    private float originalDeg;
    private final Paint paint;
    private final ValueAnimator rotationAnimator = new ValueAnimator();
    private final int scaledTouchSlop;
    private final RectF selectorBox;
    private final int selectorRadius;
    private final int selectorStrokeWidth;

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        Paint paint2 = new Paint();
        this.paint = paint2;
        this.selectorBox = new RectF();
        this.currentLevel = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.SJowARcXwM, R.attr.materialClockStyle, 2132018524);
        this.animationDuration = C5654OooO0O0.eyd3OXAZgV(context, R.attr.motionDurationLong2, 200);
        this.animationInterpolator = C5654OooO0O0.DxDJysLV5r(context, R.attr.motionEasingEmphasizedInterpolator, C5010HISPj7KHQ7.Wja3o2vx62);
        this.circleRadius = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.selectorRadius = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.selectorStrokeWidth = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.centerDotRadius = (float) resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint2.setAntiAlias(true);
        paint2.setColor(color);
        R7N8DF4OVS(0.0f, false);
        this.scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        int i = C1550OoooOo0.HISPj7KHQ7;
        setImportantForAccessibility(2);
        obtainStyledAttributes.recycle();
    }

    public final void BsUTWEAMAI(int i) {
        this.circleRadius = i;
        invalidate();
    }

    public final int DxDJysLV5r() {
        return this.selectorRadius;
    }

    public final void HISPj7KHQ7(C5302eyd3OXAZgV eyd3oxazgv) {
        this.listeners.add(eyd3oxazgv);
    }

    public final void R7N8DF4OVS(float f, boolean z) {
        ValueAnimator valueAnimator = this.rotationAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            cWbN6pumKk(f, false);
            return;
        }
        float f2 = this.originalDeg;
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (f2 < 180.0f && f > 180.0f) {
                f2 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f2), Float.valueOf(f));
        this.rotationAnimator.setFloatValues(new float[]{((Float) pair.first).floatValue(), ((Float) pair.second).floatValue()});
        this.rotationAnimator.setDuration((long) this.animationDuration);
        this.rotationAnimator.setInterpolator(this.animationInterpolator);
        this.rotationAnimator.addUpdateListener(new DxDJysLV5r(this));
        this.rotationAnimator.addListener(new AnimatorListenerAdapter());
        this.rotationAnimator.start();
    }

    public final void SJowARcXwM(boolean z) {
        if (this.isMultiLevel && !z) {
            this.currentLevel = 1;
        }
        this.isMultiLevel = z;
        invalidate();
    }

    public final RectF Wja3o2vx62() {
        return this.selectorBox;
    }

    public final void cWbN6pumKk(float f, boolean z) {
        float f2 = f % 360.0f;
        this.originalDeg = f2;
        this.degRad = Math.toRadians((double) (f2 - 90.0f));
        float eyd3OXAZgV = (float) eyd3OXAZgV(this.currentLevel);
        float cos = (((float) Math.cos(this.degRad)) * eyd3OXAZgV) + ((float) (getWidth() / 2));
        float sin = (eyd3OXAZgV * ((float) Math.sin(this.degRad))) + ((float) (getHeight() / 2));
        RectF rectF = this.selectorBox;
        float f3 = (float) this.selectorRadius;
        rectF.set(cos - f3, sin - f3, cos + f3, sin + f3);
        Iterator<C5302eyd3OXAZgV> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            ((ClockFaceView) it2.next()).OooOOO0(f2);
        }
        invalidate();
    }

    public final int eyd3OXAZgV(int i) {
        return i == 2 ? Math.round(((float) this.circleRadius) * 0.66f) : this.circleRadius;
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int eyd3OXAZgV = eyd3OXAZgV(this.currentLevel);
        float f = (float) width;
        float f2 = (float) eyd3OXAZgV;
        float f3 = (float) height;
        this.paint.setStrokeWidth(0.0f);
        canvas.drawCircle((((float) Math.cos(this.degRad)) * f2) + f, (f2 * ((float) Math.sin(this.degRad))) + f3, (float) this.selectorRadius, this.paint);
        double sin = Math.sin(this.degRad);
        double cos = Math.cos(this.degRad);
        double d = (double) ((float) (eyd3OXAZgV - this.selectorRadius));
        float f4 = (float) (width + ((int) (cos * d)));
        float f5 = (float) (height + ((int) (d * sin)));
        this.paint.setStrokeWidth((float) this.selectorStrokeWidth);
        canvas.drawLine(f, f3, f4, f5, this.paint);
        canvas.drawCircle(f, f3, this.centerDotRadius, this.paint);
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.rotationAnimator.isRunning()) {
            R7N8DF4OVS(this.originalDeg, false);
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z4 = false;
        if (actionMasked == 0) {
            this.downX = x;
            this.downY = y;
            this.isInTapRegion = true;
            this.changedDuringTouch = false;
            z = true;
            z3 = false;
            z2 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i = (int) (x - this.downX);
            int i2 = (int) (y - this.downY);
            this.isInTapRegion = (i2 * i2) + (i * i) > this.scaledTouchSlop;
            z2 = this.changedDuringTouch;
            z3 = actionMasked == 1;
            if (this.isMultiLevel) {
                this.currentLevel = ((float) Math.hypot((double) (x - ((float) (getWidth() / 2))), (double) (y - ((float) (getHeight() / 2))))) <= ((float) eyd3OXAZgV(2)) + C8252OooO0OO.OooO0oo(12, getContext()) ? 2 : 1;
            }
            z = false;
        } else {
            z3 = false;
            z2 = false;
            z = false;
        }
        boolean z5 = this.changedDuringTouch;
        int degrees = (int) Math.toDegrees(Math.atan2((double) (y - ((float) (getHeight() / 2))), (double) (x - ((float) (getWidth() / 2)))));
        int i3 = degrees + 90;
        if (i3 < 0) {
            i3 = degrees + 450;
        }
        float f = (float) i3;
        boolean z6 = this.originalDeg != f;
        if (!z || !z6) {
            if (z6 || z2) {
                if (z3 && this.animatingOnTouchUp) {
                    z4 = true;
                }
                R7N8DF4OVS(f, z4);
            }
            this.changedDuringTouch = z5 | z4;
            return true;
        }
        z4 = true;
        this.changedDuringTouch = z5 | z4;
        return true;
    }
}
