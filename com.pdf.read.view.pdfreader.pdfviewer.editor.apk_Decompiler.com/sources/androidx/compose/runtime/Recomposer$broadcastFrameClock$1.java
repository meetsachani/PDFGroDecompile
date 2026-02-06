package androidx.compose.runtime;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;

final class Recomposer$broadcastFrameClock$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$broadcastFrameClock$1(C0347OooO0o0 oooO0o0) {
        super(0);
        this.this$0 = oooO0o0;
    }

    public final void invoke() {
        C8346OooO00o Oooo;
        Object OooOo0o = this.this$0.stateLock;
        C0347OooO0o0 oooO0o0 = this.this$0;
        synchronized (OooOo0o) {
            Oooo = oooO0o0.Oooo();
            if (((Recomposer$State) ((C7031OooOo0o) oooO0o0._state).getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                throw eyd3OXAZgV.HISPj7KHQ7("Recomposer shutdown; frame clock awaiter will never resume", oooO0o0.closeCause);
            }
        }
        if (Oooo != null) {
            Oooo.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }
}
