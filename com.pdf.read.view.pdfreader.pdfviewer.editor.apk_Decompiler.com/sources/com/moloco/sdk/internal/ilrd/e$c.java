package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdService$subscribe$1", f = "IlrdService.kt", l = {}, m = "invokeSuspend")
public final class e$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C6862OooO0Oo f6292b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$c(C6862OooO0Oo oooO0Oo, C9872eyd3OXAZgV<? super e$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6292b = oooO0Oo;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((e$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new e$c(this.f6292b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C6862OooO0Oo oooO0Oo = this.f6292b;
            for (OooO0O0 oooO0O0 : (List) this.f6292b.eyd3OXAZgV.getValue()) {
                C6865OooO0oo oooO0oo = (C6865OooO0oo) oooO0O0.getState().getValue();
                if (oooO0oo instanceof C6863OooO0o0) {
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.warn$default(molocoLogger, "IlrdService", "Failed to subscribe to " + oooO0O0.a() + " ILRD: " + ((C6863OooO0o0) oooO0oo).HISPj7KHQ7, (Throwable) null, false, 12, (Object) null);
                } else if (oooO0oo instanceof C6864OooO0oO) {
                    oooO0Oo.getClass();
                    Object b2 = oooO0O0.b();
                    Throwable r3 = Result.m4394exceptionOrNullimpl(b2);
                    if (r3 != null) {
                        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                        MolocoLogger.warn$default(molocoLogger2, "IlrdService", "Failed to subscribe to " + oooO0O0.a() + " ILRD: " + r3, (Throwable) null, false, 12, (Object) null);
                    }
                    if (Result.m4398isSuccessimpl(b2)) {
                        Unit unit = (Unit) b2;
                        oooO0Oo.DxDJysLV5r.add(oooO0O0);
                        BsUTWEAMAI.OooO0o(new C8462OooOOo0(oooO0O0.c(), new e$d(oooO0Oo, (C9872eyd3OXAZgV<? super e$d>) null), 1), oooO0Oo.HISPj7KHQ7);
                    }
                } else {
                    boolean z = oooO0oo instanceof OooO0o;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
