package androidx.compose.runtime.internal;

import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3048Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8249OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;

final class ComposableLambdaNImpl$invoke$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Object[] $args;
    final /* synthetic */ int $realParams;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComposableLambdaNImpl$invoke$1(Object[] objArr, int i, Wja3o2vx62 wja3o2vx62) {
        super(2);
        this.$args = objArr;
        this.$realParams = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Collection collection;
        Object[] objArr = this.$args;
        C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, this.$realParams);
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        C8255OooO0o0.OooOOO0(o0000oo, "indices");
        if (o0000oo.isEmpty()) {
            collection = EmptyList.INSTANCE;
        } else {
            collection = C8179OooO0oO.OoooOo0(C8179OooO0oO.ooOO(objArr, o0000oo.OooO0O0().intValue(), o0000oo.OooO00o().intValue() + 1));
        }
        Object[] array = collection.toArray(new Object[0]);
        Object obj = this.$args[this.$realParams + 1];
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Int");
        int HISPj7KHQ7 = C3048Ooooo00.HISPj7KHQ7(((Integer) obj).intValue());
        int length = (this.$args.length - this.$realParams) - 2;
        Object[] objArr2 = new Object[length];
        for (int i2 = 0; i2 < length; i2++) {
            Object obj2 = this.$args[this.$realParams + 2 + i2];
            C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.Int");
            objArr2[i2] = Integer.valueOf(C3048Ooooo00.HISPj7KHQ7(((Integer) obj2).intValue()));
        }
        C8249OooO oooO = new C8249OooO(4);
        oooO.Wja3o2vx62(array);
        oooO.HISPj7KHQ7(cwbn6pumkk);
        oooO.HISPj7KHQ7(Integer.valueOf(HISPj7KHQ7 | 1));
        oooO.Wja3o2vx62(objArr2);
        oooO.DxDJysLV5r(new Object[oooO.eyd3OXAZgV()]);
        throw null;
    }
}
