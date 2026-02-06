package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToMraidJsCommands$1", f = "MraidBaseAd.kt", l = {}, m = "invokeSuspend")
public final class e$e extends SuspendLambda implements Function2<C6930OooO0oo, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6494b;
    public final /* synthetic */ BsUTWEAMAI c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$e(BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super e$e> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = bsUTWEAMAI;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C6930OooO0oo oooO0oo, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((e$e) create(oooO0oo, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        e$e e_e = new e$e(this.c, eyd3oxazgv);
        e_e.f6494b = obj;
        return e_e;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C6930OooO0oo oooO0oo = (C6930OooO0oo) this.f6494b;
            OooO0OO oooO0OO = OooO0OO.Wja3o2vx62;
            if (C8255OooO0o0.OooO0o(oooO0oo, oooO0OO)) {
                BsUTWEAMAI bsUTWEAMAI = this.c;
                if (((Boolean) bsUTWEAMAI.o0000o.o0000Oo.getValue()).booleanValue()) {
                    bsUTWEAMAI.SJowARcXwM();
                } else {
                    bsUTWEAMAI.o0000OoO.Wja3o2vx62(oooO0OO, "Can't close ad when mraid container is not visible to the user");
                }
            } else if (oooO0oo instanceof OooO0o) {
                BsUTWEAMAI bsUTWEAMAI2 = this.c;
                OooO0o oooO0o = (OooO0o) oooO0oo;
                if (((Boolean) bsUTWEAMAI2.o0000o.o0000Oo.getValue()).booleanValue()) {
                    String uri = oooO0o.Wja3o2vx62.toString();
                    C8255OooO0o0.OooOO0o(uri, "openCmd.uri.toString()");
                    ((C6920OooOOOo) bsUTWEAMAI2.o0000Oo0).HISPj7KHQ7(uri);
                    bsUTWEAMAI2.o0000OOO.invoke();
                } else {
                    bsUTWEAMAI2.o0000OoO.Wja3o2vx62(oooO0o, "Can't open links when mraid container is not visible to the user");
                }
            } else if (!(oooO0oo instanceof C6929OooO0oO)) {
                if (oooO0oo instanceof C6928OooO0o0) {
                    BsUTWEAMAI bsUTWEAMAI3 = this.c;
                    C6928OooO0o0 oooO0o0 = (C6928OooO0o0) oooO0oo;
                    boolean z = bsUTWEAMAI3.o0000Oo;
                    R7N8DF4OVS r7n8df4ovs = bsUTWEAMAI3.o0000OoO;
                    if (z) {
                        r7n8df4ovs.Wja3o2vx62(oooO0o0, "expand() is force blocked for the current ad");
                    } else if (!((Boolean) bsUTWEAMAI3.o0000o.o0000Oo.getValue()).booleanValue()) {
                        r7n8df4ovs.Wja3o2vx62(oooO0o0, "Can't expand() when mraid container is not visible to the user");
                    } else if (bsUTWEAMAI3.o0000o0o != t.Default) {
                        r7n8df4ovs.Wja3o2vx62(oooO0o0, "In order to expand() mraid ad, container must be in Default view state");
                    } else if (bsUTWEAMAI3.o0000OO == r.Interstitial) {
                        r7n8df4ovs.Wja3o2vx62(oooO0o0, "expand() is not supported for interstitials");
                    } else if (oooO0o0.Wja3o2vx62 != null) {
                        r7n8df4ovs.Wja3o2vx62(oooO0o0, "Two-part expand is not supported yet");
                    } else {
                        bsUTWEAMAI3.eyd3OXAZgV();
                        bsUTWEAMAI3.cWbN6pumKk(t.Expanded);
                    }
                } else {
                    R7N8DF4OVS r7n8df4ovs2 = this.c.o0000OoO;
                    r7n8df4ovs2.Wja3o2vx62(oooO0oo, "unsupported command: " + oooO0oo.HISPj7KHQ7);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
