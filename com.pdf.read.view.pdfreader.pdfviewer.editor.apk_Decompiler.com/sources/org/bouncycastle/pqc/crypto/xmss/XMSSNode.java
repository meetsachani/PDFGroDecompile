package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class XMSSNode implements Serializable {
    private static final long serialVersionUID = 1;
    private final int height;
    private final byte[] value;

    public XMSSNode(int i, byte[] bArr) {
        this.height = i;
        this.value = bArr;
    }

    public int getHeight() {
        return this.height;
    }

    public byte[] getValue() {
        return C9591OooOO0o.OooO0Oo(this.value);
    }
}
