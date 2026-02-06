package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UrlPostRequestWorker extends CoroutineWorker {
    public static final /* synthetic */ KProperty[] o0000OO0;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker", f = "PersistentHttpRequest.kt", l = {105}, m = "doWork")
    public final class a extends ContinuationImpl {
        public Object a;

        /* renamed from: b  reason: collision with root package name */
        public Object f6810b;
        public /* synthetic */ Object c;
        public int e;

        public a(C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return UrlPostRequestWorker.this.eyd3OXAZgV(this);
        }
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(UrlPostRequestWorker.class, "url", "<v#0>", 0);
        C8256OooO0oO.SJowARcXwM(propertyReference0Impl);
        o0000OO0 = new KProperty[]{propertyReference0Impl};
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UrlPostRequestWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(DxDJysLV5r.eyd3OXAZgV(context), workerParameters);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(workerParameters, "params");
    }

    public static final String BsUTWEAMAI(Map map) {
        C8255OooO0o0.OooOO0o(map, "doWork$lambda$0(...)");
        return (String) C8190OooOoO0.HISPj7KHQ7(o0000OO0[0].getName(), map);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            boolean r3 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker.a
            if (r3 == 0) goto L_0x0019
            r3 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker$a r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker.a) r3
            int r4 = r3.e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.e = r4
        L_0x0017:
            r9 = r3
            goto L_0x001f
        L_0x0019:
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker$a r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker$a
            r3.<init>(r1)
            goto L_0x0017
        L_0x001f:
            java.lang.Object r1 = r9.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r9.e
            if (r4 == 0) goto L_0x003e
            if (r4 != r2) goto L_0x0036
            java.lang.Object r2 = r9.f6810b
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r3 = r9.a
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x00d3
        L_0x0036:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            io.ktor.client.HISPj7KHQ7 r4 = com.moloco.sdk.service_locator.OyIbF7L6XB.HISPj7KHQ7()
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r1 = r18.getInputData()
            java.util.HashMap r1 = r1.HISPj7KHQ7
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Sending request to "
            r5.<init>(r6)
            java.lang.String r6 = BsUTWEAMAI(r1)
            r5.append(r6)
            java.lang.String r12 = r5.toString()
            r13 = 0
            r14 = 0
            java.lang.String r11 = "PersistentHttpRequest"
            r15 = 12
            r16 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r5 = r18.getInputData()
            java.util.HashMap r5 = r5.HISPj7KHQ7
            java.lang.String r6 = "body"
            java.lang.Object r5 = r5.get(r6)
            boolean r6 = r5 instanceof java.lang.Byte[]
            if (r6 == 0) goto L_0x0093
            java.lang.Byte[] r5 = (java.lang.Byte[]) r5
            int r6 = r5.length
            byte[] r6 = new byte[r6]
            r7 = 0
        L_0x0084:
            int r8 = r5.length
            if (r7 >= r8) goto L_0x0091
            r8 = r5[r7]
            byte r8 = r8.byteValue()
            r6[r7] = r8
            int r7 = r7 + r2
            goto L_0x0084
        L_0x0091:
            r7 = r6
            goto L_0x0095
        L_0x0093:
            r5 = 0
            r7 = r5
        L_0x0095:
            if (r7 != 0) goto L_0x009d
            oOOO0O0O.o00o0Oo0.OooO0O0 r1 = new oOOO0O0O.o00o0Oo0.OooO0O0
            r1.<init>()
            return r1
        L_0x009d:
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r5 = r18.getInputData()
            java.lang.String r6 = "contentType"
            java.lang.String r5 = r5.Wja3o2vx62(r6)
            if (r5 == 0) goto L_0x0119
            int r6 = oOOO0O0O.oO0O0O.DxDJysLV5r.HISPj7KHQ7
            oOOO0O0O.oO0O0O.DxDJysLV5r r8 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.Oooo0o0(r5)
            if (r8 != 0) goto L_0x00b2
            goto L_0x0119
        L_0x00b2:
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r5 = r18.getInputData()
            java.lang.String r6 = "contentEncoding"
            java.lang.String r6 = r5.Wja3o2vx62(r6)
            java.lang.String r5 = BsUTWEAMAI(r1)
            r9.a = r0
            r9.f6810b = r1
            r9.e = r2
            java.lang.Object r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.eyd3OXAZgV(r4, r5, r6, r7, r8, r9)
            if (r2 != r3) goto L_0x00cd
            return r3
        L_0x00cd:
            r3 = r0
            r17 = r2
            r2 = r1
            r1 = r17
        L_0x00d3:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Request to "
            r5.<init>(r6)
            java.lang.String r2 = BsUTWEAMAI(r2)
            r5.append(r2)
            java.lang.String r2 = " was successful: "
            r5.append(r2)
            r5.append(r1)
            java.lang.String r6 = r5.toString()
            r7 = 0
            r8 = 0
            java.lang.String r5 = "PersistentHttpRequest"
            r9 = 12
            r10 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r4, r5, r6, r7, r8, r9, r10)
            if (r1 == 0) goto L_0x0106
            oOOO0O0O.o00o0Oo0.OooO0Oo r1 = oOOO0O0O.o00o0Oo0.C2828OooO0o0.HISPj7KHQ7()
            goto L_0x0118
        L_0x0106:
            int r1 = r3.getRunAttemptCount()
            r2 = 5
            if (r1 < r2) goto L_0x0113
            oOOO0O0O.o00o0Oo0.OooO0O0 r1 = new oOOO0O0O.o00o0Oo0.OooO0O0
            r1.<init>()
            goto L_0x0118
        L_0x0113:
            oOOO0O0O.o00o0Oo0.OooO0OO r1 = new oOOO0O0O.o00o0Oo0.OooO0OO
            r1.<init>()
        L_0x0118:
            return r1
        L_0x0119:
            oOOO0O0O.o00o0Oo0.OooO0O0 r1 = new oOOO0O0O.o00o0Oo0.OooO0O0
            r1.<init>()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.UrlPostRequestWorker.eyd3OXAZgV(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
