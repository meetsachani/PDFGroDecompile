package oOOO0O0O.o00ooo0;

import android.content.Context;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.m;

/* renamed from: oOOO0O0O.o00ooo0.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C3428DxDJysLV5r implements Runnable {
    public final /* synthetic */ m o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ b o0000OOO;
    public final /* synthetic */ Context o0000OOo;

    public /* synthetic */ C3428DxDJysLV5r(m mVar, b bVar, Context context, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mVar;
        this.o0000OOO = bVar;
        this.o0000OOo = context;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.a(this.o0000OOO, this.o0000OOo);
                return;
            default:
                this.o0000OO.b(this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
