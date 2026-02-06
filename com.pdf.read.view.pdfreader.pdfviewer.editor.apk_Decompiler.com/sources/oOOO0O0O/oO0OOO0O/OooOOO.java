package oOOO0O0O.oO0OOO0O;

import android.content.Context;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.load.BaseAdLoader;
import java.io.File;
import oOOO0O0O.oO00o.C7400DxDJysLV5r;
import oOOO0O0O.oO00o.C7405OooO0Oo;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oOo00o0o.C9889eyd3OXAZgV;
import oOOO0O0O.oOo00o0o.OyIbF7L6XB;

public final /* synthetic */ class OooOOO implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ OooOOO(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
        this.o0000Oo0 = obj4;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                VungleInitializer.m4349init$lambda2((Context) this.o0000OO, (String) this.o0000OOO, (VungleInitializer) this.o0000OOo, (C8218SJowARcXwM) this.o0000Oo0);
                return;
            case 1:
                C9889eyd3OXAZgV.m4453onSuccess$lambda1((File) this.o0000OO, (C9889eyd3OXAZgV) this.o0000OOO, (C7405OooO0Oo) this.o0000OOo, (BaseAdLoader) this.o0000Oo0);
                return;
            case 2:
                OyIbF7L6XB.m4449onSuccess$lambda1((File) this.o0000OO, (File) this.o0000OOO, (C7449OooOo0) this.o0000OOo, (File) this.o0000Oo0);
                return;
            default:
                OyIbF7L6XB.m4448onError$lambda0((C7400DxDJysLV5r) this.o0000OO, (C7405OooO0Oo) this.o0000OOO, (C7449OooOo0) this.o0000OOo, (File) this.o0000Oo0);
                return;
        }
    }
}
