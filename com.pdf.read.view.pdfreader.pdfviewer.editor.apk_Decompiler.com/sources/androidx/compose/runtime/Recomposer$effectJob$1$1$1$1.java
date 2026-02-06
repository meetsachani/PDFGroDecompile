package androidx.compose.runtime;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;

public final class Recomposer$effectJob$1$1$1$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Throwable $throwable;
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$effectJob$1$1$1$1(C0347OooO0o0 oooO0o0, Throwable th) {
        super(1);
        this.this$0 = oooO0o0;
        this.$throwable = th;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Object OooOo0o = this.this$0.stateLock;
        C0347OooO0o0 oooO0o0 = this.this$0;
        Throwable th2 = this.$throwable;
        synchronized (OooOo0o) {
            if (th2 == null) {
                th2 = null;
            } else if (th != null) {
                try {
                    if (th instanceof CancellationException) {
                        th = null;
                    }
                    if (th != null) {
                        C6887OooO0oo.OooO0O0(th2, th);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            oooO0o0.closeCause = th2;
            ((C7031OooOo0o) oooO0o0._state).OooO0Oo(Recomposer$State.ShutDown);
            Unit unit = Unit.INSTANCE;
        }
    }
}
