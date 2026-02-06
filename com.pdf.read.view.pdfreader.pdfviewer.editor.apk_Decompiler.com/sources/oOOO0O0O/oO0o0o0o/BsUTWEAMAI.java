package oOOO0O0O.oO0O0o0O;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI implements C7724Wja3o2vx62 {
    @NotNull
    private final ConcurrentHashMap<C7721HISPj7KHQ7, Object> map = new ConcurrentHashMap<>();

    public final void BsUTWEAMAI(C7721HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "key");
        C8255OooO0o0.OooOOO0(obj, "value");
        eyd3OXAZgV().put(hISPj7KHQ7, obj);
    }

    public final Object DxDJysLV5r(C7721HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "key");
        return eyd3OXAZgV().get(hISPj7KHQ7);
    }

    public final Object HISPj7KHQ7(C7721HISPj7KHQ7 hISPj7KHQ7, Function0 function0) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "key");
        C8255OooO0o0.OooOOO0(function0, "block");
        Object obj = this.map.get(hISPj7KHQ7);
        if (obj != null) {
            return obj;
        }
        Object invoke = function0.invoke();
        Object putIfAbsent = this.map.putIfAbsent(hISPj7KHQ7, invoke);
        if (putIfAbsent != null) {
            invoke = putIfAbsent;
        }
        C8255OooO0o0.OooOO0O(invoke, "null cannot be cast to non-null type T of io.ktor.util.ConcurrentSafeAttributes.computeIfAbsent");
        return invoke;
    }

    public final Object Wja3o2vx62(C7721HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "key");
        Object DxDJysLV5r = DxDJysLV5r(hISPj7KHQ7);
        if (DxDJysLV5r != null) {
            return DxDJysLV5r;
        }
        throw new IllegalStateException("No instance for key " + hISPj7KHQ7);
    }

    public final Map eyd3OXAZgV() {
        return this.map;
    }
}
