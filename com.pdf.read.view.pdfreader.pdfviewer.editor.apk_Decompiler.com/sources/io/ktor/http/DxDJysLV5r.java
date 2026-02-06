package io.ktor.http;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.HISPj7KHQ7;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import org.jetbrains.annotations.NotNull;

public abstract class DxDJysLV5r {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final C8218SJowARcXwM contentTypesByExtensions$delegate = HISPj7KHQ7.Wja3o2vx62(FileContentTypeKt$contentTypesByExtensions$2.INSTANCE);
    @NotNull
    private static final C8218SJowARcXwM extensionsByContentType$delegate = HISPj7KHQ7.Wja3o2vx62(FileContentTypeKt$extensionsByContentType$2.INSTANCE);

    public static final LinkedHashMap HISPj7KHQ7(C8310OooO00o oooO00o) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object next : oooO00o) {
            Object first = ((Pair) next).getFirst();
            Object obj = linkedHashMap.get(first);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(first, obj);
            }
            ((List) obj).add(next);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable<Pair> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (Pair second : iterable) {
                arrayList.add(second.getSecond());
            }
            linkedHashMap2.put(key, arrayList);
        }
        return linkedHashMap2;
    }
}
