package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;

/* renamed from: oOOO0O0O.OoooO0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C0725Wja3o2vx62 extends ViewGroup {
    private static final int FADE_DURATION = 200;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    public final Context o0000OO;
    public final C0662HISPj7KHQ7 o0000OO0 = new C0662HISPj7KHQ7(this);
    public ActionMenuView o0000OOO;
    public Wja3o2vx62 o0000OOo;
    public C1552OoooOoo o0000Oo;
    public int o0000Oo0;

    public C0725Wja3o2vx62(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.o0000OO = context;
        } else {
            this.o0000OO = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int DxDJysLV5r(View view, boolean z, int i, int i2, int i3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public static int eyd3OXAZgV(int i, View view, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public final C1552OoooOoo BsUTWEAMAI(int i, long j) {
        C1552OoooOoo ooooOoo = this.o0000Oo;
        if (ooooOoo != null) {
            ooooOoo.Wja3o2vx62();
        }
        C0662HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            C1552OoooOoo Wja3o2vx62 = C1550OoooOo0.Wja3o2vx62(this);
            Wja3o2vx62.HISPj7KHQ7(1.0f);
            Wja3o2vx62.cWbN6pumKk(j);
            hISPj7KHQ7.Wja3o2vx62.o0000Oo = Wja3o2vx62;
            hISPj7KHQ7.HISPj7KHQ7 = i;
            Wja3o2vx62.OyIbF7L6XB(hISPj7KHQ7);
            return Wja3o2vx62;
        }
        C1552OoooOoo Wja3o2vx622 = C1550OoooOo0.Wja3o2vx62(this);
        Wja3o2vx622.HISPj7KHQ7(0.0f);
        Wja3o2vx622.cWbN6pumKk(j);
        hISPj7KHQ7.Wja3o2vx62.o0000Oo = Wja3o2vx622;
        hISPj7KHQ7.HISPj7KHQ7 = i;
        Wja3o2vx622.OyIbF7L6XB(hISPj7KHQ7);
        return Wja3o2vx622;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, C0615HISPj7KHQ7.HISPj7KHQ7, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        if (wja3o2vx62 != null) {
            wja3o2vx62.OooOO0();
        }
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.mEatingHover = false;
        }
        if (!this.mEatingHover) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.mEatingHover = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.mEatingHover = false;
        }
        return true;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mEatingTouch = false;
        }
        if (!this.mEatingTouch) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.mEatingTouch = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.mEatingTouch = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    public void setVisibility(int i) {
        if (i != getVisibility()) {
            C1552OoooOoo ooooOoo = this.o0000Oo;
            if (ooooOoo != null) {
                ooooOoo.Wja3o2vx62();
            }
            super.setVisibility(i);
        }
    }
}
