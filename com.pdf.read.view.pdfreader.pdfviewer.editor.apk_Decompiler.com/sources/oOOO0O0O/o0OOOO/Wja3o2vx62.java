package oOOO0O0O.o0oOOo;

import coil.intercept.HISPj7KHQ7;
import java.util.List;
import kotlin.Pair;
import oOOO0O0O.o00oOO.C3087cWbN6pumKk;
import oOOO0O0O.o00oOO.C3088eyd3OXAZgV;
import oOOO0O0O.o00oOOOO.C3107OyIbF7L6XB;
import oOOO0O0O.o00oOOo0.C3117Wja3o2vx62;
import oOOO0O0O.o00oOOoO.C3119HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;

public final class Wja3o2vx62 {
    private final List<C3087cWbN6pumKk> decoderFactories;
    private final List<Pair<C3107OyIbF7L6XB, Class<? extends Object>>> fetcherFactories;
    private final List<HISPj7KHQ7> interceptors;
    private final List<Pair<C3117Wja3o2vx62, Class<? extends Object>>> keyers;
    private final List<Pair<C3119HISPj7KHQ7, Class<? extends Object>>> mappers;

    public Wja3o2vx62(eyd3OXAZgV eyd3oxazgv) {
        this.interceptors = OooOO0.o0000ooO(eyd3oxazgv.eyd3OXAZgV());
        this.mappers = OooOO0.o0000ooO(eyd3oxazgv.BsUTWEAMAI());
        this.keyers = OooOO0.o0000ooO(eyd3oxazgv.DxDJysLV5r());
        this.fetcherFactories = OooOO0.o0000ooO(eyd3oxazgv.Wja3o2vx62());
        this.decoderFactories = OooOO0.o0000ooO(eyd3oxazgv.HISPj7KHQ7());
    }

    public final eyd3OXAZgV BsUTWEAMAI() {
        return new eyd3OXAZgV(C4651Wja3o2vx62.OoooOoo(this.interceptors), C4651Wja3o2vx62.OoooOoo(this.mappers), C4651Wja3o2vx62.OoooOoo(this.keyers), C4651Wja3o2vx62.OoooOoo(this.fetcherFactories), C4651Wja3o2vx62.OoooOoo(this.decoderFactories));
    }

    public final void DxDJysLV5r(C3119HISPj7KHQ7 hISPj7KHQ7, Class cls) {
        this.mappers.add(new Pair(hISPj7KHQ7, cls));
    }

    public final void HISPj7KHQ7(C3088eyd3OXAZgV eyd3oxazgv) {
        this.decoderFactories.add(eyd3oxazgv);
    }

    public final List R7N8DF4OVS() {
        return this.decoderFactories;
    }

    public final void Wja3o2vx62(C3107OyIbF7L6XB oyIbF7L6XB, Class cls) {
        this.fetcherFactories.add(new Pair(oyIbF7L6XB, cls));
    }

    public final List cWbN6pumKk() {
        return this.fetcherFactories;
    }

    public final void eyd3OXAZgV(C3117Wja3o2vx62 wja3o2vx62, Class cls) {
        this.keyers.add(new Pair(wja3o2vx62, cls));
    }
}
