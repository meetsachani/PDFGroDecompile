package oOOO0O0O.oOOOOo0o;

import java.io.IOException;
import java.lang.reflect.Method;
import okhttp3.RequestBody;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOOo0  reason: case insensitive filesystem */
public final class C9271OooOOo0 extends Oooo000 {
    private final C9265OooO0o0 converter;
    private final Method method;
    private final int p;

    public C9271OooOOo0(Method method2, int i, C9265OooO0o0 oooO0o0) {
        this.method = method2;
        this.p = i;
        this.converter = oooO0o0;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        if (obj != null) {
            try {
                oooo0OO.OooO00o((RequestBody) this.converter.convert(obj));
            } catch (IOException e) {
                Method method2 = this.method;
                int i = this.p;
                throw C9298OoooOOo.OooO0O0(method2, e, i, "Unable to convert " + obj + " to RequestBody", new Object[0]);
            }
        } else {
            throw C9298OoooOOo.OooO00o(this.method, this.p, "Body parameter value must not be null.", new Object[0]);
        }
    }
}
