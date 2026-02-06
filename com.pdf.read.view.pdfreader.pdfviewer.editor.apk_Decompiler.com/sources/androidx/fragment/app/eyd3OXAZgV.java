package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.Oooo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class eyd3OXAZgV implements Runnable {
    public final /* synthetic */ Oooo0 o0000OO;
    public final /* synthetic */ List o0000OO0;
    public final /* synthetic */ R7N8DF4OVS o0000OOO;

    public /* synthetic */ eyd3OXAZgV(ArrayList arrayList, Oooo0 oooo0, R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO0 = arrayList;
        this.o0000OO = oooo0;
        this.o0000OOO = r7n8df4ovs;
    }

    public final void run() {
        List list = this.o0000OO0;
        C8255OooO0o0.OooOOO0(list, "$awaitingContainerChanges");
        Oooo0 oooo0 = this.o0000OO;
        C8255OooO0o0.OooOOO0(oooo0, "$operation");
        C8255OooO0o0.OooOOO0(this.o0000OOO, "this$0");
        if (list.contains(oooo0)) {
            list.remove(oooo0);
            View view = oooo0.R7N8DF4OVS().mView;
            SpecialEffectsController$Operation$State BsUTWEAMAI = oooo0.BsUTWEAMAI();
            C8255OooO0o0.OooOO0o(view, "view");
            BsUTWEAMAI.applyState(view);
        }
    }
}
