package oOOO0O0O.oOO0oo00;

import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;

/* renamed from: oOOO0O0O.oOO0oo00.OooOO0O  reason: case insensitive filesystem */
public final class C9167OooOO0O {
    /* access modifiers changed from: private */
    public BDSStateMap bdsState = null;
    /* access modifiers changed from: private */
    public long index = 0;
    /* access modifiers changed from: private */
    public long maxIndex = -1;
    /* access modifiers changed from: private */
    public final C9166OooOO0 params;
    /* access modifiers changed from: private */
    public byte[] privateKey = null;
    /* access modifiers changed from: private */
    public byte[] publicSeed = null;
    /* access modifiers changed from: private */
    public byte[] root = null;
    /* access modifiers changed from: private */
    public byte[] secretKeyPRF = null;
    /* access modifiers changed from: private */
    public byte[] secretKeySeed = null;
    /* access modifiers changed from: private */
    public C9172OooOOOo xmss = null;

    public C9167OooOO0O(C9166OooOO0 oooOO0) {
        this.params = oooOO0;
    }

    public final void OooO0O0(BDSStateMap bDSStateMap) {
        if (bDSStateMap.getMaxIndex() == 0) {
            this.bdsState = new BDSStateMap(bDSStateMap, (1 << this.params.HISPj7KHQ7()) - 1);
        } else {
            this.bdsState = bDSStateMap;
        }
    }

    public final void OooO0OO(long j) {
        this.index = j;
    }

    public final void OooO0Oo(long j) {
        this.maxIndex = j;
    }

    public final void OooO0o(byte[] bArr) {
        this.root = C9591OooOO0o.OooO0Oo(bArr);
    }

    public final void OooO0o0(byte[] bArr) {
        this.publicSeed = C9591OooOO0o.OooO0Oo(bArr);
    }

    public final void OooO0oO(byte[] bArr) {
        this.secretKeyPRF = C9591OooOO0o.OooO0Oo(bArr);
    }

    public final void OooO0oo(byte[] bArr) {
        this.secretKeySeed = C9591OooOO0o.OooO0Oo(bArr);
    }
}
