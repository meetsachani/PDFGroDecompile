package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$loadAndReadyMraid$2", f = "MraidBaseAd.kt", l = {172}, m = "invokeSuspend")
public final class e$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BsUTWEAMAI f6491b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$c(BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super e$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6491b = bsUTWEAMAI;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((e$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new e$c(this.f6491b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            BsUTWEAMAI bsUTWEAMAI = this.f6491b;
            R7N8DF4OVS r7n8df4ovs = bsUTWEAMAI.o0000OoO;
            this.a = 1;
            OooOOOO oooOOOO = r7n8df4ovs.o0000Oo0;
            oooOOOO.getClass();
            obj = C6887OooO0oo.OooOo0O(new v$b(r7n8df4ovs.o0000OO0, oooOOOO, bsUTWEAMAI.o0000OO0, (C9872eyd3OXAZgV<? super v$b>) null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOOO0 oooOOO0 = (OooOOO0) obj;
        boolean z = oooOOO0 instanceof OooOO0O;
        if (z) {
            return oooOOO0;
        }
        BsUTWEAMAI bsUTWEAMAI2 = this.f6491b;
        R7N8DF4OVS r7n8df4ovs2 = bsUTWEAMAI2.o0000OoO;
        r7n8df4ovs2.getClass();
        r7n8df4ovs2.cWbN6pumKk("mraidbridge.setSupports(false,false,false,false,true)");
        r rVar = bsUTWEAMAI2.o0000OO;
        C8255OooO0o0.OooOOO0(rVar, "placementType");
        r7n8df4ovs2.cWbN6pumKk("mraidbridge.setPlacementType(" + JSONObject.quote(rVar.b()) + ')');
        OooOOO oooOOO = bsUTWEAMAI2.o0000o;
        boolean booleanValue = ((Boolean) oooOOO.o0000Oo.getValue()).booleanValue();
        r7n8df4ovs2.cWbN6pumKk("mraidbridge.setIsViewable(" + booleanValue + ')');
        C7031OooOo0o oooOo0o = oooOOO.o0000o0O;
        r7n8df4ovs2.eyd3OXAZgV(((OooOOO0) oooOo0o.getValue()).HISPj7KHQ7);
        bsUTWEAMAI2.cWbN6pumKk(t.Default);
        e$d e_d = new e$d(bsUTWEAMAI2, (C9872eyd3OXAZgV<? super e$d>) null);
        C8577R7N8DF4OVS r7n8df4ovs3 = bsUTWEAMAI2.o0000o0O;
        HISPj7KHQ7.SJowARcXwM(r7n8df4ovs3, (C9869SJowARcXwM) null, (CoroutineStart) null, e_d, 3);
        BsUTWEAMAI.OooO0o(new C8462OooOOo0(bsUTWEAMAI2.o0000OoO.o0000OOo, new e$e(bsUTWEAMAI2, (C9872eyd3OXAZgV<? super e$e>) null), 1), r7n8df4ovs3);
        BsUTWEAMAI.OooO0o(new C8462OooOOo0(oooOOO.o0000Oo, new e$f(bsUTWEAMAI2, (C9872eyd3OXAZgV<? super e$f>) null), 1), r7n8df4ovs3);
        BsUTWEAMAI.OooO0o(new C8462OooOOo0(oooOo0o, new e$g(bsUTWEAMAI2, (C9872eyd3OXAZgV<? super e$g>) null), 1), r7n8df4ovs3);
        r7n8df4ovs2.cWbN6pumKk("mraidbridge.notifyReadyEvent()");
        BsUTWEAMAI bsUTWEAMAI3 = this.f6491b;
        if (oooOOO0 instanceof C6861OooOO0o) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, bsUTWEAMAI3.o0000o0, "Mraid Html data successfully loaded", (Throwable) null, false, 12, (Object) null);
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) ((C6861OooOO0o) oooOOO0).HISPj7KHQ7;
        } else if (z) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, bsUTWEAMAI3.o0000o0, "Mraid Html data load failed.", (Throwable) null, false, 12, (Object) null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        bsUTWEAMAI3.getClass();
        return oooOOO0;
    }
}
