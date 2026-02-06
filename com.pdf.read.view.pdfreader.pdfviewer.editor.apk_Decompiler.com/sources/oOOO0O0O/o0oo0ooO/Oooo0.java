package oOOO0O0O.o0oo0OOO;

import com.inmobi.media.C5790e0;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;

public final /* synthetic */ class Oooo0 implements Runnable {
    public final /* synthetic */ Function0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Oooo0(Function0 function0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function0;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C5790e0.a(this.o0000OO);
                return;
            case 1:
                C5790e0.b(this.o0000OO);
                return;
            case 2:
                Function0 function0 = this.o0000OO;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 3:
                C7756OooOOOo.m4417runOnUiThread$lambda0(this.o0000OO);
                return;
            default:
                C7756OooOOOo.m4418runOnUiThread$lambda1(this.o0000OO);
                return;
        }
    }
}
