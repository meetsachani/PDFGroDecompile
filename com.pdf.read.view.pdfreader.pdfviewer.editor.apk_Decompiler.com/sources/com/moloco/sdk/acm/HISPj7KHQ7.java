package com.moloco.sdk.acm;

import androidx.core.app.NotificationCompat;
import com.ironsource.d9;
import com.moloco.sdk.acm.eventprocessing.DxDJysLV5r;
import com.moloco.sdk.acm.eventprocessing.SJowARcXwM;
import com.moloco.sdk.acm.eventprocessing.cWbN6pumKk;
import com.moloco.sdk.acm.services.BsUTWEAMAI;
import com.moloco.sdk.acm.services.eyd3OXAZgV;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new Object();
    @NotNull
    private static final String TAG = "AndroidClientMetrics";
    public static OooO00o Wja3o2vx62;
    /* access modifiers changed from: private */
    @NotNull
    public static final AtomicReference<f> _initializationStatus = new AtomicReference<>(f.UNINITIALIZED);
    /* access modifiers changed from: private */
    public static eyd3OXAZgV applicationLifecycleTracker;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8593HISPj7KHQ7 configMutex = C8596eyd3OXAZgV.HISPj7KHQ7();
    /* access modifiers changed from: private */
    public static DxDJysLV5r eventProcessor;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8365OooOo0 ioScope = C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62().plus(OooO0O0.HISPj7KHQ7()));
    /* access modifiers changed from: private */
    @Nullable
    public static OyIbF7L6XB pendingConfigUpdate;
    /* access modifiers changed from: private */
    @NotNull
    public static final CopyOnWriteArrayList<DxDJysLV5r> preInitCountList = new CopyOnWriteArrayList<>();
    /* access modifiers changed from: private */
    @NotNull
    public static final CopyOnWriteArrayList<SJowARcXwM> preInitTimerList = new CopyOnWriteArrayList<>();
    /* access modifiers changed from: private */
    public static cWbN6pumKk requestScheduler;

    public static SJowARcXwM OooO(String str) {
        C8255OooO0o0.OooOOO0(str, d9.h.j0);
        if (_initializationStatus.get() != f.INITIALIZED) {
            com.moloco.sdk.acm.services.DxDJysLV5r.Wja3o2vx62(TAG, "Moloco Client Metrics not initialized");
        }
        SJowARcXwM.Companion.getClass();
        SJowARcXwM sJowARcXwM = new SJowARcXwM(str, new BsUTWEAMAI(new com.moloco.sdk.acm.db.HISPj7KHQ7(2)));
        sJowARcXwM.DxDJysLV5r();
        return sJowARcXwM;
    }

    public static final void OooO00o() {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(ioScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new AndroidClientMetrics$b((C9872eyd3OXAZgV<? super AndroidClientMetrics$b>) null), 3);
    }

    public static void OooO0o(R7N8DF4OVS r7n8df4ovs) {
        com.moloco.sdk.acm.services.DxDJysLV5r.cWbN6pumKk(TAG, "ACM initialize");
        AtomicReference<f> atomicReference = _initializationStatus;
        f fVar = f.UNINITIALIZED;
        f fVar2 = f.INITIALIZING;
        while (!atomicReference.compareAndSet(fVar, fVar2)) {
            if (atomicReference.get() != fVar) {
                return;
            }
        }
        Wja3o2vx62 = new OooO00o(r7n8df4ovs.HISPj7KHQ7(), r7n8df4ovs.DxDJysLV5r(), r7n8df4ovs.BsUTWEAMAI(), r7n8df4ovs.Wja3o2vx62());
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(ioScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new AndroidClientMetrics$a(r7n8df4ovs, (Wja3o2vx62) null, (C9872eyd3OXAZgV<? super AndroidClientMetrics$a>) null), 3);
    }

    public static void OooO0oO(DxDJysLV5r dxDJysLV5r) {
        if (_initializationStatus.get() != f.INITIALIZED) {
            preInitCountList.add(dxDJysLV5r);
            com.moloco.sdk.acm.services.DxDJysLV5r.Wja3o2vx62(TAG, "Moloco Client Metrics not initialized");
            return;
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(ioScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new AndroidClientMetrics$c(dxDJysLV5r, (C9872eyd3OXAZgV<? super AndroidClientMetrics$c>) null), 3);
    }

    public static void OooO0oo(SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, NotificationCompat.CATEGORY_EVENT);
        sJowARcXwM.BsUTWEAMAI();
        if (_initializationStatus.get() != f.INITIALIZED) {
            preInitTimerList.add(sJowARcXwM);
            com.moloco.sdk.acm.services.DxDJysLV5r.Wja3o2vx62(TAG, "Moloco Client Metrics not initialized");
            return;
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(ioScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new AndroidClientMetrics$d(sJowARcXwM, (C9872eyd3OXAZgV<? super AndroidClientMetrics$d>) null), 3);
    }

    public static Object OooOO0O(OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV eyd3oxazgv) {
        String HISPj7KHQ72 = oyIbF7L6XB.HISPj7KHQ7();
        if (HISPj7KHQ72 != null) {
            OooO00o oooO00o = Wja3o2vx62;
            if (oooO00o != null) {
                oooO00o.Wja3o2vx62 = HISPj7KHQ72;
            } else {
                C8255OooO0o0.Ooooo00("opsConfig");
                throw null;
            }
        }
        Long Wja3o2vx622 = oyIbF7L6XB.Wja3o2vx62();
        if (Wja3o2vx622 != null) {
            long longValue = Wja3o2vx622.longValue();
            OooO00o oooO00o2 = Wja3o2vx62;
            if (oooO00o2 != null) {
                oooO00o2.eyd3OXAZgV = longValue;
            } else {
                C8255OooO0o0.Ooooo00("opsConfig");
                throw null;
            }
        }
        cWbN6pumKk cwbn6pumkk = requestScheduler;
        if (cwbn6pumkk != null) {
            Object HISPj7KHQ73 = ((SJowARcXwM) cwbn6pumkk).HISPj7KHQ7(eyd3oxazgv);
            return HISPj7KHQ73 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ73 : Unit.INSTANCE;
        }
        C8255OooO0o0.Ooooo00("requestScheduler");
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOO0(com.moloco.sdk.acm.OyIbF7L6XB r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.moloco.sdk.acm.AndroidClientMetrics$e
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.moloco.sdk.acm.AndroidClientMetrics$e r0 = (com.moloco.sdk.acm.AndroidClientMetrics$e) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.e = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.acm.AndroidClientMetrics$e r0 = new com.moloco.sdk.acm.AndroidClientMetrics$e
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0041
            if (r2 == r4) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0091
        L_0x002b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0033:
            java.lang.Object r8 = r0.f4139b
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r8 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r8
            java.lang.Object r0 = r0.a
            com.moloco.sdk.acm.OyIbF7L6XB r0 = (com.moloco.sdk.acm.OyIbF7L6XB) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r9 = r8
            r8 = r0
            goto L_0x0076
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.util.concurrent.atomic.AtomicReference<com.moloco.sdk.acm.f> r9 = _initializationStatus
            java.lang.Object r9 = r9.get()
            com.moloco.sdk.acm.f r2 = com.moloco.sdk.acm.f.INITIALIZED
            java.lang.String r6 = "AndroidClientMetrics"
            if (r9 == r2) goto L_0x0083
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r9 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7
            boolean r9 = com.moloco.sdk.acm.services.DxDJysLV5r.eyd3OXAZgV
            if (r9 != 0) goto L_0x0057
            goto L_0x0067
        L_0x0057:
            java.lang.String r9 = com.moloco.sdk.acm.services.DxDJysLV5r.R7N8DF4OVS(r6)
            java.lang.String r2 = "ACM updateConfig called when the SDK was not initialized. Initialize the SDK first."
            java.lang.String r2 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7(r2)
            android.util.Log.w(r9, r2, r5)
            com.moloco.sdk.acm.services.DxDJysLV5r.DxDJysLV5r(r9, r2)
        L_0x0067:
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r9 = configMutex
            r0.a = r8
            r0.f4139b = r9
            r0.e = r4
            java.lang.Object r0 = r9.Wja3o2vx62(r5, r0)
            if (r0 != r1) goto L_0x0076
            return r1
        L_0x0076:
            pendingConfigUpdate = r8     // Catch:{ all -> 0x007e }
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x007e }
            r9.OyIbF7L6XB(r5)
            return r8
        L_0x007e:
            r8 = move-exception
            r9.OyIbF7L6XB(r5)
            throw r8
        L_0x0083:
            java.lang.String r9 = "ACM update called. ACM initialized already, proceeding with update"
            com.moloco.sdk.acm.services.DxDJysLV5r.cWbN6pumKk(r6, r9)
            r0.e = r3
            java.lang.Object r8 = OooOO0O(r8, r0)
            if (r8 != r1) goto L_0x0091
            return r1
        L_0x0091:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.HISPj7KHQ7.OooOO0(com.moloco.sdk.acm.OyIbF7L6XB, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
