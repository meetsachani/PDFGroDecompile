package io.ktor.client;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0O0o.HISPj7KHQ7;
import oOOO0O0O.oO0O0o.C7719HISPj7KHQ7;
import oOOO0O0O.oO0O0o.C7720Wja3o2vx62;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9969DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.HttpClient$4", f = "HttpClient.kt", l = {177}, m = "invokeSuspend")
final class HttpClient$4 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9969DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClient$4(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpClient$4> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        C7730eyd3OXAZgV eyd3oxazgv;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv2 = (C7730eyd3OXAZgV) this.L$0;
            try {
                this.L$0 = eyd3oxazgv2;
                this.label = 1;
                if (eyd3oxazgv2.R7N8DF4OVS(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th2) {
                Throwable th3 = th2;
                eyd3oxazgv = eyd3oxazgv2;
                th = th3;
                C7720Wja3o2vx62 OooO0oo = this.this$0.OooO0oo();
                C7719HISPj7KHQ7 DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r();
                ((io.ktor.client.call.HISPj7KHQ7) eyd3oxazgv.DxDJysLV5r()).R7N8DF4OVS();
                OooO0oo.HISPj7KHQ7(DxDJysLV5r);
                throw th;
            }
        } else if (i == 1) {
            eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull C9969DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpClient$4 httpClient$4 = new HttpClient$4(this.this$0, eyd3oxazgv2);
        httpClient$4.L$0 = eyd3oxazgv;
        return httpClient$4.invokeSuspend(Unit.INSTANCE);
    }
}
