package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Method;
import okhttp3.Headers;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOo0O  reason: case insensitive filesystem */
public final class C9274OooOo0O extends Oooo000 {
    private final Method method;
    private final int p;

    public C9274OooOo0O(Method method2, int i) {
        this.method = method2;
        this.p = i;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        Headers headers = (Headers) obj;
        if (headers != null) {
            oooo0OO.eyd3OXAZgV(headers);
            return;
        }
        throw C9298OoooOOo.OooO00o(this.method, this.p, "Headers parameter must not be null.", new Object[0]);
    }
}
