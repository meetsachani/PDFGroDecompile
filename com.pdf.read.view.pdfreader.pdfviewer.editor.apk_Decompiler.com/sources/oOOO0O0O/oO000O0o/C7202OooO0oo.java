package oOOO0O0O.oO000O0O;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO000O0O.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C7202OooO0oo implements Function1 {
    public final /* synthetic */ OooO o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7202OooO0oo(OooO oooO, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return OooO.OooO0oo(this.o0000OO, (View) obj);
            default:
                C8255OooO0o0.OooOOO0((View) obj, "it");
                OooO oooO = this.o0000OO;
                if (oooO.isShowing()) {
                    oooO.dismiss();
                }
                return Unit.INSTANCE;
        }
    }
}
