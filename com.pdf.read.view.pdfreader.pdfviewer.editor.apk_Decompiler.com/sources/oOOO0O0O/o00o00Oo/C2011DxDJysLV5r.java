package oOOO0O0O.o00O00oO;

import com.google.common.collect.ImmutableSet;
import com.ironsource.d9;
import java.util.Set;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo.C5218Ooooooo;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: oOOO0O0O.o00O00oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2011DxDJysLV5r {
    public static final C2011DxDJysLV5r eyd3OXAZgV;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    private final ImmutableSet<Integer> channelMasks;

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.common.collect.OoooO00, oOOO0O0O.o0Ooo.Ooooooo] */
    static {
        C2011DxDJysLV5r dxDJysLV5r;
        if (C1919OooOo0o.HISPj7KHQ7 >= 33) {
            ? ooooooo = new C5218Ooooooo(4);
            for (int i = 1; i <= 10; i++) {
                ooooooo.OooO00o(Integer.valueOf(C1919OooOo0o.OooO0oo(i)));
            }
            dxDJysLV5r = new C2011DxDJysLV5r(2, (Set) ooooooo.ooOO());
        } else {
            dxDJysLV5r = new C2011DxDJysLV5r(2, 10);
        }
        eyd3OXAZgV = dxDJysLV5r;
    }

    public C2011DxDJysLV5r(int i, Set set) {
        this.HISPj7KHQ7 = i;
        ImmutableSet<Integer> copyOf = ImmutableSet.copyOf(set);
        this.channelMasks = copyOf;
        oOO00O it2 = copyOf.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            i2 = Math.max(i2, Integer.bitCount(((Integer) it2.next()).intValue()));
        }
        this.Wja3o2vx62 = i2;
    }

    public final int HISPj7KHQ7(int i, SJowARcXwM sJowARcXwM) {
        if (this.channelMasks != null) {
            return this.Wja3o2vx62;
        }
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        int i3 = this.HISPj7KHQ7;
        if (i2 >= 29) {
            return C2058Wja3o2vx62.Wja3o2vx62(i3, i, sJowARcXwM);
        }
        Integer num = (Integer) C2010BsUTWEAMAI.Wja3o2vx62.getOrDefault(Integer.valueOf(i3), 0);
        num.getClass();
        return num.intValue();
    }

    public final boolean Wja3o2vx62(int i) {
        if (this.channelMasks == null) {
            return i <= this.Wja3o2vx62;
        }
        int OooO0oo = C1919OooOo0o.OooO0oo(i);
        if (OooO0oo == 0) {
            return false;
        }
        return this.channelMasks.contains(Integer.valueOf(OooO0oo));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2011DxDJysLV5r)) {
            return false;
        }
        C2011DxDJysLV5r dxDJysLV5r = (C2011DxDJysLV5r) obj;
        return this.HISPj7KHQ7 == dxDJysLV5r.HISPj7KHQ7 && this.Wja3o2vx62 == dxDJysLV5r.Wja3o2vx62 && C1919OooOo0o.HISPj7KHQ7(this.channelMasks, dxDJysLV5r.channelMasks);
    }

    public final int hashCode() {
        int i = ((this.HISPj7KHQ7 * 31) + this.Wja3o2vx62) * 31;
        ImmutableSet<Integer> immutableSet = this.channelMasks;
        return i + (immutableSet == null ? 0 : immutableSet.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.HISPj7KHQ7 + ", maxChannelCount=" + this.Wja3o2vx62 + ", channelMasks=" + this.channelMasks + d9.i.e;
    }

    public C2011DxDJysLV5r(int i, int i2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.channelMasks = null;
    }
}
