package oOOO0O0O.o0OoOo;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OooO.Wja3o2vx62;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOo.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C5093OyIbF7L6XB extends Drawable implements Animatable {
    private static final boolean DEFAULT_DRAWABLE_RESTART = false;
    private static final int GROW_DURATION = 500;
    private static final Property<C5093OyIbF7L6XB, Float> GROW_FRACTION = new Wja3o2vx62("growFraction", 17, Float.class);
    private List<C2663eyd3OXAZgV> animationCallbacks;
    private float growFraction;
    private ValueAnimator hideAnimator;
    private boolean ignoreCallbacks;
    private C2663eyd3OXAZgV internalAnimationCallback;
    private float mockGrowFraction;
    private boolean mockHideAnimationRunning;
    private boolean mockShowAnimationRunning;
    public final C5083BsUTWEAMAI o0000OO;
    public final Context o0000OO0;
    public C5085HISPj7KHQ7 o0000OOO;
    public final Paint o0000OOo = new Paint();
    private ValueAnimator showAnimator;
    private int totalAlpha;

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.o0OoOo.HISPj7KHQ7] */
    public C5093OyIbF7L6XB(Context context, C5083BsUTWEAMAI bsUTWEAMAI) {
        this.o0000OO0 = context;
        this.o0000OO = bsUTWEAMAI;
        this.o0000OOO = new Object();
        setAlpha(255);
    }

    public static void HISPj7KHQ7(C5093OyIbF7L6XB oyIbF7L6XB) {
        C2663eyd3OXAZgV eyd3oxazgv = oyIbF7L6XB.internalAnimationCallback;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.Wja3o2vx62(oyIbF7L6XB);
        }
        List<C2663eyd3OXAZgV> list = oyIbF7L6XB.animationCallbacks;
        if (list != null && !oyIbF7L6XB.ignoreCallbacks) {
            for (C2663eyd3OXAZgV Wja3o2vx62 : list) {
                Wja3o2vx62.Wja3o2vx62(oyIbF7L6XB);
            }
        }
    }

    public static void eyd3OXAZgV(C5093OyIbF7L6XB oyIbF7L6XB) {
        C2663eyd3OXAZgV eyd3oxazgv = oyIbF7L6XB.internalAnimationCallback;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.HISPj7KHQ7(oyIbF7L6XB);
        }
        List<C2663eyd3OXAZgV> list = oyIbF7L6XB.animationCallbacks;
        if (list != null && !oyIbF7L6XB.ignoreCallbacks) {
            for (C2663eyd3OXAZgV HISPj7KHQ7 : list) {
                HISPj7KHQ7.HISPj7KHQ7(oyIbF7L6XB);
            }
        }
    }

    public final boolean BsUTWEAMAI() {
        ValueAnimator valueAnimator = this.hideAnimator;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.mockHideAnimationRunning;
    }

    public final float DxDJysLV5r() {
        C5083BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
        if (bsUTWEAMAI.BsUTWEAMAI == 0 && bsUTWEAMAI.R7N8DF4OVS == 0) {
            return 1.0f;
        }
        return (this.mockHideAnimationRunning || this.mockShowAnimationRunning) ? this.mockGrowFraction : this.growFraction;
    }

    public boolean OooO00o(boolean z, boolean z2, boolean z3) {
        if (this.showAnimator == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, GROW_FRACTION, new float[]{0.0f, 1.0f});
            this.showAnimator = ofFloat;
            ofFloat.setDuration(500);
            this.showAnimator.setInterpolator(C5010HISPj7KHQ7.Wja3o2vx62);
            ValueAnimator valueAnimator = this.showAnimator;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                this.showAnimator = valueAnimator;
                valueAnimator.addListener(new C5095SJowARcXwM(this, 0));
            } else {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
        }
        if (this.hideAnimator == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, GROW_FRACTION, new float[]{1.0f, 0.0f});
            this.hideAnimator = ofFloat2;
            ofFloat2.setDuration(500);
            this.hideAnimator.setInterpolator(C5010HISPj7KHQ7.Wja3o2vx62);
            ValueAnimator valueAnimator2 = this.hideAnimator;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                this.hideAnimator = valueAnimator2;
                valueAnimator2.addListener(new C5095SJowARcXwM(this, 1));
            } else {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
        }
        if (!isVisible() && !z) {
            return false;
        }
        ValueAnimator valueAnimator3 = z ? this.showAnimator : this.hideAnimator;
        ValueAnimator valueAnimator4 = z ? this.hideAnimator : this.showAnimator;
        if (!z3) {
            if (valueAnimator4.isRunning()) {
                boolean z4 = this.ignoreCallbacks;
                this.ignoreCallbacks = true;
                new ValueAnimator[]{valueAnimator4}[0].cancel();
                this.ignoreCallbacks = z4;
            }
            if (valueAnimator3.isRunning()) {
                valueAnimator3.end();
            } else {
                boolean z5 = this.ignoreCallbacks;
                this.ignoreCallbacks = true;
                new ValueAnimator[]{valueAnimator3}[0].end();
                this.ignoreCallbacks = z5;
            }
            return super.setVisible(z, false);
        } else if (valueAnimator3.isRunning()) {
            return false;
        } else {
            boolean z6 = !z || super.setVisible(z, false);
            C5083BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
            if (!z ? bsUTWEAMAI.R7N8DF4OVS == 0 : bsUTWEAMAI.BsUTWEAMAI == 0) {
                boolean z7 = this.ignoreCallbacks;
                this.ignoreCallbacks = true;
                new ValueAnimator[]{valueAnimator3}[0].end();
                this.ignoreCallbacks = z7;
                return z6;
            }
            if (z2 || !valueAnimator3.isPaused()) {
                valueAnimator3.start();
            } else {
                valueAnimator3.resume();
            }
            return z6;
        }
    }

    public final void OooO0O0(C2663eyd3OXAZgV eyd3oxazgv) {
        List<C2663eyd3OXAZgV> list = this.animationCallbacks;
        if (list != null && list.contains(eyd3oxazgv)) {
            this.animationCallbacks.remove(eyd3oxazgv);
            if (this.animationCallbacks.isEmpty()) {
                this.animationCallbacks = null;
            }
        }
    }

    public final boolean OyIbF7L6XB(boolean z, boolean z2, boolean z3) {
        C5085HISPj7KHQ7 hISPj7KHQ7 = this.o0000OOO;
        ContentResolver contentResolver = this.o0000OO0.getContentResolver();
        hISPj7KHQ7.getClass();
        return OooO00o(z, z2, z3 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    public final boolean R7N8DF4OVS() {
        ValueAnimator valueAnimator = this.showAnimator;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.mockShowAnimationRunning;
    }

    public final void SJowARcXwM(float f) {
        if (this.growFraction != f) {
            this.growFraction = f;
            invalidateSelf();
        }
    }

    public final void cWbN6pumKk(C2663eyd3OXAZgV eyd3oxazgv) {
        if (this.animationCallbacks == null) {
            this.animationCallbacks = new ArrayList();
        }
        if (!this.animationCallbacks.contains(eyd3oxazgv)) {
            this.animationCallbacks.add(eyd3oxazgv);
        }
    }

    public final int getAlpha() {
        return this.totalAlpha;
    }

    public final int getOpacity() {
        return -3;
    }

    public final boolean isRunning() {
        return R7N8DF4OVS() || BsUTWEAMAI();
    }

    public final void setAlpha(int i) {
        this.totalAlpha = i;
        invalidateSelf();
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.o0000OOo.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final boolean setVisible(boolean z, boolean z2) {
        return OyIbF7L6XB(z, z2, true);
    }

    public final void start() {
        OooO00o(true, true, false);
    }

    public final void stop() {
        OooO00o(false, true, false);
    }
}
