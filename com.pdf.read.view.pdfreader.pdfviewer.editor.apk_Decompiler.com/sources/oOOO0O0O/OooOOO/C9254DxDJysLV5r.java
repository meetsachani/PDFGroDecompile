package oOOO0O0O.oOOOOO;

import oOOO0O0O.oOo00O0O.C9760eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOOOOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9254DxDJysLV5r extends C9256Wja3o2vx62 {
    private final C9256Wja3o2vx62 listener;
    private final Object monitor;

    public C9254DxDJysLV5r(C9760eyd3OXAZgV eyd3oxazgv, Object obj) {
        this.listener = eyd3oxazgv;
        this.monitor = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9254DxDJysLV5r)) {
            return false;
        }
        return this.listener.equals(((C9254DxDJysLV5r) obj).listener);
    }

    public final int hashCode() {
        return this.listener.hashCode();
    }

    public final String toString() {
        return this.listener.toString() + " (with synchronization wrapper)";
    }
}
