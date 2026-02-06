package androidx.lifecycle;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class BlockRunner<T> {
    /* access modifiers changed from: private */
    public final Function2<LiveDataScope<T>, C9872eyd3OXAZgV<? super Unit>, Object> block;
    private C8395OoooOoO cancellationJob;
    /* access modifiers changed from: private */
    public final CoroutineLiveData<T> liveData;
    /* access modifiers changed from: private */
    public final Function0<Unit> onDone;
    /* access modifiers changed from: private */
    public C8395OoooOoO runningJob;
    private final C8365OooOo0 scope;
    /* access modifiers changed from: private */
    public final long timeoutInMs;

    public BlockRunner(CoroutineLiveData<T> coroutineLiveData, Function2<? super LiveDataScope<T>, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, long j, C8365OooOo0 oooOo0, Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(coroutineLiveData, "liveData");
        C8255OooO0o0.OooOOO0(function2, "block");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        C8255OooO0o0.OooOOO0(function0, "onDone");
        this.liveData = coroutineLiveData;
        this.block = function2;
        this.timeoutInMs = j;
        this.scope = oooOo0;
        this.onDone = function0;
    }

    public final void cancel() {
        if (this.cancellationJob == null) {
            C8365OooOo0 oooOo0 = this.scope;
            int i = C8374OooOooO.HISPj7KHQ7;
            this.cancellationJob = HISPj7KHQ7.SJowARcXwM(oooOo0, C8562OooO0oo.HISPj7KHQ7.OooO0O0(), (CoroutineStart) null, new BlockRunner$cancel$1(this, (C9872eyd3OXAZgV<? super BlockRunner$cancel$1>) null), 2);
            return;
        }
        throw new IllegalStateException("Cancel call cannot happen without a maybeRun".toString());
    }

    public final void maybeRun() {
        C8395OoooOoO ooooOoO = this.cancellationJob;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
        this.cancellationJob = null;
        if (this.runningJob == null) {
            this.runningJob = HISPj7KHQ7.SJowARcXwM(this.scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new BlockRunner$maybeRun$1(this, (C9872eyd3OXAZgV<? super BlockRunner$maybeRun$1>) null), 3);
        }
    }
}
