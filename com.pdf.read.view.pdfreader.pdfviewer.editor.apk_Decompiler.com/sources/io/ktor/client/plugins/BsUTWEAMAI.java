package io.ktor.client.plugins;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new HISPj7KHQ7(2);
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 key = new C7721HISPj7KHQ7("HttpResponseValidator");
    @NotNull
    private final List<Object> callExceptionHandlers;
    /* access modifiers changed from: private */
    public final boolean expectSuccess;
    @NotNull
    private final List<Function2<C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object>> responseValidators;

    public BsUTWEAMAI(List list, List list2, boolean z) {
        C8255OooO0o0.OooOOO0(list, "responseValidators");
        C8255OooO0o0.OooOOO0(list2, "callExceptionHandlers");
        this.responseValidators = list;
        this.callExceptionHandlers = list2;
        this.expectSuccess = z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object DxDJysLV5r(io.ktor.client.plugins.BsUTWEAMAI r5, oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof io.ktor.client.plugins.HttpCallValidator$validateResponse$1
            if (r0 == 0) goto L_0x0016
            r0 = r7
            io.ktor.client.plugins.HttpCallValidator$validateResponse$1 r0 = (io.ktor.client.plugins.HttpCallValidator$validateResponse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            io.ktor.client.plugins.HttpCallValidator$validateResponse$1 r0 = new io.ktor.client.plugins.HttpCallValidator$validateResponse$1
            r0.<init>(r5, r7)
        L_0x001b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r5 = r0.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$0
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r6 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0066
        L_0x0032:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r7 = oOOO0O0O.oO0O00o0.OooO0O0.LOGGER
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Validating response for request "
            r2.<init>(r4)
            io.ktor.client.call.HISPj7KHQ7 r4 = r6.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r4 = r4.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r4 = r4.getUrl()
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r7.trace(r2)
            java.util.List<kotlin.jvm.functions.Function2<oOOO0O0O.ooOOOoo0.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object>> r5 = r5.responseValidators
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x0066:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x007f
            java.lang.Object r7 = r5.next()
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r0.L$0 = r6
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L_0x0066
            goto L_0x0081
        L_0x007f:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0081:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.BsUTWEAMAI.DxDJysLV5r(io.ktor.client.plugins.BsUTWEAMAI, oOOO0O0O.ooOOOoo0.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0073 A[LOOP:0: B:16:0x006d->B:18:0x0073, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit eyd3OXAZgV(io.ktor.client.plugins.BsUTWEAMAI r4, java.lang.Throwable r5, oOOO0O0O.oO0O0O0.Wja3o2vx62 r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof io.ktor.client.plugins.HttpCallValidator$processException$1
            if (r0 == 0) goto L_0x0016
            r0 = r7
            io.ktor.client.plugins.HttpCallValidator$processException$1 r0 = (io.ktor.client.plugins.HttpCallValidator$processException$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            io.ktor.client.plugins.HttpCallValidator$processException$1 r0 = new io.ktor.client.plugins.HttpCallValidator$processException$1
            r0.<init>(r4, r7)
        L_0x001b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            if (r1 == 0) goto L_0x0041
            r4 = 1
            if (r1 == r4) goto L_0x0029
            r4 = 2
            if (r1 != r4) goto L_0x0039
        L_0x0029:
            java.lang.Object r4 = r0.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r0.L$1
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r5 = (oOOO0O0O.oO0O0O0.Wja3o2vx62) r5
            java.lang.Object r5 = r0.L$0
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x006d
        L_0x0039:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r7 = oOOO0O0O.oO0O00o0.OooO0O0.LOGGER
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Processing exception "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " for request "
            r0.append(r5)
            io.ktor.http.SJowARcXwM r5 = r6.getUrl()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r7.trace(r5)
            java.util.List<java.lang.Object> r4 = r4.callExceptionHandlers
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x006d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x007b
            java.lang.Object r5 = r4.next()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r5)
            goto L_0x006d
        L_0x007b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.BsUTWEAMAI.eyd3OXAZgV(io.ktor.client.plugins.BsUTWEAMAI, java.lang.Throwable, oOOO0O0O.oO0O0O0.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):kotlin.Unit");
    }
}
