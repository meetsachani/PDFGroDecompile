package com.moloco.sdk.internal.services.analytics;

import com.moloco.sdk.internal.services.events.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.analytics.AnalyticsServiceImpl$recordApplicationForeground$1", f = "AnalyticsService.kt", l = {31}, m = "invokeSuspend")
public final class b$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6363b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$b(HISPj7KHQ7 hISPj7KHQ7, long j, long j2, C9872eyd3OXAZgV<? super b$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6363b = hISPj7KHQ7;
        this.c = j;
        this.d = j2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((b$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$b(this.f6363b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = this.f6363b;
            OyIbF7L6XB oyIbF7L6XB = hISPj7KHQ7.Wja3o2vx62;
            long j = this.c;
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.Wja3o2vx62 wja3o2vx62 = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.Wja3o2vx62(this.d);
            String str = hISPj7KHQ7.eyd3OXAZgV.HISPj7KHQ7.eyd3OXAZgV;
            this.a = 1;
            obj = ((HISPj7KHQ7) oyIbF7L6XB).HISPj7KHQ7(j, wja3o2vx62, str, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ((cWbN6pumKk) this.f6363b.HISPj7KHQ7).a((String) obj);
        return Unit.INSTANCE;
    }
}
