package com.moloco.sdk.internal.publisher;

import android.view.MotionEvent;
import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.OooOO0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class OooO implements View.OnTouchListener {
    public final /* synthetic */ OooOO0 o0000OO;
    public final /* synthetic */ C6888OooOO0o o0000OO0;
    public final /* synthetic */ C8487OoooO o0000OOO;

    public /* synthetic */ OooO(C6888OooOO0o oooOO0o, OooOO0 oooOO0, C7028OooOOoo oooOOoo) {
        this.o0000OO0 = oooOO0o;
        this.o0000OO = oooOO0;
        this.o0000OOO = oooOOoo;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C6888OooOO0o oooOO0o = this.o0000OO0;
        C8255OooO0o0.OooOOO0(oooOO0o, "this$0");
        OooOO0 oooOO0 = this.o0000OO;
        C8255OooO0o0.OooOOO0(oooOO0, "$this_apply");
        C8487OoooO ooooO = this.o0000OOO;
        C8255OooO0o0.OooOOO0(ooooO, "$clickthroughFlow");
        HISPj7KHQ7.SJowARcXwM(oooOO0o.o0000oo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new m$k(motionEvent, oooOO0, oooOO0o, ooooO, (C9872eyd3OXAZgV<? super m$k>) null), 3);
        return false;
    }
}
