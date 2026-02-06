package oOOO0O0O.oO00ooOo;

import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.OoooO0O  reason: case insensitive filesystem */
public final class C7595OoooO0O {
    private static final AtomicLong idAlloc = new AtomicLong();
    private final String details;
    private final long id;
    private final String typeName;

    public C7595OoooO0O(String str, String str2, long j) {
        C5505OooOOO0.OoooO0O(str, "typeName");
        C5505OooOOO0.Oooo0oO(!str.isEmpty(), "empty type");
        this.typeName = str;
        this.details = str2;
        this.id = j;
    }

    public static C7595OoooO0O HISPj7KHQ7(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return Wja3o2vx62(simpleName, str);
    }

    public static C7595OoooO0O Wja3o2vx62(String str, String str2) {
        return new C7595OoooO0O(str, str2, idAlloc.incrementAndGet());
    }

    public final long eyd3OXAZgV() {
        return this.id;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.typeName + "<" + this.id + ">");
        if (this.details != null) {
            sb.append(": (");
            sb.append(this.details);
            sb.append(')');
        }
        return sb.toString();
    }
}
