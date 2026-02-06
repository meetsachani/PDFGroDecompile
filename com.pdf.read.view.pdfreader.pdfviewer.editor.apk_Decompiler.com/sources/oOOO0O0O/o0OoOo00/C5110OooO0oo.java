package oOOO0O0O.o0OoOo00;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOo00.OooO0oo  reason: case insensitive filesystem */
public abstract class C5110OooO0oo extends FrameLayout {
    private boolean drawBottomInsetForeground = true;
    private boolean drawLeftInsetForeground = true;
    private boolean drawRightInsetForeground = true;
    private boolean drawTopInsetForeground = true;
    public Rect o0000OO;
    public Drawable o0000OO0;
    private Rect tempRect = new Rect();

    public C5110OooO0oo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.navigationViewStyle);
        int[] iArr = C5011HISPj7KHQ7.OooOOoo;
        C5117OooOOOo.Wja3o2vx62(context, attributeSet, R.attr.navigationViewStyle, 2132018235);
        C5117OooOOOo.DxDJysLV5r(context, attributeSet, iArr, R.attr.navigationViewStyle, 2132018235, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.navigationViewStyle, 2132018235);
        this.o0000OO0 = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        SJowARcXwM sJowARcXwM = new SJowARcXwM(this, 19);
        int i = C1550OoooOo0.HISPj7KHQ7;
        C1545OoooO00.OooO0Oo(this, sJowARcXwM);
    }

    public abstract void BsUTWEAMAI(oo0o0Oo oo0o0oo);

    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.o0000OO != null && this.o0000OO0 != null) {
            int save = canvas.save();
            canvas.translate((float) getScrollX(), (float) getScrollY());
            if (this.drawTopInsetForeground) {
                this.tempRect.set(0, 0, width, this.o0000OO.top);
                this.o0000OO0.setBounds(this.tempRect);
                this.o0000OO0.draw(canvas);
            }
            if (this.drawBottomInsetForeground) {
                this.tempRect.set(0, height - this.o0000OO.bottom, width, height);
                this.o0000OO0.setBounds(this.tempRect);
                this.o0000OO0.draw(canvas);
            }
            if (this.drawLeftInsetForeground) {
                Rect rect = this.tempRect;
                Rect rect2 = this.o0000OO;
                rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
                this.o0000OO0.setBounds(this.tempRect);
                this.o0000OO0.draw(canvas);
            }
            if (this.drawRightInsetForeground) {
                Rect rect3 = this.tempRect;
                Rect rect4 = this.o0000OO;
                rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
                this.o0000OO0.setBounds(this.tempRect);
                this.o0000OO0.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.o0000OO0;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.o0000OO0;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.drawBottomInsetForeground = z;
    }

    public void setDrawLeftInsetForeground(boolean z) {
        this.drawLeftInsetForeground = z;
    }

    public void setDrawRightInsetForeground(boolean z) {
        this.drawRightInsetForeground = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.drawTopInsetForeground = z;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.o0000OO0 = drawable;
    }
}
