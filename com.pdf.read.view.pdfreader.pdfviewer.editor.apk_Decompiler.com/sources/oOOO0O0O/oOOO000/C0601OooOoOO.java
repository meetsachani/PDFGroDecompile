package oOOO0O0O.Oooo000;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.BsUTWEAMAI;
import androidx.activity.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;

/* renamed from: oOOO0O0O.Oooo000.OooOoOO  reason: case insensitive filesystem */
public final class C0601OooOoOO implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ C8524OooO0o0 o0000OO0;
    public final /* synthetic */ ViewTreeObserver.OnScrollChangedListener o0000OOO;
    public final /* synthetic */ View.OnLayoutChangeListener o0000OOo;

    public C0601OooOoOO(C8524OooO0o0 oooO0o0, View view, R7N8DF4OVS r7n8df4ovs, BsUTWEAMAI bsUTWEAMAI) {
        this.o0000OO0 = oooO0o0;
        this.o0000OO = view;
        this.o0000OOO = r7n8df4ovs;
        this.o0000OOo = bsUTWEAMAI;
    }

    public final void onViewAttachedToWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        Rect rect = new Rect();
        View view2 = this.o0000OO;
        view2.getGlobalVisibleRect(rect);
        ((C8529R7N8DF4OVS) this.o0000OO0).SJowARcXwM(rect);
        view2.getViewTreeObserver().addOnScrollChangedListener(this.o0000OOO);
        view2.addOnLayoutChangeListener(this.o0000OOo);
    }

    public final void onViewDetachedFromWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        view.getViewTreeObserver().removeOnScrollChangedListener(this.o0000OOO);
        view.removeOnLayoutChangeListener(this.o0000OOo);
    }
}
