package oOOO0O0O.o00oOoo0;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.airbnb.lottie.Wja3o2vx62;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.o0Oo0OOo.C4620R7N8DF4OVS;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO0oo.C5031eyd3OXAZgV;
import oOOO0O0O.o0OoOo0o.C5127HISPj7KHQ7;
import oOOO0O0O.o0oOoOoo.C5642OyIbF7L6XB;
import oOOO0O0O.oO0OOo0O.C7873Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOoo0.OooOO0  reason: case insensitive filesystem */
public final /* synthetic */ class C3185OooOO0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3185OooOO0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.o0000OO0) {
            case 0:
                Wja3o2vx62.HISPj7KHQ7((Wja3o2vx62) this.o0000OO);
                return;
            case 1:
                C4620R7N8DF4OVS.HISPj7KHQ7((C4620R7N8DF4OVS) this.o0000OO, valueAnimator);
                return;
            case 2:
                C5031eyd3OXAZgV.HISPj7KHQ7((C5031eyd3OXAZgV) this.o0000OO, valueAnimator);
                return;
            case 3:
                ((DrawerLayout) this.o0000OO).setScrimColor(oOOO0O0O.o000Oo00.Wja3o2vx62.BsUTWEAMAI(C5127HISPj7KHQ7.DEFAULT_SCRIM_COLOR, C5010HISPj7KHQ7.eyd3OXAZgV(valueAnimator.getAnimatedFraction(), C5127HISPj7KHQ7.DEFAULT_SCRIM_ALPHA, 0)));
                return;
            case 4:
                C5642OyIbF7L6XB oyIbF7L6XB = (C5642OyIbF7L6XB) this.o0000OO;
                oyIbF7L6XB.getClass();
                oyIbF7L6XB.DxDJysLV5r.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                C8255OooO0o0.OooOOO0(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                ((View) this.o0000OO).setBackgroundColor(((Integer) animatedValue).intValue());
                return;
            case 6:
                C8255OooO0o0.OooOOO0(valueAnimator, "animator");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                C8255OooO0o0.OooOO0O(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                ((TabLayout) this.o0000OO).scrollTo(((Integer) animatedValue2).intValue(), 0);
                return;
            default:
                C7873Wja3o2vx62.HISPj7KHQ7((C7873Wja3o2vx62) this.o0000OO, valueAnimator);
                return;
        }
    }
}
