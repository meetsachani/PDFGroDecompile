package com.moloco.sdk.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class MolocoLogger$b$a extends Lambda implements Function0<Unit> {
    public final /* synthetic */ HISPj7KHQ7 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MolocoLogger$b$a(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.a = hISPj7KHQ7;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002d, code lost:
        if (android.text.TextUtils.isEmpty(r1) != false) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r6 = this;
            com.moloco.sdk.internal.HISPj7KHQ7 r0 = r6.a
            r0.getClass()
            java.lang.String r1 = "debug.moloco.internal_logging"
            r2 = 0
            java.lang.String r3 = "android.os.SystemProperties"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x0031 }
            java.lang.String r4 = "get"
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch:{ Exception -> 0x0031 }
            java.lang.reflect.Method r3 = r3.getMethod(r4, r5)     // Catch:{ Exception -> 0x0031 }
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch:{ Exception -> 0x0031 }
            java.lang.Object r1 = r3.invoke(r2, r1)     // Catch:{ Exception -> 0x0031 }
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.String"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r3)     // Catch:{ Exception -> 0x0031 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x0031 }
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0030 }
            if (r3 == 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r2 = r1
        L_0x0031:
            boolean r1 = java.lang.Boolean.parseBoolean(r2)
            r0.HISPj7KHQ7 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.MolocoLogger$b$a.a():void");
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
