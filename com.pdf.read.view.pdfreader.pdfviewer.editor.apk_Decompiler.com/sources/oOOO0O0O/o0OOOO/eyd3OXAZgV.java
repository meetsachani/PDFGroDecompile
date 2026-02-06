package oOOO0O0O.o0oOOo;

import coil.intercept.HISPj7KHQ7;
import java.util.List;
import kotlin.Pair;
import oOOO0O0O.o00oOO.C3087cWbN6pumKk;
import oOOO0O0O.o00oOO.C3088eyd3OXAZgV;
import oOOO0O0O.o00oOOOO.C3102OooO00o;
import oOOO0O0O.o00oOOOO.C3106OooO0o0;
import oOOO0O0O.o00oOOOO.C3107OyIbF7L6XB;
import oOOO0O0O.o00oOOo0.C3117Wja3o2vx62;
import oOOO0O0O.o00oOOoO.C3119HISPj7KHQ7;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV {
    private final List<C3087cWbN6pumKk> decoderFactories;
    private final List<Pair<C3107OyIbF7L6XB, Class<? extends Object>>> fetcherFactories;
    private final List<HISPj7KHQ7> interceptors;
    private final List<Pair<C3117Wja3o2vx62, Class<? extends Object>>> keyers;
    private final List<Pair<C3119HISPj7KHQ7, Class<? extends Object>>> mappers;

    public eyd3OXAZgV(List list, List list2, List list3, List list4, List list5) {
        this.interceptors = list;
        this.mappers = list2;
        this.keyers = list3;
        this.fetcherFactories = list4;
        this.decoderFactories = list5;
    }

    public final List BsUTWEAMAI() {
        return this.mappers;
    }

    public final List DxDJysLV5r() {
        return this.keyers;
    }

    public final List HISPj7KHQ7() {
        return this.decoderFactories;
    }

    public final Pair OyIbF7L6XB(Object obj, OooO0OO oooO0OO, cWbN6pumKk cwbn6pumkk, int i) {
        int size = this.fetcherFactories.size();
        while (i < size) {
            Pair pair = this.fetcherFactories.get(i);
            C3107OyIbF7L6XB oyIbF7L6XB = (C3107OyIbF7L6XB) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                C8255OooO0o0.OooOO0O(oyIbF7L6XB, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                C3102OooO00o HISPj7KHQ7 = oyIbF7L6XB.HISPj7KHQ7(obj, oooO0OO);
                if (HISPj7KHQ7 != null) {
                    return new Pair(HISPj7KHQ7, Integer.valueOf(i));
                }
            }
            i++;
        }
        return null;
    }

    public final String R7N8DF4OVS(Object obj, OooO0OO oooO0OO) {
        List<Pair<C3117Wja3o2vx62, Class<? extends Object>>> list = this.keyers;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Pair pair = list.get(i);
            C3117Wja3o2vx62 wja3o2vx62 = (C3117Wja3o2vx62) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                C8255OooO0o0.OooOO0O(wja3o2vx62, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                String HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7(obj, oooO0OO);
                if (HISPj7KHQ7 != null) {
                    return HISPj7KHQ7;
                }
            }
        }
        return null;
    }

    public final Pair SJowARcXwM(C3106OooO0o0 oooO0o0, OooO0OO oooO0OO, cWbN6pumKk cwbn6pumkk, int i) {
        if (i < this.decoderFactories.size()) {
            return new Pair(((C3088eyd3OXAZgV) this.decoderFactories.get(i)).HISPj7KHQ7(oooO0o0, oooO0OO), Integer.valueOf(i));
        }
        return null;
    }

    public final List Wja3o2vx62() {
        return this.fetcherFactories;
    }

    public final Object cWbN6pumKk(Object obj, OooO0OO oooO0OO) {
        List<Pair<C3119HISPj7KHQ7, Class<? extends Object>>> list = this.mappers;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Pair pair = list.get(i);
            C3119HISPj7KHQ7 hISPj7KHQ7 = (C3119HISPj7KHQ7) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                C8255OooO0o0.OooOO0O(hISPj7KHQ7, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                Object HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7(obj, oooO0OO);
                if (HISPj7KHQ7 != null) {
                    obj = HISPj7KHQ7;
                }
            }
        }
        return obj;
    }

    public final List eyd3OXAZgV() {
        return this.interceptors;
    }
}
