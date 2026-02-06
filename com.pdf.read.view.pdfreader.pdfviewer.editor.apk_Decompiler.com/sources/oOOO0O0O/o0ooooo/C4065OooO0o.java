package oOOO0O0O.o0OOOoO;

import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0OOOoO.OooO0o  reason: case insensitive filesystem */
public final class C4065OooO0o extends OooOo {
    private final List<C4083OooOooo> logRequests;

    public C4065OooO0o(ArrayList arrayList) {
        this.logRequests = arrayList;
    }

    public final List HISPj7KHQ7() {
        return this.logRequests;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OooOo) {
            return this.logRequests.equals(((C4065OooO0o) ((OooOo) obj)).logRequests);
        }
        return false;
    }

    public final int hashCode() {
        return this.logRequests.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.logRequests + "}";
    }
}
