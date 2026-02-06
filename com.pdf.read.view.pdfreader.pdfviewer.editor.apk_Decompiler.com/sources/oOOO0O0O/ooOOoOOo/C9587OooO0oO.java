package oOOO0O0O.oOOoOoOO;

import com.ping.comed.collect.C7003OooooO0;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oOOoOoOO.OooO0oO  reason: case insensitive filesystem */
public final class C9587OooO0oO extends C7003OooooO0 {
    public final /* synthetic */ Comparator o0000OO;
    public final /* synthetic */ Map o0000OO0;

    public C9587OooO0oO(C7003OooooO0 oooooO0, HashMap hashMap) {
        this.o0000OO = oooooO0;
        this.o0000OO0 = hashMap;
    }

    public final int compare(Object obj, Object obj2) {
        Map map = this.o0000OO0;
        return this.o0000OO.compare(map.get(obj), map.get(obj2));
    }
}
