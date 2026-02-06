package com.moloco.sdk.publisher;

import com.moloco.sdk.publisher.init.MolocoInitParams;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.publisher.Moloco$initialize$1", f = "Moloco.kt", l = {105, 107, 121}, m = "invokeSuspend")
public final class Moloco$initialize$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ MolocoInitParams $initParam;
    final /* synthetic */ MolocoInitializationListener $listener;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Moloco$initialize$1(MolocoInitParams molocoInitParams, MolocoInitializationListener molocoInitializationListener, C9872eyd3OXAZgV<? super Moloco$initialize$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$initParam = molocoInitParams;
        this.$listener = molocoInitializationListener;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Moloco$initialize$1(this.$initParam, this.$listener, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0243  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r27) {
        /*
            r26 = this;
            r1 = r26
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            r3 = 3
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x002e
            if (r2 == r6) goto L_0x002a
            if (r2 == r5) goto L_0x0023
            if (r2 != r3) goto L_0x001b
            java.lang.Object r0 = r1.L$0
            com.moloco.sdk.internal.OooOOO0 r0 = (com.moloco.sdk.internal.OooOOO0) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r27)
            goto L_0x00f3
        L_0x001b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0023:
            kotlin.Wja3o2vx62.Wja3o2vx62(r27)
            r2 = r27
            goto L_0x00a2
        L_0x002a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r27)
            goto L_0x007a
        L_0x002e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r27)
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r8 = "launched the scope to initialize sdk with thread name: "
            r2.<init>(r8)
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            java.lang.String r8 = r8.getName()
            r2.append(r8)
            java.lang.String r8 = " and dispatcher DispatcherProvider().IO"
            r2.append(r8)
            java.lang.String r9 = r2.toString()
            java.lang.String r8 = "Moloco"
            r10 = 0
            r11 = 0
            r12 = 12
            r13 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r7, r8, r9, r10, r11, r12, r13)
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.moloco.sdk.service_locator.DxDJysLV5r.HISPj7KHQ7
            java.lang.Object r2 = r2.getValue()
            com.moloco.sdk.internal.error.crash.Wja3o2vx62 r2 = (com.moloco.sdk.internal.error.crash.Wja3o2vx62) r2
            r1.label = r6
            r2.getClass()
            int r7 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r7 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7
            com.moloco.sdk.internal.error.crash.b$a r8 = new com.moloco.sdk.internal.error.crash.b$a
            r8.<init>(r2, r4)
            java.lang.Object r2 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r7, r8, r1)
            if (r2 != r0) goto L_0x0075
            goto L_0x0077
        L_0x0075:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x0077:
            if (r2 != r0) goto L_0x007a
            return r0
        L_0x007a:
            com.moloco.sdk.publisher.Moloco r2 = com.moloco.sdk.publisher.Moloco.INSTANCE
            com.moloco.sdk.publisher.init.MolocoInitParams r7 = r1.$initParam
            r2.initializeAndroidClientMetrics(r7)
            com.moloco.sdk.internal.publisher.OooOo00 r2 = r2.getInitializationHandler()
            com.moloco.sdk.publisher.init.MolocoInitParams r7 = r1.$initParam
            java.lang.String r7 = r7.getAppKey()
            com.moloco.sdk.publisher.init.MolocoInitParams r8 = r1.$initParam
            com.moloco.sdk.publisher.MediationInfo r8 = r8.getMediationInfo()
            oOOO0O0O.oO0oO00o.SJowARcXwM r9 = com.moloco.sdk.service_locator.R7N8DF4OVS.eyd3OXAZgV
            java.lang.Object r9 = r9.getValue()
            com.moloco.sdk.internal.services.init.OyIbF7L6XB r9 = (com.moloco.sdk.internal.services.init.OyIbF7L6XB) r9
            r1.label = r5
            java.lang.Object r2 = r2.Wja3o2vx62(r7, r8, r9, r1)
            if (r2 != r0) goto L_0x00a2
            return r0
        L_0x00a2:
            com.moloco.sdk.internal.OooOOO0 r2 = (com.moloco.sdk.internal.OooOOO0) r2
            boolean r5 = r2 instanceof com.moloco.sdk.internal.OooOO0O
            if (r5 == 0) goto L_0x00d7
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r8 = "Moloco"
            java.lang.String r9 = "Moloco SDK initialization failed"
            r10 = 0
            r11 = 0
            r12 = 12
            r13 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r7, r8, r9, r10, r11, r12, r13)
            com.moloco.sdk.publisher.MolocoInitializationListener r0 = r1.$listener
            if (r0 == 0) goto L_0x024c
            com.moloco.sdk.publisher.MolocoInitStatus r3 = com.moloco.sdk.internal.publisher.OooOo00.R7N8DF4OVS
            com.moloco.sdk.internal.OooOO0O r2 = (com.moloco.sdk.internal.OooOO0O) r2
            java.lang.Object r2 = r2.HISPj7KHQ7
            com.moloco.sdk.internal.services.init.cWbN6pumKk r2 = (com.moloco.sdk.internal.services.init.cWbN6pumKk) r2
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "errorMessage"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            com.moloco.sdk.publisher.MolocoInitStatus r3 = new com.moloco.sdk.publisher.MolocoInitStatus
            com.moloco.sdk.publisher.Initialization r4 = com.moloco.sdk.publisher.Initialization.FAILURE
            r3.<init>(r4, r2)
            oOOO0O0O.o0ooO00o.C6676OooO0o.OooOoo(r0, r3)
            goto L_0x024c
        L_0x00d7:
            boolean r5 = r2 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r5 == 0) goto L_0x024c
            com.moloco.sdk.publisher.Moloco r5 = com.moloco.sdk.publisher.Moloco.INSTANCE
            r7 = r2
            com.moloco.sdk.internal.OooOO0o r7 = (com.moloco.sdk.internal.C6861OooOO0o) r7
            java.lang.Object r7 = r7.HISPj7KHQ7
            com.moloco.sdk.OooooOO r7 = (com.moloco.sdk.C4988OooooOO) r7
            r5.processInitConfigs(r7)
            r1.L$0 = r2
            r1.label = r3
            java.lang.Object r5 = r5.updateAndroidClientMetricsOnInitSuccess(r1)
            if (r5 != r0) goto L_0x00f2
            return r0
        L_0x00f2:
            r0 = r2
        L_0x00f3:
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.moloco.sdk.service_locator.Wja3o2vx62.BsUTWEAMAI
            java.lang.Object r2 = r2.getValue()
            com.moloco.sdk.internal.ilrd.cWbN6pumKk r2 = (com.moloco.sdk.internal.ilrd.cWbN6pumKk) r2
            com.moloco.sdk.internal.OooOO0o r0 = (com.moloco.sdk.internal.C6861OooOO0o) r0
            java.lang.Object r0 = r0.HISPj7KHQ7
            com.moloco.sdk.OooooOO r0 = (com.moloco.sdk.C4988OooooOO) r0
            r2.getClass()
            java.lang.String r5 = "response"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r5)
            com.moloco.sdk.internal.ilrd.OooO0Oo r5 = r2.Wja3o2vx62
            if (r5 == 0) goto L_0x0115
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x0214
        L_0x0115:
            boolean r5 = r0.OooO0o0()
            if (r5 == 0) goto L_0x0120
            com.moloco.sdk.Ooooo0o r5 = r0.SJowARcXwM()
            goto L_0x0121
        L_0x0120:
            r5 = r4
        L_0x0121:
            if (r5 != 0) goto L_0x0134
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r2 = "No ILRD configuration found"
            r0.<init>(r2)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x0214
        L_0x0134:
            oOOO0O0O.o0o00oo0.o000oOoO r7 = r5.SJowARcXwM()
            boolean r8 = r5.eyd3OXAZgV()
            if (r8 != 0) goto L_0x014f
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r2 = "Publisher has not opted into ILRD collection"
            r0.<init>(r2)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x0214
        L_0x014f:
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L_0x0166
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r2 = "No ILRD supported networks available"
            r0.<init>(r2)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x0214
        L_0x0166:
            kotlinx.coroutines.eyd3OXAZgV r8 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7()
            oOOO0O0O.oO0oOoO0.o0ooOoO r9 = oOOO0O0O.o00oo000.OooO0O0.HISPj7KHQ7()
            oOOO0O0O.oOo00OoO.SJowARcXwM r8 = r8.plus(r9)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r8 = com.moloco.sdk.internal.publisher.C6887OooO0oo.HISPj7KHQ7(r8)
            com.moloco.sdk.internal.ilrd.HISPj7KHQ7 r15 = new com.moloco.sdk.internal.ilrd.HISPj7KHQ7
            java.lang.String r11 = r5.R7N8DF4OVS()
            java.lang.String r9 = "ilrdConfig.rawImpUrl"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r9)
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS r12 = com.moloco.sdk.service_locator.OyIbF7L6XB.Wja3o2vx62()
            int r9 = oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7.o0000OO0
            int r9 = r5.cWbN6pumKk()
            kotlin.time.DurationUnit r10 = kotlin.time.DurationUnit.SECONDS
            long r13 = oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV.cWbN6pumKk(r9, r10)
            int r16 = r5.DxDJysLV5r()
            int r9 = r5.OyIbF7L6XB()
            long r17 = oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV.cWbN6pumKk(r9, r10)
            int r5 = r5.BsUTWEAMAI()
            long r19 = oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV.cWbN6pumKk(r5, r10)
            com.moloco.sdk.internal.services.OooO0o r5 = com.moloco.sdk.service_locator.SJowARcXwM.Wja3o2vx62()
            androidx.lifecycle.ProcessLifecycleOwner$Companion r9 = androidx.lifecycle.ProcessLifecycleOwner.Companion
            androidx.lifecycle.LifecycleOwner r9 = r9.get()
            androidx.lifecycle.Lifecycle r21 = r9.getLifecycle()
            oOOO0O0O.oO0oO00o.SJowARcXwM r9 = com.moloco.sdk.service_locator.SJowARcXwM.eyd3OXAZgV
            java.lang.Object r9 = r9.getValue()
            r22 = r9
            com.moloco.sdk.internal.services.OyIbF7L6XB r22 = (com.moloco.sdk.internal.services.OyIbF7L6XB) r22
            java.lang.String r10 = r0.OooO00o()
            java.lang.String r9 = "response.publisherId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r9)
            java.lang.String r0 = r0.eyd3OXAZgV()
            java.lang.String r9 = "response.appId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)
            oOOO0O0O.oO0oO00o.SJowARcXwM r9 = com.moloco.sdk.service_locator.OooO00o.HISPj7KHQ7
            java.lang.Object r9 = r9.getValue()
            r25 = r9
            com.moloco.sdk.internal.services.SJowARcXwM r25 = (com.moloco.sdk.internal.services.SJowARcXwM) r25
            r9 = r15
            r23 = r10
            r10 = r8
            r3 = r15
            r15 = r16
            r16 = r17
            r18 = r19
            r20 = r5
            r24 = r0
            r9.<init>(r10, r11, r12, r13, r15, r16, r18, r20, r21, r22, r23, r24, r25)
            com.moloco.sdk.internal.ilrd.OooO0Oo r5 = new com.moloco.sdk.internal.ilrd.OooO0Oo
            android.content.Context r0 = r2.HISPj7KHQ7
            r5.<init>(r8, r0, r3, r7)
            r2.Wja3o2vx62 = r5
            monitor-enter(r5)
            oOOO0O0O.oO0oOoO0.o0ooOOo r0 = r5.BsUTWEAMAI     // Catch:{ all -> 0x0249 }
            if (r0 == 0) goto L_0x0201
            boolean r0 = r0.isActive()     // Catch:{ all -> 0x0249 }
            if (r0 != r6) goto L_0x0201
            monitor-exit(r5)
            goto L_0x020e
        L_0x0201:
            com.moloco.sdk.internal.ilrd.e$c r0 = new com.moloco.sdk.internal.ilrd.e$c     // Catch:{ all -> 0x0249 }
            r0.<init>(r5, r4)     // Catch:{ all -> 0x0249 }
            r2 = 3
            oOOO0O0O.oO0oOoO0.o0ooOOo r0 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r8, r4, r4, r0, r2)     // Catch:{ all -> 0x0249 }
            r5.BsUTWEAMAI = r0     // Catch:{ all -> 0x0249 }
            monitor-exit(r5)
        L_0x020e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x0214:
            java.lang.Throwable r0 = kotlin.Result.m4394exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x0231
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "ILRD initialization failed. "
            r3.<init>(r4)
            java.lang.String r4 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o0(r0, r3)
            java.lang.String r3 = "Moloco"
            r5 = 0
            r6 = 0
            r7 = 12
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r2, r3, r4, r5, r6, r7, r8)
        L_0x0231:
            com.moloco.sdk.internal.MolocoLogger r9 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r10 = "Moloco"
            java.lang.String r11 = "Moloco SDK initialization success"
            r12 = 0
            r13 = 0
            r14 = 12
            r15 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r9, r10, r11, r12, r13, r14, r15)
            com.moloco.sdk.publisher.MolocoInitializationListener r0 = r1.$listener
            if (r0 == 0) goto L_0x024c
            com.moloco.sdk.publisher.MolocoInitStatus r2 = com.moloco.sdk.internal.publisher.OooOo00.cWbN6pumKk
            oOOO0O0O.o0ooO00o.C6676OooO0o.OooOoo(r0, r2)
            goto L_0x024c
        L_0x0249:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L_0x024c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.publisher.Moloco$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Moloco$initialize$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
