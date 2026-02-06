package com.moloco.sdk.internal.services.init;

import android.content.SharedPreferences;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.MolocoLogger;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$clearCache$2", f = "InitCache.kt", l = {}, m = "invokeSuspend")
public final class h$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f6395b;
    public final /* synthetic */ HISPj7KHQ7 c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$c(DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super h$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6395b = dxDJysLV5r;
        this.c = hISPj7KHQ7;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((h$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new h$c(this.f6395b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.f6395b.getClass();
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            SJowARcXwM OooO = HISPj7KHQ7.OooO("SDKInitCacheClear");
            try {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Clearing cache for mediation: " + this.c.Wja3o2vx62, (Throwable) null, false, 12, (Object) null);
                SharedPreferences.Editor edit = this.f6395b.HISPj7KHQ7.edit();
                DxDJysLV5r dxDJysLV5r = this.f6395b;
                HISPj7KHQ7 hISPj7KHQ72 = this.c;
                C8255OooO0o0.OooOO0o(edit, "editor");
                dxDJysLV5r.getClass();
                hISPj7KHQ72.getClass();
                for (String remove : EmptyList.INSTANCE) {
                    edit.remove(remove);
                }
                edit.remove(this.c.HISPj7KHQ7());
                if (edit.commit()) {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Successfully cleared cache for mediation: " + this.c.Wja3o2vx62, (Throwable) null, false, 12, (Object) null);
                    this.f6395b.getClass();
                    HISPj7KHQ7 hISPj7KHQ73 = HISPj7KHQ7.HISPj7KHQ7;
                    DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r("SDKInitCacheClear");
                    dxDJysLV5r2.BsUTWEAMAI("Result", "success");
                    HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
                    this.f6395b.getClass();
                    OooO.R7N8DF4OVS("Result", "success");
                    HISPj7KHQ7.OooO0oo(OooO);
                } else {
                    MolocoLogger.warn$default(molocoLogger, "InitCacheImpl", "Failed to clear cache for mediation: " + this.c.Wja3o2vx62, (Throwable) null, false, 12, (Object) null);
                    this.f6395b.getClass();
                    HISPj7KHQ7 hISPj7KHQ74 = HISPj7KHQ7.HISPj7KHQ7;
                    DxDJysLV5r dxDJysLV5r3 = new DxDJysLV5r("SDKInitCacheClear");
                    dxDJysLV5r3.BsUTWEAMAI("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                    dxDJysLV5r3.BsUTWEAMAI("Reason", "commit_failure");
                    HISPj7KHQ7.OooO0oO(dxDJysLV5r3);
                    this.f6395b.getClass();
                    OooO.R7N8DF4OVS("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                    OooO.R7N8DF4OVS("Reason", "commit_failure");
                    HISPj7KHQ7.OooO0oo(OooO);
                }
            } catch (Exception e) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InitCacheImpl", C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Failed to clear cache for mediation: "), this.c.Wja3o2vx62, " with exception"), e, false, 8, (Object) null);
                this.f6395b.getClass();
                HISPj7KHQ7 hISPj7KHQ75 = HISPj7KHQ7.HISPj7KHQ7;
                DxDJysLV5r dxDJysLV5r4 = new DxDJysLV5r("SDKInitCacheClear");
                dxDJysLV5r4.BsUTWEAMAI("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                dxDJysLV5r4.BsUTWEAMAI("Reason", e.getClass().getSimpleName());
                HISPj7KHQ7.OooO0oO(dxDJysLV5r4);
                this.f6395b.getClass();
                OooO.R7N8DF4OVS("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                OooO.R7N8DF4OVS("Reason", e.getClass().getSimpleName());
                HISPj7KHQ7.OooO0oo(OooO);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
