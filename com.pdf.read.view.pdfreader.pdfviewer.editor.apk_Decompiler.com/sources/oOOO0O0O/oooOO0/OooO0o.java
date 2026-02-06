package oOOO0O0O.OooOO0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

public final class OooO0o extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup o0000OO;
    public final /* synthetic */ View o0000OO0;
    public final /* synthetic */ cWbN6pumKk o0000OOO;

    public OooO0o(ViewGroup viewGroup, View view, cWbN6pumKk cwbn6pumkk) {
        this.o0000OO = viewGroup;
        this.o0000OO0 = view;
        this.o0000OOO = cwbn6pumkk;
    }

    public final void onAnimationEnd(Animator animator) {
        this.o0000OO.endViewTransition(this.o0000OO0);
        animator.removeListener(this);
        View view = this.o0000OOO.o000OOoO;
        if (view != null) {
            view.setVisibility(8);
        }
    }
}
