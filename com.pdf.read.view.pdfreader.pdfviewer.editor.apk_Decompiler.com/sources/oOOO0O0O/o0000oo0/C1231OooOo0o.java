package oOOO0O0O.o0000Oo0;

import android.view.Choreographer;
import androidx.compose.runtime.cWbN6pumKk;
import androidx.compose.ui.platform.SJowARcXwM;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;

/* renamed from: oOOO0O0O.o0000Oo0.OooOo0o  reason: case insensitive filesystem */
public final class C1231OooOo0o implements Choreographer.FrameCallback {
    public final /* synthetic */ C8346OooO00o o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;
    public final /* synthetic */ Function1 o0000OOO;

    public C1231OooOo0o(Function1 function1, C8347OooO0O0 oooO0O0) {
        this.o0000OO = oooO0O0;
        this.o0000OOO = function1;
    }

    public final void doFrame(long j) {
        Object obj;
        Object obj2;
        C8346OooO00o oooO00o = this.o0000OO;
        Function1 function1 = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                try {
                    obj = Result.m4391constructorimpl(function1.invoke(Long.valueOf(j)));
                } catch (Throwable th) {
                    obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
                }
                oooO00o.resumeWith(obj);
                return;
            default:
                cWbN6pumKk cwbn6pumkk = cWbN6pumKk.o0000OO0;
                try {
                    obj2 = Result.m4391constructorimpl(function1.invoke(Long.valueOf(j)));
                } catch (Throwable th2) {
                    obj2 = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th2));
                }
                oooO00o.resumeWith(obj2);
                return;
        }
    }

    public C1231OooOo0o(C8347OooO0O0 oooO0O0, SJowARcXwM sJowARcXwM, Function1 function1) {
        this.o0000OO = oooO0O0;
        this.o0000OOO = function1;
    }
}
