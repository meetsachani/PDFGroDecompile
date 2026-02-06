package oOOO0O0O.o0OO0Ooo;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OO0Ooo.OooO0o0  reason: case insensitive filesystem */
public final class C3967OooO0o0 extends FrameLayout {
    public final Wja3o2vx62 o0000OO;
    public final FrameLayout o0000OO0;
    public double o0000OOO;
    public final int o0000OOo;
    public boolean o0000Oo0 = false;

    public C3967OooO0o0(Context context, FrameLayout frameLayout, Wja3o2vx62 wja3o2vx62) {
        super(context);
        this.o0000OO0 = frameLayout;
        this.o0000OO = wja3o2vx62;
        this.o0000OOO = 0.0d;
        this.o0000OOo = 0;
        addView(frameLayout);
    }

    public int getLogicalHeight() {
        if (this.o0000Oo0) {
            return getHeight();
        }
        double d = this.o0000OOO;
        if (d == 0.0d) {
            return 0;
        }
        return (int) (((double) this.o0000OOo) * d);
    }

    public int getLogicalWidth() {
        return this.o0000Oo0 ? getWidth() : this.o0000OOo;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            this.o0000Oo0 = true;
        } catch (Throwable th) {
            this.o0000OO.eyd3OXAZgV(new OyIbF7L6XB(6, Log.getStackTraceString(th)));
        }
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return callOnClick();
    }

    public final void onMeasure(int i, int i2) {
        FrameLayout frameLayout = this.o0000OO0;
        int i3 = this.o0000OOo;
        int i4 = 0;
        if (i3 > 0) {
            try {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                double d = this.o0000OOO;
                if (d != 0.0d) {
                    i4 = (int) (((double) i3) * d);
                }
                i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            } catch (Throwable th) {
                this.o0000OO.eyd3OXAZgV(new OyIbF7L6XB(6, Log.getStackTraceString(th)));
            }
        } else if (View.MeasureSpec.getMode(i) == 0) {
            int size = View.MeasureSpec.getSize(i2);
            double d2 = this.o0000OOO;
            if (d2 != 0.0d) {
                i4 = (int) (((double) size) / d2);
            }
            i = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else if (View.MeasureSpec.getMode(i2) == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            double d3 = this.o0000OOO;
            if (d3 != 0.0d) {
                i4 = (int) (((double) size2) * d3);
            }
            i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(i2);
        double d4 = this.o0000OOO;
        if (d4 != 0.0d) {
            double d5 = (double) size4;
            double d6 = (double) size3;
            frameLayout.setLayoutParams(d5 < d4 * d6 ? new FrameLayout.LayoutParams((int) (d5 / this.o0000OOO), size4, 17) : new FrameLayout.LayoutParams(size3, (int) (d6 * this.o0000OOO), 17));
        }
        super.onMeasure(i, i2);
    }

    public void setConfigHeightToWidthRatio(double d) {
        this.o0000OOO = d;
    }
}
