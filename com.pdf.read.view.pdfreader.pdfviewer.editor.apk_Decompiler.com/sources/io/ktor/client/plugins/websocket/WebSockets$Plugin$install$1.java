package io.ktor.client.plugins.websocket;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0O00.DxDJysLV5r;
import oOOO0O0O.oO0O0O00.R7N8DF4OVS;
import oOOO0O0O.oO0O0O00.cWbN6pumKk;
import oOOO0O0O.oO0O0O00.eyd3OXAZgV;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$1", f = "WebSockets.kt", l = {169}, m = "invokeSuspend")
final class WebSockets$Plugin$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ boolean $extensionsSupported;
    final /* synthetic */ R7N8DF4OVS $plugin;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebSockets$Plugin$install$1(boolean z, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super WebSockets$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$extensionsSupported = z;
        this.$plugin = r7n8df4ovs;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            if (!C8255OooO0o0.OoooO00(((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OyIbF7L6XB().OooO0O0())) {
                HISPj7KHQ7 Wja3o2vx62 = cWbN6pumKk.Wja3o2vx62();
                Wja3o2vx62.trace("Skipping WebSocket plugin for non-websocket request: " + ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OyIbF7L6XB());
                return Unit.INSTANCE;
            }
            HISPj7KHQ7 Wja3o2vx622 = cWbN6pumKk.Wja3o2vx62();
            Wja3o2vx622.trace("Sending WebSocket request " + ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OyIbF7L6XB());
            ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OooO0OO(eyd3OXAZgV.Wja3o2vx62, Unit.INSTANCE);
            if (this.$extensionsSupported) {
                R7N8DF4OVS.Wja3o2vx62(this.$plugin, (io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r());
            }
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r();
            this.label = 1;
            if (eyd3oxazgv.cWbN6pumKk(dxDJysLV5r, this) == coroutineSingletons) {
                return coroutineSingletons;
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
        WebSockets$Plugin$install$1 webSockets$Plugin$install$1 = new WebSockets$Plugin$install$1(this.$extensionsSupported, this.$plugin, eyd3oxazgv2);
        webSockets$Plugin$install$1.L$0 = eyd3oxazgv;
        return webSockets$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
