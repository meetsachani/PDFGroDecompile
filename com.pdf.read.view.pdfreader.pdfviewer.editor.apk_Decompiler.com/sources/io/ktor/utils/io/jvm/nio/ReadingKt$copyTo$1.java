package io.ktor.utils.io.jvm.nio;

import io.ktor.utils.io.HISPj7KHQ7;
import java.nio.channels.ReadableByteChannel;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.jvm.nio.ReadingKt", f = "Reading.kt", l = {42}, m = "copyTo")
final class ReadingKt$copyTo$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ReadingKt$copyTo$1(C9872eyd3OXAZgV<? super ReadingKt$copyTo$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HISPj7KHQ7 hISPj7KHQ7;
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            new ReadingKt$copyTo$copy$1(0, new Ref$LongRef(), (ReadableByteChannel) null, new Ref$BooleanRef());
            throw null;
        } else if (i == 1) {
            int i2 = this.I$0;
            long j = this.J$0;
            Function1 function1 = (Function1) this.L$3;
            Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.L$2;
            Ref$LongRef ref$LongRef = (Ref$LongRef) this.L$1;
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            do {
                if (i2 != 0) {
                    cwbn6pumkk.flush();
                }
                long j2 = ref$LongRef.element;
                if (j2 >= j || ref$BooleanRef.element) {
                    return new Long(j2);
                }
                this.L$0 = cwbn6pumkk;
                this.L$1 = ref$LongRef;
                this.L$2 = ref$BooleanRef;
                this.L$3 = function1;
                this.J$0 = j;
                this.I$0 = i2;
                this.label = 1;
                hISPj7KHQ7 = (HISPj7KHQ7) cwbn6pumkk;
                hISPj7KHQ7.getClass();
            } while (HISPj7KHQ7.o000000O(hISPj7KHQ7, 1, function1, this) != coroutineSingletons);
            return coroutineSingletons;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
