package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.net.ConnectivityManager;
import com.moloco.sdk.common_adapter_internal.HISPj7KHQ7;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.services.OooOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6949OooOOoo;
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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$invoke$renderAdResult$1", f = "VastAdLoader.kt", l = {164}, m = "invokeSuspend")
public final class e$f extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO0OO f6609b;
    public final /* synthetic */ C6949OooOOoo c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ String e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$f(OooO0OO oooO0OO, C6949OooOOoo oooOOoo, boolean z, String str, C9872eyd3OXAZgV<? super e$f> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6609b = oooO0OO;
        this.c = oooOOoo;
        this.d = z;
        this.e = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((e$f) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new e$f(this.f6609b, this.c, this.d, this.e, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooO0OO oooO0OO = this.f6609b;
            C6949OooOOoo oooOOoo = this.c;
            OooOOO oooOOO = oooO0OO.BsUTWEAMAI;
            oooOOO.getClass();
            try {
                Object systemService = oooOOO.HISPj7KHQ7.getSystemService("connectivity");
                C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                z = ((ConnectivityManager) systemService).isActiveNetworkMetered();
            } catch (Exception e2) {
                Exception exc = e2;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "isNetworkMetered", exc.toString(), exc, false, 8, (Object) null);
                z = false;
            }
            double d2 = !z ? 10.0d : 2.0d;
            HISPj7KHQ7 BsUTWEAMAI = this.f6609b.cWbN6pumKk.BsUTWEAMAI();
            boolean z2 = this.d;
            String str = this.e;
            this.a = 1;
            obj = oooO0OO.cWbN6pumKk(oooOOoo, (R7N8DF4OVS) null, d2, BsUTWEAMAI, z2, str, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
