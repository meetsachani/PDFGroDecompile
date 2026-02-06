package com.bytedance.sdk.component.vDE.Is.vDE;

final class eV {
    boolean EM;
    int Eq;
    final byte[] Is;
    eV bTR;
    boolean eV;
    eV rJU;
    int vDE;

    public eV() {
        this.Is = new byte[8192];
        this.eV = true;
        this.EM = false;
    }

    public final eV Is() {
        this.EM = true;
        return new eV(this.Is, this.vDE, this.Eq, true, false);
    }

    public final eV vDE() {
        eV eVVar = this.rJU;
        eV eVVar2 = eVVar != this ? eVVar : null;
        eV eVVar3 = this.bTR;
        if (eVVar3 != null) {
            eVVar3.rJU = eVVar;
        }
        eV eVVar4 = this.rJU;
        if (eVVar4 != null) {
            eVVar4.bTR = eVVar3;
        }
        this.rJU = null;
        this.bTR = null;
        return eVVar2;
    }

    public final eV Is(eV eVVar) {
        eVVar.bTR = this;
        eVVar.rJU = this.rJU;
        this.rJU.bTR = eVVar;
        this.rJU = eVVar;
        return eVVar;
    }

    public eV(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.Is = bArr;
        this.vDE = i;
        this.Eq = i2;
        this.EM = z;
        this.eV = z2;
    }
}
