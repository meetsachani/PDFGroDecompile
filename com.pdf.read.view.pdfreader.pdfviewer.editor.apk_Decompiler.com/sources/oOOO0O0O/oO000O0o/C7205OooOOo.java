package oOOO0O0O.oO000O0O;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO000O0O.OooOOo  reason: case insensitive filesystem */
public final /* synthetic */ class C7205OooOOo implements Function1 {
    public final /* synthetic */ Function0 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C7207OooOOoo o0000OOO;

    public /* synthetic */ C7205OooOOo(Function0 function0, C7207OooOOoo oooOOoo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function0;
        this.o0000OOO = oooOOoo;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(view, "it");
                this.o0000OO.invoke();
                this.o0000OOO.dismiss();
                return Unit.INSTANCE;
            default:
                C8255OooO0o0.OooOOO0(view, "it");
                this.o0000OO.invoke();
                this.o0000OOO.dismiss();
                return Unit.INSTANCE;
        }
    }
}
