package oOOO0O0O.o0O0o0O;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0o0O.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3828R7N8DF4OVS {
    public static final C3828R7N8DF4OVS HISPj7KHQ7 = new C3828R7N8DF4OVS();
    private final String d = "api.dropboxapi.com";
    private final String e = "content.dropboxapi.com";
    private final String f = "www.dropbox.com";
    private final String g = "notify.dropboxapi.com";

    public final String HISPj7KHQ7() {
        return this.d;
    }

    public final String Wja3o2vx62() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3828R7N8DF4OVS)) {
            return false;
        }
        C3828R7N8DF4OVS r7n8df4ovs = (C3828R7N8DF4OVS) obj;
        return r7n8df4ovs.d.equals(this.d) && r7n8df4ovs.e.equals(this.e) && r7n8df4ovs.f.equals(this.f) && r7n8df4ovs.g.equals(this.g);
    }

    public final String eyd3OXAZgV() {
        return this.g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new String[]{this.d, this.e, this.f, this.g});
    }
}
