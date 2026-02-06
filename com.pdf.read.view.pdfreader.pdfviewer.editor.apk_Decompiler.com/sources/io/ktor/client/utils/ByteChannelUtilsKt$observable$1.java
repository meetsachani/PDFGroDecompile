package io.ktor.client.utils;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oo0.OooOO0;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.utils.ByteChannelUtilsKt$observable$1", f = "ByteChannelUtils.kt", l = {23, 24, 26, 31}, m = "invokeSuspend")
final class ByteChannelUtilsKt$observable$1 extends SuspendLambda implements Function2<OooOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Long $contentLength;
    final /* synthetic */ Function3<Long, Long, C9872eyd3OXAZgV<? super Unit>, Object> $listener;
    final /* synthetic */ R7N8DF4OVS $this_observable;
    int I$0;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelUtilsKt$observable$1(Long l, R7N8DF4OVS r7n8df4ovs, Function3<? super Long, ? super Long, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function3, C9872eyd3OXAZgV<? super ByteChannelUtilsKt$observable$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$contentLength = l;
        this.$this_observable = r7n8df4ovs;
        this.$listener = function3;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ByteChannelUtilsKt$observable$1 byteChannelUtilsKt$observable$1 = new ByteChannelUtilsKt$observable$1(this.$contentLength, this.$this_observable, this.$listener, eyd3oxazgv);
        byteChannelUtilsKt$observable$1.L$0 = obj;
        return byteChannelUtilsKt$observable$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: oOOO0O0O.oO0O0oo0.OooO00o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: oOOO0O0O.oO0OO00.BsUTWEAMAI} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0157  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r18
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            r3 = 0
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            if (r2 == 0) goto L_0x00af
            if (r2 == r9) goto L_0x0084
            if (r2 == r8) goto L_0x0059
            if (r2 == r7) goto L_0x002c
            if (r2 != r6) goto L_0x0024
            java.lang.Object r2 = r1.L$1
            java.lang.Object r0 = r1.L$0
            r3 = r0
            oOOO0O0O.oO0OO00.BsUTWEAMAI r3 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r19)     // Catch:{ all -> 0x0021 }
            goto L_0x019e
        L_0x0021:
            r0 = move-exception
            goto L_0x01a6
        L_0x0024:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002c:
            long r10 = r1.J$1
            long r12 = r1.J$0
            java.lang.Object r2 = r1.L$5
            byte[] r2 = (byte[]) r2
            java.lang.Object r14 = r1.L$4
            java.lang.Object r15 = r1.L$3
            kotlin.jvm.functions.Function3 r15 = (kotlin.jvm.functions.Function3) r15
            java.lang.Object r6 = r1.L$2
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r6 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r6
            java.lang.Object r4 = r1.L$1
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r4
            java.lang.Object r5 = r1.L$0
            oOOO0O0O.oO0O0oo0.OooOO0 r5 = (oOOO0O0O.oO0O0oo0.OooOO0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r19)     // Catch:{ all -> 0x0054 }
            r8 = r10
            r10 = r14
            r11 = r15
            r14 = r7
            r16 = r12
            r12 = r6
            r6 = r16
            goto L_0x015f
        L_0x0054:
            r0 = move-exception
            r3 = r4
            r2 = r14
            goto L_0x01a6
        L_0x0059:
            int r2 = r1.I$0
            long r4 = r1.J$1
            long r10 = r1.J$0
            java.lang.Object r6 = r1.L$5
            byte[] r6 = (byte[]) r6
            java.lang.Object r12 = r1.L$4
            java.lang.Object r13 = r1.L$3
            kotlin.jvm.functions.Function3 r13 = (kotlin.jvm.functions.Function3) r13
            java.lang.Object r14 = r1.L$2
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r14 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r14
            java.lang.Object r15 = r1.L$1
            oOOO0O0O.oO0OO00.BsUTWEAMAI r15 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r15
            java.lang.Object r7 = r1.L$0
            oOOO0O0O.oO0O0oo0.OooOO0 r7 = (oOOO0O0O.oO0O0oo0.OooOO0) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r19)     // Catch:{ all -> 0x007f }
            r9 = r7
            r7 = r10
            r10 = r12
            r11 = r13
            r12 = r14
            goto L_0x0131
        L_0x007f:
            r0 = move-exception
            r2 = r12
        L_0x0081:
            r3 = r15
            goto L_0x01a6
        L_0x0084:
            long r4 = r1.J$1
            long r6 = r1.J$0
            java.lang.Object r2 = r1.L$5
            byte[] r2 = (byte[]) r2
            java.lang.Object r10 = r1.L$4
            java.lang.Object r11 = r1.L$3
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            java.lang.Object r12 = r1.L$2
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r12 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r12
            java.lang.Object r13 = r1.L$1
            oOOO0O0O.oO0OO00.BsUTWEAMAI r13 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r13
            java.lang.Object r14 = r1.L$0
            oOOO0O0O.oO0O0oo0.OooOO0 r14 = (oOOO0O0O.oO0O0oo0.OooOO0) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r19)     // Catch:{ all -> 0x00aa }
            r15 = r19
            r16 = r13
            r13 = r9
            r8 = r4
            r4 = r16
            goto L_0x0100
        L_0x00aa:
            r0 = move-exception
            r2 = r10
            r3 = r13
            goto L_0x01a6
        L_0x00af:
            kotlin.Wja3o2vx62.Wja3o2vx62(r19)
            java.lang.Object r2 = r1.L$0
            oOOO0O0O.oO0O0oo0.OooOO0 r2 = (oOOO0O0O.oO0O0oo0.OooOO0) r2
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            java.lang.Long r5 = r1.$contentLength
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r6 = r1.$this_observable
            kotlin.jvm.functions.Function3<java.lang.Long, java.lang.Long, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r7 = r1.$listener
            java.lang.Object r10 = r4.OooooO0()
            r11 = r10
            byte[] r11 = (byte[]) r11     // Catch:{ all -> 0x00ce }
            if (r5 == 0) goto L_0x00d3
            long r12 = r5.longValue()     // Catch:{ all -> 0x00ce }
            goto L_0x00d5
        L_0x00ce:
            r0 = move-exception
            r3 = r4
            r2 = r10
            goto L_0x01a6
        L_0x00d3:
            r12 = -1
        L_0x00d5:
            r14 = r2
            r2 = r11
            r8 = 0
            r11 = r7
            r16 = r12
            r12 = r6
            r6 = r16
        L_0x00df:
            boolean r15 = r12.OooOo0O()     // Catch:{ all -> 0x00ce }
            if (r15 != 0) goto L_0x0166
            r1.L$0 = r14     // Catch:{ all -> 0x00ce }
            r1.L$1 = r4     // Catch:{ all -> 0x00ce }
            r1.L$2 = r12     // Catch:{ all -> 0x00ce }
            r1.L$3 = r11     // Catch:{ all -> 0x00ce }
            r1.L$4 = r10     // Catch:{ all -> 0x00ce }
            r1.L$5 = r2     // Catch:{ all -> 0x00ce }
            r1.J$0 = r6     // Catch:{ all -> 0x00ce }
            r1.J$1 = r8     // Catch:{ all -> 0x00ce }
            r13 = 1
            r1.label = r13     // Catch:{ all -> 0x00ce }
            int r15 = r2.length     // Catch:{ all -> 0x00ce }
            java.lang.Object r15 = r12.OooOOOO(r2, r3, r15, r1)     // Catch:{ all -> 0x00ce }
            if (r15 != r0) goto L_0x0100
            return r0
        L_0x0100:
            java.lang.Number r15 = (java.lang.Number) r15     // Catch:{ all -> 0x00ce }
            int r15 = r15.intValue()     // Catch:{ all -> 0x00ce }
            oOOO0O0O.oO0O0oo0.OooO00o r14 = (oOOO0O0O.oO0O0oo0.OooO00o) r14     // Catch:{ all -> 0x00ce }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r5 = r14.HISPj7KHQ7()     // Catch:{ all -> 0x00ce }
            r1.L$0 = r14     // Catch:{ all -> 0x00ce }
            r1.L$1 = r4     // Catch:{ all -> 0x00ce }
            r1.L$2 = r12     // Catch:{ all -> 0x00ce }
            r1.L$3 = r11     // Catch:{ all -> 0x00ce }
            r1.L$4 = r10     // Catch:{ all -> 0x00ce }
            r1.L$5 = r2     // Catch:{ all -> 0x00ce }
            r1.J$0 = r6     // Catch:{ all -> 0x00ce }
            r1.J$1 = r8     // Catch:{ all -> 0x00ce }
            r1.I$0 = r15     // Catch:{ all -> 0x00ce }
            r13 = 2
            r1.label = r13     // Catch:{ all -> 0x00ce }
            java.lang.Object r5 = r5.OooO0o0(r2, r3, r15, r1)     // Catch:{ all -> 0x00ce }
            if (r5 != r0) goto L_0x0128
            return r0
        L_0x0128:
            r16 = r6
            r6 = r2
            r2 = r15
            r15 = r4
            r4 = r8
            r9 = r14
            r7 = r16
        L_0x0131:
            long r13 = (long) r2
            long r4 = r4 + r13
            java.lang.Long r2 = new java.lang.Long     // Catch:{ all -> 0x0162 }
            r2.<init>(r4)     // Catch:{ all -> 0x0162 }
            java.lang.Long r13 = new java.lang.Long     // Catch:{ all -> 0x0162 }
            r13.<init>(r7)     // Catch:{ all -> 0x0162 }
            r1.L$0 = r9     // Catch:{ all -> 0x0162 }
            r1.L$1 = r15     // Catch:{ all -> 0x0162 }
            r1.L$2 = r12     // Catch:{ all -> 0x0162 }
            r1.L$3 = r11     // Catch:{ all -> 0x0162 }
            r1.L$4 = r10     // Catch:{ all -> 0x0162 }
            r1.L$5 = r6     // Catch:{ all -> 0x0162 }
            r1.J$0 = r7     // Catch:{ all -> 0x0162 }
            r1.J$1 = r4     // Catch:{ all -> 0x0162 }
            r14 = 3
            r1.label = r14     // Catch:{ all -> 0x0162 }
            java.lang.Object r2 = r11.invoke(r2, r13, r1)     // Catch:{ all -> 0x0162 }
            if (r2 != r0) goto L_0x0157
            return r0
        L_0x0157:
            r2 = r6
            r6 = r7
            r16 = r4
            r5 = r9
            r8 = r16
            r4 = r15
        L_0x015f:
            r14 = r5
            goto L_0x00df
        L_0x0162:
            r0 = move-exception
            r2 = r10
            goto L_0x0081
        L_0x0166:
            java.lang.Throwable r2 = r12.HISPj7KHQ7()     // Catch:{ all -> 0x00ce }
            oOOO0O0O.oO0O0oo0.OooO00o r14 = (oOOO0O0O.oO0O0oo0.OooO00o) r14     // Catch:{ all -> 0x00ce }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r3 = r14.HISPj7KHQ7()     // Catch:{ all -> 0x00ce }
            r3.BsUTWEAMAI(r2)     // Catch:{ all -> 0x00ce }
            if (r2 != 0) goto L_0x019c
            r2 = 0
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x019c
            java.lang.Long r2 = new java.lang.Long     // Catch:{ all -> 0x00ce }
            r2.<init>(r8)     // Catch:{ all -> 0x00ce }
            java.lang.Long r3 = new java.lang.Long     // Catch:{ all -> 0x00ce }
            r3.<init>(r6)     // Catch:{ all -> 0x00ce }
            r1.L$0 = r4     // Catch:{ all -> 0x00ce }
            r1.L$1 = r10     // Catch:{ all -> 0x00ce }
            r5 = 0
            r1.L$2 = r5     // Catch:{ all -> 0x00ce }
            r1.L$3 = r5     // Catch:{ all -> 0x00ce }
            r1.L$4 = r5     // Catch:{ all -> 0x00ce }
            r1.L$5 = r5     // Catch:{ all -> 0x00ce }
            r5 = 4
            r1.label = r5     // Catch:{ all -> 0x00ce }
            java.lang.Object r2 = r11.invoke(r2, r3, r1)     // Catch:{ all -> 0x00ce }
            if (r2 != r0) goto L_0x019c
            return r0
        L_0x019c:
            r3 = r4
            r2 = r10
        L_0x019e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0021 }
            r3.o00000O0(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x01a6:
            r3.o00000O0(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.utils.ByteChannelUtilsKt$observable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull OooOO0 oooOO0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ByteChannelUtilsKt$observable$1) create(oooOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
