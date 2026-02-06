package io.ktor.client.plugins;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.utils.io.jvm.javaio.eyd3OXAZgV;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O.C7665Wja3o2vx62;
import oOOO0O0O.oO0O00o0.SJowARcXwM;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9969DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.DefaultTransformersJvmKt$platformResponseDefaultTransformers$1", f = "DefaultTransformersJvm.kt", l = {36}, m = "invokeSuspend")
final class DefaultTransformersJvmKt$platformResponseDefaultTransformers$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9969DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public DefaultTransformersJvmKt$platformResponseDefaultTransformers$1(C9872eyd3OXAZgV<? super DefaultTransformersJvmKt$platformResponseDefaultTransformers$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            C9969DxDJysLV5r dxDJysLV5r = (C9969DxDJysLV5r) this.L$1;
            C9764HISPj7KHQ7 HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7();
            Object Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
            if (!(Wja3o2vx62 instanceof R7N8DF4OVS)) {
                return Unit.INSTANCE;
            }
            if (C8255OooO0o0.OooO0o(HISPj7KHQ7.Wja3o2vx62(), C8256OooO0oO.Wja3o2vx62(InputStream.class))) {
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) Wja3o2vx62;
                int i2 = eyd3OXAZgV.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
                C9969DxDJysLV5r dxDJysLV5r2 = new C9969DxDJysLV5r(HISPj7KHQ7, new SJowARcXwM(new C7665Wja3o2vx62((C8395OoooOoO) ((HISPj7KHQ7) eyd3oxazgv.DxDJysLV5r()).getCoroutineContext().get(C8362OooOOo0.o0000OO), r7n8df4ovs), eyd3oxazgv));
                this.L$0 = null;
                this.label = 1;
                if (eyd3oxazgv.cWbN6pumKk(dxDJysLV5r2, this) == coroutineSingletons) {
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
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull C9969DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        DefaultTransformersJvmKt$platformResponseDefaultTransformers$1 defaultTransformersJvmKt$platformResponseDefaultTransformers$1 = new DefaultTransformersJvmKt$platformResponseDefaultTransformers$1(eyd3oxazgv2);
        defaultTransformersJvmKt$platformResponseDefaultTransformers$1.L$0 = eyd3oxazgv;
        defaultTransformersJvmKt$platformResponseDefaultTransformers$1.L$1 = dxDJysLV5r;
        return defaultTransformersJvmKt$platformResponseDefaultTransformers$1.invokeSuspend(Unit.INSTANCE);
    }
}
