package oOOO0O0O.o0oo0OOO;

import com.inmobi.media.C5980qa;
import com.inmobi.media.C6063wa;
import kotlin.jvm.functions.Function1;

/* renamed from: oOOO0O0O.o0oo0OOO.Oooo0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C6559Oooo0oo implements Runnable {
    public final /* synthetic */ Function1 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C6063wa o0000OOO;

    public /* synthetic */ C6559Oooo0oo(int i, C6063wa waVar, Function1 function1) {
        this.o0000OO0 = i;
        this.o0000OO = function1;
        this.o0000OOO = waVar;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C5980qa.a(this.o0000OO, this.o0000OOO);
                return;
            case 1:
                C6063wa.a(this.o0000OO, this.o0000OOO);
                return;
            default:
                C6063wa.b(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
