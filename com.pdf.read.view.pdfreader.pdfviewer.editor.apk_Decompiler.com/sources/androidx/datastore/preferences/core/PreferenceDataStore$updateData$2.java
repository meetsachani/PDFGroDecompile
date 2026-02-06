package androidx.datastore.preferences.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0oo.C1643DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {94}, m = "invokeSuspend")
final class PreferenceDataStore$updateData$2 extends SuspendLambda implements Function2<C1643DxDJysLV5r, C9872eyd3OXAZgV<? super C1643DxDJysLV5r>, Object> {
    final /* synthetic */ Function2<C1643DxDJysLV5r, C9872eyd3OXAZgV<? super C1643DxDJysLV5r>, Object> $transform;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PreferenceDataStore$updateData$2(Function2<? super C1643DxDJysLV5r, ? super C9872eyd3OXAZgV<? super C1643DxDJysLV5r>, ? extends Object> function2, C9872eyd3OXAZgV<? super PreferenceDataStore$updateData$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$transform = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        PreferenceDataStore$updateData$2 preferenceDataStore$updateData$2 = new PreferenceDataStore$updateData$2(this.$transform, eyd3oxazgv);
        preferenceDataStore$updateData$2.L$0 = obj;
        return preferenceDataStore$updateData$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Function2<C1643DxDJysLV5r, C9872eyd3OXAZgV<? super C1643DxDJysLV5r>, Object> function2 = this.$transform;
            this.label = 1;
            obj = function2.invoke((C1643DxDJysLV5r) this.L$0, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C1643DxDJysLV5r dxDJysLV5r = (C1643DxDJysLV5r) obj;
        C8255OooO0o0.OooOO0O(dxDJysLV5r, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((HISPj7KHQ7) dxDJysLV5r).BsUTWEAMAI();
        return dxDJysLV5r;
    }

    public final Object invoke(C1643DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super C1643DxDJysLV5r> eyd3oxazgv) {
        return ((PreferenceDataStore$updateData$2) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
