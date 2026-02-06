package io.ktor.util;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.ByteChannelsKt$split$1", f = "ByteChannels.kt", l = {27, 31}, m = "invokeSuspend")
final class ByteChannelsKt$split$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C7736Wja3o2vx62 $first;
    final /* synthetic */ C7736Wja3o2vx62 $second;
    final /* synthetic */ R7N8DF4OVS $this_split;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelsKt$split$1(R7N8DF4OVS r7n8df4ovs, C7736Wja3o2vx62 wja3o2vx62, C7736Wja3o2vx62 wja3o2vx622, C9872eyd3OXAZgV<? super ByteChannelsKt$split$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_split = r7n8df4ovs;
        this.$first = wja3o2vx62;
        this.$second = wja3o2vx622;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ByteChannelsKt$split$1 byteChannelsKt$split$1 = new ByteChannelsKt$split$1(this.$this_split, this.$first, this.$second, eyd3oxazgv);
        byteChannelsKt$split$1.L$0 = obj;
        return byteChannelsKt$split$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004a A[Catch:{ all -> 0x001a, all -> 0x00c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0093 A[Catch:{ all -> 0x001a, all -> 0x00c9 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00ae A[SYNTHETIC, Splitter:B:29:0x00ae] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            r2 = 2
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r12.label
            if (r4 == 0) goto L_0x0031
            if (r4 == r1) goto L_0x0025
            if (r4 != r2) goto L_0x001d
            java.lang.Object r4 = r12.L$1
            byte[] r4 = (byte[]) r4
            java.lang.Object r5 = r12.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r5 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ all -> 0x001a }
        L_0x0018:
            r13 = r5
            goto L_0x0042
        L_0x001a:
            r13 = move-exception
            goto L_0x00af
        L_0x001d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0025:
            java.lang.Object r4 = r12.L$1
            byte[] r4 = (byte[]) r4
            java.lang.Object r5 = r12.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r5 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ all -> 0x001a }
            goto L_0x005d
        L_0x0031:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            java.lang.Object r13 = r12.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r13 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r13
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            java.lang.Object r4 = r4.OooooO0()
            byte[] r4 = (byte[]) r4
        L_0x0042:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r5 = r12.$this_split     // Catch:{ all -> 0x001a }
            boolean r5 = r5.OooOo0O()     // Catch:{ all -> 0x001a }
            if (r5 != 0) goto L_0x0094
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r5 = r12.$this_split     // Catch:{ all -> 0x001a }
            r12.L$0 = r13     // Catch:{ all -> 0x001a }
            r12.L$1 = r4     // Catch:{ all -> 0x001a }
            r12.label = r1     // Catch:{ all -> 0x001a }
            int r6 = r4.length     // Catch:{ all -> 0x001a }
            java.lang.Object r5 = r5.OooOOOO(r4, r0, r6, r12)     // Catch:{ all -> 0x001a }
            if (r5 != r3) goto L_0x005a
            return r3
        L_0x005a:
            r11 = r5
            r5 = r13
            r13 = r11
        L_0x005d:
            java.lang.Number r13 = (java.lang.Number) r13     // Catch:{ all -> 0x001a }
            int r13 = r13.intValue()     // Catch:{ all -> 0x001a }
            io.ktor.util.ByteChannelsKt$split$1$1 r6 = new io.ktor.util.ByteChannelsKt$split$1$1     // Catch:{ all -> 0x001a }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r7 = r12.$first     // Catch:{ all -> 0x001a }
            r8 = 0
            r6.<init>(r7, r4, r13, r8)     // Catch:{ all -> 0x001a }
            r7 = 3
            oOOO0O0O.oO0oOoO0.OooOoO r6 = kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(r5, r8, r6, r7)     // Catch:{ all -> 0x001a }
            io.ktor.util.ByteChannelsKt$split$1$2 r9 = new io.ktor.util.ByteChannelsKt$split$1$2     // Catch:{ all -> 0x001a }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r10 = r12.$second     // Catch:{ all -> 0x001a }
            r9.<init>(r10, r4, r13, r8)     // Catch:{ all -> 0x001a }
            oOOO0O0O.oO0oOoO0.OooOoO r13 = kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(r5, r8, r9, r7)     // Catch:{ all -> 0x001a }
            oOOO0O0O.oO0oOoO0.OooOoO0[] r7 = new oOOO0O0O.oO0oOoO0.C8370OooOoO0[r2]     // Catch:{ all -> 0x001a }
            r7[r0] = r6     // Catch:{ all -> 0x001a }
            r7[r1] = r13     // Catch:{ all -> 0x001a }
            java.util.List r13 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r7)     // Catch:{ all -> 0x001a }
            java.util.Collection r13 = (java.util.Collection) r13     // Catch:{ all -> 0x001a }
            r12.L$0 = r5     // Catch:{ all -> 0x001a }
            r12.L$1 = r4     // Catch:{ all -> 0x001a }
            r12.label = r2     // Catch:{ all -> 0x001a }
            java.lang.Object r13 = kotlinx.coroutines.HISPj7KHQ7.Wja3o2vx62(r13, r12)     // Catch:{ all -> 0x001a }
            if (r13 != r3) goto L_0x0018
            return r3
        L_0x0094:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r13 = r12.$this_split     // Catch:{ all -> 0x001a }
            java.lang.Throwable r13 = r13.HISPj7KHQ7()     // Catch:{ all -> 0x001a }
            if (r13 != 0) goto L_0x00ae
            oOOO0O0O.oO0OO00.BsUTWEAMAI r13 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            r13.o00000O0(r4)
        L_0x00a3:
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r13 = r12.$first
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r13)
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r13 = r12.$second
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r13)
            goto L_0x00c6
        L_0x00ae:
            throw r13     // Catch:{ all -> 0x001a }
        L_0x00af:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r0 = r12.$this_split     // Catch:{ all -> 0x00c9 }
            r0.DxDJysLV5r(r13)     // Catch:{ all -> 0x00c9 }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r0 = r12.$first     // Catch:{ all -> 0x00c9 }
            r0.DxDJysLV5r(r13)     // Catch:{ all -> 0x00c9 }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r0 = r12.$second     // Catch:{ all -> 0x00c9 }
            r0.DxDJysLV5r(r13)     // Catch:{ all -> 0x00c9 }
            oOOO0O0O.oO0OO00.BsUTWEAMAI r13 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            r13.o00000O0(r4)
            goto L_0x00a3
        L_0x00c6:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L_0x00c9:
            r13 = move-exception
            oOOO0O0O.oO0OO00.BsUTWEAMAI r0 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            r0.o00000O0(r4)
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r0 = r12.$first
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r0)
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r0 = r12.$second
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt$split$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ByteChannelsKt$split$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
