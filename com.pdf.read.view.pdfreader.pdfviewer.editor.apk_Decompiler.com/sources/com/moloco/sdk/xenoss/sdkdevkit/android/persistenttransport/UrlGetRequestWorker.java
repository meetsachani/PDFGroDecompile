package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UrlGetRequestWorker extends CoroutineWorker {
    public static final /* synthetic */ KProperty[] o0000OO0;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker", f = "PersistentHttpRequest.kt", l = {84}, m = "doWork")
    public final class a extends ContinuationImpl {
        public Object a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6809b;
        public int d;

        public a(C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f6809b = obj;
            this.d |= Integer.MIN_VALUE;
            return UrlGetRequestWorker.this.eyd3OXAZgV(this);
        }
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(UrlGetRequestWorker.class, "url", "<v#0>", 0);
        C8256OooO0oO.SJowARcXwM(propertyReference0Impl);
        o0000OO0 = new KProperty[]{propertyReference0Impl};
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UrlGetRequestWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(DxDJysLV5r.eyd3OXAZgV(context), workerParameters);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(workerParameters, "params");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker.a
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker$a r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.d = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker$a r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker$a
            r0.<init>(r14)
        L_0x0018:
            java.lang.Object r14 = r0.f6809b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r0 = r0.a
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x008a
        L_0x002b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            io.ktor.client.HISPj7KHQ7 r14 = com.moloco.sdk.service_locator.OyIbF7L6XB.HISPj7KHQ7()
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r2 = r13.getInputData()
            java.util.HashMap r2 = r2.HISPj7KHQ7
            java.util.Map r2 = java.util.Collections.unmodifiableMap(r2)
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Sending request to "
            r5.<init>(r6)
            java.lang.String r6 = "doWork$lambda$0(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r6)
            kotlin.reflect.KProperty[] r11 = o0000OO0
            r12 = 0
            r6 = r11[r12]
            java.lang.String r6 = r6.getName()
            java.lang.Object r6 = oOOO0O0O.oO0oO0.C8190OooOoO0.HISPj7KHQ7(r6, r2)
            java.lang.String r6 = (java.lang.String) r6
            r5.append(r6)
            java.lang.String r6 = r5.toString()
            r7 = 0
            r8 = 0
            java.lang.String r5 = "PersistentHttpRequest"
            r9 = 12
            r10 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r4, r5, r6, r7, r8, r9, r10)
            r4 = r11[r12]
            java.lang.String r4 = r4.getName()
            java.lang.Object r2 = oOOO0O0O.oO0oO0.C8190OooOoO0.HISPj7KHQ7(r4, r2)
            java.lang.String r2 = (java.lang.String) r2
            r0.a = r13
            r0.d = r3
            java.lang.Object r14 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.DxDJysLV5r(r14, r2, r0)
            if (r14 != r1) goto L_0x0089
            return r1
        L_0x0089:
            r0 = r13
        L_0x008a:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L_0x0097
            oOOO0O0O.o00o0Oo0.OooO0Oo r14 = oOOO0O0O.o00o0Oo0.C2828OooO0o0.HISPj7KHQ7()
            goto L_0x00a9
        L_0x0097:
            int r14 = r0.getRunAttemptCount()
            r0 = 5
            if (r14 < r0) goto L_0x00a4
            oOOO0O0O.o00o0Oo0.OooO0O0 r14 = new oOOO0O0O.o00o0Oo0.OooO0O0
            r14.<init>()
            goto L_0x00a9
        L_0x00a4:
            oOOO0O0O.o00o0Oo0.OooO0OO r14 = new oOOO0O0O.o00o0Oo0.OooO0OO
            r14.<init>()
        L_0x00a9:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlGetRequestWorker.eyd3OXAZgV(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
