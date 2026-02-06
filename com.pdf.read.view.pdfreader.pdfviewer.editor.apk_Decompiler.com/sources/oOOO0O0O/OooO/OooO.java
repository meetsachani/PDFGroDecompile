package oOOO0O0O.OooO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

public final class OooO extends AnimatorListenerAdapter {
    private boolean h;
    public final /* synthetic */ Rect o0000OO;
    public final /* synthetic */ View o0000OO0;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ int o0000OOo;
    public final /* synthetic */ int o0000Oo;
    public final /* synthetic */ int o0000Oo0;

    public OooO(View view, Rect rect, int i, int i2, int i3, int i4) {
        this.o0000OO0 = view;
        this.o0000OO = rect;
        this.o0000OOO = i;
        this.o0000OOo = i2;
        this.o0000Oo0 = i3;
        this.o0000Oo = i4;
    }

    public final void onAnimationCancel(Animator animator) {
        this.h = true;
    }

    public final void onAnimationEnd(Animator animator) {
        if (!this.h) {
            int i = C0456R7N8DF4OVS.HISPj7KHQ7;
            View view = this.o0000OO0;
            view.setClipBounds(this.o0000OO);
            eyd3OXAZgV.eyd3OXAZgV(view, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo);
        }
    }
}
