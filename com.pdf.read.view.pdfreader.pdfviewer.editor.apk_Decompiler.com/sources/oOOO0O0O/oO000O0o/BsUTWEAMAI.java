package oOOO0O0O.oO000O0O;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class BsUTWEAMAI implements Function1 {
    public final /* synthetic */ R7N8DF4OVS o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs, int i) {
        this.o0000OO0 = i;
        this.o0000OO = r7n8df4ovs;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return R7N8DF4OVS.HISPj7KHQ7(this.o0000OO, (View) obj);
            default:
                C8255OooO0o0.OooOOO0((View) obj, "it");
                this.o0000OO.dismiss();
                return Unit.INSTANCE;
        }
    }
}
