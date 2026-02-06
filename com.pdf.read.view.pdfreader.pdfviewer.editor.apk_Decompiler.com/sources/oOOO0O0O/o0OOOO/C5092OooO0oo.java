package oOOO0O0O.o0OoOo;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OooO.Wja3o2vx62;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0OoOo.OooO0oo  reason: case insensitive filesystem */
public final class C5092OooO0oo extends C5088OooO0OO {
    private static final Property<C5092OooO0oo, Float> ANIMATION_FRACTION = new Wja3o2vx62("animationFraction", 19, Float.class);
    private static final int[] DELAY_TO_MOVE_SEGMENT_ENDS = {1267, 1000, 333, 0};
    private static final int[] DURATION_TO_MOVE_SEGMENT_ENDS = {533, 567, 850, 750};
    private static final int TOTAL_DURATION_IN_MS = 1800;
    private float animationFraction;
    private ObjectAnimator animator;
    /* access modifiers changed from: private */
    public final C5083BsUTWEAMAI baseSpec;
    private ObjectAnimator completeEndAnimator;
    /* access modifiers changed from: private */
    public boolean dirtyColors;
    public C2663eyd3OXAZgV eyd3OXAZgV = null;
    /* access modifiers changed from: private */
    public int indicatorColorIndex = 0;
    private final Interpolator[] interpolatorArray;

    public C5092OooO0oo(Context context, OooO oooO) {
        super(2);
        this.baseSpec = oooO;
        this.interpolatorArray = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    public static float OooO0O0(C5092OooO0oo oooO0oo) {
        return oooO0oo.animationFraction;
    }

    public final void BsUTWEAMAI() {
        if (this.animator == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, new float[]{0.0f, 1.0f});
            this.animator = ofFloat;
            ofFloat.setDuration(1800);
            this.animator.setInterpolator((TimeInterpolator) null);
            this.animator.setRepeatCount(-1);
            this.animator.addListener(new C5091OooO0oO(this, 0));
        }
        if (this.completeEndAnimator == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, new float[]{1.0f});
            this.completeEndAnimator = ofFloat2;
            ofFloat2.setDuration(1800);
            this.completeEndAnimator.setInterpolator((TimeInterpolator) null);
            this.completeEndAnimator.addListener(new C5091OooO0oO(this, 1));
        }
        OooO0OO();
        this.animator.start();
    }

    public final void DxDJysLV5r() {
        ObjectAnimator objectAnimator = this.completeEndAnimator;
        if (objectAnimator != null && !objectAnimator.isRunning()) {
            HISPj7KHQ7();
            if (this.HISPj7KHQ7.isVisible()) {
                this.completeEndAnimator.setFloatValues(new float[]{this.animationFraction, 1.0f});
                this.completeEndAnimator.setDuration((long) ((1.0f - this.animationFraction) * 1800.0f));
                this.completeEndAnimator.start();
            }
        }
    }

    public final void HISPj7KHQ7() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final void OooO0OO() {
        this.indicatorColorIndex = 0;
        Iterator it2 = this.Wja3o2vx62.iterator();
        while (it2.hasNext()) {
            ((C5086OooO00o) it2.next()).eyd3OXAZgV = this.baseSpec.eyd3OXAZgV[0];
        }
    }

    public final void OooO0Oo(float f) {
        ArrayList arrayList;
        this.animationFraction = f;
        int i = (int) (f * 1800.0f);
        int i2 = 0;
        while (true) {
            arrayList = this.Wja3o2vx62;
            if (i2 >= arrayList.size()) {
                break;
            }
            C5086OooO00o oooO00o = (C5086OooO00o) arrayList.get(i2);
            int[] iArr = DELAY_TO_MOVE_SEGMENT_ENDS;
            int i3 = i2 * 2;
            int i4 = iArr[i3];
            int[] iArr2 = DURATION_TO_MOVE_SEGMENT_ENDS;
            oooO00o.HISPj7KHQ7 = C8252OooO0OO.OooO00o(this.interpolatorArray[i3].getInterpolation(((float) (i - i4)) / ((float) iArr2[i3])), 0.0f, 1.0f);
            int i5 = i3 + 1;
            oooO00o.Wja3o2vx62 = C8252OooO0OO.OooO00o(this.interpolatorArray[i5].getInterpolation(((float) (i - iArr[i5])) / ((float) iArr2[i5])), 0.0f, 1.0f);
            i2++;
        }
        if (this.dirtyColors) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((C5086OooO00o) it2.next()).eyd3OXAZgV = this.baseSpec.eyd3OXAZgV[this.indicatorColorIndex];
            }
            this.dirtyColors = false;
        }
        this.HISPj7KHQ7.invalidateSelf();
    }

    public final void R7N8DF4OVS() {
        this.eyd3OXAZgV = null;
    }

    public final void Wja3o2vx62() {
        OooO0OO();
    }

    public final void eyd3OXAZgV(C2663eyd3OXAZgV eyd3oxazgv) {
        this.eyd3OXAZgV = eyd3oxazgv;
    }
}
