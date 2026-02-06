package io.ktor.util.cio;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.util.cio.ReadersJvmKt", f = "ReadersJvm.kt", l = {18}, m = "pass")
final class ReadersJvmKt$pass$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ReadersJvmKt$pass$1(C9872eyd3OXAZgV<? super ReadersJvmKt$pass$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0047  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            r6.result = r7
            int r7 = r6.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.label = r7
            r1 = r7 & r0
            if (r1 == 0) goto L_0x0012
            int r7 = r7 - r0
            r6.label = r7
            r7 = r6
            goto L_0x0017
        L_0x0012:
            io.ktor.util.cio.ReadersJvmKt$pass$1 r7 = new io.ktor.util.cio.ReadersJvmKt$pass$1
            r7.<init>(r6)
        L_0x0017:
            java.lang.Object r0 = r7.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r7.label
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r2 = r7.L$2
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            java.lang.Object r4 = r7.L$1
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            java.lang.Object r5 = r7.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r5 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x005c
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = 0
            r2 = r0
            r4 = r2
            r5 = r4
        L_0x0041:
            boolean r0 = r5.OooOo0O()
            if (r0 != 0) goto L_0x0063
            r4.clear()
            r7.L$0 = r5
            r7.L$1 = r4
            r7.L$2 = r2
            r7.label = r3
            r0 = r5
            io.ktor.utils.io.HISPj7KHQ7 r0 = (io.ktor.utils.io.HISPj7KHQ7) r0
            java.lang.Object r0 = r0.OoooOOo(r4, r7)
            if (r0 != r1) goto L_0x005c
            goto L_0x006b
        L_0x005c:
            r4.flip()
            r2.invoke(r4)
            goto L_0x0041
        L_0x0063:
            java.lang.Throwable r7 = r5.HISPj7KHQ7()
            if (r7 != 0) goto L_0x006c
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x006b:
            return r1
        L_0x006c:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.cio.ReadersJvmKt$pass$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
