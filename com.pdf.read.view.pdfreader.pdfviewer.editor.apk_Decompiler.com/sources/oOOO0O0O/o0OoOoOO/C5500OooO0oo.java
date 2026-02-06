package oOOO0O0O.o0OoooOo;

import com.google.common.collect.o0Oo0oo;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: oOOO0O0O.o0OoooOo.OooO0oo  reason: case insensitive filesystem */
public final class C5500OooO0oo extends o0Oo0oo {
    public final /* synthetic */ Map o0000OO;
    public final /* synthetic */ Comparator o0000OO0;

    public C5500OooO0oo(o0Oo0oo o0oo0oo, HashMap hashMap) {
        this.o0000OO0 = o0oo0oo;
        this.o0000OO = hashMap;
    }

    public final int compare(Object obj, Object obj2) {
        Map map = this.o0000OO;
        Object obj3 = map.get(obj);
        Objects.requireNonNull(obj3);
        Object obj4 = map.get(obj2);
        Objects.requireNonNull(obj4);
        return this.o0000OO0.compare(obj3, obj4);
    }
}
