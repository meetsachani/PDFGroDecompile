package oOOO0O0O.o0OOOoo0;

import com.google.android.datatransport.runtime.backends.BackendResponse$Status;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4113eyd3OXAZgV {
    private final long nextRequestWaitMillis;
    private final BackendResponse$Status status;

    public C4113eyd3OXAZgV(BackendResponse$Status backendResponse$Status, long j) {
        if (backendResponse$Status != null) {
            this.status = backendResponse$Status;
            this.nextRequestWaitMillis = j;
            return;
        }
        throw new NullPointerException("Null status");
    }

    public final long HISPj7KHQ7() {
        return this.nextRequestWaitMillis;
    }

    public final BackendResponse$Status Wja3o2vx62() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4113eyd3OXAZgV)) {
            return false;
        }
        C4113eyd3OXAZgV eyd3oxazgv = (C4113eyd3OXAZgV) obj;
        return this.status.equals(eyd3oxazgv.status) && this.nextRequestWaitMillis == eyd3oxazgv.nextRequestWaitMillis;
    }

    public final int hashCode() {
        long j = this.nextRequestWaitMillis;
        return ((this.status.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        sb.append(this.status);
        sb.append(", nextRequestWaitMillis=");
        return C2371HISPj7KHQ7.OooO0o(sb, this.nextRequestWaitMillis, "}");
    }
}
