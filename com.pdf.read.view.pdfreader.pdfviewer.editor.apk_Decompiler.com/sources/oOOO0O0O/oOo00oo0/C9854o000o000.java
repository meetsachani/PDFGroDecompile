package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6971OooOOoo;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

/* renamed from: oOOO0O0O.oOo00Oo0.o000o000  reason: case insensitive filesystem */
public final class C9854o000o000 extends C6971OooOOoo {
    private final Map<Object, Object> delegate;
    private Set<Map.Entry<Object, Object>> entrySet;

    public C9854o000o000(EnumMap enumMap) {
        this.delegate = enumMap;
    }

    public final Object delegate() {
        return this.delegate;
    }

    public final Set entrySet() {
        Set<Map.Entry<Object, Object>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        OooO oooO = new OooO(this, 5);
        this.entrySet = oooO;
        return oooO;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Map m4446delegate() {
        return this.delegate;
    }
}
