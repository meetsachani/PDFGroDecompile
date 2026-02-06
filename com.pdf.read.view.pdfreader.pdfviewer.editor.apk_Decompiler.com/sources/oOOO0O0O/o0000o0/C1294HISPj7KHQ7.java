package oOOO0O0O.o0000o0;

import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1294HISPj7KHQ7 {
    private final C8217R7N8DF4OVS action;
    private final String label;

    public C1294HISPj7KHQ7(String str, C8217R7N8DF4OVS r7n8df4ovs) {
        this.label = str;
        this.action = r7n8df4ovs;
    }

    public final C8217R7N8DF4OVS HISPj7KHQ7() {
        return this.action;
    }

    public final String Wja3o2vx62() {
        return this.label;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1294HISPj7KHQ7)) {
            return false;
        }
        C1294HISPj7KHQ7 hISPj7KHQ7 = (C1294HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.label, hISPj7KHQ7.label) && C8255OooO0o0.OooO0o(this.action, hISPj7KHQ7.action);
    }

    public final int hashCode() {
        String str = this.label;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        C8217R7N8DF4OVS r7n8df4ovs = this.action;
        if (r7n8df4ovs != null) {
            i = r7n8df4ovs.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.label + ", action=" + this.action + ')';
    }
}
