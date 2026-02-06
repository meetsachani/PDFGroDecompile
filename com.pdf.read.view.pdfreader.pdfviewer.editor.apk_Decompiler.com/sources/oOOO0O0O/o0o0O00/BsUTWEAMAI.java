package oOOO0O0O.o0O0O00;

import oOOO0O0O.o00oO0o.C2998OooO;
import oOOO0O0O.o00oO0o.C3041OoooO0O;
import oOOO0O0O.o00oO0o.C3065o00000o0;
import oOOO0O0O.o0OOO0o.C3457OooO0oO;
import oOOO0O0O.o0OOO0o.C3458OooO0oo;
import oOOO0O0O.o0OOO0o.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI extends eyd3OXAZgV implements C3041OoooO0O {
    /* access modifiers changed from: private */
    public static final BsUTWEAMAI Empty;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0O0O00.BsUTWEAMAI, oOOO0O0O.o0OOO0o.eyd3OXAZgV] */
    static {
        C3458OooO0oo HISPj7KHQ7 = C3458OooO0oo.EMPTY;
        C8255OooO0o0.OooOO0O(HISPj7KHQ7, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        Empty = new eyd3OXAZgV(HISPj7KHQ7, 0);
    }

    public final oOOO0O0O.o0OOO0o.BsUTWEAMAI BsUTWEAMAI() {
        return new DxDJysLV5r(this);
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [oOOO0O0O.o0O0O00.BsUTWEAMAI, oOOO0O0O.o0OOO0o.eyd3OXAZgV] */
    public final BsUTWEAMAI OooO0O0(C2998OooO oooO, C3065o00000o0 o00000o0) {
        C3457OooO0oO OooOOOO = R7N8DF4OVS().OooOOOO(oooO.hashCode(), oooO, o00000o0, 0);
        if (OooOOOO == null) {
            return this;
        }
        return new eyd3OXAZgV(OooOOOO.HISPj7KHQ7(), OooOOOO.Wja3o2vx62() + HISPj7KHQ7());
    }

    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof C2998OooO)) {
            return false;
        }
        return super.containsKey((C2998OooO) obj);
    }

    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof C3065o00000o0)) {
            return false;
        }
        return super.containsValue((C3065o00000o0) obj);
    }

    public final oOOO0O0O.o0ooOOo.BsUTWEAMAI eyd3OXAZgV() {
        return new DxDJysLV5r(this);
    }

    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof C2998OooO)) {
            return null;
        }
        return (C3065o00000o0) super.get((C2998OooO) obj);
    }

    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof C2998OooO) ? obj2 : (C3065o00000o0) super.getOrDefault((C2998OooO) obj, (C3065o00000o0) obj2);
    }
}
