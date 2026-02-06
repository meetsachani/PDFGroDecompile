package oOOO0O0O.oOOOOo0o;

import java.io.IOException;
import java.lang.reflect.Method;
import okhttp3.Headers;
import okhttp3.RequestBody;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOo0o  reason: case insensitive filesystem */
public final class C9275OooOo0o extends Oooo000 {
    private final C9265OooO0o0 converter;
    private final Headers headers;
    private final Method method;
    private final int p;

    public C9275OooOo0o(Method method2, int i, Headers headers2, C9265OooO0o0 oooO0o0) {
        this.method = method2;
        this.p = i;
        this.headers = headers2;
        this.converter = oooO0o0;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        if (obj != null) {
            try {
                oooo0OO.DxDJysLV5r(this.headers, (RequestBody) this.converter.convert(obj));
            } catch (IOException e) {
                Method method2 = this.method;
                int i = this.p;
                throw C9298OoooOOo.OooO00o(method2, i, "Unable to convert " + obj + " to RequestBody", e);
            }
        }
    }
}
