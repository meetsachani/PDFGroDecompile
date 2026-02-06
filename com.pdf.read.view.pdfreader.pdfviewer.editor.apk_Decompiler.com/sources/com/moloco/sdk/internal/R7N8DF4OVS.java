package com.moloco.sdk.internal;

import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS implements View.OnAttachStateChangeListener {
    public final /* synthetic */ cWbN6pumKk o0000OO;
    public final /* synthetic */ View o0000OO0;
    public final /* synthetic */ View o0000OOO;

    public R7N8DF4OVS(View view, cWbN6pumKk cwbn6pumkk, View view2) {
        this.o0000OO0 = view;
        this.o0000OO = cwbn6pumkk;
        this.o0000OOO = view2;
    }

    public final void onViewAttachedToWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        this.o0000OO0.removeOnAttachStateChangeListener(this);
        cWbN6pumKk.HISPj7KHQ7(this.o0000OOO, this.o0000OO);
    }

    public final void onViewDetachedFromWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
    }
}
