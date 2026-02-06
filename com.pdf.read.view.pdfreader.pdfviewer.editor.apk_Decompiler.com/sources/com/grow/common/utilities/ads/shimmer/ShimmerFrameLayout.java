package com.grow.common.utilities.ads.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import oOOO0O0O.o0o0O.C6213OooO0oO;
import oOOO0O0O.o0o0OOO.C6282HISPj7KHQ7;
import oOOO0O0O.o0o0OOO.C6283Wja3o2vx62;
import oOOO0O0O.o0o0OOO.C6284eyd3OXAZgV;

public class ShimmerFrameLayout extends FrameLayout {
    private final Paint mContentPaint = new Paint();
    private final C6284eyd3OXAZgV mShimmerDrawable = new C6284eyd3OXAZgV();
    private boolean mShowShimmer = true;
    private boolean mStoppedShimmerBecauseVisibility = false;

    public ShimmerFrameLayout(Context context) {
        super(context);
        Wja3o2vx62(context, (AttributeSet) null);
    }

    public final void DxDJysLV5r() {
        this.mStoppedShimmerBecauseVisibility = false;
        this.mShimmerDrawable.cWbN6pumKk();
    }

    public final void HISPj7KHQ7() {
        DxDJysLV5r();
        this.mShowShimmer = false;
        invalidate();
    }

    public final void Wja3o2vx62(Context context, AttributeSet attributeSet) {
        C6282HISPj7KHQ7 hISPj7KHQ7;
        setWillNotDraw(false);
        this.mShimmerDrawable.setCallback(this);
        if (attributeSet == null) {
            C6283Wja3o2vx62 SJowARcXwM = new C6282HISPj7KHQ7(0).SJowARcXwM();
            this.mShimmerDrawable.DxDJysLV5r(SJowARcXwM);
            if (SJowARcXwM == null || !SJowARcXwM.OooO0o0) {
                setLayerType(0, (Paint) null);
            } else {
                setLayerType(2, this.mContentPaint);
            }
        } else {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6213OooO0oO.HISPj7KHQ7, 0, 0);
            try {
                if (!obtainStyledAttributes.hasValue(4) || !obtainStyledAttributes.getBoolean(4, false)) {
                    hISPj7KHQ7 = new C6282HISPj7KHQ7(0);
                } else {
                    hISPj7KHQ7 = new C6282HISPj7KHQ7(1);
                    ((C6283Wja3o2vx62) hISPj7KHQ7.o0000OO).OooO0oO = false;
                }
                C6283Wja3o2vx62 SJowARcXwM2 = hISPj7KHQ7.OooO0O0(obtainStyledAttributes).SJowARcXwM();
                this.mShimmerDrawable.DxDJysLV5r(SJowARcXwM2);
                if (SJowARcXwM2 == null || !SJowARcXwM2.OooO0o0) {
                    setLayerType(0, (Paint) null);
                } else {
                    setLayerType(2, this.mContentPaint);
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

    public final void eyd3OXAZgV() {
        if (isAttachedToWindow()) {
            this.mShimmerDrawable.R7N8DF4OVS();
        }
    }

    @Nullable
    public C6283Wja3o2vx62 getShimmer() {
        return this.mShimmerDrawable.HISPj7KHQ7();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mShimmerDrawable.eyd3OXAZgV();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        DxDJysLV5r();
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mShimmerDrawable.setBounds(0, 0, getWidth(), getHeight());
    }

    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        C6284eyd3OXAZgV eyd3oxazgv = this.mShimmerDrawable;
        if (eyd3oxazgv != null) {
            if (i != 0) {
                if (eyd3oxazgv.Wja3o2vx62()) {
                    DxDJysLV5r();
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

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Wja3o2vx62(context, attributeSet);
    }
}
