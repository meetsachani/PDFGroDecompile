package oOOO0O0O.o00oOoo0;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o00oOoo0.OooOOo0  reason: case insensitive filesystem */
public final class C3193OooOOo0 {
    private final Throwable exception;
    private final Object value;

    public C3193OooOOo0(C3203cWbN6pumKk cwbn6pumkk) {
        this.value = cwbn6pumkk;
        this.exception = null;
    }

    public final Throwable HISPj7KHQ7() {
        return this.exception;
    }

    public final Object Wja3o2vx62() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3193OooOOo0)) {
            return false;
        }
        C3193OooOOo0 oooOOo0 = (C3193OooOOo0) obj;
        Object obj2 = this.value;
        if (obj2 != null && obj2.equals(oooOOo0.value)) {
            return true;
        }
        Throwable th = this.exception;
        if (th == null || oooOOo0.exception == null) {
            return false;
        }
        return th.toString().equals(this.exception.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.value, this.exception});
    }

    public C3193OooOOo0(Throwable th) {
        this.exception = th;
        this.value = null;
    }
}
