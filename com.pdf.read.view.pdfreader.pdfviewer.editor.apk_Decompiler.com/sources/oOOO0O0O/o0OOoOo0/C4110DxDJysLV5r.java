package oOOO0O0O.o0OOOoo0;

import android.content.Context;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4110DxDJysLV5r extends R7N8DF4OVS {
    private final Context applicationContext;
    private final String backendName;
    private final C4214HISPj7KHQ7 monotonicClock;
    private final C4214HISPj7KHQ7 wallClock;

    public C4110DxDJysLV5r(Context context, C4214HISPj7KHQ7 hISPj7KHQ7, C4214HISPj7KHQ7 hISPj7KHQ72, String str) {
        if (context != null) {
            this.applicationContext = context;
            if (hISPj7KHQ7 != null) {
                this.wallClock = hISPj7KHQ7;
                if (hISPj7KHQ72 != null) {
                    this.monotonicClock = hISPj7KHQ72;
                    if (str != null) {
                        this.backendName = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    public final Context HISPj7KHQ7() {
        return this.applicationContext;
    }

    public final C4214HISPj7KHQ7 Wja3o2vx62() {
        return this.monotonicClock;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        if (this.applicationContext.equals(((C4110DxDJysLV5r) r7n8df4ovs).applicationContext)) {
            C4110DxDJysLV5r dxDJysLV5r = (C4110DxDJysLV5r) r7n8df4ovs;
            if (this.wallClock.equals(dxDJysLV5r.wallClock) && this.monotonicClock.equals(dxDJysLV5r.monotonicClock) && this.backendName.equals(dxDJysLV5r.backendName)) {
                return true;
            }
        }
        return false;
    }

    public final C4214HISPj7KHQ7 eyd3OXAZgV() {
        return this.wallClock;
    }

    public final int hashCode() {
        return ((((((this.applicationContext.hashCode() ^ 1000003) * 1000003) ^ this.wallClock.hashCode()) * 1000003) ^ this.monotonicClock.hashCode()) * 1000003) ^ this.backendName.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.applicationContext);
        sb.append(", wallClock=");
        sb.append(this.wallClock);
        sb.append(", monotonicClock=");
        sb.append(this.monotonicClock);
        sb.append(", backendName=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.backendName, "}");
    }
}
