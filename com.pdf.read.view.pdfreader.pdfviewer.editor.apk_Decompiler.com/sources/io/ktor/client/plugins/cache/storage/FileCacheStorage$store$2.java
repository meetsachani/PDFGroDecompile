package io.ktor.client.plugins.cache.storage;

import io.ktor.http.SJowARcXwM;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O00oo.C7695DxDJysLV5r;
import oOOO0O0O.oO0O00oo.C7697Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$store$2", f = "FileCacheStorage.kt", l = {72, 73}, m = "invokeSuspend")
final class FileCacheStorage$store$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C7697Wja3o2vx62 $data;
    final /* synthetic */ SJowARcXwM $url;
    Object L$0;
    int label;
    final /* synthetic */ C7695DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$store$2(C7695DxDJysLV5r dxDJysLV5r, SJowARcXwM sJowARcXwM, C7697Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super FileCacheStorage$store$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$url = sJowARcXwM;
        this.$data = wja3o2vx62;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new FileCacheStorage$store$2((C7695DxDJysLV5r) null, this.$url, this.$data, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            throw null;
        } else if (i == 1) {
            String str = (String) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            C7697Wja3o2vx62 wja3o2vx62 = this.$data;
            ArrayList arrayList = new ArrayList();
            for (Object next : (Iterable) obj) {
                if (!C8255OooO0o0.OooO0o(((C7697Wja3o2vx62) next).SJowARcXwM(), wja3o2vx62.SJowARcXwM())) {
                    arrayList.add(next);
                }
            }
            OooOO0.o0000Oo0(this.$data, arrayList);
            this.L$0 = null;
            this.label = 2;
            throw null;
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FileCacheStorage$store$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
