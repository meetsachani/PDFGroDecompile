package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdService$subscribeToProvider$2$1", f = "IlrdService.kt", l = {}, m = "invokeSuspend")
public final class e$d extends SuspendLambda implements Function2<OooO00o, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6293b;
    public final /* synthetic */ C6862OooO0Oo c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$d(C6862OooO0Oo oooO0Oo, C9872eyd3OXAZgV<? super e$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooO0Oo;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull OooO00o oooO00o, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((e$d) create(oooO00o, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        e$d e_d = new e$d(this.c, eyd3oxazgv);
        e_d.f6293b = obj;
        return e_d;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooO00o oooO00o = (OooO00o) this.f6293b;
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "IlrdService", "Revenue event: " + oooO00o, (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7 hISPj7KHQ7 = this.c.Wja3o2vx62;
            hISPj7KHQ7.getClass();
            C8255OooO0o0.OooOOO0(oooO00o, "ilrdData");
            IlrdEventsRepository$c ilrdEventsRepository$c = new IlrdEventsRepository$c(hISPj7KHQ7, oooO00o, (C9872eyd3OXAZgV<? super IlrdEventsRepository$c>) null);
            HISPj7KHQ7.cWbN6pumKk(hISPj7KHQ7.o0000OO0, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, ilrdEventsRepository$c);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
