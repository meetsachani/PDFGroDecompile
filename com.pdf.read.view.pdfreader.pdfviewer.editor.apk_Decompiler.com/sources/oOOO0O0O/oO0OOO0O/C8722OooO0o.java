package oOOO0O0O.oO0ooO0O;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooO0o  reason: case insensitive filesystem */
public final class C8722OooO0o {
    @NotNull
    private final Map<SerialDescriptor, Map<C8723OooO0o0, Object>> map = new ConcurrentHashMap(16);

    public final Object HISPj7KHQ7(SerialDescriptor serialDescriptor, C8723OooO0o0 oooO0o0) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(oooO0o0, "key");
        Map map2 = this.map.get(serialDescriptor);
        Object obj = map2 != null ? map2.get(oooO0o0) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final Object Wja3o2vx62(SerialDescriptor serialDescriptor, C8723OooO0o0 oooO0o0, Function0 function0) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(oooO0o0, "key");
        Object HISPj7KHQ7 = HISPj7KHQ7(serialDescriptor, oooO0o0);
        if (HISPj7KHQ7 != null) {
            return HISPj7KHQ7;
        }
        Object invoke = function0.invoke();
        C8255OooO0o0.OooOOO0(invoke, "value");
        Map<SerialDescriptor, Map<C8723OooO0o0, Object>> map2 = this.map;
        Map<C8723OooO0o0, Object> map3 = map2.get(serialDescriptor);
        if (map3 == null) {
            map3 = new ConcurrentHashMap<>(2);
            map2.put(serialDescriptor, map3);
        }
        map3.put(oooO0o0, invoke);
        return invoke;
    }
}
