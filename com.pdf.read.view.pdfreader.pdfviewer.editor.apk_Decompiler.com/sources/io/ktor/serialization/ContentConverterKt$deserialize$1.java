package io.ktor.serialization;

import java.util.List;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.reflect.KType;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.oO0O0Oo.C7716Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9931HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.serialization.ContentConverterKt", f = "ContentConverter.kt", l = {123}, m = "deserialize")
final class ContentConverterKt$deserialize$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ContentConverterKt$deserialize$1(C9872eyd3OXAZgV<? super ContentConverterKt$deserialize$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        R7N8DF4OVS r7n8df4ovs;
        C9764HISPj7KHQ7 hISPj7KHQ7;
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7716Wja3o2vx62 wja3o2vx62 = new C7716Wja3o2vx62(new kotlinx.coroutines.flow.R7N8DF4OVS((List) null));
            ContentConverterKt$deserialize$result$2 contentConverterKt$deserialize$result$2 = new ContentConverterKt$deserialize$result$2((R7N8DF4OVS) null, (C9872eyd3OXAZgV<? super ContentConverterKt$deserialize$result$2>) null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            obj = BsUTWEAMAI.OooO0OO(wja3o2vx62, contentConverterKt$deserialize$result$2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            hISPj7KHQ7 = null;
            r7n8df4ovs = null;
        } else if (i == 1) {
            hISPj7KHQ7 = (C9764HISPj7KHQ7) this.L$1;
            r7n8df4ovs = (R7N8DF4OVS) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (obj == null) {
            if (!r7n8df4ovs.OooOo0O()) {
                return r7n8df4ovs;
            }
            KType HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
            if (HISPj7KHQ7 == null || !HISPj7KHQ7.isMarkedNullable()) {
                throw new ContentConvertException("No suitable converter found for " + hISPj7KHQ7, (Throwable) null, 2, (C8263OyIbF7L6XB) null);
            }
            obj = C9931HISPj7KHQ7.HISPj7KHQ7;
        }
        return obj;
    }
}
