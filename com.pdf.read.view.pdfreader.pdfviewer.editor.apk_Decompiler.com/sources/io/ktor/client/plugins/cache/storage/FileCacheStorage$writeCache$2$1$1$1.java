package io.ktor.client.plugins.cache.storage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O00oo.C7695DxDJysLV5r;
import oOOO0O0O.oO0O00oo.C7697Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2$1$1$1", f = "FileCacheStorage.kt", l = {96, 98}, m = "invokeSuspend")
public final class FileCacheStorage$writeCache$2$1$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ List<C7697Wja3o2vx62> $caches;
    final /* synthetic */ C7736Wja3o2vx62 $channel;
    Object L$0;
    int label;
    final /* synthetic */ C7695DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$writeCache$2$1$1$1(C7736Wja3o2vx62 wja3o2vx62, List<C7697Wja3o2vx62> list, C7695DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super FileCacheStorage$writeCache$2$1$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$channel = wja3o2vx62;
        this.$caches = list;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new FileCacheStorage$writeCache$2$1$1$1(this.$channel, this.$caches, (C7695DxDJysLV5r) null, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r3) goto L_0x001c
            if (r1 != r2) goto L_0x0014
            java.lang.Object r0 = r4.L$0
            java.util.Iterator r0 = (java.util.Iterator) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x003a
        L_0x0014:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x001c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x0034
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r5 = r4.$channel
            java.util.List<oOOO0O0O.oO0O00oo.Wja3o2vx62> r1 = r4.$caches
            int r1 = r1.size()
            r4.label = r3
            java.lang.Object r5 = r5.OooO0Oo(r1, r4)
            if (r5 != r0) goto L_0x0034
            return r0
        L_0x0034:
            java.util.List<oOOO0O0O.oO0O00oo.Wja3o2vx62> r5 = r4.$caches
            java.util.Iterator r0 = r5.iterator()
        L_0x003a:
            boolean r5 = r0.hasNext()
            if (r5 != 0) goto L_0x0048
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r5 = r4.$channel
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x0048:
            java.lang.Object r5 = r0.next()
            oOOO0O0O.oO0O00oo.Wja3o2vx62 r5 = (oOOO0O0O.oO0O00oo.C7697Wja3o2vx62) r5
            r4.L$0 = r0
            r4.label = r2
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FileCacheStorage$writeCache$2$1$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
