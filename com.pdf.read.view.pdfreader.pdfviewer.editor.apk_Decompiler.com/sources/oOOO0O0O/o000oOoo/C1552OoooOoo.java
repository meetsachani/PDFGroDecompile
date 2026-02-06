package oOOO0O0O.o000Oooo;

import android.animation.Animator;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Interpolator;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.lang.ref.WeakReference;
import oOOO0O0O.OooO.SJowARcXwM;
import oOOO0O0O.o0oo0OOO.C6552Oooo00O;

/* renamed from: oOOO0O0O.o000Oooo.OoooOoo  reason: case insensitive filesystem */
public final class C1552OoooOoo {
    private final WeakReference<View> mView;

    public C1552OoooOoo(View view) {
        this.mView = new WeakReference<>(view);
    }

    public final void BsUTWEAMAI() {
        View view = this.mView.get();
        if (view != null) {
            view.animate().scaleX(1.0f);
        }
    }

    public final void DxDJysLV5r() {
        View view = this.mView.get();
        if (view != null) {
            view.animate().rotation(0.0f);
        }
    }

    public final void HISPj7KHQ7(float f) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void OooO00o(long j) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
    }

    public final void OooO0O0(eyd3OXAZgV eyd3oxazgv) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().setUpdateListener(eyd3oxazgv != null ? new C6552Oooo00O(view, 2, eyd3oxazgv) : null);
        }
    }

    public final void OooO0OO() {
        View view = this.mView.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public final void OooO0Oo(float f) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().translationX(f);
        }
    }

    public final void OooO0o(float f) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().translationZ(f);
        }
    }

    public final void OooO0o0(float f) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }

    public final void OyIbF7L6XB(C1553Ooooo00 ooooo00) {
        View view = this.mView.get();
        if (view == null) {
            return;
        }
        if (ooooo00 != null) {
            view.animate().setListener(new SJowARcXwM(3, (KeyEvent.Callback) view, (Object) ooooo00));
        } else {
            view.animate().setListener((Animator.AnimatorListener) null);
        }
    }

    public final void R7N8DF4OVS() {
        View view = this.mView.get();
        if (view != null) {
            view.animate().scaleY(1.0f);
        }
    }

    public final void SJowARcXwM(Interpolator interpolator) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
    }

    public final void Wja3o2vx62() {
        View view = this.mView.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void cWbN6pumKk(long j) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final long eyd3OXAZgV() {
        View view = this.mView.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0;
    }
}
