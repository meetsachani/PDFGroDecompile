package com.moloco.sdk.internal.error.crash;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.error.crash.CrashDetectorServiceImpl$register$2", f = "CrashDetectorService.kt", l = {}, m = "invokeSuspend")
public final class b$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Wja3o2vx62 f6277b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$a(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super b$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6277b = wja3o2vx62;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((b$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$a(this.f6277b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Wja3o2vx62 wja3o2vx62 = this.f6277b;
            if (wja3o2vx62.Wja3o2vx62 == null) {
                wja3o2vx62.Wja3o2vx62 = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new HISPj7KHQ7(this.f6277b, 0));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0058, code lost:
        r3 = r20.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x005c, code lost:
        if (r3 != null) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005f, code lost:
        r3 = r3.getStackTrace();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, "cause.stackTrace");
        r4 = r3.length;
        r6 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x006a, code lost:
        if (r6 >= r4) goto L_0x0016;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x006c, code lost:
        r10 = r3[r6].getClassName();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, "stackTraceElement.className");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0079, code lost:
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r10, "com.moloco.sdk", false) == false) goto L_0x00b1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x007b, code lost:
        com.moloco.sdk.internal.MolocoLogger.error$default(com.moloco.sdk.internal.MolocoLogger.INSTANCE, "MolocoSDKExceptionFilter", "SDK detected in stacktrace", (java.lang.Throwable) null, false, 12, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00b1, code lost:
        r6 = r6 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0016, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.moloco.sdk.internal.error.crash.Wja3o2vx62 r18, java.lang.Thread r19, java.lang.Throwable r20) {
        /*
            r0 = r18
            r8 = r20
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r1 = r0.HISPj7KHQ7
            java.lang.String r2 = "throwable"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r2)
            r1.getClass()
            java.lang.Object r2 = r1.o0000OO
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0016:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00b4
            java.lang.Object r3 = r2.next()
            com.moloco.sdk.internal.error.crash.filters.HISPj7KHQ7 r3 = (com.moloco.sdk.internal.error.crash.filters.HISPj7KHQ7) r3
            r3.getClass()
            java.lang.StackTraceElement[] r3 = r20.getStackTrace()
            java.lang.String r4 = "crash.stackTrace"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)
            int r4 = r3.length
            r5 = 0
            r6 = r5
        L_0x0031:
            java.lang.String r7 = "com.moloco.sdk"
            java.lang.String r9 = "stackTraceElement.className"
            if (r6 >= r4) goto L_0x0058
            r10 = r3[r6]
            java.lang.String r10 = r10.getClassName()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r9)
            boolean r7 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r10, r7, r5)
            if (r7 == 0) goto L_0x0055
            com.moloco.sdk.internal.MolocoLogger r9 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r14 = 12
            r15 = 0
            java.lang.String r10 = "MolocoSDKExceptionFilter"
            java.lang.String r11 = "SDK detected in stacktrace"
            r12 = 0
            r13 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r9, r10, r11, r12, r13, r14, r15)
            goto L_0x008a
        L_0x0055:
            int r6 = r6 + 1
            goto L_0x0031
        L_0x0058:
            java.lang.Throwable r3 = r20.getCause()
            if (r3 != 0) goto L_0x005f
            goto L_0x0016
        L_0x005f:
            java.lang.StackTraceElement[] r3 = r3.getStackTrace()
            java.lang.String r4 = "cause.stackTrace"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)
            int r4 = r3.length
            r6 = r5
        L_0x006a:
            if (r6 >= r4) goto L_0x0016
            r10 = r3[r6]
            java.lang.String r10 = r10.getClassName()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r9)
            boolean r10 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r10, r7, r5)
            if (r10 == 0) goto L_0x00b1
            com.moloco.sdk.internal.MolocoLogger r11 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r16 = 12
            r17 = 0
            java.lang.String r12 = "MolocoSDKExceptionFilter"
            java.lang.String r13 = "SDK detected in stacktrace"
            r14 = 0
            r15 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r11, r12, r13, r14, r15, r16, r17)
        L_0x008a:
            com.moloco.sdk.acm.HISPj7KHQ7 r2 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r2 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r3 = com.moloco.sdk.internal.client_metrics_data.a.CrashDetected
            java.lang.String r3 = r3.b()
            r2.<init>(r3)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r2)
            java.lang.Object r1 = r1.o0000OOO
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r1 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r1
            r1.getClass()
            com.moloco.sdk.internal.MolocoLogger r1 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r3 = "SDK Crashed"
            r5 = 0
            java.lang.String r2 = "ErrorReportingApi"
            r6 = 8
            r7 = 0
            r4 = r20
            com.moloco.sdk.internal.MolocoLogger.error$default(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x00c3
        L_0x00b1:
            int r6 = r6 + 1
            goto L_0x006a
        L_0x00b4:
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r15 = 12
            r16 = 0
            java.lang.String r11 = "CrashHandlerService"
            java.lang.String r12 = "App Crashed"
            r13 = 0
            r14 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r10, r11, r12, r13, r14, r15, r16)
        L_0x00c3:
            java.lang.Thread$UncaughtExceptionHandler r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x00cf
            r1 = r19
            r0.uncaughtException(r1, r8)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x00d0
        L_0x00cf:
            r0 = 0
        L_0x00d0:
            if (r0 == 0) goto L_0x00d3
            return
        L_0x00d3:
            r0 = 2
            java.lang.System.exit(r0)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "System.exit returned normally, while it was supposed to halt JVM."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.error.crash.b$a.a(com.moloco.sdk.internal.error.crash.Wja3o2vx62, java.lang.Thread, java.lang.Throwable):void");
    }
}
