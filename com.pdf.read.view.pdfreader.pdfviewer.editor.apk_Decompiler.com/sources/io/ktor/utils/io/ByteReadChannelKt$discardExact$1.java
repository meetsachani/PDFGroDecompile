package io.ktor.utils.io;

import java.io.EOFException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteReadChannelKt", f = "ByteReadChannel.kt", l = {232}, m = "discardExact")
final class ByteReadChannelKt$discardExact$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;

    public ByteReadChannelKt$discardExact$1(C9872eyd3OXAZgV<? super ByteReadChannelKt$discardExact$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ByteReadChannelKt$discardExact$1 byteReadChannelKt$discardExact$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            byteReadChannelKt$discardExact$1 = this;
        } else {
            byteReadChannelKt$discardExact$1 = new ByteReadChannelKt$discardExact$1(this);
        }
        Object obj2 = byteReadChannelKt$discardExact$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = byteReadChannelKt$discardExact$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            byteReadChannelKt$discardExact$1.J$0 = 0;
            byteReadChannelKt$discardExact$1.label = 1;
            throw null;
        } else if (i2 == 1) {
            long j = byteReadChannelKt$discardExact$1.J$0;
            Wja3o2vx62.Wja3o2vx62(obj2);
            if (((Number) obj2).longValue() == j) {
                return Unit.INSTANCE;
            }
            throw new EOFException(C0810OooO0o.OooO0oO("Unable to discard ", " bytes", j));
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
