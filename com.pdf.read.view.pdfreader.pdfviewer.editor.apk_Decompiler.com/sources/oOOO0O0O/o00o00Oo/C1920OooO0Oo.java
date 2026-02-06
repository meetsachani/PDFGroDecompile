package oOOO0O0O.o00O00OO;

import java.util.Map;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

/* renamed from: oOOO0O0O.o00O00OO.OooO0Oo  reason: case insensitive filesystem */
public final /* synthetic */ class C1920OooO0Oo implements C5380OooOOo0 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1920OooO0Oo(int i) {
        this.o0000OO0 = i;
    }

    public final boolean apply(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            case 1:
                return ((String) obj) != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((Map.Entry) obj).getKey() != null;
            default:
                return ((Class) obj).isInterface();
        }
    }
}
