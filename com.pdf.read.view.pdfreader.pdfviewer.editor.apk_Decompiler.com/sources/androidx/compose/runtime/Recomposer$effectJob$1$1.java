package androidx.compose.runtime;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;

final class Recomposer$effectJob$1$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$effectJob$1$1(C0347OooO0o0 oooO0o0) {
        super(1);
        this.this$0 = oooO0o0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        C8346OooO00o oooO00o;
        CancellationException HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7("Recomposer effect job completed", th);
        Object OooOo0o = this.this$0.stateLock;
        C0347OooO0o0 oooO0o0 = this.this$0;
        synchronized (OooOo0o) {
            try {
                C8395OoooOoO OooOo00 = oooO0o0.runnerJob;
                oooO00o = null;
                if (OooOo00 != null) {
                    ((C7031OooOo0o) oooO0o0._state).OooO0Oo(Recomposer$State.ShuttingDown);
                    if (!oooO0o0.isClosed) {
                        OooOo00.Wja3o2vx62(HISPj7KHQ7);
                    } else if (oooO0o0.workContinuation != null) {
                        oooO00o = oooO0o0.workContinuation;
                    }
                    oooO0o0.workContinuation = null;
                    OooOo00.Oooo000(new Recomposer$effectJob$1$1$1$1(oooO0o0, th));
                } else {
                    oooO0o0.closeCause = HISPj7KHQ7;
                    ((C7031OooOo0o) oooO0o0._state).OooO0Oo(Recomposer$State.ShutDown);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (oooO00o != null) {
            oooO00o.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }
}
