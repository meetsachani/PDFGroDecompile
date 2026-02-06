package com.fuzzproductions.ratingbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0OOOo00.C4052DxDJysLV5r;
import oOOO0O0O.o0OOOo00.C4053HISPj7KHQ7;
import oOOO0O0O.o0OOOo00.C4054Wja3o2vx62;
import oOOO0O0O.o0OOOo00.C4055eyd3OXAZgV;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.oO000.OyIbF7L6XB;

public class RatingBar extends View {
    private static final String TAG = "RatingBar";
    private Drawable baseDrawable;
    private int emptyDrawable;
    private int filledDrawable;
    /* access modifiers changed from: private */
    public boolean isIndicator = false;
    /* access modifiers changed from: private */
    public int mMargin;
    /* access modifiers changed from: private */
    public int mMaxCount = 5;
    private int mMinSelectionAllowed = 0;
    private float mRating;
    private C4052DxDJysLV5r mRatingBarListener = null;
    /* access modifiers changed from: private */
    public int mStarSize = 0;
    /* access modifiers changed from: private */
    public float mStepSize = 1.0f;
    private final View.OnTouchListener mTouchListener = new C4055eyd3OXAZgV((Object) this, 0);
    private ClipDrawable overlayDrawable;
    private boolean selectTheTappedRating = false;

