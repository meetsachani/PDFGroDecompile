package io.ktor.client.engine;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O00.HISPj7KHQ7;
import oOOO0O0O.oO0O0O0.BsUTWEAMAI;
import oOOO0O0O.oO0O0O0.eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$2", f = "HttpClientEngine.kt", l = {99}, m = "invokeSuspend")
final class HttpClientEngine$executeWithinCallContext$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super BsUTWEAMAI>, Object> {
    final /* synthetic */ eyd3OXAZgV $requestData;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientEngine$executeWithinCallContext$2(HISPj7KHQ7 hISPj7KHQ7, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super HttpClientEngine$executeWithinCallContext$2> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.this$0 = hISPj7KHQ7;
        this.$requestData = eyd3oxazgv;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new HttpClientEngine$executeWithinCallContext$2(this.this$0, this.$requestData, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8395OoooOoO ooooOoO = (C8395OoooOoO) ((Wja3o2vx62) this.this$0).getCoroutineContext().get(C8362OooOOo0.o0000OO);
            if (!(!(ooooOoO != null ? ooooOoO.isActive() : false))) {
                HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
                eyd3OXAZgV eyd3oxazgv = this.$requestData;
                this.label = 1;
                obj = ((io.ktor.client.engine.android.HISPj7KHQ7) hISPj7KHQ7).OooO0oo(eyd3oxazgv, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                throw new ClientEngineClosedException((Throwable) null, 1, (C8263OyIbF7L6XB) null);
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super BsUTWEAMAI> eyd3oxazgv) {
        return ((HttpClientEngine$executeWithinCallContext$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
