package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.C4973Oooo0oO;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$onEvent$1", f = "IlrdEventsRepository.kt", l = {436}, m = "invokeSuspend")
public final class IlrdEventsRepository$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6283b;
    public Object c;
    public int d;
    public final /* synthetic */ HISPj7KHQ7 e;
    public final /* synthetic */ OooO00o f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IlrdEventsRepository$c(HISPj7KHQ7 hISPj7KHQ7, OooO00o oooO00o, C9872eyd3OXAZgV<? super IlrdEventsRepository$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.e = hISPj7KHQ7;
        this.f = oooO00o;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((IlrdEventsRepository$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new IlrdEventsRepository$c(this.e, this.f, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Wja3o2vx62 wja3o2vx62;
        HISPj7KHQ7 hISPj7KHQ7;
        OooO00o oooO00o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.d;
        boolean z = true;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            hISPj7KHQ7 = this.e;
            Wja3o2vx62 wja3o2vx622 = hISPj7KHQ7.o0000ooO;
            OooO00o oooO00o2 = this.f;
            this.a = wja3o2vx622;
            this.f6283b = hISPj7KHQ7;
            this.c = oooO00o2;
            this.d = 1;
            if (wja3o2vx622.Wja3o2vx62((Object) null, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooO00o = oooO00o2;
            wja3o2vx62 = wja3o2vx622;
        } else if (i == 1) {
            oooO00o = (OooO00o) this.c;
            hISPj7KHQ7 = (HISPj7KHQ7) this.f6283b;
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            wja3o2vx62 = (C8593HISPj7KHQ7) this.a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            hISPj7KHQ7.eyd3OXAZgV();
            hISPj7KHQ7.o0000oOO.HISPj7KHQ7(hISPj7KHQ7.o0000OOo, new IlrdEventsRepository$g(hISPj7KHQ7, (C9872eyd3OXAZgV<? super IlrdEventsRepository$g>) null));
            R7N8DF4OVS r7n8df4ovs = hISPj7KHQ7.o000;
            if (r7n8df4ovs != null) {
                r7n8df4ovs.HISPj7KHQ7(oooO00o);
            }
            C4973Oooo0oO HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, oooO00o);
            ArrayList arrayList = hISPj7KHQ7.o000O000;
            C8255OooO0o0.OooOO0o(HISPj7KHQ7, "model");
            arrayList.add(HISPj7KHQ7);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "IlrdEventsRepository", "Event id " + HISPj7KHQ7.getEventId() + " added. Count: " + arrayList.size(), (Throwable) null, false, 12, (Object) null);
            if (arrayList.size() < hISPj7KHQ7.o0000Oo0) {
                z = false;
            }
            if (z) {
                MolocoLogger.info$default(molocoLogger, "IlrdEventsRepository", "batch size reached", (Throwable) null, false, 12, (Object) null);
            }
            if (z) {
                hISPj7KHQ7.DxDJysLV5r();
            }
            Unit unit = Unit.INSTANCE;
            wja3o2vx62.OyIbF7L6XB((Object) null);
            return unit;
        } catch (Throwable th) {
            wja3o2vx62.OyIbF7L6XB((Object) null);
            throw th;
        }
    }
}