    public RatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053HISPj7KHQ7.HISPj7KHQ7);
            this.filledDrawable = obtainStyledAttributes.getResourceId(1, 2131231672);
            this.emptyDrawable = obtainStyledAttributes.getResourceId(0, 2131231673);
            this.mStarSize = obtainStyledAttributes.getDimensionPixelSize(8, cWbN6pumKk(20));
            this.mMaxCount = obtainStyledAttributes.getInt(4, 5);
            this.mMinSelectionAllowed = obtainStyledAttributes.getInt(3, 0);
            this.mMargin = obtainStyledAttributes.getDimensionPixelSize(9, cWbN6pumKk(5));
            this.mRating = obtainStyledAttributes.getFloat(5, (float) this.mMinSelectionAllowed);
            this.isIndicator = obtainStyledAttributes.getBoolean(2, false);
            this.mStepSize = obtainStyledAttributes.getFloat(10, 1.0f);
            this.selectTheTappedRating = obtainStyledAttributes.getBoolean(6, false);
            obtainStyledAttributes.recycle();
        } else {
            setFilledDrawable(2131231672);
            setEmptyDrawable(2131231673);
        }
        setEmptyDrawable(this.emptyDrawable);
        setFilledDrawable(this.filledDrawable);
        setIsIndicator(this.isIndicator);
    }

    public final void OyIbF7L6XB(float f, boolean z) {
        float f2 = this.mStepSize;
        float f3 = f % f2;
        if (f3 < f2) {
            f3 = 0.0f;
        }
        float f4 = f - f3;
        this.mRating = f4;
        float f5 = (float) this.mMinSelectionAllowed;
        if (f4 < f5) {
            this.mRating = f5;
        } else {
            float f6 = (float) this.mMaxCount;
            if (f4 > f6) {
                this.mRating = f6;
            }
        }
        C4052DxDJysLV5r dxDJysLV5r = this.mRatingBarListener;
        if (dxDJysLV5r != null) {
            C4784OyIbF7L6XB oyIbF7L6XB = (C4784OyIbF7L6XB) dxDJysLV5r;
            OyIbF7L6XB.eyd3OXAZgV((OyIbF7L6XB) oyIbF7L6XB.o0000OO, (RatingBar) oyIbF7L6XB.o0000OOO, this.mRating);
        }
        postInvalidate();
    }

    public final float SJowARcXwM(float f, float f2, int i) {
        float f3 = (float) i;
        float f4 = ((f - f3) / f3) + 1.0f;
        float f5 = f4 % f2;
        float f6 = f4 - f5;
        return this.selectTheTappedRating ? f6 + (Math.signum(f5) * f2) : f6;
    }

    public final int cWbN6pumKk(int i) {
        return (int) TypedValue.applyDimension(1, (float) i, getResources().getDisplayMetrics());
    }

    public int getMargin() {
        return this.mMargin;
    }

    public int getMax() {
        return this.mMaxCount;
    }

    public int getMinimumSelectionAllowed() {
        return this.mMinSelectionAllowed;
    }

    public C4052DxDJysLV5r getOnRatingBarChangeListener() {
        return this.mRatingBarListener;
    }

    public float getRating() {
        return this.mRating;
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, (float) this.mMargin);
        float f = this.mRating;
        float f2 = 0.0f;
        for (int i = 0; i < this.mMaxCount; i++) {
            canvas.translate((float) this.mMargin, 0.0f);
            float f3 = f2 + ((float) this.mMargin);
            Drawable drawable = this.baseDrawable;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            ClipDrawable clipDrawable = this.overlayDrawable;
            if (clipDrawable != null) {
                if (f >= 1.0f) {
                    clipDrawable.setLevel(10000);
                    this.overlayDrawable.draw(canvas);
                } else if (f > 0.0f) {
                    clipDrawable.setLevel((int) (10000.0f * f));
                    this.overlayDrawable.draw(canvas);
                } else {
                    clipDrawable.setLevel(0);
                }
                f -= 1.0f;
            }
            canvas.translate((float) this.mStarSize, 0.0f);
            float f4 = f3 + ((float) this.mStarSize);
            canvas.translate((float) this.mMargin, 0.0f);
            f2 = f4 + ((float) this.mMargin);
        }
        canvas.translate(f2 * -1.0f, (float) (this.mMargin * -1));
    }

    public final void onMeasure(int i, int i2) {
        int i3 = (this.mMargin * 2) + this.mStarSize;
        setMeasuredDimension(this.mMaxCount * i3, i3);
    }

    public void setEmptyDrawable(Drawable drawable) {
        this.baseDrawable = drawable;
        int i = this.mStarSize;
        drawable.setBounds(0, 0, i, i);
        postInvalidate();
    }

    public void setFilledDrawable(Drawable drawable) {
        if (this.overlayDrawable == null) {
            if (drawable != null) {
                ClipDrawable clipDrawable = new ClipDrawable(drawable, 3, 1);
                this.overlayDrawable = clipDrawable;
                int i = this.mStarSize;
                clipDrawable.setBounds(0, 0, i, i);
            }
        } else if (drawable == null) {
            this.overlayDrawable = null;
        } else {
            ClipDrawable clipDrawable2 = new ClipDrawable(drawable, 3, 1);
            this.overlayDrawable = clipDrawable2;
            int i2 = this.mStarSize;
            clipDrawable2.setBounds(0, 0, i2, i2);
        }
        postInvalidate();
    }

    public void setIsIndicator(boolean z) {
        this.isIndicator = z;
        if (z) {
            super.setOnTouchListener((View.OnTouchListener) null);
        } else {
            super.setOnTouchListener(this.mTouchListener);
        }
    }

    public void setMax(int i) {
        this.mMaxCount = i;
        post(new C4054Wja3o2vx62(this, 0));
    }

    public void setMinimumSelectionAllowed(int i) {
        this.mMinSelectionAllowed = i;
        postInvalidate();
    }

    public void setOnRatingBarChangeListener(C4052DxDJysLV5r dxDJysLV5r) {
        this.mRatingBarListener = dxDJysLV5r;
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
    }

    public void setRating(float f) {
        OyIbF7L6XB(f, false);
    }

    public void setShouldSelectTheTappedRating(boolean z) {
        this.selectTheTappedRating = z;
    }

    public void setStarMargins(int i) {
        this.mMargin = i;
        post(new C4054Wja3o2vx62(this, 1));
    }

    public void setStarMarginsInDP(int i) {
        setStarMargins(cWbN6pumKk(i));
    }

    public void setStarSize(int i) {
        this.mStarSize = i;
        Drawable drawable = this.baseDrawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i);
        }
        ClipDrawable clipDrawable = this.overlayDrawable;
        if (clipDrawable != null) {
            int i2 = this.mStarSize;
            clipDrawable.setBounds(0, 0, i2, i2);
        }
        post(new C4054Wja3o2vx62(this, 2));
    }

    public void setStarSizeInDp(int i) {
        setStarSize(cWbN6pumKk(i));
    }

    public void setEmptyDrawable(int i) {
        this.emptyDrawable = i;
        setEmptyDrawable(Wja3o2vx62.getDrawable(getContext(), i));
    }

    public void setFilledDrawable(int i) {
        setFilledDrawable(Wja3o2vx62.getDrawable(getContext(), i));
    }
}
