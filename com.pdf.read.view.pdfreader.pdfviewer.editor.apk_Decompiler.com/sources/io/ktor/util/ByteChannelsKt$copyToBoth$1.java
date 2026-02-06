package io.ktor.util;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.ByteChannelsKt$copyToBoth$1", f = "ByteChannels.kt", l = {61, 63, 64}, m = "invokeSuspend")
final class ByteChannelsKt$copyToBoth$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ cWbN6pumKk $first;
    final /* synthetic */ cWbN6pumKk $second;
    final /* synthetic */ R7N8DF4OVS $this_copyToBoth;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelsKt$copyToBoth$1(R7N8DF4OVS r7n8df4ovs, cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2, C9872eyd3OXAZgV<? super ByteChannelsKt$copyToBoth$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_copyToBoth = r7n8df4ovs;
        this.$first = cwbn6pumkk;
        this.$second = cwbn6pumkk2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ByteChannelsKt$copyToBoth$1(this.$this_copyToBoth, this.$first, this.$second, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0079 A[Catch:{ all -> 0x005b, all -> 0x010d }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b5 A[Catch:{ all -> 0x0025 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ce A[Catch:{ all -> 0x0025 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00eb A[Catch:{ all -> 0x005b, all -> 0x010d }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x005e
            if (r1 == r4) goto L_0x0057
            if (r1 == r3) goto L_0x0030
            if (r1 != r2) goto L_0x0028
            java.lang.Object r1 = r11.L$3
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r1 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r1
            java.lang.Object r6 = r11.L$2
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r6 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r6
            java.lang.Object r7 = r11.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r7 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r7
            java.lang.Object r8 = r11.L$0
            java.io.Closeable r8 = (java.io.Closeable) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0025 }
            goto L_0x00cf
        L_0x0025:
            r12 = move-exception
            goto L_0x00d2
        L_0x0028:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0030:
            int r1 = r11.I$0
            java.lang.Object r6 = r11.L$4
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r6
            java.lang.Object r7 = r11.L$3
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r7 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r7
            java.lang.Object r8 = r11.L$2
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r8 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r8
            java.lang.Object r9 = r11.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r9 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r9
            java.lang.Object r10 = r11.L$0
            java.io.Closeable r10 = (java.io.Closeable) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0050 }
            r12 = r6
            r6 = r8
            r8 = r10
            r10 = r1
            r1 = r7
            r7 = r9
            goto L_0x00b6
        L_0x0050:
            r12 = move-exception
            r1 = r7
            r6 = r8
            r7 = r9
            r8 = r10
            goto L_0x00d2
        L_0x0057:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x005b }
            goto L_0x0090
        L_0x005b:
            r12 = move-exception
            goto L_0x00ff
        L_0x005e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
        L_0x0061:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r12 = r11.$this_copyToBoth     // Catch:{ all -> 0x005b }
            boolean r12 = r12.OooOo0O()     // Catch:{ all -> 0x005b }
            if (r12 != 0) goto L_0x00eb
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r12 = r11.$first     // Catch:{ all -> 0x005b }
            boolean r12 = r12.Wja3o2vx62()     // Catch:{ all -> 0x005b }
            if (r12 == 0) goto L_0x0079
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r12 = r11.$second     // Catch:{ all -> 0x005b }
            boolean r12 = r12.Wja3o2vx62()     // Catch:{ all -> 0x005b }
            if (r12 != 0) goto L_0x00eb
        L_0x0079:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r12 = r11.$this_copyToBoth     // Catch:{ all -> 0x005b }
            r11.L$0 = r5     // Catch:{ all -> 0x005b }
            r11.L$1 = r5     // Catch:{ all -> 0x005b }
            r11.L$2 = r5     // Catch:{ all -> 0x005b }
            r11.L$3 = r5     // Catch:{ all -> 0x005b }
            r11.L$4 = r5     // Catch:{ all -> 0x005b }
            r11.label = r4     // Catch:{ all -> 0x005b }
            r6 = 4096(0x1000, double:2.0237E-320)
            java.lang.Object r12 = r12.OooOo0(r6, r11)     // Catch:{ all -> 0x005b }
            if (r12 != r0) goto L_0x0090
            return r0
        L_0x0090:
            r8 = r12
            java.io.Closeable r8 = (java.io.Closeable) r8     // Catch:{ all -> 0x005b }
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r7 = r11.$first     // Catch:{ all -> 0x005b }
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r6 = r11.$second     // Catch:{ all -> 0x005b }
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r1 = r11.$this_copyToBoth     // Catch:{ all -> 0x005b }
            r12 = r8
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r12 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r12     // Catch:{ all -> 0x00df }
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r9 = r12.o0000O()     // Catch:{ all -> 0x0025 }
            r11.L$0 = r8     // Catch:{ all -> 0x0025 }
            r11.L$1 = r7     // Catch:{ all -> 0x0025 }
            r11.L$2 = r6     // Catch:{ all -> 0x0025 }
            r11.L$3 = r1     // Catch:{ all -> 0x0025 }
            r11.L$4 = r12     // Catch:{ all -> 0x0025 }
            r10 = 0
            r11.I$0 = r10     // Catch:{ all -> 0x0025 }
            r11.label = r3     // Catch:{ all -> 0x0025 }
            java.lang.Object r9 = r7.OooO0oo(r9, r11)     // Catch:{ all -> 0x0025 }
            if (r9 != r0) goto L_0x00b6
            return r0
        L_0x00b6:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r12 = r12.o0000O()     // Catch:{ all -> 0x0025 }
            r11.L$0 = r8     // Catch:{ all -> 0x0025 }
            r11.L$1 = r7     // Catch:{ all -> 0x0025 }
            r11.L$2 = r6     // Catch:{ all -> 0x0025 }
            r11.L$3 = r1     // Catch:{ all -> 0x0025 }
            r11.L$4 = r5     // Catch:{ all -> 0x0025 }
            r11.I$0 = r10     // Catch:{ all -> 0x0025 }
            r11.label = r2     // Catch:{ all -> 0x0025 }
            java.lang.Object r12 = r6.OooO0oo(r12, r11)     // Catch:{ all -> 0x0025 }
            if (r12 != r0) goto L_0x00cf
            return r0
        L_0x00cf:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0025 }
            goto L_0x00db
        L_0x00d2:
            r1.DxDJysLV5r(r12)     // Catch:{ all -> 0x00df }
            r7.BsUTWEAMAI(r12)     // Catch:{ all -> 0x00df }
            r6.BsUTWEAMAI(r12)     // Catch:{ all -> 0x00df }
        L_0x00db:
            r8.close()     // Catch:{ all -> 0x005b }
            goto L_0x0061
        L_0x00df:
            r12 = move-exception
            r8.close()     // Catch:{ all -> 0x00e4 }
            goto L_0x00e8
        L_0x00e4:
            r0 = move-exception
            io.ktor.utils.io.core.HISPj7KHQ7.HISPj7KHQ7(r12, r0)     // Catch:{ all -> 0x00e9 }
        L_0x00e8:
            throw r12     // Catch:{ all -> 0x00e9 }
        L_0x00e9:
            r12 = move-exception
            throw r12     // Catch:{ all -> 0x005b }
        L_0x00eb:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r12 = r11.$this_copyToBoth     // Catch:{ all -> 0x005b }
            java.lang.Throwable r12 = r12.HISPj7KHQ7()     // Catch:{ all -> 0x005b }
            if (r12 != 0) goto L_0x00fe
        L_0x00f3:
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r12 = r11.$first
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r12)
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r12 = r11.$second
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r12)
            goto L_0x010a
        L_0x00fe:
            throw r12     // Catch:{ all -> 0x005b }
        L_0x00ff:
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r0 = r11.$first     // Catch:{ all -> 0x010d }
            r0.BsUTWEAMAI(r12)     // Catch:{ all -> 0x010d }
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r0 = r11.$second     // Catch:{ all -> 0x010d }
            r0.BsUTWEAMAI(r12)     // Catch:{ all -> 0x010d }
            goto L_0x00f3
        L_0x010a:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x010d:
            r12 = move-exception
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r0 = r11.$first
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r0)
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r0 = r11.$second
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt$copyToBoth$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ByteChannelsKt$copyToBoth$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
