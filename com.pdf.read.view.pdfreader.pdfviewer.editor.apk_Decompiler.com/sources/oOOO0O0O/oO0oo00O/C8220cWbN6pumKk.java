package oOOO0O0O.oO0oO00o;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO00o.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8220cWbN6pumKk implements Comparable {
    public static final C8220cWbN6pumKk o0000OO0 = new C8220cWbN6pumKk();
    private final int major = 2;
    private final int minor = 1;
    private final int patch = 10;
    private final int version = 131338;

    public final int compareTo(Object obj) {
        C8220cWbN6pumKk cwbn6pumkk = (C8220cWbN6pumKk) obj;
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "other");
        return this.version - cwbn6pumkk.version;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C8220cWbN6pumKk cwbn6pumkk = obj instanceof C8220cWbN6pumKk ? (C8220cWbN6pumKk) obj : null;
        if (cwbn6pumkk == null) {
            return false;
        }
        return this.version == cwbn6pumkk.version;
    }

    public final int hashCode() {
        return this.version;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.major);
        sb.append('.');
        sb.append(this.minor);
        sb.append('.');
        sb.append(this.patch);
        return sb.toString();
    }
}
