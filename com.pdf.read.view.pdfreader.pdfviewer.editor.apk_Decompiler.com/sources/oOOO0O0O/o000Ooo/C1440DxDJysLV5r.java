package oOOO0O0O.o000OOo;

import androidx.compose.runtime.saveable.Wja3o2vx62;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o000OOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1440DxDJysLV5r implements C1444eyd3OXAZgV {
    private final Function1<Object, Boolean> canBeSaved;
    private final Map<String, List<Object>> restored;
    /* access modifiers changed from: private */
    public final Map<String, List<Function0<Object>>> valueProviders;

    public C1440DxDJysLV5r(Map map, Function1 function1) {
        this.canBeSaved = function1;
        this.restored = map != null ? HISPj7KHQ7.OooO0o(map) : new LinkedHashMap();
        this.valueProviders = new LinkedHashMap();
    }

    public final Object DxDJysLV5r(String str) {
        List remove = this.restored.remove(str);
        if (remove == null || !(!remove.isEmpty())) {
            return null;
        }
        if (remove.size() > 1) {
            this.restored.put(str, remove.subList(1, remove.size()));
        }
        return remove.get(0);
    }

    public final C1443Wja3o2vx62 HISPj7KHQ7(String str, Function0 function0) {
        int length = str.length();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            } else if (!C8253OooO0Oo.OooOo(str.charAt(i))) {
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            Map<String, List<Function0<Object>>> map = this.valueProviders;
            List<Function0<Object>> list = map.get(str);
            if (list == null) {
                list = new ArrayList<>();
                map.put(str, list);
            }
            list.add(function0);
            return new R7N8DF4OVS((Object) this, 4, (Object) str, (Object) function0);
        }
        throw new IllegalArgumentException("Registered key is empty or blank".toString());
    }

    public final boolean Wja3o2vx62(Object obj) {
        return this.canBeSaved.invoke(obj).booleanValue();
    }

    public final Map eyd3OXAZgV() {
        LinkedHashMap OooO0o = HISPj7KHQ7.OooO0o(this.restored);
        for (Map.Entry next : this.valueProviders.entrySet()) {
            String str = (String) next.getKey();
            List list = (List) next.getValue();
            int i = 0;
            if (list.size() == 1) {
                Object invoke = ((Function0) list.get(0)).invoke();
                if (invoke == null) {
                    continue;
                } else if (Wja3o2vx62(invoke)) {
                    OooO0o.put(str, OooOO0O.ooOO(invoke));
                } else {
                    throw new IllegalStateException(Wja3o2vx62.HISPj7KHQ7(invoke).toString());
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                while (i < size) {
                    Object invoke2 = ((Function0) list.get(i)).invoke();
                    if (invoke2 == null || Wja3o2vx62(invoke2)) {
                        arrayList.add(invoke2);
                        i++;
                    } else {
                        throw new IllegalStateException(Wja3o2vx62.HISPj7KHQ7(invoke2).toString());
                    }
                }
                OooO0o.put(str, arrayList);
            }
        }
        return OooO0o;
    }
}
