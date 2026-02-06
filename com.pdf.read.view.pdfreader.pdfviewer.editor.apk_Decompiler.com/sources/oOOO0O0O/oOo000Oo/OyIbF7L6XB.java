package oOOO0O0O.oOO000oo;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8863OoooOoo;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

public final class OyIbF7L6XB extends C8817OooO0o implements DxDJysLV5r {
    private C8829OooOOo0 certificates;
    private C8898HISPj7KHQ7 contentInfo;
    private C8829OooOOo0 crls = null;
    private C8829OooOOo0 digestAlgorithms;
    private C8829OooOOo0 signerInfos;
    private C8816OooO0Oo version;

    public OyIbF7L6XB(C8816OooO0Oo oooO0Oo, C8863OoooOoo ooooOoo, C8898HISPj7KHQ7 hISPj7KHQ7, C8863OoooOoo ooooOoo2, C8863OoooOoo ooooOoo3) {
        this.version = oooO0Oo;
        this.digestAlgorithms = ooooOoo;
        this.contentInfo = hISPj7KHQ7;
        this.certificates = ooooOoo2;
        this.signerInfos = ooooOoo3;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(6);
        sJowARcXwM.HISPj7KHQ7(this.version);
        sJowARcXwM.HISPj7KHQ7(this.digestAlgorithms);
        sJowARcXwM.HISPj7KHQ7(this.contentInfo);
        C8829OooOOo0 oooOOo0 = this.certificates;
        if (oooOOo0 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oooOOo0));
        }
        C8829OooOOo0 oooOOo02 = this.crls;
        if (oooOOo02 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 1, oooOOo02));
        }
        sJowARcXwM.HISPj7KHQ7(this.signerInfos);
        return new C8827OooOOOo(sJowARcXwM);
    }
}
