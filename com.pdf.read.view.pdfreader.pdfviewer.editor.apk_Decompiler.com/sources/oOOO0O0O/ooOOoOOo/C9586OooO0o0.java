package oOOO0O0O.oOOoOoOO;

import com.ping.comed.reflect.TypeToken;
import java.util.Arrays;

/* renamed from: oOOO0O0O.oOOoOoOO.OooO0o0  reason: case insensitive filesystem */
public final class C9586OooO0o0 extends C9580OooO {
    public final /* synthetic */ int eyd3OXAZgV;

    public /* synthetic */ C9586OooO0o0(int i) {
        this.eyd3OXAZgV = i;
    }

    public final Object BsUTWEAMAI(Object obj) {
        switch (this.eyd3OXAZgV) {
            case 0:
                return ((TypeToken) obj).getGenericSuperclass();
            default:
                return ((Class) obj).getSuperclass();
        }
    }

    public final Class DxDJysLV5r(Object obj) {
        switch (this.eyd3OXAZgV) {
            case 0:
                return ((TypeToken) obj).getRawType();
            default:
                return (Class) obj;
        }
    }

    public final Iterable eyd3OXAZgV(Object obj) {
        switch (this.eyd3OXAZgV) {
            case 0:
                return ((TypeToken) obj).getGenericInterfaces();
            default:
                return Arrays.asList(((Class) obj).getInterfaces());
        }
    }
}
