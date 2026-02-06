package oOOO0O0O.oOO0oo00;

import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.bouncycastle.pqc.crypto.xmss.BDS;

/* renamed from: oOOO0O0O.oOO0oo00.OooOOo0  reason: case insensitive filesystem */
public final class C9174OooOOo0 {
    /* access modifiers changed from: private */
    public BDS bdsState = null;
    /* access modifiers changed from: private */
    public int index = 0;
    /* access modifiers changed from: private */
    public int maxIndex = -1;
    /* access modifiers changed from: private */
    public final C9172OooOOOo params;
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

    public C9174OooOOo0(C9172OooOOOo oooOOOo) {
        this.params = oooOOOo;
    }

    public final void OooO00o(BDS bds) {
        this.bdsState = bds;
    }

    public final void OooO0O0(int i) {
        this.index = i;
    }

    public final void OooO0OO(int i) {
        this.maxIndex = i;
    }

    public final void OooO0Oo(byte[] bArr) {
        this.publicSeed = C9591OooOO0o.OooO0Oo(bArr);
    }

    public final void OooO0o(byte[] bArr) {
        this.secretKeyPRF = C9591OooOO0o.OooO0Oo(bArr);
    }

    public final void OooO0o0(byte[] bArr) {
        this.root = C9591OooOO0o.OooO0Oo(bArr);
    }

    public final void OooO0oO(byte[] bArr) {
        this.secretKeySeed = C9591OooOO0o.OooO0Oo(bArr);
    }
}
