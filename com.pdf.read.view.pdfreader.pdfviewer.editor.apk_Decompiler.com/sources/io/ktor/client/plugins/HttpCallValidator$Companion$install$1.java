package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.OooO00o;
import oOOO0O0O.oO0O00o0.OooO0O0;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7724Wja3o2vx62;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpCallValidator$Companion$install$1", f = "HttpCallValidator.kt", l = {130, 133}, m = "invokeSuspend")
final class HttpCallValidator$Companion$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ BsUTWEAMAI $plugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpCallValidator$Companion$install$1(BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super HttpCallValidator$Companion$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = bsUTWEAMAI;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        C7730eyd3OXAZgV eyd3oxazgv;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            Object obj2 = this.L$1;
            C7724Wja3o2vx62 eyd3OXAZgV = ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).eyd3OXAZgV();
            C7721HISPj7KHQ7 Wja3o2vx62 = OooO0O0.Wja3o2vx62();
            final BsUTWEAMAI bsUTWEAMAI = this.$plugin;
            eyd3OXAZgV.HISPj7KHQ7(Wja3o2vx62, new Function0<Boolean>() {
                @NotNull
                public final Boolean invoke() {
                    return Boolean.valueOf(bsUTWEAMAI.expectSuccess);
                }
            });
            this.L$0 = eyd3oxazgv;
            this.label = 1;
            if (eyd3oxazgv.cWbN6pumKk(obj2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th2) {
                Throwable Oooooo = C8368OooOo0o.Oooooo(th2);
                BsUTWEAMAI bsUTWEAMAI2 = this.$plugin;
                int i2 = OooO0O0.HISPj7KHQ7;
                OooO00o oooO00o = new OooO00o((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r());
                this.L$0 = Oooooo;
                this.label = 2;
                if (BsUTWEAMAI.eyd3OXAZgV(bsUTWEAMAI2, Oooooo, oooO00o, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                th = Oooooo;
            }
        } else if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            th = (Throwable) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            throw th;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpCallValidator$Companion$install$1 httpCallValidator$Companion$install$1 = new HttpCallValidator$Companion$install$1(this.$plugin, eyd3oxazgv2);
        httpCallValidator$Companion$install$1.L$0 = eyd3oxazgv;
        httpCallValidator$Companion$install$1.L$1 = obj;
        return httpCallValidator$Companion$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
