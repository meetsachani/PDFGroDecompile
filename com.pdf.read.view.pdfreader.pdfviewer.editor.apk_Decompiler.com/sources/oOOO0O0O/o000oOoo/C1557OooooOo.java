package oOOO0O0O.o000Oooo;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.Collections;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.OooooOo  reason: case insensitive filesystem */
public final class C1557OooooOo implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ oo0o0Oo o0000OO;
    public final /* synthetic */ C1574ooOO o0000OO0;
    public final /* synthetic */ oo0o0Oo o0000OOO;
    public final /* synthetic */ int o0000OOo;
    public final /* synthetic */ View o0000Oo0;

    public C1557OooooOo(C1574ooOO oooo, oo0o0Oo oo0o0oo, oo0o0Oo oo0o0oo2, int i, View view) {
        this.o0000OO0 = oooo;
        this.o0000OO = oo0o0oo;
        this.o0000OOO = oo0o0oo2;
        this.o0000OOo = i;
        this.o0000Oo0 = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        C1574ooOO oooo;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C1574ooOO oooo2 = this.o0000OO0;
        oooo2.DxDJysLV5r(animatedFraction);
        float Wja3o2vx62 = oooo2.Wja3o2vx62();
        int i = C1558Oooooo.HISPj7KHQ7;
        oo0o0Oo oo0o0oo = this.o0000OO;
        o00O0O o00o0o = new o00O0O(oo0o0oo);
        int i2 = 1;
        while (i2 <= 256) {
            if ((this.o0000OOo & i2) == 0) {
                o00o0o.Wja3o2vx62(i2, oo0o0oo.R7N8DF4OVS(i2));
                f = Wja3o2vx62;
                oooo = oooo2;
            } else {
                eyd3OXAZgV R7N8DF4OVS = oo0o0oo.R7N8DF4OVS(i2);
                eyd3OXAZgV R7N8DF4OVS2 = this.o0000OOO.R7N8DF4OVS(i2);
                float f2 = 1.0f - Wja3o2vx62;
                f = Wja3o2vx62;
                oooo = oooo2;
                o00o0o.Wja3o2vx62(i2, oo0o0Oo.OooO0oO(R7N8DF4OVS, (int) (((double) (((float) (R7N8DF4OVS.HISPj7KHQ7 - R7N8DF4OVS2.HISPj7KHQ7)) * f2)) + 0.5d), (int) (((double) (((float) (R7N8DF4OVS.Wja3o2vx62 - R7N8DF4OVS2.Wja3o2vx62)) * f2)) + 0.5d), (int) (((double) (((float) (R7N8DF4OVS.eyd3OXAZgV - R7N8DF4OVS2.eyd3OXAZgV)) * f2)) + 0.5d), (int) (((double) (((float) (R7N8DF4OVS.DxDJysLV5r - R7N8DF4OVS2.DxDJysLV5r)) * f2)) + 0.5d)));
            }
            i2 <<= 1;
            Wja3o2vx62 = f;
            oooo2 = oooo;
        }
        C1558Oooooo.SJowARcXwM(this.o0000Oo0, o00o0o.HISPj7KHQ7(), Collections.singletonList(oooo2));
    }
}
