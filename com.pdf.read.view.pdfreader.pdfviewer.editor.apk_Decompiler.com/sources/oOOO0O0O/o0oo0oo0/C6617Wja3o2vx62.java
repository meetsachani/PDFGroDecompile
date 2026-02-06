package oOOO0O0O.o0oo0oO0;

import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.c;
import java.util.List;

/* renamed from: oOOO0O0O.o0oo0oO0.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C6617Wja3o2vx62 implements Runnable {
    public final /* synthetic */ AdapterBaseInterface o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ List o0000OOo;

    public /* synthetic */ C6617Wja3o2vx62(AdapterBaseInterface adapterBaseInterface, String str, List list, int i) {
        this.o0000OO0 = i;
        this.o0000OO = adapterBaseInterface;
        this.o0000OOO = str;
        this.o0000OOo = list;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                c.a(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                c.b(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
