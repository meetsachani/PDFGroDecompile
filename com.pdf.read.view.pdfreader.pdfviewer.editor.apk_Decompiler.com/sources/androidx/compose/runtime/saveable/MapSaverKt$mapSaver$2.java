package androidx.compose.runtime.saveable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class MapSaverKt$mapSaver$2 extends Lambda implements Function1<List<? extends Object>, Object> {
    final /* synthetic */ Function1<Map<String, ? extends Object>, Object> $restore;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MapSaverKt$mapSaver$2(Function1<? super Map<String, ? extends Object>, Object> function1) {
        super(1);
        this.$restore = function1;
    }

    public final Object invoke(List<? extends Object> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.size() % 2 == 0) {
            for (int i = 0; i < list.size(); i += 2) {
                Object obj = list.get(i);
                C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, list.get(i + 1));
            }
            return this.$restore.invoke(linkedHashMap);
        }
        throw new IllegalStateException("non-zero remainder".toString());
    }
}
