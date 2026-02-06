package com.moloco.sdk.internal.publisher;

import android.net.Uri;
import com.ironsource.m5;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooO00o;
import com.moloco.sdk.internal.services.events.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.InternalAdShowListenerImpl$onAdShowSuccess$2$1", f = "InternalAdShowListener.kt", l = {97}, m = "invokeSuspend")
public final class z$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C6895OooOo0o f6360b;
    public final /* synthetic */ long c;
    public final /* synthetic */ C6885OooO0o0 d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z$b(C6895OooOo0o oooOo0o, long j, C6885OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super z$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6360b = oooOo0o;
        this.c = j;
        this.d = oooO0o0;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((z$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new z$b(this.f6360b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OyIbF7L6XB oyIbF7L6XB = this.f6360b.o0000OOO;
            long j = this.c;
            BsUTWEAMAI bsUTWEAMAI = BsUTWEAMAI.HISPj7KHQ7;
            String str = this.d.HISPj7KHQ7;
            this.a = 1;
            obj = ((HISPj7KHQ7) oyIbF7L6XB).HISPj7KHQ7(j, bsUTWEAMAI, str, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str2 = (String) obj;
        OooO00o oooO00o = this.f6360b.o0000OoO;
        oooO00o.getClass();
        C8255OooO0o0.OooOOO0(str2, m5.y);
        try {
            Uri parse = Uri.parse(str2);
            R7N8DF4OVS r7n8df4ovs = oooO00o.HISPj7KHQ7;
            String uri = parse.toString();
            C8255OooO0o0.OooOO0o(uri, "preparedUrl.toString()");
            ((cWbN6pumKk) r7n8df4ovs).a(uri);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "BUrlTrackerImpl", e.toString(), (Throwable) null, false, 12, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
