package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

public final class OooO0o extends C8817OooO0o {
    private final byte[] bdsState;
    private final int index;
    private final int maxIndex;
    private final byte[] publicSeed;
    private final byte[] root;
    private final byte[] secretKeyPRF;
    private final byte[] secretKeySeed;
    private final int version;

    public OooO0o(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.version = 0;
        this.index = i;
        this.secretKeySeed = C3607eyd3OXAZgV.OooO0o(bArr);
        this.secretKeyPRF = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.publicSeed = C3607eyd3OXAZgV.OooO0o(bArr3);
        this.root = C3607eyd3OXAZgV.OooO0o(bArr4);
        this.bdsState = C3607eyd3OXAZgV.OooO0o(bArr5);
        this.maxIndex = -1;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(this.maxIndex >= 0 ? new C8816OooO0Oo(1) : new C8816OooO0Oo(0));
        C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM();
        sJowARcXwM2.HISPj7KHQ7(new C8816OooO0Oo((long) this.index));
        sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(this.secretKeySeed));
        sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(this.secretKeyPRF));
        sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(this.publicSeed));
        sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(this.root));
        int i = this.maxIndex;
        if (i >= 0) {
            sJowARcXwM2.HISPj7KHQ7(new C8833OooOo00(false, 0, new C8816OooO0Oo((long) i)));
        }
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM2));
        sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 0, new C8821OooOO0(this.bdsState)));
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final byte[] OooO00o() {
        return C3607eyd3OXAZgV.OooO0o(this.bdsState);
    }

    public final int OooO0O0() {
        return this.index;
    }

    public final int OooO0OO() {
        return this.maxIndex;
    }

    public final byte[] OooO0Oo() {
        return C3607eyd3OXAZgV.OooO0o(this.publicSeed);
    }

    public final byte[] OooO0o() {
        return C3607eyd3OXAZgV.OooO0o(this.secretKeyPRF);
    }

    public final byte[] OooO0o0() {
        return C3607eyd3OXAZgV.OooO0o(this.root);
    }

    public final byte[] OooO0oO() {
        return C3607eyd3OXAZgV.OooO0o(this.secretKeySeed);
    }

    public final int OooO0oo() {
        return this.version;
    }

    public OooO0o(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i2) {
        this.version = 1;
        this.index = i;
        this.secretKeySeed = C3607eyd3OXAZgV.OooO0o(bArr);
        this.secretKeyPRF = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.publicSeed = C3607eyd3OXAZgV.OooO0o(bArr3);
        this.root = C3607eyd3OXAZgV.OooO0o(bArr4);
        this.bdsState = C3607eyd3OXAZgV.OooO0o(bArr5);
        this.maxIndex = i2;
    }

    public OooO0o(C8827OooOOOo oooOOOo) {
        int i;
        C8816OooO0Oo OooOO0O = C8816OooO0Oo.OooOO0O(oooOOOo.OooOOOO(0));
        if (OooOO0O.OooOOO(0) || OooOO0O.OooOOO(1)) {
            this.version = OooOO0O.OooOOo();
            if (oooOOOo.size() == 2 || oooOOOo.size() == 3) {
                C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOOo.OooOOOO(1));
                this.index = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(0)).OooOOo();
                this.secretKeySeed = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(1)).o0000OO0);
                this.secretKeyPRF = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(2)).o0000OO0);
                this.publicSeed = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(3)).o0000OO0);
                this.root = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(4)).o0000OO0);
                if (OooOOO0.size() == 6) {
                    C8833OooOo00 OooOOO02 = C8833OooOo00.OooOOO0(OooOOO0.OooOOOO(5));
                    if (OooOOO02.o0000OOO == 0) {
                        i = ((C8816OooO0Oo) C8816OooO0Oo.o0000OO0.OooO0oo(OooOOO02, false)).OooOOo();
                    } else {
                        throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
                    }
                } else if (OooOOO0.size() == 5) {
                    i = -1;
                } else {
                    throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
                }
                this.maxIndex = i;
                if (oooOOOo.size() == 3) {
                    this.bdsState = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0o(C8833OooOo00.OooOOO0(oooOOOo.OooOOOO(2)), true).o0000OO0);
                } else {
                    this.bdsState = null;
                }
            } else {
                throw new IllegalArgumentException("key sequence wrong size");
            }
        } else {
            throw new IllegalArgumentException("unknown version of sequence");
        }
    }
}
