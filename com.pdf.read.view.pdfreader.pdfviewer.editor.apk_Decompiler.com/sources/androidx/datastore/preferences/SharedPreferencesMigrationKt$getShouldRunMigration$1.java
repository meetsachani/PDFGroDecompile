package androidx.datastore.preferences;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0oO.C1636OyIbF7L6XB;
import oOOO0O0O.o000o0oo.C1643DxDJysLV5r;
import oOOO0O0O.o000o0oo.C1646Wja3o2vx62;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
final class SharedPreferencesMigrationKt$getShouldRunMigration$1 extends SuspendLambda implements Function2<C1643DxDJysLV5r, C9872eyd3OXAZgV<? super Boolean>, Object> {
    final /* synthetic */ Set<String> $keysToMigrate;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigrationKt$getShouldRunMigration$1(Set<String> set, C9872eyd3OXAZgV<? super SharedPreferencesMigrationKt$getShouldRunMigration$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$keysToMigrate = set;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SharedPreferencesMigrationKt$getShouldRunMigration$1 sharedPreferencesMigrationKt$getShouldRunMigration$1 = new SharedPreferencesMigrationKt$getShouldRunMigration$1(this.$keysToMigrate, eyd3oxazgv);
        sharedPreferencesMigrationKt$getShouldRunMigration$1.L$0 = obj;
        return sharedPreferencesMigrationKt$getShouldRunMigration$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Iterable<C1646Wja3o2vx62> keySet = ((C1643DxDJysLV5r) this.L$0).HISPj7KHQ7().keySet();
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(keySet, 10));
            for (C1646Wja3o2vx62 HISPj7KHQ7 : keySet) {
                arrayList.add(HISPj7KHQ7.HISPj7KHQ7());
            }
            boolean z = true;
            if (this.$keysToMigrate != C1636OyIbF7L6XB.HISPj7KHQ7()) {
                Iterable iterable = this.$keysToMigrate;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it2 = iterable.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!arrayList.contains((String) it2.next())) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C1643DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((SharedPreferencesMigrationKt$getShouldRunMigration$1) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
