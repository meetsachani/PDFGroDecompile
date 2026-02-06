package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Method;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOOoo  reason: case insensitive filesystem */
public final class C9272OooOOoo extends Oooo000 {
    private final boolean encoded;
    private final Method method;
    private final int p;
    private final C9265OooO0o0 valueConverter;

    public C9272OooOOoo(Method method2, int i, boolean z) {
        C9263HISPj7KHQ7 hISPj7KHQ7 = C9263HISPj7KHQ7.o0000Oo0;
        this.method = method2;
        this.p = i;
        this.valueConverter = hISPj7KHQ7;
        this.encoded = z;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        Map map = (Map) obj;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    Object value = entry.getValue();
                    if (value != null) {
                        String str2 = (String) this.valueConverter.convert(value);
                        if (str2 != null) {
                            oooo0OO.HISPj7KHQ7(str, str2, this.encoded);
                        } else {
                            Method method2 = this.method;
                            int i = this.p;
                            throw C9298OoooOOo.OooO00o(method2, i, "Field map value '" + value + "' converted to null by " + this.valueConverter.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw C9298OoooOOo.OooO00o(this.method, this.p, OooOOO0.OooO00o("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                } else {
                    throw C9298OoooOOo.OooO00o(this.method, this.p, "Field map contained null key.", new Object[0]);
                }
            }
            return;
        }
        throw C9298OoooOOo.OooO00o(this.method, this.p, "Field map was null.", new Object[0]);
    }
}
