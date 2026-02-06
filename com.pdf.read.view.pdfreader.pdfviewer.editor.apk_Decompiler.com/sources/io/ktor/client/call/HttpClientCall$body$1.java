package io.ktor.client.call;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.call.HttpClientCall", f = "HttpClientCall.kt", l = {115}, m = "body")
final class HttpClientCall$body$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientCall$body$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpClientCall$body$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HttpClientCall$body$1 httpClientCall$body$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        hISPj7KHQ7.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            httpClientCall$body$1 = this;
        } else {
            httpClientCall$body$1 = new HttpClientCall$body$1(hISPj7KHQ7, this);
        }
        Object obj2 = httpClientCall$body$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = httpClientCall$body$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            httpClientCall$body$1.label = 1;
            obj2 = hISPj7KHQ7.HISPj7KHQ7((C9764HISPj7KHQ7) null, httpClientCall$body$1);
            if (obj2 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i2 == 1) {
            Wja3o2vx62.Wja3o2vx62(obj2);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8255OooO0o0.OooOO0(obj2);
        return obj2;
    }
}
