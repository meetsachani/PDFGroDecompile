package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.fragment.app.OooO0oo  reason: case insensitive filesystem */
public final class C0363OooO0oo implements View.OnAttachStateChangeListener {
    public final /* synthetic */ OooO o0000OO;
    public final /* synthetic */ OooOOO o0000OO0;

    public C0363OooO0oo(OooO oooO, OooOOO oooOOO) {
        this.o0000OO = oooO;
        this.o0000OO0 = oooOOO;
    }

    public final void onViewAttachedToWindow(View view) {
        OooOOO oooOOO = this.o0000OO0;
        Fragment OooO0O0 = oooOOO.OooO0O0();
        oooOOO.OooO0OO();
        C0366OooOOo.OooO0o((ViewGroup) OooO0O0.mView.getParent(), this.o0000OO.o0000OO0).OooO0O0();
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
