package com.moloco.sdk.internal.publisher;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.Base64GzippedBidProcessor$process$2", f = "BidProcessor.kt", l = {}, m = "invokeSuspend")
public final class n$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super String>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOOO0 f6322b;
    public final /* synthetic */ String c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n$b(OooOOO0 oooOOO0, String str, C9872eyd3OXAZgV<? super n$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6322b = oooOOO0;
        this.c = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super String> eyd3oxazgv) {
        return ((n$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new n$b(this.f6322b, this.c, eyd3oxazgv);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:16|17|18|19) */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r2.close();
        r3.close();
        r9 = r4.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        com.moloco.sdk.internal.MolocoLogger.warn$default(com.moloco.sdk.internal.MolocoLogger.INSTANCE, "Base64GzippedBidProcessor", "Failed to unzip bidresponse, perhaps a non-gzipped response", (java.lang.Throwable) null, false, 12, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r2.close();
        r3.close();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x008c */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r1.a
            if (r0 != 0) goto L_0x00c8
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            com.moloco.sdk.internal.MolocoLogger r8 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Base64 Gzipped supported "
            r0.<init>(r2)
            com.moloco.sdk.publisher.Moloco r2 = com.moloco.sdk.publisher.Moloco.INSTANCE
            com.moloco.sdk.publisher.MediationInfo r2 = r2.getMediationInfo$moloco_sdk_release()
            r9 = 0
            if (r2 == 0) goto L_0x0022
            java.lang.String r2 = r2.getName()
            goto L_0x0023
        L_0x0022:
            r2 = r9
        L_0x0023:
            java.lang.String r3 = " mediation is detected. Starting bid response pre-process."
            java.lang.String r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r0, r2, r3)
            r6 = 4
            r7 = 0
            java.lang.String r3 = "Base64GzippedBidProcessor"
            r5 = 0
            r2 = r8
            com.moloco.sdk.internal.MolocoLogger.debug$default(r2, r3, r4, r5, r6, r7)
            com.moloco.sdk.internal.publisher.OooOOO0 r0 = r1.f6322b
            java.lang.String r2 = r1.c
            r0.getClass()
            java.lang.String r0 = "Base64 decoded bidresponse: "
            r10 = 0
            byte[] r11 = android.util.Base64.decode(r2, r10)     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r2 = "decode(response, Base64.DEFAULT)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r2)     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r3 = "Base64GzippedBidProcessor"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a9 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x00a9 }
            r2.append(r11)     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r4 = r2.toString()     // Catch:{ Exception -> 0x00a9 }
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r8
            com.moloco.sdk.internal.MolocoLogger.debug$default(r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x00a9 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x00a9 }
            r2.<init>(r11)     // Catch:{ Exception -> 0x00a9 }
            java.util.zip.GZIPInputStream r3 = new java.util.zip.GZIPInputStream     // Catch:{ Exception -> 0x00a9 }
            r0 = 2048(0x800, float:2.87E-42)
            r3.<init>(r2, r0)     // Catch:{ Exception -> 0x00a9 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a9 }
            r4.<init>()     // Catch:{ Exception -> 0x00a9 }
            byte[] r0 = new byte[r0]     // Catch:{ Exception -> 0x00a9 }
        L_0x006d:
            int r5 = r3.read(r0)     // Catch:{ Exception -> 0x008c }
            r6 = -1
            if (r5 == r6) goto L_0x0081
            java.lang.String r6 = new java.lang.String     // Catch:{ Exception -> 0x008c }
            java.nio.charset.Charset r7 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ Exception -> 0x008c }
            r6.<init>(r0, r10, r5, r7)     // Catch:{ Exception -> 0x008c }
            r4.append(r6)     // Catch:{ Exception -> 0x008c }
            goto L_0x006d
        L_0x007f:
            r0 = move-exception
            goto L_0x00a2
        L_0x0081:
            r2.close()     // Catch:{ Exception -> 0x00a9 }
            r3.close()     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r9 = r4.toString()     // Catch:{ Exception -> 0x00a9 }
            goto L_0x00b8
        L_0x008c:
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ all -> 0x007f }
            java.lang.String r11 = "Base64GzippedBidProcessor"
            java.lang.String r12 = "Failed to unzip bidresponse, perhaps a non-gzipped response"
            r15 = 12
            r16 = 0
            r13 = 0
            r14 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x007f }
            r2.close()     // Catch:{ Exception -> 0x00a9 }
            r3.close()     // Catch:{ Exception -> 0x00a9 }
            goto L_0x00b8
        L_0x00a2:
            r2.close()     // Catch:{ Exception -> 0x00a9 }
            r3.close()     // Catch:{ Exception -> 0x00a9 }
            throw r0     // Catch:{ Exception -> 0x00a9 }
        L_0x00a9:
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r15 = 12
            r16 = 0
            java.lang.String r11 = "Base64GzippedBidProcessor"
            java.lang.String r12 = "Failed to base64 decode bidresponse, perhpas a non-base64 encoded response"
            r13 = 0
            r14 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r10, r11, r12, r13, r14, r15, r16)
        L_0x00b8:
            java.lang.String r0 = "Processed bidresponse: "
            java.lang.String r4 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r0, r9)
            r6 = 4
            r7 = 0
            java.lang.String r3 = "Base64GzippedBidProcessor"
            r5 = 0
            r2 = r8
            com.moloco.sdk.internal.MolocoLogger.debug$default(r2, r3, r4, r5, r6, r7)
            return r9
        L_0x00c8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.n$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
