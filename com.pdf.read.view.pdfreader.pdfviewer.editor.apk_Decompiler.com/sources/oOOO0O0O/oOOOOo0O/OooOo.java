package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Method;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import okhttp3.Headers;
import okhttp3.RequestBody;

public final class OooOo extends Oooo000 {
    private final Method method;
    private final int p;
    private final String transferEncoding;
    private final C9265OooO0o0 valueConverter;

    public OooOo(Method method2, int i, C9265OooO0o0 oooO0o0, String str) {
        this.method = method2;
        this.p = i;
        this.valueConverter = oooO0o0;
        this.transferEncoding = str;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        Map map = (Map) obj;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    Object value = entry.getValue();
                    if (value != null) {
                        oooo0OO.DxDJysLV5r(Headers.of("Content-Disposition", OooOOO0.OooO00o("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.transferEncoding), (RequestBody) this.valueConverter.convert(value));
                    } else {
                        throw C9298OoooOOo.OooO00o(this.method, this.p, OooOOO0.OooO00o("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                } else {
                    throw C9298OoooOOo.OooO00o(this.method, this.p, "Part map contained null key.", new Object[0]);
                }
            }
            return;
        }
        throw C9298OoooOOo.OooO00o(this.method, this.p, "Part map was null.", new Object[0]);
    }
}
