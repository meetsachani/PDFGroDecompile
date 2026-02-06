package com.moloco.sdk.internal.services;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.moloco.sdk.internal.MolocoLogger;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.ConnectivityServiceImpl$waitForNetwork$hasConnectivity$1", f = "ConnectivityService.kt", l = {46}, m = "invokeSuspend")
public final class v$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Boolean>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOOO f6406b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v$b(OooOOO oooOOO, C9872eyd3OXAZgV<? super v$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6406b = oooOOO;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((v$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new v$b(this.f6406b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        NetworkCapabilities networkCapabilities;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0 || i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            do {
                Object systemService = this.f6406b.HISPj7KHQ7.getSystemService("connectivity");
                C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3))) {
                    return Boolean.TRUE;
                }
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                this.f6406b.getClass();
                MolocoLogger.info$default(molocoLogger, "ConnectivityServiceImpl", "waiting because of no network connection", (Throwable) null, false, 12, (Object) null);
                this.a = 1;
            } while (HISPj7KHQ7.DxDJysLV5r(100, this) != coroutineSingletons);
            return coroutineSingletons;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
