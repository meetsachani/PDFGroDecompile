package oOOO0O0O.o0OoooOo;

import com.google.common.reflect.TypeToken;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OoooOo.OooO0o  reason: case insensitive filesystem */
public final class C5497OooO0o extends C5501OooOO0 {
    public final /* synthetic */ int eyd3OXAZgV;

    public /* synthetic */ C5497OooO0o(int i) {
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
