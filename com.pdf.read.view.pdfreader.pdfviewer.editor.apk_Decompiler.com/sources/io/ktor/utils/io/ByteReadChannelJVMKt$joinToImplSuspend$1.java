package io.ktor.utils.io;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteReadChannelJVMKt", f = "ByteReadChannelJVM.kt", l = {267}, m = "joinToImplSuspend")
final class ByteReadChannelJVMKt$joinToImplSuspend$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    public ByteReadChannelJVMKt$joinToImplSuspend$1(C9872eyd3OXAZgV<? super ByteReadChannelJVMKt$joinToImplSuspend$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        cWbN6pumKk cwbn6pumkk;
        boolean z;
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.L$0 = null;
            z = false;
            this.Z$0 = false;
            this.label = 1;
            if (DxDJysLV5r.BsUTWEAMAI((R7N8DF4OVS) null, (cWbN6pumKk) null, Long.MAX_VALUE, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cwbn6pumkk = null;
        } else if (i == 1) {
            z = this.Z$0;
            cwbn6pumkk = (cWbN6pumKk) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (z) {
            SJowARcXwM.OooO(cwbn6pumkk);
        } else {
            cwbn6pumkk.flush();
        }
        return Unit.INSTANCE;
    }
}
