package oOOO0O0O.o00OoO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.recyclerview.widget.DxDJysLV5r;

/* renamed from: oOOO0O0O.o00OoO.OooOo0o  reason: case insensitive filesystem */
public final class C2401OooOo0o extends AnimatorListenerAdapter {
    private boolean mCanceled = false;
    public final /* synthetic */ DxDJysLV5r o0000OO0;

    public C2401OooOo0o(DxDJysLV5r dxDJysLV5r) {
        this.o0000OO0 = dxDJysLV5r;
    }

    public final void onAnimationCancel(Animator animator) {
        this.mCanceled = true;
    }

    public final void onAnimationEnd(Animator animator) {
        if (this.mCanceled) {
            this.mCanceled = false;
            return;
        }
        DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        if (((Float) dxDJysLV5r.OyIbF7L6XB.getAnimatedValue()).floatValue() == 0.0f) {
            dxDJysLV5r.OooO00o = 0;
            dxDJysLV5r.OooO00o(0);
            return;
        }
        dxDJysLV5r.OooO00o = 2;
        dxDJysLV5r.SJowARcXwM();
    }
}
