package com.moloco.sdk.internal.services.usertracker;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.usertracker.UserTrackerServiceImpl", f = "UserTrackerService.kt", l = {48, 29}, m = "clear")
public final class g$a extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6403b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Wja3o2vx62 d;
    public int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g$a(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super g$a> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.d = wja3o2vx62;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005c, code lost:
        if (r3 == r2) goto L_0x008e;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            r7.c = r8
            int r8 = r7.e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r8 | r0
            r7.e = r8
            com.moloco.sdk.internal.services.usertracker.Wja3o2vx62 r8 = r7.d
            r8.getClass()
            int r1 = r7.e
            r2 = r1 & r0
            if (r2 == 0) goto L_0x0019
            int r1 = r1 - r0
            r7.e = r1
            r0 = r7
            goto L_0x001e
        L_0x0019:
            com.moloco.sdk.internal.services.usertracker.g$a r0 = new com.moloco.sdk.internal.services.usertracker.g$a
            r0.<init>(r8, r7)
        L_0x001e:
            java.lang.Object r1 = r0.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r0.e
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L_0x004d
            if (r3 == r6) goto L_0x003f
            if (r3 != r5) goto L_0x0037
            java.lang.Object r8 = r0.a
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r8 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)     // Catch:{ all -> 0x0035 }
            goto L_0x0089
        L_0x0035:
            r0 = move-exception
            goto L_0x008f
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x003f:
            java.lang.Object r8 = r0.f6403b
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r8 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r8
            java.lang.Object r3 = r0.a
            com.moloco.sdk.internal.services.usertracker.Wja3o2vx62 r3 = (com.moloco.sdk.internal.services.usertracker.Wja3o2vx62) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r1 = r8
            r8 = r3
            goto L_0x005f
        L_0x004d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r0.a = r8
            kotlinx.coroutines.sync.Wja3o2vx62 r1 = r8.eyd3OXAZgV
            r0.f6403b = r1
            r0.e = r6
            java.lang.Object r3 = r1.Wja3o2vx62(r4, r0)
            if (r3 != r2) goto L_0x005f
            goto L_0x008e
        L_0x005f:
            com.moloco.sdk.internal.services.usertracker.HISPj7KHQ7 r8 = r8.Wja3o2vx62     // Catch:{ all -> 0x0093 }
            r0.a = r1     // Catch:{ all -> 0x0093 }
            r0.f6403b = r4     // Catch:{ all -> 0x0093 }
            r0.e = r5     // Catch:{ all -> 0x0093 }
            java.lang.String r3 = "com.moloco.sdk.mref"
            com.moloco.sdk.internal.services.SJowARcXwM r8 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0093 }
            r8.getClass()     // Catch:{ all -> 0x0093 }
            kotlinx.coroutines.eyd3OXAZgV r5 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ all -> 0x0093 }
            com.moloco.sdk.internal.services.d0$g r6 = new com.moloco.sdk.internal.services.d0$g     // Catch:{ all -> 0x0093 }
            r6.<init>(r8, r3, r4)     // Catch:{ all -> 0x0093 }
            java.lang.Object r8 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r5, r6, r0)     // Catch:{ all -> 0x0093 }
            if (r8 != r2) goto L_0x007e
            goto L_0x0080
        L_0x007e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0093 }
        L_0x0080:
            if (r8 != r2) goto L_0x0083
            goto L_0x0085
        L_0x0083:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0093 }
        L_0x0085:
            if (r8 != r2) goto L_0x0088
            goto L_0x008e
        L_0x0088:
            r8 = r1
        L_0x0089:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0035 }
            r8.OyIbF7L6XB(r4)
        L_0x008e:
            return r2
        L_0x008f:
            r1 = r8
            goto L_0x0095
        L_0x0091:
            r0 = r8
            goto L_0x0095
        L_0x0093:
            r8 = move-exception
            goto L_0x0091
        L_0x0095:
            r1.OyIbF7L6XB(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.usertracker.g$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
