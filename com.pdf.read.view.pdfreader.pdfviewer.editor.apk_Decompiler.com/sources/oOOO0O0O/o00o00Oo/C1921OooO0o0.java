package oOOO0O0O.o00O00OO;

import com.google.common.collect.C4924OoooOoO;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5205OoooOOO;

/* renamed from: oOOO0O0O.o00O00OO.OooO0o0  reason: case insensitive filesystem */
public final class C1921OooO0o0 extends C5205OoooOOO {
    private final Map<String, List<String>> headers;

    public C1921OooO0o0(Map map) {
        this.headers = map;
    }

    public final boolean containsKey(Object obj) {
        return obj != null && super.containsKey(obj);
    }

    public final boolean containsValue(Object obj) {
        return super.standardContainsValue(obj);
    }

    public final Object delegate() {
        return this.headers;
    }

    public final Set entrySet() {
        return C4924OoooOoO.OooO0OO(super.entrySet(), new C1920OooO0Oo(0));
    }

    public final boolean equals(Object obj) {
        return obj != null && super.standardEquals(obj);
    }

    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) super.get(obj);
    }

    public final int hashCode() {
        return super.standardHashCode();
    }

    public final boolean isEmpty() {
        if (!super.isEmpty()) {
            return super.size() == 1 && super.containsKey((Object) null);
        }
        return true;
    }

    public final Set keySet() {
        return C4924OoooOoO.OooO0OO(super.keySet(), new C1920OooO0Oo(1));
    }

    public final int size() {
        return super.size() - (super.containsKey((Object) null) ? 1 : 0);
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Map m236delegate() {
        return this.headers;
    }
}
