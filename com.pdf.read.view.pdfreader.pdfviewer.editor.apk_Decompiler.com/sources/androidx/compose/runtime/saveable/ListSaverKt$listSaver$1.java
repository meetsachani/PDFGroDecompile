package androidx.compose.runtime.saveable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;

final class ListSaverKt$listSaver$1 extends Lambda implements Function2<C1442R7N8DF4OVS, Object, Object> {
    final /* synthetic */ Function2<C1442R7N8DF4OVS, Object, List<Object>> $save;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ListSaverKt$listSaver$1(Function2<? super C1442R7N8DF4OVS, Object, ? extends List<Object>> function2) {
        super(2);
        this.$save = function2;
    }

    public final Object invoke(C1442R7N8DF4OVS r7n8df4ovs, Object obj) {
        List invoke = this.$save.invoke(r7n8df4ovs, obj);
        int size = invoke.size();
        int i = 0;
        while (i < size) {
            Object obj2 = invoke.get(i);
            if (obj2 == null || ((eyd3OXAZgV) r7n8df4ovs).R7N8DF4OVS(obj2)) {
                i++;
            } else {
                throw new IllegalArgumentException("item can't be saved".toString());
            }
        }
        Collection collection = invoke;
        if (!collection.isEmpty()) {
            return new ArrayList(collection);
        }
        return null;
    }
}
