package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class FutureKt$asDeferred$2 extends Lambda implements Function2<Object, Throwable, Object> {
    final /* synthetic */ C8345OooO $result;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FutureKt$asDeferred$2(C8345OooO oooO) {
        super(2);
        this.$result = oooO;
    }

    public final Object invoke(Object obj, Throwable th) {
        boolean z;
        if (th == null) {
            try {
                z = ((C8354OooOO0) this.$result).OoooOOO(obj);
            } catch (Throwable th2) {
                C9591OooOO0o.OooOo0o(EmptyCoroutineContext.INSTANCE, th2);
                return Unit.INSTANCE;
            }
        } else {
            C8345OooO oooO = this.$result;
            CompletionException completionException = th instanceof CompletionException ? (CompletionException) th : null;
            if (completionException != null) {
                Throwable cause = completionException.getCause();
                if (cause != null) {
                    th = cause;
                }
            }
            z = ((C8354OooOO0) oooO).Ooooooo(th);
        }
        return Boolean.valueOf(z);
    }
}
