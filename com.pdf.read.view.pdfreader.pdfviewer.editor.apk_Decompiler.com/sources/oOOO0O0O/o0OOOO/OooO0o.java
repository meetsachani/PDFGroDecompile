package oOOO0O0O.o0OoOo;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.OooO.Wja3o2vx62;
import oOOO0O0O.o000oooO.C1863Wja3o2vx62;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;

public final class OooO0o extends C5088OooO0OO {
    private static final Property<OooO0o, Float> ANIMATION_FRACTION = new Wja3o2vx62("animationFraction", 18, Float.class);
    private static final int DURATION_PER_CYCLE_IN_MS = 333;
    private static final int TOTAL_DURATION_IN_MS = 667;
    private float animationFraction;
    private ObjectAnimator animator;
    /* access modifiers changed from: private */
    public final C5083BsUTWEAMAI baseSpec;
    /* access modifiers changed from: private */
    public boolean dirtyColors;
    private C1863Wja3o2vx62 interpolator;
    /* access modifiers changed from: private */
    public int newIndicatorColorIndex = 1;

    public OooO0o(OooO oooO) {
        super(3);
        this.baseSpec = oooO;
        this.interpolator = new C1863Wja3o2vx62();
    }

    public static float OooO0O0(OooO0o oooO0o) {
        return oooO0o.animationFraction;
    }

    public final void BsUTWEAMAI() {
        if (this.animator == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, new float[]{0.0f, 1.0f});
            this.animator = ofFloat;
            ofFloat.setDuration(333);
            this.animator.setInterpolator((TimeInterpolator) null);
            this.animator.setRepeatCount(-1);
            this.animator.addListener(new C0385OooOo0O(this, 6));
        }
        OooO0OO();
        this.animator.start();
    }

    public final void DxDJysLV5r() {
    }

    public final void HISPj7KHQ7() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final void OooO0OO() {
        this.dirtyColors = true;
        this.newIndicatorColorIndex = 1;
        Iterator it2 = this.Wja3o2vx62.iterator();
        while (it2.hasNext()) {
            C5086OooO00o oooO00o = (C5086OooO00o) it2.next();
            C5083BsUTWEAMAI bsUTWEAMAI = this.baseSpec;
            oooO00o.eyd3OXAZgV = bsUTWEAMAI.eyd3OXAZgV[0];
            oooO00o.DxDJysLV5r = bsUTWEAMAI.cWbN6pumKk / 2;
        }
    }

    public final void OooO0Oo(float f) {
        this.animationFraction = f;
        ArrayList arrayList = this.Wja3o2vx62;
        ((C5086OooO00o) arrayList.get(0)).HISPj7KHQ7 = 0.0f;
        float f2 = ((float) ((int) (f * 333.0f))) / ((float) TOTAL_DURATION_IN_MS);
        float interpolation = this.interpolator.getInterpolation(f2);
        ((C5086OooO00o) arrayList.get(1)).HISPj7KHQ7 = interpolation;
        ((C5086OooO00o) arrayList.get(0)).Wja3o2vx62 = interpolation;
        float interpolation2 = this.interpolator.getInterpolation(f2 + 0.49925038f);
        ((C5086OooO00o) arrayList.get(2)).HISPj7KHQ7 = interpolation2;
        ((C5086OooO00o) arrayList.get(1)).Wja3o2vx62 = interpolation2;
        ((C5086OooO00o) arrayList.get(2)).Wja3o2vx62 = 1.0f;
        if (this.dirtyColors && ((C5086OooO00o) arrayList.get(1)).Wja3o2vx62 < 1.0f) {
            ((C5086OooO00o) arrayList.get(2)).eyd3OXAZgV = ((C5086OooO00o) arrayList.get(1)).eyd3OXAZgV;
            ((C5086OooO00o) arrayList.get(1)).eyd3OXAZgV = ((C5086OooO00o) arrayList.get(0)).eyd3OXAZgV;
            ((C5086OooO00o) arrayList.get(0)).eyd3OXAZgV = this.baseSpec.eyd3OXAZgV[this.newIndicatorColorIndex];
            this.dirtyColors = false;
        }
        this.HISPj7KHQ7.invalidateSelf();
    }

    public final void R7N8DF4OVS() {
    }

    public final void Wja3o2vx62() {
        OooO0OO();
    }

    public final void eyd3OXAZgV(C2663eyd3OXAZgV eyd3oxazgv) {
    }
}
