package androidx.compose.runtime;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO00o implements C3055OoooooO {
    private C8395OoooOoO job;
    private final C8365OooOo0 scope;
    private final Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> task;

    public OooO00o(C9869SJowARcXwM sJowARcXwM, Function2 function2) {
        this.task = function2;
        this.scope = C6887OooO0oo.HISPj7KHQ7(sJowARcXwM);
    }

    public final void DxDJysLV5r() {
        C8395OoooOoO ooooOoO = this.job;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62(new LeftCompositionCancellationException());
        }
        this.job = null;
    }

    public final void HISPj7KHQ7() {
        C8395OoooOoO ooooOoO = this.job;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62(eyd3OXAZgV.HISPj7KHQ7("Old job was still running!", (Throwable) null));
        }
        this.job = HISPj7KHQ7.SJowARcXwM(this.scope, (C9869SJowARcXwM) null, (CoroutineStart) null, this.task, 3);
    }

    public final void Wja3o2vx62() {
        C8395OoooOoO ooooOoO = this.job;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62(new LeftCompositionCancellationException());
        }
        this.job = null;
    }
}
