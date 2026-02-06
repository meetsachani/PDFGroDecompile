package org.bouncycastle.pqc.jcajce.provider.gmss;

import java.security.PublicKey;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0o0Oo.cWbN6pumKk;
import oOOO0O0O.oOOO000.C9187HISPj7KHQ7;
import oOOO0O0O.oOOO000.C9188Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

public class BCGMSSPublicKey implements C8949eyd3OXAZgV, PublicKey {
    private static final long serialVersionUID = 1;
    private C9187HISPj7KHQ7 gmssParameterSet;
    private C9187HISPj7KHQ7 gmssParams;
    private byte[] publicKeyBytes;

    public BCGMSSPublicKey(C9188Wja3o2vx62 wja3o2vx62) {
        throw null;
    }

    public String getAlgorithm() {
        return "GMSS";
    }

    public byte[] getEncoded() {
        C8812OooO oooO = cWbN6pumKk.HISPj7KHQ7;
        throw null;
    }

    public String getFormat() {
        return "X.509";
    }

    public C9187HISPj7KHQ7 getParameterSet() {
        return null;
    }

    public byte[] getPublicKeyBytes() {
        return this.publicKeyBytes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GMSS public key : ");
        byte[] bArr = this.publicKeyBytes;
        int i = C9200eyd3OXAZgV.HISPj7KHQ7;
        sb.append(new String(C9200eyd3OXAZgV.DxDJysLV5r(0, bArr.length, bArr)));
        sb.append("\nHeight of Trees: \n");
        throw null;
    }

    public BCGMSSPublicKey(byte[] bArr, C9187HISPj7KHQ7 hISPj7KHQ7) {
        this.publicKeyBytes = bArr;
    }
}
