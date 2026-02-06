package io.ktor.utils.io;

import io.ktor.utils.io.core.ByteOrder;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O0oo0.OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ChannelLittleEndianKt", f = "ChannelLittleEndian.kt", l = {19}, m = "readFloat")
final class ChannelLittleEndianKt$readFloat$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public ChannelLittleEndianKt$readFloat$1(C9872eyd3OXAZgV<? super ChannelLittleEndianKt$readFloat$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ChannelLittleEndianKt$readFloat$1 channelLittleEndianKt$readFloat$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            channelLittleEndianKt$readFloat$1 = this;
        } else {
            channelLittleEndianKt$readFloat$1 = new ChannelLittleEndianKt$readFloat$1(this);
        }
        Object obj2 = channelLittleEndianKt$readFloat$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = channelLittleEndianKt$readFloat$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            channelLittleEndianKt$readFloat$1.L$0 = null;
            channelLittleEndianKt$readFloat$1.label = 1;
            throw null;
        } else if (i2 == 1) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            return OyIbF7L6XB.HISPj7KHQ7[((ByteOrder) channelLittleEndianKt$readFloat$1.L$0).ordinal()] == 1 ? obj2 : new Float(Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(((Number) obj2).floatValue()))));
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
