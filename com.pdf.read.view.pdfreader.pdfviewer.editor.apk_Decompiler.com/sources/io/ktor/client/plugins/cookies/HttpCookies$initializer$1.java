package io.ktor.client.plugins.cookies;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOoo0.C9940HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.cookies.HttpCookies$initializer$1", f = "HttpCookies.kt", l = {32}, m = "invokeSuspend")
final class HttpCookies$initializer$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpCookies$initializer$1(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super HttpCookies$initializer$1> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.this$0 = eyd3oxazgv;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new HttpCookies$initializer$1(this.this$0, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        eyd3OXAZgV eyd3oxazgv;
        Iterator it2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            eyd3oxazgv = this.this$0;
            it2 = this.this$0.defaults.iterator();
        } else if (i == 1) {
            it2 = (Iterator) this.L$1;
            eyd3oxazgv = (eyd3OXAZgV) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it2.hasNext()) {
            C9940HISPj7KHQ7 DxDJysLV5r = eyd3oxazgv.storage;
            this.L$0 = eyd3oxazgv;
            this.L$1 = it2;
            this.label = 1;
            if (((Function2) it2.next()).invoke(DxDJysLV5r, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((HttpCookies$initializer$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
