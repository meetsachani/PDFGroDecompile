package io.ktor.client;

import com.ironsource.qt;
import io.ktor.client.call.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9971Wja3o2vx62;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.HttpClient$2", f = "HttpClient.kt", l = {144, 146}, m = "invokeSuspend")
final class HttpClient$2 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClient$2(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpClient$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C7730eyd3OXAZgV eyd3oxazgv;
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv2 = (C7730eyd3OXAZgV) this.L$0;
            obj2 = this.L$1;
            if (obj2 instanceof HISPj7KHQ7) {
                C9971Wja3o2vx62 OooOOO = this.this$0.OooOOO();
                Unit unit = Unit.INSTANCE;
                C9972eyd3OXAZgV R7N8DF4OVS = ((HISPj7KHQ7) obj2).R7N8DF4OVS();
                this.L$0 = eyd3oxazgv2;
                this.L$1 = obj2;
                this.label = 1;
                Object HISPj7KHQ7 = OooOOO.HISPj7KHQ7(unit, R7N8DF4OVS, this);
                if (HISPj7KHQ7 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                Object obj3 = HISPj7KHQ7;
                eyd3oxazgv = eyd3oxazgv2;
                obj = obj3;
            } else {
                throw new IllegalStateException(("Error: HttpClientCall expected, but found " + obj2 + '(' + C8256OooO0oO.Wja3o2vx62(obj2.getClass()) + ").").toString());
            }
        } else if (i == 1) {
            obj2 = this.L$1;
            eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C9972eyd3OXAZgV eyd3oxazgv3 = (C9972eyd3OXAZgV) obj;
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj2;
        hISPj7KHQ7.getClass();
        C8255OooO0o0.OooOOO0(eyd3oxazgv3, qt.n);
        hISPj7KHQ7.o0000OO = eyd3oxazgv3;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (eyd3oxazgv.cWbN6pumKk(obj2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpClient$2 httpClient$2 = new HttpClient$2(this.this$0, eyd3oxazgv2);
        httpClient$2.L$0 = eyd3oxazgv;
        httpClient$2.L$1 = obj;
        return httpClient$2.invokeSuspend(Unit.INSTANCE);
    }
}
