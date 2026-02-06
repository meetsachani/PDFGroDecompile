package androidx.compose.runtime.saveable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;

final class MapSaverKt$mapSaver$1 extends Lambda implements Function2<C1442R7N8DF4OVS, Object, List<? extends Object>> {
    final /* synthetic */ Function2<C1442R7N8DF4OVS, Object, Map<String, Object>> $save;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MapSaverKt$mapSaver$1(Function2<? super C1442R7N8DF4OVS, Object, ? extends Map<String, ? extends Object>> function2) {
        super(2);
        this.$save = function2;
    }

    public final List<Object> invoke(C1442R7N8DF4OVS r7n8df4ovs, Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.$save.invoke(r7n8df4ovs, obj).entrySet()) {
            arrayList.add(entry.getKey());
            arrayList.add(entry.getValue());
        }
        return arrayList;
    }
}
