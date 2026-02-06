package io.ktor.utils.io;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.oO0O0oo0.C7734OooO0oO;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.DelimitedKt$readUntilDelimiterSuspend$copied$1", f = "Delimited.kt", l = {85, 95}, m = "invokeSuspend")
final class DelimitedKt$readUntilDelimiterSuspend$copied$1 extends SuspendLambda implements Function2<C7734OooO0oO, C9872eyd3OXAZgV<? super Integer>, Object> {
    final /* synthetic */ int $copied0;
    final /* synthetic */ ByteBuffer $delimiter;
    final /* synthetic */ ByteBuffer $dst;
    final /* synthetic */ Ref$BooleanRef $endFound;
    final /* synthetic */ R7N8DF4OVS $this_readUntilDelimiterSuspend;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DelimitedKt$readUntilDelimiterSuspend$copied$1(int i, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, Ref$BooleanRef ref$BooleanRef, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super DelimitedKt$readUntilDelimiterSuspend$copied$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$copied0 = i;
        this.$delimiter = byteBuffer;
        this.$dst = byteBuffer2;
        this.$endFound = ref$BooleanRef;
        this.$this_readUntilDelimiterSuspend = r7n8df4ovs;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DelimitedKt$readUntilDelimiterSuspend$copied$1 delimitedKt$readUntilDelimiterSuspend$copied$1 = new DelimitedKt$readUntilDelimiterSuspend$copied$1(this.$copied0, this.$delimiter, this.$dst, this.$endFound, this.$this_readUntilDelimiterSuspend, eyd3oxazgv);
        delimitedKt$readUntilDelimiterSuspend$copied$1.L$0 = obj;
        return delimitedKt$readUntilDelimiterSuspend$copied$1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008f, code lost:
        if (r6.$endFound.element == false) goto L_0x0031;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008b  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0028
            if (r1 == r3) goto L_0x001e
            if (r1 != r2) goto L_0x0016
            int r1 = r6.I$0
            java.lang.Object r4 = r6.L$0
            oOOO0O0O.oO0O0oo0.OooO0oO r4 = (oOOO0O0O.oO0O0oo0.C7734OooO0oO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0078
        L_0x0016:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001e:
            int r1 = r6.I$0
            java.lang.Object r4 = r6.L$0
            oOOO0O0O.oO0O0oo0.OooO0oO r4 = (oOOO0O0O.oO0O0oo0.C7734OooO0oO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x003f
        L_0x0028:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            oOOO0O0O.oO0O0oo0.OooO0oO r7 = (oOOO0O0O.oO0O0oo0.C7734OooO0oO) r7
            int r1 = r6.$copied0
        L_0x0031:
            r6.L$0 = r7
            r6.I$0 = r1
            r6.label = r3
            java.lang.Object r4 = r7.OooO(r3, r6)
            if (r4 != r0) goto L_0x003e
            return r0
        L_0x003e:
            r4 = r7
        L_0x003f:
            java.nio.ByteBuffer r7 = r6.$delimiter
            java.nio.ByteBuffer r5 = r6.$dst
            int r7 = oOOO0O0O.o00oo000.OooO0O0.cWbN6pumKk(r4, r7, r5)
            if (r7 != 0) goto L_0x007a
            java.nio.ByteBuffer r7 = r6.$delimiter
            int r7 = oOOO0O0O.o00oo000.OooO0O0.OooOooO(r4, r7)
            java.nio.ByteBuffer r5 = r6.$delimiter
            int r5 = r5.remaining()
            if (r7 != r5) goto L_0x005c
            kotlin.jvm.internal.Ref$BooleanRef r7 = r6.$endFound
            r7.element = r3
            goto L_0x0091
        L_0x005c:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r7 = r6.$this_readUntilDelimiterSuspend
            boolean r7 = r7.Wja3o2vx62()
            if (r7 == 0) goto L_0x0065
            goto L_0x0091
        L_0x0065:
            java.nio.ByteBuffer r7 = r6.$delimiter
            int r7 = r7.remaining()
            r6.L$0 = r4
            r6.I$0 = r1
            r6.label = r2
            java.lang.Object r7 = r4.OooO(r7, r6)
            if (r7 != r0) goto L_0x0078
            return r0
        L_0x0078:
            r7 = r4
            goto L_0x0083
        L_0x007a:
            if (r7 > 0) goto L_0x0081
            kotlin.jvm.internal.Ref$BooleanRef r5 = r6.$endFound
            r5.element = r3
            int r7 = -r7
        L_0x0081:
            int r1 = r1 + r7
            goto L_0x0078
        L_0x0083:
            java.nio.ByteBuffer r4 = r6.$dst
            boolean r4 = r4.hasRemaining()
            if (r4 == 0) goto L_0x0091
            kotlin.jvm.internal.Ref$BooleanRef r4 = r6.$endFound
            boolean r4 = r4.element
            if (r4 == 0) goto L_0x0031
        L_0x0091:
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.DelimitedKt$readUntilDelimiterSuspend$copied$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7734OooO0oO oooO0oO, @Nullable C9872eyd3OXAZgV<? super Integer> eyd3oxazgv) {
        return ((DelimitedKt$readUntilDelimiterSuspend$copied$1) create(oooO0oO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
