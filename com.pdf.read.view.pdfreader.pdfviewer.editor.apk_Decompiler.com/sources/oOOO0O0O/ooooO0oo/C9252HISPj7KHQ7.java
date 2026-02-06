package oOOO0O0O.oOOOO0oO;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.KClass;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOOOO0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9252HISPj7KHQ7 {
    @NotNull
    private static final Map<KClass<?>, String> classNames = new ConcurrentHashMap();

    public static final String HISPj7KHQ7(KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "<this>");
        Map<KClass<?>, String> map = classNames;
        String str = map.get(kClass);
        if (str != null) {
            return str;
        }
        String name = OooO0O0.OooOO0o(kClass).getName();
        map.put(kClass, name);
        return name;
    }
}
