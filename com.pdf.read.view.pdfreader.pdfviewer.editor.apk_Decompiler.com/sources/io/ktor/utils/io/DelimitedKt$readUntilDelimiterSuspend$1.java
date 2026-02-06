package io.ktor.utils.io;

import java.nio.ByteBuffer;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.DelimitedKt", f = "Delimited.kt", l = {81, 113}, m = "readUntilDelimiterSuspend")
final class DelimitedKt$readUntilDelimiterSuspend$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public DelimitedKt$readUntilDelimiterSuspend$1(C9872eyd3OXAZgV<? super DelimitedKt$readUntilDelimiterSuspend$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        DelimitedKt$readUntilDelimiterSuspend$1 delimitedKt$readUntilDelimiterSuspend$1;
        int i;
        int i2;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            delimitedKt$readUntilDelimiterSuspend$1 = this;
        } else {
            delimitedKt$readUntilDelimiterSuspend$1 = new DelimitedKt$readUntilDelimiterSuspend$1(this);
        }
        Object obj2 = delimitedKt$readUntilDelimiterSuspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = delimitedKt$readUntilDelimiterSuspend$1.label;
        if (i4 != 0) {
            if (i4 == 1) {
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) delimitedKt$readUntilDelimiterSuspend$1.L$2;
                ByteBuffer byteBuffer = (ByteBuffer) delimitedKt$readUntilDelimiterSuspend$1.L$1;
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) delimitedKt$readUntilDelimiterSuspend$1.L$0;
                Wja3o2vx62.Wja3o2vx62(obj2);
                i = ((Number) obj2).intValue();
                if (i <= 0 || !r7n8df4ovs.Wja3o2vx62() || ref$BooleanRef.element) {
                    if (i == 0 && r7n8df4ovs.OooOo0O()) {
                        i = -1;
                    }
                    return new Integer(i);
                }
                delimitedKt$readUntilDelimiterSuspend$1.L$0 = null;
                delimitedKt$readUntilDelimiterSuspend$1.L$1 = null;
                delimitedKt$readUntilDelimiterSuspend$1.L$2 = null;
                delimitedKt$readUntilDelimiterSuspend$1.I$0 = i;
                delimitedKt$readUntilDelimiterSuspend$1.label = 2;
                Object OoooOOo = ((HISPj7KHQ7) r7n8df4ovs).OoooOOo(byteBuffer, delimitedKt$readUntilDelimiterSuspend$1);
                if (OoooOOo == coroutineSingletons) {
                    return coroutineSingletons;
                }
                int i5 = i;
                obj2 = OoooOOo;
                i2 = i5;
            } else if (i4 == 2) {
                i2 = delimitedKt$readUntilDelimiterSuspend$1.I$0;
                Wja3o2vx62.Wja3o2vx62(obj2);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int intValue = ((Number) obj2).intValue();
            if (intValue < 0) {
                intValue = 0;
            }
            i = intValue + i2;
            return new Integer(i);
        }
        Wja3o2vx62.Wja3o2vx62(obj2);
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
