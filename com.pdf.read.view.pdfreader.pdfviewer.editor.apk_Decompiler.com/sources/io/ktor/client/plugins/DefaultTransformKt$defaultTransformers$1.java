package io.ktor.client.plugins;

import java.io.InputStream;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O00o0.BsUTWEAMAI;
import oOOO0O0O.oO0O00o0.cWbN6pumKk;
import oOOO0O0O.oO0O0O.C7703OooOO0o;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0O.eyd3OXAZgV;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9932OooO00o;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", f = "DefaultTransform.kt", l = {57}, m = "invokeSuspend")
final class DefaultTransformKt$defaultTransformers$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public DefaultTransformKt$defaultTransformers$1(C9872eyd3OXAZgV<? super DefaultTransformKt$defaultTransformers$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C9935R7N8DF4OVS r7n8df4ovs;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            Object obj2 = this.L$1;
            if (((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).HISPj7KHQ7().SJowARcXwM(OooOO0.HISPj7KHQ7()) == null) {
                ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).HISPj7KHQ7().DxDJysLV5r(OooOO0.HISPj7KHQ7(), "*/*");
            }
            DxDJysLV5r OoooOOO = C6676OooO0o.OoooOOO((C7703OooOO0o) eyd3oxazgv.DxDJysLV5r());
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if (OoooOOO == null) {
                    OoooOOO = eyd3OXAZgV.HISPj7KHQ7();
                }
                r7n8df4ovs = new C9932OooO00o(str, OoooOOO);
            } else if (obj2 instanceof byte[]) {
                r7n8df4ovs = new BsUTWEAMAI(OoooOOO, obj2);
            } else if (obj2 instanceof R7N8DF4OVS) {
                r7n8df4ovs = new oOOO0O0O.oO0O00o0.R7N8DF4OVS(eyd3oxazgv, OoooOOO, obj2);
            } else if (obj2 instanceof C9935R7N8DF4OVS) {
                r7n8df4ovs = (C9935R7N8DF4OVS) obj2;
            } else {
                io.ktor.client.request.Wja3o2vx62 wja3o2vx62 = (io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r();
                C8255OooO0o0.OooOOO0(wja3o2vx62, "context");
                C8255OooO0o0.OooOOO0(obj2, "body");
                r7n8df4ovs = obj2 instanceof InputStream ? new cWbN6pumKk(wja3o2vx62, OoooOOO, obj2) : null;
            }
            if ((r7n8df4ovs != null ? r7n8df4ovs.Wja3o2vx62() : null) != null) {
                ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).HISPj7KHQ7().OooO00o(OooOO0.OyIbF7L6XB());
                HISPj7KHQ7 HISPj7KHQ7 = DxDJysLV5r.LOGGER;
                HISPj7KHQ7.trace("Transformed with default transformers request body for " + ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OyIbF7L6XB() + " from " + C8256OooO0oO.Wja3o2vx62(obj2.getClass()));
                this.L$0 = null;
                this.label = 1;
                if (eyd3oxazgv.cWbN6pumKk(r7n8df4ovs, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        DefaultTransformKt$defaultTransformers$1 defaultTransformKt$defaultTransformers$1 = new DefaultTransformKt$defaultTransformers$1(eyd3oxazgv2);
        defaultTransformKt$defaultTransformers$1.L$0 = eyd3oxazgv;
        defaultTransformKt$defaultTransformers$1.L$1 = obj;
        return defaultTransformKt$defaultTransformers$1.invokeSuspend(Unit.INSTANCE);
    }
}
