package io.ktor.serialization;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.serialization.ContentConverterKt$deserialize$result$2", f = "ContentConverter.kt", l = {}, m = "invokeSuspend")
final class ContentConverterKt$deserialize$result$2 extends SuspendLambda implements Function2<Object, C9872eyd3OXAZgV<? super Boolean>, Object> {
    final /* synthetic */ R7N8DF4OVS $body;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContentConverterKt$deserialize$result$2(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super ContentConverterKt$deserialize$result$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$body = r7n8df4ovs;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ContentConverterKt$deserialize$result$2 contentConverterKt$deserialize$result$2 = new ContentConverterKt$deserialize$result$2(this.$body, eyd3oxazgv);
        contentConverterKt$deserialize$result$2.L$0 = obj;
        return contentConverterKt$deserialize$result$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Boolean.valueOf(this.L$0 != null || this.$body.OooOo0O());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((ContentConverterKt$deserialize$result$2) create(obj, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
