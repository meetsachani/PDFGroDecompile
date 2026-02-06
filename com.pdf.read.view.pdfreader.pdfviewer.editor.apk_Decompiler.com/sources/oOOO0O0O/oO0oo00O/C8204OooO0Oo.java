package oOOO0O0O.oO0oO00o;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO00o.OooO0Oo  reason: case insensitive filesystem */
public final class C8204OooO0Oo implements Comparable {
    private final byte data;

    public /* synthetic */ C8204OooO0Oo(byte b2) {
        this.data = b2;
    }

    public final /* synthetic */ byte HISPj7KHQ7() {
        return this.data;
    }

    public final /* synthetic */ int compareTo(Object obj) {
        return C8255OooO0o0.OooOOo(this.data & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, ((C8204OooO0Oo) obj).data & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8204OooO0Oo) && this.data == ((C8204OooO0Oo) obj).data;
    }

    public final int hashCode() {
        return Byte.hashCode(this.data);
    }

    public final String toString() {
        return String.valueOf(this.data & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }
}
