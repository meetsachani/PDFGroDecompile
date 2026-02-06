package io.ktor.http.content;

import java.util.ArrayList;
import kotlin.Wja3o2vx62;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.http.content.MultipartKt", f = "Multipart.kt", l = {138, 143}, m = "readAllParts")
final class MultipartKt$readAllParts$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public MultipartKt$readAllParts$1(C9872eyd3OXAZgV<? super MultipartKt$readAllParts$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        MultipartKt$readAllParts$1 multipartKt$readAllParts$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            multipartKt$readAllParts$1 = this;
        } else {
            multipartKt$readAllParts$1 = new MultipartKt$readAllParts$1(this);
        }
        Object obj2 = multipartKt$readAllParts$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = multipartKt$readAllParts$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            multipartKt$readAllParts$1.L$0 = null;
            multipartKt$readAllParts$1.label = 1;
            throw null;
        } else if (i2 == 1) {
            C2371HISPj7KHQ7.OooOo00(multipartKt$readAllParts$1.L$0);
            Wja3o2vx62.Wja3o2vx62(obj2);
            C2371HISPj7KHQ7.OooOo00(obj2);
            return EmptyList.INSTANCE;
        } else if (i2 == 2) {
            ArrayList arrayList = (ArrayList) multipartKt$readAllParts$1.L$1;
            C2371HISPj7KHQ7.OooOo00(multipartKt$readAllParts$1.L$0);
            Wja3o2vx62.Wja3o2vx62(obj2);
            C2371HISPj7KHQ7.OooOo00(obj2);
            return arrayList;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
