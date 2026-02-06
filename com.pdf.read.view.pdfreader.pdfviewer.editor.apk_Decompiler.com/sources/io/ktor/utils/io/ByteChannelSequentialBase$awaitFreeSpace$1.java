package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteChannelSequentialBase", f = "ByteChannelSequential.kt", l = {799}, m = "awaitFreeSpace$suspendImpl")
final class ByteChannelSequentialBase$awaitFreeSpace$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelSequentialBase$awaitFreeSpace$1(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super ByteChannelSequentialBase$awaitFreeSpace$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: io.ktor.utils.io.Wja3o2vx62} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            r5.result = r6
            int r6 = r5.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r6 | r0
            r5.label = r6
            io.ktor.utils.io.Wja3o2vx62 r1 = r5.this$0
            int r2 = io.ktor.utils.io.Wja3o2vx62.Wja3o2vx62
            r2 = r6 & r0
            if (r2 == 0) goto L_0x0016
            int r6 = r6 - r0
            r5.label = r6
            r6 = r5
            goto L_0x001b
        L_0x0016:
            io.ktor.utils.io.ByteChannelSequentialBase$awaitFreeSpace$1 r6 = new io.ktor.utils.io.ByteChannelSequentialBase$awaitFreeSpace$1
            r6.<init>(r1, r5)
        L_0x001b:
            java.lang.Object r0 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r6.label
            r4 = 1
            if (r3 == 0) goto L_0x0037
            if (r3 != r4) goto L_0x002f
            java.lang.Object r6 = r6.L$0
            r1 = r6
            io.ktor.utils.io.Wja3o2vx62 r1 = (io.ktor.utils.io.Wja3o2vx62) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x0048
        L_0x002f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r1.Oooo00o()
            r6.L$0 = r1
            r6.label = r4
            java.lang.Object r6 = r1.OooOoOO(r4, r6)
            if (r6 != r2) goto L_0x0048
            goto L_0x004d
        L_0x0048:
            r1.Oooo00O()
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x004d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannelSequentialBase$awaitFreeSpace$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
