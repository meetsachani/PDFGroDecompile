package androidx.datastore.preferences;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o000o0o.C1629Wja3o2vx62;
import oOOO0O0O.o000o0oo.C1643DxDJysLV5r;
import oOOO0O0O.o000o0oo.C1646Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
final class SharedPreferencesMigrationKt$getMigrationFunction$1 extends SuspendLambda implements Function3<C1629Wja3o2vx62, C1643DxDJysLV5r, C9872eyd3OXAZgV<? super C1643DxDJysLV5r>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public SharedPreferencesMigrationKt$getMigrationFunction$1(C9872eyd3OXAZgV<? super SharedPreferencesMigrationKt$getMigrationFunction$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C2371HISPj7KHQ7.OooOo00(obj);
        return invoke((C1629Wja3o2vx62) null, (C1643DxDJysLV5r) obj2, (C9872eyd3OXAZgV<? super C1643DxDJysLV5r>) (C9872eyd3OXAZgV) obj3);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C2371HISPj7KHQ7.OooOo00(this.L$0);
            Iterable<C1646Wja3o2vx62> keySet = ((C1643DxDJysLV5r) this.L$1).HISPj7KHQ7().keySet();
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(keySet, 10));
            for (C1646Wja3o2vx62 HISPj7KHQ7 : keySet) {
                arrayList.add(HISPj7KHQ7.HISPj7KHQ7());
            }
            throw null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C1629Wja3o2vx62 wja3o2vx62, C1643DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super C1643DxDJysLV5r> eyd3oxazgv) {
        SharedPreferencesMigrationKt$getMigrationFunction$1 sharedPreferencesMigrationKt$getMigrationFunction$1 = new SharedPreferencesMigrationKt$getMigrationFunction$1(eyd3oxazgv);
        sharedPreferencesMigrationKt$getMigrationFunction$1.L$0 = wja3o2vx62;
        sharedPreferencesMigrationKt$getMigrationFunction$1.L$1 = dxDJysLV5r;
        return sharedPreferencesMigrationKt$getMigrationFunction$1.invokeSuspend(Unit.INSTANCE);
    }
}
