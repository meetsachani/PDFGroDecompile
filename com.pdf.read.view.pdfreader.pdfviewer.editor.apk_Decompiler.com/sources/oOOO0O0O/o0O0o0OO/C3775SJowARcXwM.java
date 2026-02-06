package oOOO0O0O.o0O0O0oo;

import android.util.Log;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.o0O0O0oo.SJowARcXwM  reason: case insensitive filesystem */
public final class C3775SJowARcXwM implements ViewTreeObserver.OnPreDrawListener {
    private final WeakReference<C3773OyIbF7L6XB> sizeDeterminerRef;

    public C3775SJowARcXwM(C3773OyIbF7L6XB oyIbF7L6XB) {
        this.sizeDeterminerRef = new WeakReference<>(oyIbF7L6XB);
    }

    public final boolean onPreDraw() {
        if (Log.isLoggable("ViewTarget", 2)) {
            Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
        }
        C3773OyIbF7L6XB oyIbF7L6XB = this.sizeDeterminerRef.get();
        if (oyIbF7L6XB == null) {
            return true;
        }
        oyIbF7L6XB.HISPj7KHQ7();
        return true;
    }
}
