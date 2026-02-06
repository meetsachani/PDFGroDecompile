package oOOO0O0O.Ooooo00;

import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOo00  reason: case insensitive filesystem */
public final class C0854OooOo00 implements C0841OooO0oO {
    private final C0852OooOOoo config;

    public C0854OooOo00(C0852OooOOoo oooOOoo) {
        this.config = oooOOoo;
    }

    /* renamed from: R7N8DF4OVS */
    public final C0873OoooO HISPj7KHQ7(Oooo0 oooo0) {
        C8255OooO0o0.OooOOO0(oooo0, "converter");
        Map DxDJysLV5r = this.config.DxDJysLV5r();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(DxDJysLV5r.size()));
        for (Map.Entry entry : DxDJysLV5r.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((C0850OooOOo) entry.getValue()).Wja3o2vx62(((C0867Oooo0O0) oooo0).Wja3o2vx62()));
        }
        return new C0873OoooO(linkedHashMap, this.config.eyd3OXAZgV(), this.config.Wja3o2vx62());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0854OooOo00) && C8255OooO0o0.OooO0o(this.config, ((C0854OooOo00) obj).config);
    }

    public final int hashCode() {
        return this.config.hashCode();
    }
}
