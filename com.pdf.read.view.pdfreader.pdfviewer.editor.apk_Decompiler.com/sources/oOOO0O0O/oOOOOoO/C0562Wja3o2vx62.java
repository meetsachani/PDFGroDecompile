package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import oOOO0O0O.OooOo0O.cWbN6pumKk;

/* renamed from: oOOO0O0O.OooOooo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C0562Wja3o2vx62 extends ViewGroup {
    private static final int FADE_DURATION = 200;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    public int o0000OO;
    public C0563cWbN6pumKk o0000OO0;
    public final Context o0000OOO;
    public final C0504HISPj7KHQ7 o0000OOo = new C0504HISPj7KHQ7(this);
    public cWbN6pumKk o0000Oo0;

    public C0562Wja3o2vx62(Context context, int i) {
        super(context, (AttributeSet) null, i);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.o0000OOO = context;
        } else {
            this.o0000OOO = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int eyd3OXAZgV(View view, boolean z, int i, int i2, int i3) {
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

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(R.styleable.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        C0563cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.SJowARcXwM();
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
            cWbN6pumKk cwbn6pumkk = this.o0000Oo0;
            if (cwbn6pumkk != null) {
                cwbn6pumkk.Wja3o2vx62();
            }
            super.setVisibility(i);
        }
    }
}
