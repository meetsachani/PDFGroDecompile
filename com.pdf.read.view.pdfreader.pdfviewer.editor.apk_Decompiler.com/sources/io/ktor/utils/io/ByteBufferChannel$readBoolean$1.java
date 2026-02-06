package io.ktor.utils.io;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteBufferChannel", f = "ByteBufferChannel.kt", l = {818}, m = "readBoolean")
final class ByteBufferChannel$readBoolean$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$readBoolean$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super ByteBufferChannel$readBoolean$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ByteBufferChannel$readBoolean$1 byteBufferChannel$readBoolean$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        hISPj7KHQ7.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            byteBufferChannel$readBoolean$1 = this;
        } else {
            byteBufferChannel$readBoolean$1 = new ByteBufferChannel$readBoolean$1(hISPj7KHQ7, this);
        }
        Object obj2 = byteBufferChannel$readBoolean$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = byteBufferChannel$readBoolean$1.label;
        boolean z = true;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            byteBufferChannel$readBoolean$1.label = 1;
            obj2 = hISPj7KHQ7.OooO0OO(byteBufferChannel$readBoolean$1);
            if (obj2 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i2 == 1) {
            Wja3o2vx62.Wja3o2vx62(obj2);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Number) obj2).byteValue() == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
