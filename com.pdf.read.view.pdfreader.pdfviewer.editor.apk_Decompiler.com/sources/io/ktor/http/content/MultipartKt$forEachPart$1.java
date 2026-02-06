package io.ktor.http.content;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.http.content.MultipartKt", f = "Multipart.kt", l = {128, 129}, m = "forEachPart")
final class MultipartKt$forEachPart$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public MultipartKt$forEachPart$1(C9872eyd3OXAZgV<? super MultipartKt$forEachPart$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        MultipartKt$forEachPart$1 multipartKt$forEachPart$1;
        Function2 function2;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            multipartKt$forEachPart$1 = this;
        } else {
            multipartKt$forEachPart$1 = new MultipartKt$forEachPart$1(this);
        }
        Object obj2 = multipartKt$forEachPart$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = multipartKt$forEachPart$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            function2 = null;
        } else if (i2 == 1) {
            Function2 function22 = (Function2) multipartKt$forEachPart$1.L$1;
            C2371HISPj7KHQ7.OooOo00(multipartKt$forEachPart$1.L$0);
            Wja3o2vx62.Wja3o2vx62(obj2);
            C2371HISPj7KHQ7.OooOo00(obj2);
            return Unit.INSTANCE;
        } else if (i2 == 2) {
            function2 = (Function2) multipartKt$forEachPart$1.L$1;
            C2371HISPj7KHQ7.OooOo00(multipartKt$forEachPart$1.L$0);
            Wja3o2vx62.Wja3o2vx62(obj2);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        multipartKt$forEachPart$1.L$0 = null;
        multipartKt$forEachPart$1.L$1 = function2;
        multipartKt$forEachPart$1.label = 1;
        throw null;
    }
}
