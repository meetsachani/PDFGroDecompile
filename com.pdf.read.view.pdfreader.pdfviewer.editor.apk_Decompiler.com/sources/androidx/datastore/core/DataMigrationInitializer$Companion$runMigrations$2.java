package androidx.datastore.core;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.C1606BsUTWEAMAI;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
final class DataMigrationInitializer$Companion$runMigrations$2 extends SuspendLambda implements Function2<Object, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ List<Function1<C9872eyd3OXAZgV<? super Unit>, Object>> $cleanUps;
    final /* synthetic */ List<C1606BsUTWEAMAI> $migrations;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataMigrationInitializer$Companion$runMigrations$2(List<? extends C1606BsUTWEAMAI> list, List<Function1<C9872eyd3OXAZgV<? super Unit>, Object>> list2, C9872eyd3OXAZgV<? super DataMigrationInitializer$Companion$runMigrations$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$migrations = list;
        this.$cleanUps = list2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DataMigrationInitializer$Companion$runMigrations$2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(this.$migrations, this.$cleanUps, eyd3oxazgv);
        dataMigrationInitializer$Companion$runMigrations$2.L$0 = obj;
        return dataMigrationInitializer$Companion$runMigrations$2;
    }

    public final Object invokeSuspend(Object obj) {
        List<Function1<C9872eyd3OXAZgV<? super Unit>, Object>> list;
        Iterator it2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            obj = this.L$0;
            list = this.$cleanUps;
            it2 = this.$migrations.iterator();
        } else if (i == 1) {
            Object obj2 = this.L$3;
            C2371HISPj7KHQ7.OooOo00(this.L$2);
            Iterator it3 = (Iterator) this.L$1;
            List<Function1<C9872eyd3OXAZgV<? super Unit>, Object>> list2 = (List) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            if (!((Boolean) obj).booleanValue()) {
                obj = obj2;
                it2 = it3;
                list = list2;
            } else {
                list2.add(new DataMigrationInitializer$Companion$runMigrations$2$1$1((C1606BsUTWEAMAI) null, (C9872eyd3OXAZgV<? super DataMigrationInitializer$Companion$runMigrations$2$1$1>) null));
                this.L$0 = list2;
                this.L$1 = it3;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                throw null;
            }
        } else if (i == 2) {
            it2 = (Iterator) this.L$1;
            list = (List) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!it2.hasNext()) {
            return obj;
        }
        C2371HISPj7KHQ7.OooOo00(it2.next());
        this.L$0 = list;
        this.L$1 = it2;
        this.L$2 = null;
        this.L$3 = obj;
        this.label = 1;
        throw null;
    }

    public final Object invoke(Object obj, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((DataMigrationInitializer$Companion$runMigrations$2) create(obj, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
