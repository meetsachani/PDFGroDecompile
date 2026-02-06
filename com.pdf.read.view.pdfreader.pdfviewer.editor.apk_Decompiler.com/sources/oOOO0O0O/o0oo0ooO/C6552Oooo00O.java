package oOOO0O0O.o0oo0OOO;

import android.animation.ValueAnimator;
import android.view.View;
import com.inmobi.media.I7;
import com.inmobi.media.Z0;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.Oooo0o0.C0645Oooo0oo;

/* renamed from: oOOO0O0O.o0oo0OOO.Oooo00O  reason: case insensitive filesystem */
public final /* synthetic */ class C6552Oooo00O implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ View o0000OOO;

    public /* synthetic */ C6552Oooo00O(View view, int i, Object obj) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.o0000OO0) {
            case 0:
                Z0.a((I7) this.o0000OO, this.o0000OOO, valueAnimator);
                return;
            case 1:
                Z0.b((I7) this.o0000OO, this.o0000OOO, valueAnimator);
                return;
            default:
                ((View) ((C0645Oooo0oo) ((eyd3OXAZgV) this.o0000OO).o0000OO).eyd3OXAZgV.getParent()).invalidate();
                return;
        }
    }
}
