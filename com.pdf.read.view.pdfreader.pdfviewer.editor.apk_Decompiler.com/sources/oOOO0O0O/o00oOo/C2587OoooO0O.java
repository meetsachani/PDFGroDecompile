package oOOO0O0O.o00Ooo;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo.OoooO0O  reason: case insensitive filesystem */
public final class C2587OoooO0O implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
    private boolean isListeningToGlobalLayout;
    private final Function0<Unit> onGlobalLayoutCallback;
    private final View view;

    public C2587OoooO0O(View view2, Function0 function0) {
        C8255OooO0o0.OooOOO0(view2, "view");
        this.view = view2;
        this.onGlobalLayoutCallback = function0;
        view2.addOnAttachStateChangeListener(this);
        if (!this.isListeningToGlobalLayout && view2.isAttachedToWindow()) {
            view2.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.isListeningToGlobalLayout = true;
        }
    }

    public final void HISPj7KHQ7() {
        if (this.isListeningToGlobalLayout) {
            this.view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.isListeningToGlobalLayout = false;
        }
        this.view.removeOnAttachStateChangeListener(this);
    }

    public final void onGlobalLayout() {
        this.onGlobalLayoutCallback.invoke();
    }

    public final void onViewAttachedToWindow(View view2) {
        C8255OooO0o0.OooOOO0(view2, "p0");
        if (!this.isListeningToGlobalLayout && this.view.isAttachedToWindow()) {
            this.view.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.isListeningToGlobalLayout = true;
        }
    }

    public final void onViewDetachedFromWindow(View view2) {
        C8255OooO0o0.OooOOO0(view2, "p0");
        if (this.isListeningToGlobalLayout) {
            this.view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.isListeningToGlobalLayout = false;
        }
    }
}
