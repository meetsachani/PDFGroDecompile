package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.C4988OooooOO;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$updateCache$2", f = "InitCache.kt", l = {}, m = "invokeSuspend")
public final class h$e extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f6397b;
    public final /* synthetic */ HISPj7KHQ7 c;
    public final /* synthetic */ C4988OooooOO d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$e(DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7, C4988OooooOO oooooOO, C9872eyd3OXAZgV<? super h$e> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6397b = dxDJysLV5r;
        this.c = hISPj7KHQ7;
        this.d = oooooOO;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((h$e) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new h$e(this.f6397b, this.c, this.d, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0096 A[Catch:{ Exception -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00d0 A[Catch:{ Exception -> 0x005b }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.String r0 = "success"
            java.lang.String r2 = "Reason"
            java.lang.String r3 = "failure"
            java.lang.String r4 = "Result"
            java.lang.String r5 = "Failed to update cache for mediation: "
            java.lang.String r6 = "Successfully updated cache for mediation: "
            java.lang.String r7 = "Failed to encode SDKInitResponse for mediation: "
            java.lang.String r8 = "Updating cache for mediation: "
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r9 = r1.a
            if (r9 != 0) goto L_0x0170
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            com.moloco.sdk.internal.services.init.DxDJysLV5r r9 = r1.f6397b
            r9.getClass()
            com.moloco.sdk.acm.HISPj7KHQ7 r9 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            java.lang.String r9 = "SDKInitCacheWrite"
            com.moloco.sdk.acm.SJowARcXwM r10 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(r9)
            com.moloco.sdk.internal.MolocoLogger r18 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x005b }
            java.lang.String r12 = "InitCacheImpl"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005b }
            r11.<init>(r8)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r8 = r1.c     // Catch:{ Exception -> 0x005b }
            java.lang.String r8 = r8.Wja3o2vx62     // Catch:{ Exception -> 0x005b }
            r11.append(r8)     // Catch:{ Exception -> 0x005b }
            java.lang.String r13 = r11.toString()     // Catch:{ Exception -> 0x005b }
            r14 = 0
            r15 = 0
            r16 = 12
            r17 = 0
            r11 = r18
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.OooooOO r8 = r1.d     // Catch:{ Exception -> 0x005b }
            byte[] r8 = r8.toByteArray()     // Catch:{ Exception -> 0x005b }
            r11 = 0
            java.lang.String r8 = android.util.Base64.encodeToString(r8, r11)     // Catch:{ Exception -> 0x005b }
            if (r8 == 0) goto L_0x005e
            int r12 = r8.length()     // Catch:{ Exception -> 0x005b }
            if (r12 != 0) goto L_0x007c
            goto L_0x005e
        L_0x005b:
            r0 = move-exception
            goto L_0x011e
        L_0x005e:
            java.lang.String r12 = "InitCacheImpl"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005b }
            r11.<init>(r7)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r7 = r1.c     // Catch:{ Exception -> 0x005b }
            java.lang.String r7 = r7.Wja3o2vx62     // Catch:{ Exception -> 0x005b }
            r11.append(r7)     // Catch:{ Exception -> 0x005b }
            java.lang.String r13 = r11.toString()     // Catch:{ Exception -> 0x005b }
            r14 = 0
            r15 = 0
            r16 = 12
            r17 = 0
            r11 = r18
            com.moloco.sdk.internal.MolocoLogger.warn$default(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x005b }
            r11 = 1
        L_0x007c:
            if (r11 != 0) goto L_0x00d0
            com.moloco.sdk.internal.services.init.DxDJysLV5r r7 = r1.f6397b     // Catch:{ Exception -> 0x005b }
            android.content.SharedPreferences r7 = r7.HISPj7KHQ7     // Catch:{ Exception -> 0x005b }
            android.content.SharedPreferences$Editor r7 = r7.edit()     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r12 = r1.c     // Catch:{ Exception -> 0x005b }
            java.lang.String r12 = r12.HISPj7KHQ7()     // Catch:{ Exception -> 0x005b }
            android.content.SharedPreferences$Editor r7 = r7.putString(r12, r8)     // Catch:{ Exception -> 0x005b }
            boolean r7 = r7.commit()     // Catch:{ Exception -> 0x005b }
            if (r7 == 0) goto L_0x00d0
            java.lang.String r12 = "InitCacheImpl"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005b }
            r7.<init>(r6)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r6 = r1.c     // Catch:{ Exception -> 0x005b }
            java.lang.String r6 = r6.Wja3o2vx62     // Catch:{ Exception -> 0x005b }
            r7.append(r6)     // Catch:{ Exception -> 0x005b }
            java.lang.String r13 = r7.toString()     // Catch:{ Exception -> 0x005b }
            r14 = 0
            r15 = 0
            r16 = 12
            r17 = 0
            r11 = r18
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.DxDJysLV5r r6 = r1.f6397b     // Catch:{ Exception -> 0x005b }
            r6.getClass()     // Catch:{ Exception -> 0x005b }
            r10.R7N8DF4OVS(r4, r0)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r10)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.DxDJysLV5r r6 = r1.f6397b     // Catch:{ Exception -> 0x005b }
            r6.getClass()     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.acm.DxDJysLV5r r6 = new com.moloco.sdk.acm.DxDJysLV5r     // Catch:{ Exception -> 0x005b }
            r6.<init>(r9)     // Catch:{ Exception -> 0x005b }
            r6.BsUTWEAMAI(r4, r0)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r6)     // Catch:{ Exception -> 0x005b }
            goto L_0x016d
        L_0x00d0:
            if (r11 == 0) goto L_0x00d5
            java.lang.String r0 = "encoding_failure"
            goto L_0x00d7
        L_0x00d5:
            java.lang.String r0 = "commit_failure"
        L_0x00d7:
            java.lang.String r12 = "InitCacheImpl"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005b }
            r6.<init>(r5)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r7 = r1.c     // Catch:{ Exception -> 0x005b }
            java.lang.String r7 = r7.Wja3o2vx62     // Catch:{ Exception -> 0x005b }
            r6.append(r7)     // Catch:{ Exception -> 0x005b }
            java.lang.String r7 = " with error: "
            r6.append(r7)     // Catch:{ Exception -> 0x005b }
            r6.append(r0)     // Catch:{ Exception -> 0x005b }
            java.lang.String r13 = r6.toString()     // Catch:{ Exception -> 0x005b }
            r14 = 0
            r15 = 0
            r16 = 12
            r17 = 0
            r11 = r18
            com.moloco.sdk.internal.MolocoLogger.warn$default(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.DxDJysLV5r r6 = r1.f6397b     // Catch:{ Exception -> 0x005b }
            r6.getClass()     // Catch:{ Exception -> 0x005b }
            r10.R7N8DF4OVS(r4, r3)     // Catch:{ Exception -> 0x005b }
            r10.R7N8DF4OVS(r2, r0)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r10)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.internal.services.init.DxDJysLV5r r6 = r1.f6397b     // Catch:{ Exception -> 0x005b }
            r6.getClass()     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.acm.DxDJysLV5r r6 = new com.moloco.sdk.acm.DxDJysLV5r     // Catch:{ Exception -> 0x005b }
            r6.<init>(r9)     // Catch:{ Exception -> 0x005b }
            r6.BsUTWEAMAI(r4, r3)     // Catch:{ Exception -> 0x005b }
            r6.BsUTWEAMAI(r2, r0)     // Catch:{ Exception -> 0x005b }
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r6)     // Catch:{ Exception -> 0x005b }
            goto L_0x016d
        L_0x011e:
            com.moloco.sdk.internal.MolocoLogger r11 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            com.moloco.sdk.internal.services.init.HISPj7KHQ7 r5 = r1.c
            java.lang.String r5 = r5.Wja3o2vx62
            java.lang.String r7 = " with exception"
            java.lang.String r13 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r6, r5, r7)
            java.lang.String r12 = "InitCacheImpl"
            r15 = 0
            r16 = 8
            r17 = 0
            r14 = r0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r11, r12, r13, r14, r15, r16, r17)
            com.moloco.sdk.internal.services.init.DxDJysLV5r r5 = r1.f6397b
            r5.getClass()
            com.moloco.sdk.acm.HISPj7KHQ7 r5 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            r10.R7N8DF4OVS(r4, r3)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r10.R7N8DF4OVS(r2, r5)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r10)
            com.moloco.sdk.internal.services.init.DxDJysLV5r r5 = r1.f6397b
            r5.getClass()
            com.moloco.sdk.acm.DxDJysLV5r r5 = new com.moloco.sdk.acm.DxDJysLV5r
            r5.<init>(r9)
            r5.BsUTWEAMAI(r4, r3)
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r5.BsUTWEAMAI(r2, r0)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r5)
        L_0x016d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x0170:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.h$e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
