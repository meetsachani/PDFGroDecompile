package oOOO0O0O.oO000O0O;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class OooOOOO implements Function1 {
    public final /* synthetic */ C7204OooOOOo o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C7206OooOOo0 o0000OOO;

    public /* synthetic */ OooOOOO(C7204OooOOOo oooOOOo, C7206OooOOo0 oooOOo0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOOOo;
        this.o0000OOO = oooOOo0;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return C7206OooOOo0.HISPj7KHQ7(this.o0000OOO, this.o0000OO, (View) obj);
            case 1:
                C8255OooO0o0.OooOOO0((View) obj, "it");
                C7204OooOOOo oooOOOo = this.o0000OO;
                if (oooOOOo != null) {
                    oooOOOo.onDiscard();
                }
                this.o0000OOO.dismiss();
                return Unit.INSTANCE;
            default:
                C8255OooO0o0.OooOOO0((View) obj, "it");
                C7204OooOOOo oooOOOo2 = this.o0000OO;
                if (oooOOOo2 != null) {
                    oooOOOo2.onContinueEditing();
                }
                this.o0000OOO.dismiss();
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ OooOOOO(C7206OooOOo0 oooOOo0, C7204OooOOOo oooOOOo) {
        this.o0000OO0 = 0;
        this.o0000OOO = oooOOo0;
        this.o0000OO = oooOOOo;
    }
}
