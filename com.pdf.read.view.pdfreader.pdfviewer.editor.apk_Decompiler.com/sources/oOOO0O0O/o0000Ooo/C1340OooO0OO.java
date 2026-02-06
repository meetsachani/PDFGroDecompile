package oOOO0O0O.o0000oOo;

import android.util.Log;
import oOOO0O0O.oO0oOoO0.C8361OooOOo;
import oOOO0O0O.oOo00OoO.C9865HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

/* renamed from: oOOO0O0O.o0000oOo.OooO0OO  reason: case insensitive filesystem */
public final class C1340OooO0OO extends C9865HISPj7KHQ7 implements C8361OooOOo {
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1340OooO0OO(C9871cWbN6pumKk cwbn6pumkk, int i) {
        super(cwbn6pumkk);
        this.o0000OO0 = i;
    }

    private final void OooO0O0(C9869SJowARcXwM sJowARcXwM, Throwable th) {
    }

    private final void OooOoOO(C9869SJowARcXwM sJowARcXwM, Throwable th) {
    }

    public final void Oooo00O(C9869SJowARcXwM sJowARcXwM, Throwable th) {
        switch (this.o0000OO0) {
            case 0:
            case 1:
                return;
            case 2:
                th.printStackTrace();
                return;
            case 3:
                Log.e("App", "Coroutine error", th);
                return;
            case 4:
                th.printStackTrace();
                return;
            default:
                th.printStackTrace();
                return;
        }
    }
}
