package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;
import oOOO0O0O.oO0OOoO0.C7881HISPj7KHQ7;
import oOOO0O0O.oO0OOoO0.C7882Wja3o2vx62;
import oOOO0O0O.oO0OOoO0.C7883eyd3OXAZgV;

public class ShimmerFrameLayout extends FrameLayout {
    private final Paint mContentPaint;
    private final C7883eyd3OXAZgV mShimmerDrawable;
    private boolean mShowShimmer = true;
    private boolean mStoppedShimmerBecauseVisibility = false;

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C7881HISPj7KHQ7 hISPj7KHQ7;
        Paint paint = new Paint();
        this.mContentPaint = paint;
        C7883eyd3OXAZgV eyd3oxazgv = new C7883eyd3OXAZgV();
        this.mShimmerDrawable = eyd3oxazgv;
        setWillNotDraw(false);
        eyd3oxazgv.setCallback(this);
        if (attributeSet == null) {
            C7882Wja3o2vx62 OyIbF7L6XB = new C7881HISPj7KHQ7(0).OyIbF7L6XB();
            eyd3oxazgv.DxDJysLV5r(OyIbF7L6XB);
            if (OyIbF7L6XB == null || !OyIbF7L6XB.OooO0o0) {
                setLayerType(0, (Paint) null);
            } else {
                setLayerType(2, paint);
            }
        } else {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.OooO0OO, 0, 0);
            try {
                if (!obtainStyledAttributes.hasValue(4) || !obtainStyledAttributes.getBoolean(4, false)) {
                    hISPj7KHQ7 = new C7881HISPj7KHQ7(0);
                } else {
                    hISPj7KHQ7 = new C7881HISPj7KHQ7(1);
                    ((C7882Wja3o2vx62) hISPj7KHQ7.o0000OO).OooO0oO = false;
                }
                C7882Wja3o2vx62 OyIbF7L6XB2 = hISPj7KHQ7.OooO0OO(obtainStyledAttributes).OyIbF7L6XB();
                eyd3oxazgv.DxDJysLV5r(OyIbF7L6XB2);
                if (OyIbF7L6XB2 == null || !OyIbF7L6XB2.OooO0o0) {
                    setLayerType(0, (Paint) null);
                } else {
                    setLayerType(2, paint);
                }
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.mShowShimmer) {
            this.mShimmerDrawable.draw(canvas);
        }
    }

    @Nullable
    public C7882Wja3o2vx62 getShimmer() {
        return this.mShimmerDrawable.HISPj7KHQ7();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mShimmerDrawable.eyd3OXAZgV();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mStoppedShimmerBecauseVisibility = false;
        this.mShimmerDrawable.R7N8DF4OVS();
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mShimmerDrawable.setBounds(0, 0, getWidth(), getHeight());
    }

    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        C7883eyd3OXAZgV eyd3oxazgv = this.mShimmerDrawable;
        if (eyd3oxazgv != null) {
            if (i != 0) {
                if (eyd3oxazgv.Wja3o2vx62()) {
                    this.mStoppedShimmerBecauseVisibility = false;
                    this.mShimmerDrawable.R7N8DF4OVS();
                    this.mStoppedShimmerBecauseVisibility = true;
                }
            } else if (this.mStoppedShimmerBecauseVisibility) {
                eyd3oxazgv.eyd3OXAZgV();
                this.mStoppedShimmerBecauseVisibility = false;
            }
        }
    }

    public void setStaticAnimationProgress(float f) {
        this.mShimmerDrawable.BsUTWEAMAI(f);
    }

    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mShimmerDrawable;
    }
}
