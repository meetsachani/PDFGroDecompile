package zendesk.a;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class o implements Serializable {
    private final Map<String, Object> a;

    public o() {
        this.a = new HashMap();
    }

    public Object a(String str) {
        return this.a.get(str);
    }

    public <E> E b(Class<E> cls) {
        E e = this.a.get(a((Class) cls));
        if (cls.isInstance(e)) {
            return e;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((o) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }

    public o(Map<String, Object> map) {
        this.a = new HashMap(map);
    }

    public static String a(Class cls) {
        return cls.getSimpleName();
    }

    private Collection<String> b() {
        return this.a.keySet();
    }

    public o a() {
        return new o(new HashMap(this.a));
    }

    public static o a(o oVar, o oVar2) {
        if (oVar2 == null) {
            return oVar;
        }
        o a2 = oVar2.a();
        for (String next : oVar.b()) {
            if (a2.a(next) == null) {
                a2.a(next, oVar.a(next));
            }
        }
        return a2;
    }

    public void a(String str, Object obj) {
        this.a.put(str, obj);
    }
}
