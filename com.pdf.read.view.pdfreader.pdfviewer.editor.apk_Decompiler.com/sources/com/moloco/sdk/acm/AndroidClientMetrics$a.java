package com.moloco.sdk.acm;

import androidx.lifecycle.ProcessLifecycleOwner;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.acm.db.MetricsDb;
import com.moloco.sdk.acm.db.SJowARcXwM;
import com.moloco.sdk.acm.eventprocessing.BsUTWEAMAI;
import com.moloco.sdk.acm.eventprocessing.cWbN6pumKk;
import com.moloco.sdk.acm.services.DxDJysLV5r;
import com.moloco.sdk.acm.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.AndroidClientMetrics$initialize$1", f = "AndroidClientMetrics.kt", l = {258, 124}, m = "invokeSuspend")
public final class AndroidClientMetrics$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f4135b;
    public final /* synthetic */ R7N8DF4OVS c;
    public final /* synthetic */ Wja3o2vx62 d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidClientMetrics$a(R7N8DF4OVS r7n8df4ovs, Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super AndroidClientMetrics$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = r7n8df4ovs;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AndroidClientMetrics$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AndroidClientMetrics$a(this.c, (Wja3o2vx62) null, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        C8593HISPj7KHQ7 hISPj7KHQ7;
        C8593HISPj7KHQ7 hISPj7KHQ72;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.f4135b;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            SJowARcXwM OooOo0o = MetricsDb.HISPj7KHQ7.OooO00o(this.c.eyd3OXAZgV()).OooOo0o();
            HISPj7KHQ7 hISPj7KHQ73 = new HISPj7KHQ7(2);
            HISPj7KHQ7 hISPj7KHQ74 = HISPj7KHQ7.HISPj7KHQ7;
            OooO00o oooO00o = HISPj7KHQ7.Wja3o2vx62;
            if (oooO00o != null) {
                com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx62 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62(oooO00o, this.c.eyd3OXAZgV());
                OooO00o oooO00o2 = HISPj7KHQ7.Wja3o2vx62;
                if (oooO00o2 != null) {
                    HISPj7KHQ7.requestScheduler = new com.moloco.sdk.acm.eventprocessing.SJowARcXwM(wja3o2vx62, oooO00o2, HISPj7KHQ7.ioScope);
                    HISPj7KHQ7.applicationLifecycleTracker = new eyd3OXAZgV(ProcessLifecycleOwner.Companion.get().getLifecycle(), new com.moloco.sdk.acm.services.HISPj7KHQ7(wja3o2vx62, HISPj7KHQ7.ioScope));
                    cWbN6pumKk SJowARcXwM = HISPj7KHQ7.requestScheduler;
                    if (SJowARcXwM != null) {
                        eyd3OXAZgV HISPj7KHQ7 = HISPj7KHQ7.applicationLifecycleTracker;
                        if (HISPj7KHQ7 != null) {
                            HISPj7KHQ7.eventProcessor = new BsUTWEAMAI(OooOo0o, hISPj7KHQ73, SJowARcXwM, HISPj7KHQ7);
                            HISPj7KHQ7._initializationStatus.set(f.INITIALIZED);
                            hISPj7KHQ72 = HISPj7KHQ7.configMutex;
                            this.a = hISPj7KHQ72;
                            this.f4135b = 1;
                            if (hISPj7KHQ72.Wja3o2vx62((Object) null, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            C8255OooO0o0.Ooooo00("applicationLifecycleTracker");
                            throw null;
                        }
                    } else {
                        C8255OooO0o0.Ooooo00("requestScheduler");
                        throw null;
                    }
                } else {
                    C8255OooO0o0.Ooooo00("opsConfig");
                    throw null;
                }
            } else {
                C8255OooO0o0.Ooooo00("opsConfig");
                throw null;
            }
        } else if (i == 1) {
            C8593HISPj7KHQ7 hISPj7KHQ75 = (C8593HISPj7KHQ7) this.a;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
                hISPj7KHQ72 = hISPj7KHQ75;
            } catch (IllegalStateException e) {
                DxDJysLV5r.eyd3OXAZgV("MetricsDb", "Unable to create metrics db", e, 8);
                HISPj7KHQ7._initializationStatus.set(f.UNINITIALIZED);
            } catch (Exception e2) {
                DxDJysLV5r.eyd3OXAZgV("AndroidClientMetrics", "Initialization error", e2, 8);
                HISPj7KHQ7._initializationStatus.set(f.UNINITIALIZED);
            }
        } else if (i == 2) {
            hISPj7KHQ7 = (C8593HISPj7KHQ7) this.a;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
                Unit unit = Unit.INSTANCE;
                hISPj7KHQ72 = hISPj7KHQ7;
                hISPj7KHQ72.OyIbF7L6XB((Object) null);
                HISPj7KHQ7.OooO00o();
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            OyIbF7L6XB BsUTWEAMAI = HISPj7KHQ7.pendingConfigUpdate;
            if (BsUTWEAMAI != null) {
                HISPj7KHQ7 hISPj7KHQ76 = HISPj7KHQ7.HISPj7KHQ7;
                HISPj7KHQ7.pendingConfigUpdate = null;
                DxDJysLV5r.Wja3o2vx62("AndroidClientMetrics", "Updating config with pending config");
                this.a = hISPj7KHQ72;
                this.f4135b = 2;
                if (HISPj7KHQ7.OooOO0O(BsUTWEAMAI, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                hISPj7KHQ7 = hISPj7KHQ72;
                Unit unit2 = Unit.INSTANCE;
                hISPj7KHQ72 = hISPj7KHQ7;
            }
            hISPj7KHQ72.OyIbF7L6XB((Object) null);
            HISPj7KHQ7.OooO00o();
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            Throwable th4 = th3;
            hISPj7KHQ7 = hISPj7KHQ72;
            th = th4;
            hISPj7KHQ7.OyIbF7L6XB((Object) null);
            throw th;
        }
    }
}
