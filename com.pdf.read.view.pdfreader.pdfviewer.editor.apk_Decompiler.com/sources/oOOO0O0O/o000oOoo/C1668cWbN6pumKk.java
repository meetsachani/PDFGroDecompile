package oOOO0O0O.o000oOoO;

import android.net.Uri;
import android.os.Bundle;

/* renamed from: oOOO0O0O.o000oOoO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1668cWbN6pumKk implements Runnable {
    public final /* synthetic */ Uri o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ Bundle o0000OOo;
    public final /* synthetic */ C1652OooO00o o0000Oo0;

    public C1668cWbN6pumKk(C1652OooO00o oooO00o, int i, Uri uri, boolean z, Bundle bundle) {
        this.o0000Oo0 = oooO00o;
        this.o0000OO0 = i;
        this.o0000OO = uri;
        this.o0000OOO = z;
        this.o0000OOo = bundle;
    }

    public final void run() {
        this.o0000Oo0.o0000OO0.onRelationshipValidationResult(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo);
    }
}
