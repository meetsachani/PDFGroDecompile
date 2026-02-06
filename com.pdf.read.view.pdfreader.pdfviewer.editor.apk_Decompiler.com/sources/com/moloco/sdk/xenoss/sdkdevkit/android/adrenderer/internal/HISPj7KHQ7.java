package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;

public final class HISPj7KHQ7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ C8524OooO0o0 o0000OO0;

    public HISPj7KHQ7(C8524OooO0o0 oooO0o0) {
        this.o0000OO0 = oooO0o0;
    }

    public final void onViewAttachedToWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "p0");
        ((C8529R7N8DF4OVS) this.o0000OO0).SJowARcXwM(Boolean.TRUE);
    }

    public final void onViewDetachedFromWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "p0");
        ((C8529R7N8DF4OVS) this.o0000OO0).SJowARcXwM(Boolean.FALSE);
    }
}
