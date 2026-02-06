package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.SJowARcXwM;
import com.moloco.sdk.internal.services.d0$h;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.sync.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$onPause$1", f = "IlrdEventsRepository.kt", l = {436, 248}, m = "invokeSuspend")
public final class IlrdEventsRepository$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6284b;
    public int c;
    public final /* synthetic */ HISPj7KHQ7 d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IlrdEventsRepository$d(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super IlrdEventsRepository$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.d = hISPj7KHQ7;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((IlrdEventsRepository$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new IlrdEventsRepository$d(this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HISPj7KHQ7 hISPj7KHQ7;
        C8593HISPj7KHQ7 hISPj7KHQ72;
        C8593HISPj7KHQ7 hISPj7KHQ73;
        HISPj7KHQ7 hISPj7KHQ74;
        Wja3o2vx62 wja3o2vx62;
        C8593HISPj7KHQ7 hISPj7KHQ75;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.c;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            hISPj7KHQ7 = this.d;
            Wja3o2vx62 wja3o2vx622 = hISPj7KHQ7.o0000ooO;
            this.a = wja3o2vx622;
            this.f6284b = hISPj7KHQ7;
            this.c = 1;
            Object Wja3o2vx62 = wja3o2vx622.Wja3o2vx62((Object) null, this);
            wja3o2vx62 = wja3o2vx622;
            if (Wja3o2vx62 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            hISPj7KHQ7 = (HISPj7KHQ7) this.f6284b;
            wja3o2vx62 = (C8593HISPj7KHQ7) this.a;
        } else if (i == 2) {
            hISPj7KHQ74 = (HISPj7KHQ7) this.f6284b;
            C8593HISPj7KHQ7 hISPj7KHQ76 = (C8593HISPj7KHQ7) this.a;
            try {
                hISPj7KHQ75 = hISPj7KHQ76;
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
                hISPj7KHQ75 = hISPj7KHQ76;
                hISPj7KHQ73 = hISPj7KHQ76;
                hISPj7KHQ7 = hISPj7KHQ74;
                hISPj7KHQ72 = hISPj7KHQ73;
                hISPj7KHQ7.DxDJysLV5r();
                Unit unit = Unit.INSTANCE;
                hISPj7KHQ72.OyIbF7L6XB((Object) null);
                return unit;
            } catch (Throwable th) {
                hISPj7KHQ75.OyIbF7L6XB((Object) null);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        hISPj7KHQ75 = wja3o2vx62;
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "onPause called, storing session and sending events", (Throwable) null, false, 12, (Object) null);
        R7N8DF4OVS r7n8df4ovs = hISPj7KHQ7.o000;
        hISPj7KHQ72 = wja3o2vx62;
        if (r7n8df4ovs != null) {
            String Wja3o2vx622 = C8639Wja3o2vx62.HISPj7KHQ7.Wja3o2vx62(BsUTWEAMAI.Companion.serializer(), new BsUTWEAMAI(r7n8df4ovs.DxDJysLV5r(), r7n8df4ovs.eyd3OXAZgV(), r7n8df4ovs.R7N8DF4OVS, r7n8df4ovs.BsUTWEAMAI()));
            SJowARcXwM sJowARcXwM = hISPj7KHQ7.o0000oO0;
            this.a = wja3o2vx62;
            this.f6284b = hISPj7KHQ7;
            this.c = 2;
            sJowARcXwM.getClass();
            Object OooO0Oo = HISPj7KHQ7.OooO0Oo(C8374OooOooO.Wja3o2vx62(), new d0$h(Wja3o2vx622, sJowARcXwM, "ilrd_session_store", (C9872eyd3OXAZgV<? super d0$h>) null), this);
            if (OooO0Oo != coroutineSingletons) {
                OooO0Oo = Unit.INSTANCE;
            }
            if (OooO0Oo == coroutineSingletons) {
                return coroutineSingletons;
            }
            hISPj7KHQ74 = hISPj7KHQ7;
            hISPj7KHQ73 = wja3o2vx62;
            hISPj7KHQ7 = hISPj7KHQ74;
            hISPj7KHQ72 = hISPj7KHQ73;
        }
        hISPj7KHQ7.DxDJysLV5r();
        Unit unit2 = Unit.INSTANCE;
        hISPj7KHQ72.OyIbF7L6XB((Object) null);
        return unit2;
    }
}
