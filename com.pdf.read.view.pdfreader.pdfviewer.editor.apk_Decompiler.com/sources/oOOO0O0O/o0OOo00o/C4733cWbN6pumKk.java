package oOOO0O0O.o0OoO00O;

import android.text.TextUtils;
import java.security.MessageDigest;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0OoO00O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4733cWbN6pumKk {
    private static final C4730R7N8DF4OVS EMPTY_UPDATER = new C4456OooO0O0(10);
    private final C4730R7N8DF4OVS cacheKeyUpdater;
    private final Object defaultValue;
    private final String key;
    private volatile byte[] keyBytes;

    public C4733cWbN6pumKk(String str, Object obj, C4730R7N8DF4OVS r7n8df4ovs) {
        if (!TextUtils.isEmpty(str)) {
            this.key = str;
            this.defaultValue = obj;
            C8368OooOo0o.OooOOo0(r7n8df4ovs, "Argument must not be null");
            this.cacheKeyUpdater = r7n8df4ovs;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    public static C4733cWbN6pumKk Wja3o2vx62(Object obj, String str) {
        return new C4733cWbN6pumKk(str, obj, EMPTY_UPDATER);
    }

    public static C4733cWbN6pumKk eyd3OXAZgV(String str) {
        return new C4733cWbN6pumKk(str, (Object) null, EMPTY_UPDATER);
    }

    public final void DxDJysLV5r(Object obj, MessageDigest messageDigest) {
        C4730R7N8DF4OVS r7n8df4ovs = this.cacheKeyUpdater;
        if (this.keyBytes == null) {
            this.keyBytes = this.key.getBytes(C4724BsUTWEAMAI.HISPj7KHQ7);
        }
        r7n8df4ovs.Wja3o2vx62(this.keyBytes, obj, messageDigest);
    }

    public final Object HISPj7KHQ7() {
        return this.defaultValue;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4733cWbN6pumKk) {
            return this.key.equals(((C4733cWbN6pumKk) obj).key);
        }
        return false;
    }

    public final int hashCode() {
        return this.key.hashCode();
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Option{key='"), this.key, "'}");
    }
}
