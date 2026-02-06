package oOOO0O0O.Oooooo0;

import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooooo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1042cWbN6pumKk {
    private final BsUTWEAMAI beyondBoundsItems = new BsUTWEAMAI(new C1039R7N8DF4OVS[16]);

    public final void BsUTWEAMAI(C1039R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "interval");
        this.beyondBoundsItems.OooO(r7n8df4ovs);
    }

    public final boolean DxDJysLV5r() {
        return this.beyondBoundsItems.OooO0oO();
    }

    public final C1039R7N8DF4OVS HISPj7KHQ7(int i, int i2) {
        C1039R7N8DF4OVS r7n8df4ovs = new C1039R7N8DF4OVS(i, i2);
        this.beyondBoundsItems.Wja3o2vx62(r7n8df4ovs);
        return r7n8df4ovs;
    }

    public final int Wja3o2vx62() {
        int HISPj7KHQ7 = ((C1039R7N8DF4OVS) this.beyondBoundsItems.OooO0O0()).HISPj7KHQ7();
        BsUTWEAMAI bsUTWEAMAI = this.beyondBoundsItems;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            do {
                C1039R7N8DF4OVS r7n8df4ovs = (C1039R7N8DF4OVS) OooO0OO[i];
                if (r7n8df4ovs.HISPj7KHQ7() > HISPj7KHQ7) {
                    HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
                }
                i++;
            } while (i < OooO0Oo);
        }
        return HISPj7KHQ7;
    }

    public final int eyd3OXAZgV() {
        int Wja3o2vx62 = ((C1039R7N8DF4OVS) this.beyondBoundsItems.OooO0O0()).Wja3o2vx62();
        BsUTWEAMAI bsUTWEAMAI = this.beyondBoundsItems;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            do {
                C1039R7N8DF4OVS r7n8df4ovs = (C1039R7N8DF4OVS) OooO0OO[i];
                if (r7n8df4ovs.Wja3o2vx62() < Wja3o2vx62) {
                    Wja3o2vx62 = r7n8df4ovs.Wja3o2vx62();
                }
                i++;
            } while (i < OooO0Oo);
        }
        if (Wja3o2vx62 >= 0) {
            return Wja3o2vx62;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
