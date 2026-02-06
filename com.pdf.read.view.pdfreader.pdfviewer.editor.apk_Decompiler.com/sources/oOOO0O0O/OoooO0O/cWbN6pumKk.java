package oOOO0O0O.OooOo0O;

import android.animation.Animator;
import android.view.KeyEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import oOOO0O0O.OooO.SJowARcXwM;

public final class cWbN6pumKk {
    private static final String TAG = "ViewAnimatorCompat";
    private WeakReference<View> mView;

    public cWbN6pumKk(View view) {
        this.mView = new WeakReference<>(view);
    }

    public final void HISPj7KHQ7(float f) {
        View view = this.mView.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void Wja3o2vx62() {
        View view = this.mView.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void eyd3OXAZgV(SJowARcXwM sJowARcXwM) {
        View view = this.mView.get();
        if (view == null) {
            return;
        }
        if (sJowARcXwM != null) {
            view.animate().setListener(new SJowARcXwM(2, (KeyEvent.Callback) view, (Object) sJowARcXwM));
        } else {
            view.animate().setListener((Animator.AnimatorListener) null);
        }
    }
}
