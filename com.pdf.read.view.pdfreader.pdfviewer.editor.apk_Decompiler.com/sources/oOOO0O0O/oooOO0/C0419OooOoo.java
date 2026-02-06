package oOOO0O0O.OooOO0;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: oOOO0O0O.OooOO0.OooOoo  reason: case insensitive filesystem */
public final class C0419OooOoo implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    private final Runnable mRunnable;
    private final View mView;
    private ViewTreeObserver mViewTreeObserver;

    public C0419OooOoo(View view, Runnable runnable) {
        this.mView = view;
        this.mViewTreeObserver = view.getViewTreeObserver();
        this.mRunnable = runnable;
    }

    public static void HISPj7KHQ7(View view, Runnable runnable) {
        C0419OooOoo oooOoo = new C0419OooOoo(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(oooOoo);
        view.addOnAttachStateChangeListener(oooOoo);
    }

    public final boolean onPreDraw() {
        (this.mViewTreeObserver.isAlive() ? this.mViewTreeObserver : this.mView.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.mView.removeOnAttachStateChangeListener(this);
        this.mRunnable.run();
        return true;
    }

    public final void onViewAttachedToWindow(View view) {
        this.mViewTreeObserver = view.getViewTreeObserver();
    }

    public final void onViewDetachedFromWindow(View view) {
        (this.mViewTreeObserver.isAlive() ? this.mViewTreeObserver : this.mView.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.mView.removeOnAttachStateChangeListener(this);
    }
}
