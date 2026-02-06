package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Method;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOo0  reason: case insensitive filesystem */
public final class C9273OooOo0 extends Oooo000 {
    private final Method method;
    private final int p;
    private final C9265OooO0o0 valueConverter;

    public C9273OooOo0(Method method2, int i) {
        C9263HISPj7KHQ7 hISPj7KHQ7 = C9263HISPj7KHQ7.o0000Oo0;
        this.method = method2;
        this.p = i;
        this.valueConverter = hISPj7KHQ7;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        Map map = (Map) obj;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    Object value = entry.getValue();
                    if (value != null) {
                        oooo0OO.Wja3o2vx62(str, (String) this.valueConverter.convert(value));
                    } else {
                        throw C9298OoooOOo.OooO00o(this.method, this.p, OooOOO0.OooO00o("Header map contained null value for key '", str, "'."), new Object[0]);
                    }
                } else {
                    throw C9298OoooOOo.OooO00o(this.method, this.p, "Header map contained null key.", new Object[0]);
                }
            }
            return;
        }
        throw C9298OoooOOo.OooO00o(this.method, this.p, "Header map was null.", new Object[0]);
    }
}
