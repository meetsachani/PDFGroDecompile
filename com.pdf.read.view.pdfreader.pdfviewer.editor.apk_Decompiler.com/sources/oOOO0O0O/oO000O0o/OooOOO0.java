package oOOO0O0O.oO000O0O;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class OooOOO0 implements Function1 {
    public final /* synthetic */ OooOOO o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooOOO0(OooOOO oooOOO, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOOO;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                View view = (View) obj;
                this.o0000OO.dismiss();
                return Unit.INSTANCE;
            default:
                return OooOOO.DxDJysLV5r(this.o0000OO, (View) obj);
        }
    }
}
