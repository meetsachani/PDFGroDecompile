package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6952OooOo0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0O;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.CompanionControllerImpl$1", f = "CompanionControllerImpl.kt", l = {104}, m = "invokeSuspend")
public final class c$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6692b;
    public final /* synthetic */ R7N8DF4OVS c;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ R7N8DF4OVS a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(R7N8DF4OVS r7n8df4ovs) {
            super(0);
            this.a = r7n8df4ovs;
        }

        public final void a() {
            R7N8DF4OVS r7n8df4ovs = this.a;
            r7n8df4ovs.o0000o0O.Wja3o2vx62(r7n8df4ovs.o0000o0);
            this.a.eyd3OXAZgV(HISPj7KHQ7.HISPj7KHQ7);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function1<HISPj7KHQ7, Unit> {
        public final /* synthetic */ R7N8DF4OVS a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(R7N8DF4OVS r7n8df4ovs) {
            super(1);
            this.a = r7n8df4ovs;
        }

        public final void a(@NotNull HISPj7KHQ7 hISPj7KHQ7) {
            C8255OooO0o0.OooOOO0(hISPj7KHQ7, "error");
            R7N8DF4OVS r7n8df4ovs = this.a;
            r7n8df4ovs.getClass();
            r7n8df4ovs.eyd3OXAZgV(new DxDJysLV5r(hISPj7KHQ7));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((HISPj7KHQ7) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$a(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super c$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = r7n8df4ovs;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((c$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new c$a(this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        R7N8DF4OVS r7n8df4ovs;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.f6692b;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            R7N8DF4OVS r7n8df4ovs2 = this.c;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.Wja3o2vx62 wja3o2vx62 = r7n8df4ovs2.o0000OO0;
            C6952OooOo0o oooOo0o = wja3o2vx62.HISPj7KHQ7;
            a aVar = new a(r7n8df4ovs2);
            b bVar = new b(this.c);
            boolean z = this.c.o0000Oo0;
            this.a = r7n8df4ovs2;
            this.f6692b = 1;
            Object BsUTWEAMAI = SJowARcXwM.BsUTWEAMAI(oooOo0o, r7n8df4ovs2.o0000OO, r7n8df4ovs2.o0000OOO, r7n8df4ovs2.o0000OOo, wja3o2vx62.Wja3o2vx62, wja3o2vx62.eyd3OXAZgV, aVar, bVar, z, this);
            if (BsUTWEAMAI == coroutineSingletons) {
                return coroutineSingletons;
            }
            r7n8df4ovs = r7n8df4ovs2;
            obj = BsUTWEAMAI;
        } else if (i == 1) {
            r7n8df4ovs = (R7N8DF4OVS) this.a;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOO0O oooOO0O = (OooOO0O) obj;
        r7n8df4ovs.o0000oOO = oooOO0O;
        r7n8df4ovs.o0000oOo.OooO0Oo(oooOO0O != null ? oooOO0O.o0000OO0 : null);
        return Unit.INSTANCE;
    }
}
