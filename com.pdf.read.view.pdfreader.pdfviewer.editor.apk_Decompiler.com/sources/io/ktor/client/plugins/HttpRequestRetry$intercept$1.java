package io.ktor.client.plugins;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.C7686OooOOo0;
import oOOO0O0O.oO0O00o0.C7692OooOoO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpRequestRetry$intercept$1", f = "HttpRequestRetry.kt", l = {298, 314}, m = "invokeSuspend")
final class HttpRequestRetry$intercept$1 extends SuspendLambda implements Function3<C7692OooOoO0, Wja3o2vx62, C9872eyd3OXAZgV<? super HISPj7KHQ7>, Object> {
    final /* synthetic */ io.ktor.client.HISPj7KHQ7 $client;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ C7686OooOOo0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRequestRetry$intercept$1(C7686OooOOo0 oooOOo0, io.ktor.client.HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpRequestRetry$intercept$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.this$0 = oooOOo0;
        this.$client = hISPj7KHQ7;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v19, resolved type: io.ktor.client.request.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v19, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: kotlin.jvm.functions.Function3} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v22, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v12, resolved type: kotlin.jvm.functions.Function3} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v23, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: io.ktor.client.request.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v11, resolved type: oOOO0O0O.oO0O00o0.OooOoO0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x012b A[SYNTHETIC, Splitter:B:32:0x012b] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0159 A[Catch:{ all -> 0x0077 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0165 A[Catch:{ all -> 0x0077 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x020e  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            r2 = 1
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r1.label
            r4 = 2
            if (r0 == 0) goto L_0x007a
            if (r0 == r2) goto L_0x0049
            if (r0 != r4) goto L_0x0041
            int r0 = r1.I$1
            int r6 = r1.I$0
            java.lang.Object r7 = r1.L$6
            oOOO0O0O.oO0O00o0.OooOOOO r7 = (oOOO0O0O.oO0O00o0.OooOOOO) r7
            java.lang.Object r8 = r1.L$5
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r1.L$4
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r10 = r1.L$3
            kotlin.jvm.functions.Function3 r10 = (kotlin.jvm.functions.Function3) r10
            java.lang.Object r11 = r1.L$2
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            java.lang.Object r12 = r1.L$1
            io.ktor.client.request.Wja3o2vx62 r12 = (io.ktor.client.request.Wja3o2vx62) r12
            java.lang.Object r13 = r1.L$0
            oOOO0O0O.oO0O00o0.OooOoO0 r13 = (oOOO0O0O.oO0O00o0.C7692OooOoO0) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r14 = r4
            r2 = r13
            r5 = 0
        L_0x0034:
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            r16 = r6
            r6 = r0
            r0 = r7
            r7 = r16
            goto L_0x0211
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0049:
            int r6 = r1.I$1
            int r7 = r1.I$0
            java.lang.Object r0 = r1.L$6
            r8 = r0
            io.ktor.client.request.Wja3o2vx62 r8 = (io.ktor.client.request.Wja3o2vx62) r8
            java.lang.Object r0 = r1.L$5
            r9 = r0
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r0 = r1.L$4
            r10 = r0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            java.lang.Object r0 = r1.L$3
            r11 = r0
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            java.lang.Object r0 = r1.L$2
            r12 = r0
            kotlin.jvm.functions.Function3 r12 = (kotlin.jvm.functions.Function3) r12
            java.lang.Object r0 = r1.L$1
            r13 = r0
            io.ktor.client.request.Wja3o2vx62 r13 = (io.ktor.client.request.Wja3o2vx62) r13
            java.lang.Object r0 = r1.L$0
            r14 = r0
            oOOO0O0O.oO0O00o0.OooOoO0 r14 = (oOOO0O0O.oO0O00o0.C7692OooOoO0) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)     // Catch:{ all -> 0x0077 }
            r0 = r18
            goto L_0x015a
        L_0x0077:
            r0 = move-exception
            goto L_0x019a
        L_0x007a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            java.lang.Object r0 = r1.L$0
            oOOO0O0O.oO0O00o0.OooOoO0 r0 = (oOOO0O0O.oO0O00o0.C7692OooOoO0) r0
            java.lang.Object r6 = r1.L$1
            io.ktor.client.request.Wja3o2vx62 r6 = (io.ktor.client.request.Wja3o2vx62) r6
            oOOO0O0O.oO0O0o0O.Wja3o2vx62 r7 = r6.eyd3OXAZgV()
            oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r8 = oOOO0O0O.oO0O00o0.C7685OooOOo.ShouldRetryPerRequestAttributeKey
            oOOO0O0O.oO0O0o0O.BsUTWEAMAI r7 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r7
            java.lang.Object r7 = r7.DxDJysLV5r(r8)
            kotlin.jvm.functions.Function3 r7 = (kotlin.jvm.functions.Function3) r7
            if (r7 != 0) goto L_0x009d
            oOOO0O0O.oO0O00o0.OooOOo0 r7 = r1.this$0
            kotlin.jvm.functions.Function3 r7 = r7.shouldRetry
        L_0x009d:
            oOOO0O0O.oO0O0o0O.Wja3o2vx62 r8 = r6.eyd3OXAZgV()
            oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r9 = oOOO0O0O.oO0O00o0.C7685OooOOo.ShouldRetryOnExceptionPerRequestAttributeKey
            oOOO0O0O.oO0O0o0O.BsUTWEAMAI r8 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r8
            java.lang.Object r8 = r8.DxDJysLV5r(r9)
            kotlin.jvm.functions.Function3 r8 = (kotlin.jvm.functions.Function3) r8
            if (r8 != 0) goto L_0x00b5
            oOOO0O0O.oO0O00o0.OooOOo0 r8 = r1.this$0
            kotlin.jvm.functions.Function3 r8 = r8.shouldRetryOnException
        L_0x00b5:
            oOOO0O0O.oO0O0o0O.Wja3o2vx62 r9 = r6.eyd3OXAZgV()
            oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r10 = oOOO0O0O.oO0O00o0.C7685OooOOo.MaxRetriesPerRequestAttributeKey
            oOOO0O0O.oO0O0o0O.BsUTWEAMAI r9 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r9
            java.lang.Object r9 = r9.DxDJysLV5r(r10)
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto L_0x00cc
            int r9 = r9.intValue()
            goto L_0x00d2
        L_0x00cc:
            oOOO0O0O.oO0O00o0.OooOOo0 r9 = r1.this$0
            int r9 = r9.maxRetries
        L_0x00d2:
            oOOO0O0O.oO0O0o0O.Wja3o2vx62 r10 = r6.eyd3OXAZgV()
            oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r11 = oOOO0O0O.oO0O00o0.C7685OooOOo.RetryDelayPerRequestAttributeKey
            oOOO0O0O.oO0O0o0O.BsUTWEAMAI r10 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r10
            java.lang.Object r10 = r10.DxDJysLV5r(r11)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            if (r10 != 0) goto L_0x00ea
            oOOO0O0O.oO0O00o0.OooOOo0 r10 = r1.this$0
            kotlin.jvm.functions.Function2 r10 = r10.delayMillis
        L_0x00ea:
            oOOO0O0O.oO0O0o0O.Wja3o2vx62 r11 = r6.eyd3OXAZgV()
            oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r12 = oOOO0O0O.oO0O00o0.C7685OooOOo.ModifyRequestPerRequestAttributeKey
            oOOO0O0O.oO0O0o0O.BsUTWEAMAI r11 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r11
            java.lang.Object r11 = r11.DxDJysLV5r(r12)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            if (r11 != 0) goto L_0x0102
            oOOO0O0O.oO0O00o0.OooOOo0 r11 = r1.this$0
            kotlin.jvm.functions.Function2 r11 = r11.modifyRequest
        L_0x0102:
            r12 = 0
            r14 = r0
            r13 = r6
            r6 = r9
            r9 = r11
            r0 = 0
            r11 = r8
            r16 = r12
            r12 = r7
            r7 = r16
        L_0x010e:
            oOOO0O0O.oO0O00o0.OooOOo0 r8 = r1.this$0
            io.ktor.client.plugins.HISPj7KHQ7 r15 = oOOO0O0O.oO0O00o0.C7686OooOOo0.HISPj7KHQ7
            r8.getClass()
            io.ktor.client.request.Wja3o2vx62 r8 = new io.ktor.client.request.Wja3o2vx62
            r8.<init>()
            r8.OooO0o(r13)
            oOOO0O0O.oO0oOoO0.OoooOoO r15 = r13.cWbN6pumKk()
            io.ktor.client.plugins.HttpRequestRetry$prepareRequest$1 r4 = new io.ktor.client.plugins.HttpRequestRetry$prepareRequest$1
            r4.<init>(r8)
            r15.Oooo000(r4)
            if (r0 == 0) goto L_0x013f
            oOOO0O0O.oO0O00o0.OooOOO r4 = new oOOO0O0O.oO0O00o0.OooOOO     // Catch:{ all -> 0x0077 }
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r15 = r0.eyd3OXAZgV()     // Catch:{ all -> 0x0077 }
            java.lang.Throwable r5 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x0077 }
            int r0 = r0.DxDJysLV5r()     // Catch:{ all -> 0x0077 }
            r4.<init>(r0, r13, r5, r15)     // Catch:{ all -> 0x0077 }
            r9.invoke(r4, r8)     // Catch:{ all -> 0x0077 }
        L_0x013f:
            r1.L$0 = r14     // Catch:{ all -> 0x0077 }
            r1.L$1 = r13     // Catch:{ all -> 0x0077 }
            r1.L$2 = r12     // Catch:{ all -> 0x0077 }
            r1.L$3 = r11     // Catch:{ all -> 0x0077 }
            r1.L$4 = r10     // Catch:{ all -> 0x0077 }
            r1.L$5 = r9     // Catch:{ all -> 0x0077 }
            r1.L$6 = r8     // Catch:{ all -> 0x0077 }
            r1.I$0 = r7     // Catch:{ all -> 0x0077 }
            r1.I$1 = r6     // Catch:{ all -> 0x0077 }
            r1.label = r2     // Catch:{ all -> 0x0077 }
            java.lang.Object r0 = r14.HISPj7KHQ7(r8, r1)     // Catch:{ all -> 0x0077 }
            if (r0 != r3) goto L_0x015a
            return r3
        L_0x015a:
            io.ktor.client.call.HISPj7KHQ7 r0 = (io.ktor.client.call.HISPj7KHQ7) r0     // Catch:{ all -> 0x0077 }
            oOOO0O0O.oO0O00o0.OooOOo0 r4 = r1.this$0     // Catch:{ all -> 0x0077 }
            io.ktor.client.plugins.HISPj7KHQ7 r5 = oOOO0O0O.oO0O00o0.C7686OooOOo0.HISPj7KHQ7     // Catch:{ all -> 0x0077 }
            r4.getClass()     // Catch:{ all -> 0x0077 }
            if (r7 >= r6) goto L_0x0199
            oOOO0O0O.oO0O00o0.OooOOOo r4 = new oOOO0O0O.oO0O00o0.OooOOOo     // Catch:{ all -> 0x0077 }
            int r5 = r7 + 1
            r4.<init>(r5)     // Catch:{ all -> 0x0077 }
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r15 = r0.BsUTWEAMAI()     // Catch:{ all -> 0x0077 }
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r2 = r0.R7N8DF4OVS()     // Catch:{ all -> 0x0077 }
            java.lang.Object r2 = r12.invoke(r4, r15, r2)     // Catch:{ all -> 0x0077 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x0077 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x0077 }
            if (r2 == 0) goto L_0x0199
            oOOO0O0O.oO0O00o0.OooOOOO r2 = new oOOO0O0O.oO0O00o0.OooOOOO     // Catch:{ all -> 0x0077 }
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r0 = r0.R7N8DF4OVS()     // Catch:{ all -> 0x0196 }
            r4 = 0
            r2.<init>(r5, r8, r4, r0)     // Catch:{ all -> 0x0196 }
            r7 = r2
            r0 = r6
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r14
            r4 = 1
            r6 = r5
            r5 = 0
            goto L_0x01c5
        L_0x0196:
            r0 = move-exception
            r7 = r5
            goto L_0x019a
        L_0x0199:
            return r0
        L_0x019a:
            oOOO0O0O.oO0O00o0.OooOOo0 r2 = r1.this$0
            io.ktor.client.plugins.HISPj7KHQ7 r4 = oOOO0O0O.oO0O00o0.C7686OooOOo0.HISPj7KHQ7
            r2.getClass()
            if (r7 >= r6) goto L_0x0237
            oOOO0O0O.oO0O00o0.OooOOOo r2 = new oOOO0O0O.oO0O00o0.OooOOOo
            r4 = 1
            int r7 = r7 + r4
            r2.<init>(r7)
            java.lang.Object r2 = r11.invoke(r2, r8, r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0237
            oOOO0O0O.oO0O00o0.OooOOOO r2 = new oOOO0O0O.oO0O00o0.OooOOOO
            r5 = 0
            r2.<init>(r7, r8, r0, r5)
            r0 = r6
            r6 = r7
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r14
            r7 = r2
        L_0x01c5:
            io.ktor.client.HISPj7KHQ7 r2 = r1.$client
            oOOO0O0O.oO0O0o.Wja3o2vx62 r2 = r2.OooO0oo()
            oOOO0O0O.oO0O0o.HISPj7KHQ7 r14 = oOOO0O0O.oO0O00o0.C7686OooOOo0.HttpRequestRetryEvent
            r2.HISPj7KHQ7(r14)
            oOOO0O0O.oO0O00o0.OooOOO0 r2 = new oOOO0O0O.oO0O00o0.OooOOO0
            io.ktor.client.request.Wja3o2vx62 r14 = r7.Wja3o2vx62()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r15 = r7.eyd3OXAZgV()
            java.lang.Throwable r4 = r7.HISPj7KHQ7()
            r2.<init>(r14, r15, r4)
            oOOO0O0O.oO0O00o0.OooOOo0 r4 = r1.this$0
            kotlin.jvm.functions.Function2 r4 = r4.delay
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r6)
            java.lang.Object r2 = r9.invoke(r2, r14)
            r1.L$0 = r13
            r1.L$1 = r12
            r1.L$2 = r11
            r1.L$3 = r10
            r1.L$4 = r9
            r1.L$5 = r8
            r1.L$6 = r7
            r1.I$0 = r6
            r1.I$1 = r0
            r14 = 2
            r1.label = r14
            java.lang.Object r2 = r4.invoke(r2, r1)
            if (r2 != r3) goto L_0x020e
            return r3
        L_0x020e:
            r2 = r13
            goto L_0x0034
        L_0x0211:
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r4 = oOOO0O0O.oO0O00o0.C7685OooOOo.LOGGER
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r15 = "Retrying request "
            r8.<init>(r15)
            io.ktor.http.R7N8DF4OVS r15 = r13.OyIbF7L6XB()
            r8.append(r15)
            java.lang.String r15 = " attempt: "
            r8.append(r15)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            r4.trace(r8)
            r4 = r14
            r14 = r2
            r2 = 1
            goto L_0x010e
        L_0x0237:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestRetry$intercept$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7692OooOoO0 oooOoO0, @NotNull Wja3o2vx62 wja3o2vx62, @Nullable C9872eyd3OXAZgV<? super HISPj7KHQ7> eyd3oxazgv) {
        HttpRequestRetry$intercept$1 httpRequestRetry$intercept$1 = new HttpRequestRetry$intercept$1(this.this$0, this.$client, eyd3oxazgv);
        httpRequestRetry$intercept$1.L$0 = oooOoO0;
        httpRequestRetry$intercept$1.L$1 = wja3o2vx62;
        return httpRequestRetry$intercept$1.invokeSuspend(Unit.INSTANCE);
    }
}
