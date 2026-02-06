package io.ktor.utils.io;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteWriteChannelKt", f = "ByteWriteChannel.kt", l = {202, 202}, m = "writePacketSuspend")
final class ByteWriteChannelKt$writePacketSuspend$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ByteWriteChannelKt$writePacketSuspend$1(C9872eyd3OXAZgV<? super ByteWriteChannelKt$writePacketSuspend$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        C7738DxDJysLV5r dxDJysLV5r;
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i != 0) {
            if (i == 1) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.L$1;
                dxDJysLV5r = (C7738DxDJysLV5r) this.L$0;
                try {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    C7737BsUTWEAMAI o000000 = dxDJysLV5r.o000000();
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (cwbn6pumkk.OooO0oo(o000000, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    dxDJysLV5r.close();
                    throw th;
                }
            } else if (i == 2) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
        Wja3o2vx62.Wja3o2vx62(obj);
        C7738DxDJysLV5r dxDJysLV5r2 = new C7738DxDJysLV5r();
        try {
            this.L$0 = dxDJysLV5r2;
            this.L$1 = null;
            this.label = 1;
            throw null;
        } catch (Throwable th3) {
            dxDJysLV5r = dxDJysLV5r2;
            th = th3;
            dxDJysLV5r.close();
            throw th;
        }
    }
}
