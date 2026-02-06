package com.moloco.sdk.internal.services.init;

import android.util.Base64;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.C4988OooooOO;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.MolocoLogger;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$get$2", f = "InitCache.kt", l = {}, m = "invokeSuspend")
public final class h$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C4988OooooOO>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f6396b;
    public final /* synthetic */ HISPj7KHQ7 c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$d(DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super h$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6396b = dxDJysLV5r;
        this.c = hISPj7KHQ7;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super C4988OooooOO> eyd3oxazgv) {
        return ((h$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new h$d(this.f6396b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.f6396b.getClass();
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            SJowARcXwM OooO = HISPj7KHQ7.OooO("SDKInitCacheRead");
            try {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Reading cache for mediation: " + this.c.Wja3o2vx62, (Throwable) null, false, 12, (Object) null);
                String string = this.f6396b.HISPj7KHQ7.getString(this.c.HISPj7KHQ7(), (String) null);
                C4988OooooOO OooO0oO = string != null ? C4988OooooOO.OooO0oO(Base64.decode(string, 0)) : null;
                if (OooO0oO != null) {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Successfully read cache for mediation: " + this.c.Wja3o2vx62, (Throwable) null, false, 12, (Object) null);
                    this.f6396b.getClass();
                    OooO.R7N8DF4OVS("Result", "success");
                    HISPj7KHQ7.OooO0oo(OooO);
                    this.f6396b.getClass();
                    DxDJysLV5r dxDJysLV5r = new DxDJysLV5r("SDKInitCacheRead");
                    dxDJysLV5r.BsUTWEAMAI("Result", "success");
                    HISPj7KHQ7.OooO0oO(dxDJysLV5r);
                } else {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Failed to read from cache (cache_miss) for mediation: " + this.c.Wja3o2vx62, (Throwable) null, false, 12, (Object) null);
                    this.f6396b.getClass();
                    OooO.R7N8DF4OVS("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                    OooO.R7N8DF4OVS("Reason", "cache_miss");
                    HISPj7KHQ7.OooO0oo(OooO);
                    this.f6396b.getClass();
                    DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r("SDKInitCacheRead");
                    dxDJysLV5r2.BsUTWEAMAI("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                    dxDJysLV5r2.BsUTWEAMAI("Reason", "cache_miss");
                    HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
                }
                return OooO0oO;
            } catch (Exception e) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InitCacheImpl", C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Failed to read cache for mediation: "), this.c.Wja3o2vx62, " with exception"), e, false, 8, (Object) null);
                this.f6396b.getClass();
                HISPj7KHQ7 hISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7;
                OooO.R7N8DF4OVS("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                OooO.R7N8DF4OVS("Reason", e.getClass().getSimpleName());
                HISPj7KHQ7.OooO0oo(OooO);
                this.f6396b.getClass();
                DxDJysLV5r dxDJysLV5r3 = new DxDJysLV5r("SDKInitCacheRead");
                dxDJysLV5r3.BsUTWEAMAI("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                dxDJysLV5r3.BsUTWEAMAI("Reason", e.getClass().getSimpleName());
                HISPj7KHQ7.OooO0oO(dxDJysLV5r3);
                return null;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
