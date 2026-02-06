package io.ktor.utils.io;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteBufferChannel", f = "ByteBufferChannel.kt", l = {608}, m = "readFullySuspend")
final class ByteBufferChannel$readFullySuspend$2 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$readFullySuspend$2(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super ByteBufferChannel$readFullySuspend$2> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ByteBufferChannel$readFullySuspend$2 byteBufferChannel$readFullySuspend$2;
        int i;
        C7750eyd3OXAZgV eyd3oxazgv;
        int i2;
        ByteBufferChannel$readFullySuspend$2 byteBufferChannel$readFullySuspend$22;
        HISPj7KHQ7 hISPj7KHQ7;
        int i3;
        ByteBufferChannel$readFullySuspend$2 byteBufferChannel$readFullySuspend$23;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        HISPj7KHQ7 hISPj7KHQ72 = this.this$0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = HISPj7KHQ7.Wja3o2vx62;
        hISPj7KHQ72.getClass();
        int i4 = this.label;
        if ((i4 & Integer.MIN_VALUE) != 0) {
            this.label = i4 - Integer.MIN_VALUE;
            byteBufferChannel$readFullySuspend$2 = this;
        } else {
            byteBufferChannel$readFullySuspend$2 = new ByteBufferChannel$readFullySuspend$2(hISPj7KHQ72, this);
        }
        Object obj2 = byteBufferChannel$readFullySuspend$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = byteBufferChannel$readFullySuspend$2.label;
        if (i5 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            i2 = 0;
            eyd3oxazgv = null;
            byteBufferChannel$readFullySuspend$22 = byteBufferChannel$readFullySuspend$2;
            hISPj7KHQ7 = hISPj7KHQ72;
            i = 0;
            if (eyd3oxazgv.cWbN6pumKk() > eyd3oxazgv.OooO0O0() || i >= i2) {
                return Unit.INSTANCE;
            }
            byteBufferChannel$readFullySuspend$22.L$0 = hISPj7KHQ7;
            byteBufferChannel$readFullySuspend$22.L$1 = eyd3oxazgv;
            byteBufferChannel$readFullySuspend$22.I$0 = i2;
            byteBufferChannel$readFullySuspend$22.I$1 = i;
            byteBufferChannel$readFullySuspend$22.label = 1;
            Object OoooooO = hISPj7KHQ7.OoooooO(1, byteBufferChannel$readFullySuspend$22);
            if (OoooooO == coroutineSingletons) {
                return coroutineSingletons;
            }
            i3 = i2;
            byteBufferChannel$readFullySuspend$23 = byteBufferChannel$readFullySuspend$22;
            obj2 = OoooooO;
            return coroutineSingletons;
        } else if (i5 == 1) {
            i = byteBufferChannel$readFullySuspend$2.I$1;
            int i6 = byteBufferChannel$readFullySuspend$2.I$0;
            eyd3oxazgv = (C7750eyd3OXAZgV) byteBufferChannel$readFullySuspend$2.L$1;
            Wja3o2vx62.Wja3o2vx62(obj2);
            i3 = i6;
            byteBufferChannel$readFullySuspend$23 = byteBufferChannel$readFullySuspend$2;
            hISPj7KHQ7 = (HISPj7KHQ7) byteBufferChannel$readFullySuspend$2.L$0;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C7750eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        int i7 = i3;
        if (((Boolean) obj2).booleanValue()) {
            i += HISPj7KHQ7.OoooOOO(hISPj7KHQ7, eyd3oxazgv2, i7 - i, 2);
            byteBufferChannel$readFullySuspend$22 = byteBufferChannel$readFullySuspend$23;
            i2 = i7;
            eyd3oxazgv = eyd3oxazgv2;
            if (eyd3oxazgv.cWbN6pumKk() > eyd3oxazgv.OooO0O0()) {
            }
            return Unit.INSTANCE;
        }
        throw new ClosedReceiveChannelException("Unexpected EOF: expected " + (i7 - i) + " more bytes");
    }
}
