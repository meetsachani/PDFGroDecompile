package androidx.datastore.preferences.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.collections.HISPj7KHQ7;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0oo.C1643DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {358}, m = "invokeSuspend")
final class PreferencesKt$edit$2 extends SuspendLambda implements Function2<C1643DxDJysLV5r, C9872eyd3OXAZgV<? super C1643DxDJysLV5r>, Object> {
    final /* synthetic */ Function2<HISPj7KHQ7, C9872eyd3OXAZgV<? super Unit>, Object> $transform;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PreferencesKt$edit$2(Function2<? super HISPj7KHQ7, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super PreferencesKt$edit$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$transform = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        PreferencesKt$edit$2 preferencesKt$edit$2 = new PreferencesKt$edit$2(this.$transform, eyd3oxazgv);
        preferencesKt$edit$2.L$0 = obj;
        return preferencesKt$edit$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(HISPj7KHQ7.OooO0o(((C1643DxDJysLV5r) this.L$0).HISPj7KHQ7()), false);
            Function2<HISPj7KHQ7, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$transform;
            this.L$0 = hISPj7KHQ7;
            this.label = 1;
            return function2.invoke(hISPj7KHQ7, this) == coroutineSingletons ? coroutineSingletons : hISPj7KHQ7;
        } else if (i == 1) {
            HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            return hISPj7KHQ72;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(C1643DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super C1643DxDJysLV5r> eyd3oxazgv) {
        return ((PreferencesKt$edit$2) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
