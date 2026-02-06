package oOOO0O0O.oo000o;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.OooooOO.C0935OooO0o;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk extends View {
    private static final long MinimumRippleStateChangeTime = 5;
    private static final int[] PressedState = {16842919, 16842910};
    private static final long ResetRippleDelayDuration = 50;
    private static final int[] RestingState = new int[0];
    private Boolean bounded;
    private Long lastRippleStateChangeTimeMillis;
    private Function0<Unit> onInvalidateRipple;
    private Runnable resetRippleRunnable;
    private OooO0OO ripple;

    private final void setRippleState(boolean z) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.resetRippleRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.lastRippleStateChangeTimeMillis;
        long longValue = currentAnimationTimeMillis - (l != null ? l.longValue() : 0);
        if (z || longValue >= MinimumRippleStateChangeTime) {
            int[] iArr = z ? PressedState : RestingState;
            OooO0OO oooO0OO = this.ripple;
            if (oooO0OO != null) {
                oooO0OO.setState(iArr);
            }
        } else {
            C6600OooOo00 oooOo00 = new C6600OooOo00((Object) this, 27);
            this.resetRippleRunnable = oooOo00;
            postDelayed(oooOo00, ResetRippleDelayDuration);
        }
        this.lastRippleStateChangeTimeMillis = Long.valueOf(currentAnimationTimeMillis);
    }

    /* access modifiers changed from: private */
    /* renamed from: setRippleState$lambda-2  reason: not valid java name */
    public static final void m237setRippleState$lambda2(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "this$0");
        OooO0OO oooO0OO = cwbn6pumkk.ripple;
        if (oooO0OO != null) {
            oooO0OO.setState(RestingState);
        }
        cwbn6pumkk.resetRippleRunnable = null;
    }

    public final void BsUTWEAMAI(long j, int i, long j2, float f) {
        OooO0OO oooO0OO = this.ripple;
        if (oooO0OO != null) {
            oooO0OO.Wja3o2vx62(i);
            oooO0OO.HISPj7KHQ7(j2, f);
            Rect Ooooo0o = C8255OooO0o0.Ooooo0o(eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.o00000OO.eyd3OXAZgV.Zero, j));
            setLeft(Ooooo0o.left);
            setTop(Ooooo0o.top);
            setRight(Ooooo0o.right);
            setBottom(Ooooo0o.bottom);
            oooO0OO.setBounds(Ooooo0o);
        }
    }

    public final void DxDJysLV5r() {
        setRippleState(false);
    }

    public final void Wja3o2vx62(C0935OooO0o oooO0o, boolean z, long j, int i, long j2, float f, Function0 function0) {
        boolean z2 = z;
        Function0 function02 = function0;
        C0935OooO0o oooO0o2 = oooO0o;
        C8255OooO0o0.OooOOO0(oooO0o, "interaction");
        C8255OooO0o0.OooOOO0(function02, "onInvalidateRipple");
        if (this.ripple == null || !Boolean.valueOf(z).equals(this.bounded)) {
            OooO0OO oooO0OO = new OooO0OO(z);
            setBackground(oooO0OO);
            this.ripple = oooO0OO;
            this.bounded = Boolean.valueOf(z);
        }
        OooO0OO oooO0OO2 = this.ripple;
        C8255OooO0o0.OooOO0(oooO0OO2);
        this.onInvalidateRipple = function02;
        BsUTWEAMAI(j, i, j2, f);
        if (z2) {
            oooO0OO2.setHotspot(oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(oooO0o.HISPj7KHQ7()), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(oooO0o.HISPj7KHQ7()));
        } else {
            oooO0OO2.setHotspot((float) oooO0OO2.getBounds().centerX(), (float) oooO0OO2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void eyd3OXAZgV() {
        this.onInvalidateRipple = null;
        Runnable runnable = this.resetRippleRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
            Runnable runnable2 = this.resetRippleRunnable;
            C8255OooO0o0.OooOO0(runnable2);
            runnable2.run();
        } else {
            OooO0OO oooO0OO = this.ripple;
            if (oooO0OO != null) {
                oooO0OO.setState(RestingState);
            }
        }
        OooO0OO oooO0OO2 = this.ripple;
        if (oooO0OO2 != null) {
            oooO0OO2.setVisible(false, false);
            unscheduleDrawable(oooO0OO2);
        }
    }

    public final void invalidateDrawable(Drawable drawable) {
        C8255OooO0o0.OooOOO0(drawable, "who");
        Function0<Unit> function0 = this.onInvalidateRipple;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public final void refreshDrawableState() {
    }
}
