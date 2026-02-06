package androidx.core.os;

import android.os.ProfilingResult;
import java.util.function.Consumer;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;

public final /* synthetic */ class Wja3o2vx62 implements Consumer {
    public final /* synthetic */ C8524OooO0o0 o0000OO0;

    public /* synthetic */ Wja3o2vx62(C8524OooO0o0 oooO0o0) {
        this.o0000OO0 = oooO0o0;
    }

    public final void accept(Object obj) {
        Profiling$registerForAllProfilingResults$1.invokeSuspend$lambda$0(this.o0000OO0, (ProfilingResult) obj);
    }
}
