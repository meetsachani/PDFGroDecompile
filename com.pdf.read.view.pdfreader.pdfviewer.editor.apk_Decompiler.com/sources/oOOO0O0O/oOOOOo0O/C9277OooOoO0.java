package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Method;
import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOoO0  reason: case insensitive filesystem */
public final class C9277OooOoO0 extends Oooo000 {
    private final boolean encoded;
    private final Method method;
    private final String name;
    private final int p;
    private final C9265OooO0o0 valueConverter;

    public C9277OooOoO0(Method method2, int i, String str, boolean z) {
        C9263HISPj7KHQ7 hISPj7KHQ7 = C9263HISPj7KHQ7.o0000Oo0;
        this.method = method2;
        this.p = i;
        Objects.requireNonNull(str, "name == null");
        this.name = str;
        this.valueConverter = hISPj7KHQ7;
        this.encoded = z;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        if (obj != null) {
            oooo0OO.R7N8DF4OVS(this.name, (String) this.valueConverter.convert(obj), this.encoded);
            return;
        }
        throw C9298OoooOOo.OooO00o(this.method, this.p, C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Path parameter \""), this.name, "\" value must not be null."), new Object[0]);
    }
}
