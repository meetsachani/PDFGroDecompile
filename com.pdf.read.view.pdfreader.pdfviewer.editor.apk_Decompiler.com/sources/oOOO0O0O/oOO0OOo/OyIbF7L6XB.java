package oOOO0O0O.oOO0OOo;

import oOOO0O0O.oOO0Oo00.C9013OooOoOO;

public abstract class OyIbF7L6XB extends C8982OooO0Oo {
    public C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        return HISPj7KHQ7(oooO0Oo);
    }

    public C8982OooO0Oo OooOO0o() {
        int R7N8DF4OVS = R7N8DF4OVS();
        if ((R7N8DF4OVS & 1) != 0) {
            int i = (R7N8DF4OVS + 1) >>> 1;
            int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i);
            C8982OooO0Oo oooO0Oo = this;
            int i2 = 1;
            while (numberOfLeadingZeros > 0) {
                oooO0Oo = oooO0Oo.OooO0oo(i2 << 1).HISPj7KHQ7(oooO0Oo);
                numberOfLeadingZeros--;
                i2 = i >>> numberOfLeadingZeros;
                if ((i2 & 1) != 0) {
                    oooO0Oo = oooO0Oo.OooO0oo(2).HISPj7KHQ7(this);
                }
            }
            return oooO0Oo;
        }
        throw new IllegalStateException("Half-trace only defined for odd m");
    }

    public int OooOOO() {
        int R7N8DF4OVS = R7N8DF4OVS();
        int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(R7N8DF4OVS);
        C8982OooO0Oo oooO0Oo = this;
        int i = 1;
        while (numberOfLeadingZeros > 0) {
            oooO0Oo = oooO0Oo.OooO0oo(i).HISPj7KHQ7(oooO0Oo);
            numberOfLeadingZeros--;
            i = R7N8DF4OVS >>> numberOfLeadingZeros;
            if ((i & 1) != 0) {
                oooO0Oo = oooO0Oo.OooO0o().HISPj7KHQ7(this);
            }
        }
        if (oooO0Oo.OyIbF7L6XB()) {
            return 0;
        }
        if (oooO0Oo.SJowARcXwM()) {
            return 1;
        }
        throw new IllegalStateException("Internal error in trace calculation");
    }

    public boolean OooOOO0() {
        return this instanceof C9013OooOoOO;
    }
}
