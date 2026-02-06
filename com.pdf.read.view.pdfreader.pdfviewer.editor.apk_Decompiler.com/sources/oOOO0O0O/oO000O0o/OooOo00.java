package oOOO0O0O.oO000O0O;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class OooOo00 implements Function1 {
    public final /* synthetic */ C7208OooOo0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooOo00(C7208OooOo0 oooOo0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOo0;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                View view = (View) obj;
                this.o0000OO.dismiss();
                return Unit.INSTANCE;
            default:
                return C7208OooOo0.OooO0oo(this.o0000OO, (View) obj);
        }
    }
}
