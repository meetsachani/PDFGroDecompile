package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.OoooO0.OooOoo0  reason: case insensitive filesystem */
public final class C0691OooOoo0 extends C0686OooOo0o {
    private boolean mHasTickMarkTint = false;
    private boolean mHasTickMarkTintMode = false;
    private Drawable mTickMark;
    private ColorStateList mTickMarkTintList = null;
    private PorterDuff.Mode mTickMarkTintMode = null;
    private final SeekBar mView;

    public C0691OooOoo0(SeekBar seekBar) {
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
        super.Wja3o2vx62(attributeSet, R.attr.seekBarStyle);
        Context context = this.mView.getContext();
        int[] iArr = C0615HISPj7KHQ7.cWbN6pumKk;
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(context, attributeSet, iArr, R.attr.seekBarStyle, 0);
        SeekBar seekBar = this.mView;
        C1550OoooOo0.OooO0Oo(seekBar, seekBar.getContext(), iArr, attributeSet, OooOO0O.OooO(), R.attr.seekBarStyle);
        Drawable SJowARcXwM = OooOO0O.SJowARcXwM(0);
        if (SJowARcXwM != null) {
            this.mView.setThumb(SJowARcXwM);
        }
        Drawable cWbN6pumKk = OooOO0O.cWbN6pumKk(1);
        Drawable drawable = this.mTickMark;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
        this.mTickMark = cWbN6pumKk;
        if (cWbN6pumKk != null) {
            cWbN6pumKk.setCallback(this.mView);
            cWbN6pumKk.setLayoutDirection(this.mView.getLayoutDirection());
            if (cWbN6pumKk.isStateful()) {
                cWbN6pumKk.setState(this.mView.getDrawableState());
            }
            DxDJysLV5r();
        }
        this.mView.invalidate();
        if (OooOO0O.OooOO0(3)) {
            this.mTickMarkTintMode = C0713Ooooo00.eyd3OXAZgV(OooOO0O.OooO0O0(3, -1), this.mTickMarkTintMode);
            this.mHasTickMarkTintMode = true;
        }
        if (OooOO0O.OooOO0(2)) {
            this.mTickMarkTintList = OooOO0O.eyd3OXAZgV(2);
            this.mHasTickMarkTint = true;
        }
        OooOO0O.OooOOO0();
        DxDJysLV5r();
    }

    public final void cWbN6pumKk() {
        Drawable drawable = this.mTickMark;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }
}
