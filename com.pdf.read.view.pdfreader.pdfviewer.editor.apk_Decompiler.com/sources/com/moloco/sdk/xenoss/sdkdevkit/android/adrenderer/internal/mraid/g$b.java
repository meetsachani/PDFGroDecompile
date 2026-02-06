package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.OooOOO0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBridgeImpl$consumeMraidJsCommand$1", f = "MraidBridge.kt", l = {101}, m = "invokeSuspend")
public final class g$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6497b;
    public final /* synthetic */ OooOOO0 c;
    public final /* synthetic */ R7N8DF4OVS d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g$b(OooOOO0 oooOOO0, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super g$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooOOO0;
        this.d = r7n8df4ovs;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((g$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new g$b(this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C6930OooO0oo oooO0oo;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.f6497b;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C6930OooO0oo oooO0oo2 = (C6930OooO0oo) ((C6861OooOO0o) this.c).HISPj7KHQ7;
            C7028OooOOoo oooOOoo = this.d.o0000OOO;
            this.a = oooO0oo2;
            this.f6497b = 1;
            if (oooOOoo.emit(oooO0oo2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooO0oo = oooO0oo2;
        } else if (i == 1) {
            oooO0oo = (C6930OooO0oo) this.a;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        R7N8DF4OVS r7n8df4ovs = this.d;
        r7n8df4ovs.getClass();
        String quote = JSONObject.quote(oooO0oo.HISPj7KHQ7);
        r7n8df4ovs.cWbN6pumKk("mraidbridge.nativeCallComplete(" + quote + ')');
        return Unit.INSTANCE;
    }
}
