package oOOO0O0O.OooOooo;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.widget.SeekBar;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

/* renamed from: oOOO0O0O.OooOooo.OooOOo  reason: case insensitive filesystem */
public final class C0518OooOOo extends OooOOO {
    private boolean mHasTickMarkTint = false;
    private boolean mHasTickMarkTintMode = false;
    private Drawable mTickMark;
    private ColorStateList mTickMarkTintList = null;
    private PorterDuff.Mode mTickMarkTintMode = null;
    private final SeekBar mView;

    public C0518OooOOo(SeekBar seekBar) {
        super(seekBar);
        this.mView = seekBar;
    }

    public final void BsUTWEAMAI(Canvas canvas) {
        if (this.mTickMark != null) {
            int max = this.mView.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.mTickMark.getIntrinsicWidth();
                int intrinsicHeight = this.mTickMark.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.mTickMark.setBounds(-i2, -i, i2, i);
                float width = ((float) ((this.mView.getWidth() - this.mView.getPaddingLeft()) - this.mView.getPaddingRight())) / ((float) max);
                int save = canvas.save();
                canvas.translate((float) this.mView.getPaddingLeft(), (float) (this.mView.getHeight() / 2));
                for (int i3 = 0; i3 <= max; i3++) {
                    this.mTickMark.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    public final void DxDJysLV5r() {
        Drawable drawable = this.mTickMark;
        if (drawable == null) {
            return;
        }
        if (this.mHasTickMarkTint || this.mHasTickMarkTintMode) {
            Drawable mutate = drawable.mutate();
            this.mTickMark = mutate;
            if (this.mHasTickMarkTint) {
                mutate.setTintList(this.mTickMarkTintList);
            }
            if (this.mHasTickMarkTintMode) {
                this.mTickMark.setTintMode(this.mTickMarkTintMode);
            }
            if (this.mTickMark.isStateful()) {
                this.mTickMark.setState(this.mView.getDrawableState());
            }
        }
    }

    public final void R7N8DF4OVS() {
        Drawable drawable = this.mTickMark;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.mView.getDrawableState())) {
            this.mView.invalidateDrawable(drawable);
        }
    }

    public final void Wja3o2vx62(AttributeSet attributeSet, int i) {
        super.Wja3o2vx62(attributeSet, i);
        oo000o OooO0oO = oo000o.OooO0oO(this.mView.getContext(), attributeSet, R.styleable.AppCompatSeekBar, i, 0);
        Drawable R7N8DF4OVS = OooO0oO.R7N8DF4OVS(R.styleable.AppCompatSeekBar_android_thumb);
        if (R7N8DF4OVS != null) {
            this.mView.setThumb(R7N8DF4OVS);
        }
        Drawable BsUTWEAMAI = OooO0oO.BsUTWEAMAI(R.styleable.AppCompatSeekBar_tickMark);
        Drawable drawable = this.mTickMark;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
        this.mTickMark = BsUTWEAMAI;
        if (BsUTWEAMAI != null) {
            BsUTWEAMAI.setCallback(this.mView);
            SeekBar seekBar = this.mView;
            int i2 = C0456R7N8DF4OVS.HISPj7KHQ7;
            BsUTWEAMAI.setLayoutDirection(seekBar.getLayoutDirection());
            if (BsUTWEAMAI.isStateful()) {
                BsUTWEAMAI.setState(this.mView.getDrawableState());
            }
            DxDJysLV5r();
        }
        this.mView.invalidate();
        if (OooO0oO.OooO0Oo(R.styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.mTickMarkTintMode = C0533Oooo00o.Wja3o2vx62(OooO0oO.SJowARcXwM(R.styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.mTickMarkTintMode);
            this.mHasTickMarkTintMode = true;
        }
        if (OooO0oO.OooO0Oo(R.styleable.AppCompatSeekBar_tickMarkTint)) {
            this.mTickMarkTintList = OooO0oO.eyd3OXAZgV(R.styleable.AppCompatSeekBar_tickMarkTint);
            this.mHasTickMarkTint = true;
        }
        OooO0oO.OooO0oo();
        DxDJysLV5r();
    }

    public final void cWbN6pumKk() {
        Drawable drawable = this.mTickMark;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }
}
