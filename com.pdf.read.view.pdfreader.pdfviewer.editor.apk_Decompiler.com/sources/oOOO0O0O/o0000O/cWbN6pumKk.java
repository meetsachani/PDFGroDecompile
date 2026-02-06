package oOOO0O0O.o0000O;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;

public final class cWbN6pumKk {
    private int index;
    private final eyd3OXAZgV[] samples;
    private final boolean useImpulse;

    public cWbN6pumKk() {
        eyd3OXAZgV[] eyd3oxazgvArr = new eyd3OXAZgV[20];
        for (int i = 0; i < 20; i++) {
            eyd3oxazgvArr[i] = null;
        }
        this.samples = eyd3oxazgvArr;
        this.useImpulse = true;
    }

    public final void HISPj7KHQ7(long j, long j2) {
        int i = (this.index + 1) % 20;
        this.index = i;
        this.samples[i] = new eyd3OXAZgV(j2, j);
    }

    public final long Wja3o2vx62() {
        R7N8DF4OVS r7n8df4ovs;
        int i = 0;
        if (this.useImpulse) {
            eyd3OXAZgV[] eyd3oxazgvArr = this.samples;
            int i2 = this.index;
            eyd3OXAZgV eyd3oxazgv = eyd3oxazgvArr[i2];
            if (eyd3oxazgv == null) {
                return C6887OooO0oo.eyd3OXAZgV(0.0f, 0.0f);
            }
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
            HISPj7KHQ7 hISPj7KHQ72 = new HISPj7KHQ7();
            do {
                i2 = (i2 + 1) % 20;
                eyd3OXAZgV eyd3oxazgv2 = this.samples[i2];
                if (eyd3oxazgv2 != null) {
                    long Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62() - eyd3oxazgv2.Wja3o2vx62();
                    long abs = Math.abs(eyd3oxazgv2.Wja3o2vx62() - eyd3oxazgv.Wja3o2vx62());
                    if (Wja3o2vx62 <= 100) {
                        if (abs > 40) {
                            hISPj7KHQ7.eyd3OXAZgV();
                            hISPj7KHQ72.eyd3OXAZgV();
                        }
                        long j = -Wja3o2vx62;
                        hISPj7KHQ7.HISPj7KHQ7(j, eyd3OXAZgV.R7N8DF4OVS(eyd3oxazgv2.HISPj7KHQ7()));
                        hISPj7KHQ72.HISPj7KHQ7(j, eyd3OXAZgV.cWbN6pumKk(eyd3oxazgv2.HISPj7KHQ7()));
                        i++;
                    }
                }
                if (i2 == this.index) {
                    break;
                }
            } while (i < 20);
            return i < 3 ? C6887OooO0oo.eyd3OXAZgV(0.0f, 0.0f) : C6887OooO0oo.eyd3OXAZgV(hISPj7KHQ7.Wja3o2vx62(), hISPj7KHQ72.Wja3o2vx62());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i3 = this.index;
        eyd3OXAZgV eyd3oxazgv3 = this.samples[i3];
        if (eyd3oxazgv3 == null) {
            r7n8df4ovs = R7N8DF4OVS.None;
        } else {
            eyd3OXAZgV eyd3oxazgv4 = eyd3oxazgv3;
            do {
                eyd3OXAZgV eyd3oxazgv5 = this.samples[i3];
                if (eyd3oxazgv5 != null) {
                    float Wja3o2vx622 = (float) (eyd3oxazgv3.Wja3o2vx62() - eyd3oxazgv5.Wja3o2vx62());
                    float abs2 = (float) Math.abs(eyd3oxazgv5.Wja3o2vx62() - eyd3oxazgv4.Wja3o2vx62());
                    if (Wja3o2vx622 > 100.0f || abs2 > 40.0f) {
                        break;
                    }
                    long HISPj7KHQ7 = eyd3oxazgv5.HISPj7KHQ7();
                    arrayList.add(Float.valueOf(eyd3OXAZgV.R7N8DF4OVS(HISPj7KHQ7)));
                    arrayList2.add(Float.valueOf(eyd3OXAZgV.cWbN6pumKk(HISPj7KHQ7)));
                    arrayList3.add(Float.valueOf(-Wja3o2vx622));
                    if (i3 == 0) {
                        i3 = 20;
                    }
                    i3--;
                    i++;
                    eyd3oxazgv4 = eyd3oxazgv5;
                } else {
                    break;
                }
            } while (i < 20);
            if (i >= 3) {
                try {
                    DxDJysLV5r Wja3o2vx623 = SJowARcXwM.Wja3o2vx62(arrayList3, arrayList);
                    DxDJysLV5r Wja3o2vx624 = SJowARcXwM.Wja3o2vx62(arrayList3, arrayList2);
                    float f = (float) 1000;
                    r7n8df4ovs = new R7N8DF4OVS(Wja3o2vx62.BsUTWEAMAI(((Number) Wja3o2vx623.HISPj7KHQ7().get(1)).floatValue() * f, ((Number) Wja3o2vx624.HISPj7KHQ7().get(1)).floatValue() * f), eyd3oxazgv3.Wja3o2vx62() - eyd3oxazgv4.Wja3o2vx62(), eyd3OXAZgV.SJowARcXwM(eyd3oxazgv3.HISPj7KHQ7(), eyd3oxazgv4.HISPj7KHQ7()), Wja3o2vx623.Wja3o2vx62() * Wja3o2vx624.Wja3o2vx62());
                } catch (IllegalArgumentException unused) {
                    r7n8df4ovs = R7N8DF4OVS.None;
                }
            } else {
                r7n8df4ovs = new R7N8DF4OVS(eyd3OXAZgV.Zero, eyd3oxazgv3.Wja3o2vx62() - eyd3oxazgv4.Wja3o2vx62(), eyd3OXAZgV.SJowARcXwM(eyd3oxazgv3.HISPj7KHQ7(), eyd3oxazgv4.HISPj7KHQ7()), 1.0f);
            }
        }
        long Wja3o2vx625 = r7n8df4ovs.Wja3o2vx62();
        return C6887OooO0oo.eyd3OXAZgV(eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx625), eyd3OXAZgV.cWbN6pumKk(Wja3o2vx625));
    }
}
