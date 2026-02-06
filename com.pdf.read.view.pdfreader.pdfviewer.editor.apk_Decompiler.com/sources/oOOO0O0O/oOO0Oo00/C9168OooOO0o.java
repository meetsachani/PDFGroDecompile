package oOOO0O0O.oOO0oo00;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;

/* renamed from: oOOO0O0O.oOO0oo00.OooOO0o  reason: case insensitive filesystem */
public final class C9168OooOO0o extends C9157OooO implements C9191DxDJysLV5r {
    private volatile BDSStateMap bdsState;
    private volatile long index;
    private final C9166OooOO0 params;
    private final byte[] publicSeed;
    private final byte[] root;
    private final byte[] secretKeyPRF;
    private final byte[] secretKeySeed;
    private volatile boolean used;

    public C9168OooOO0o(C9167OooOO0O oooOO0O) {
        super(true, oooOO0O.params.DxDJysLV5r());
        C9166OooOO0 HISPj7KHQ7 = oooOO0O.params;
        this.params = HISPj7KHQ7;
        if (HISPj7KHQ7 != null) {
            int BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI();
            byte[] Wja3o2vx62 = oooOO0O.privateKey;
            if (Wja3o2vx62 == null) {
                this.index = oooOO0O.index;
                byte[] BsUTWEAMAI2 = oooOO0O.secretKeySeed;
                if (BsUTWEAMAI2 == null) {
                    this.secretKeySeed = new byte[BsUTWEAMAI];
                } else if (BsUTWEAMAI2.length == BsUTWEAMAI) {
                    this.secretKeySeed = BsUTWEAMAI2;
                } else {
                    throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
                }
                byte[] R7N8DF4OVS = oooOO0O.secretKeyPRF;
                if (R7N8DF4OVS == null) {
                    this.secretKeyPRF = new byte[BsUTWEAMAI];
                } else if (R7N8DF4OVS.length == BsUTWEAMAI) {
                    this.secretKeyPRF = R7N8DF4OVS;
                } else {
                    throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
                }
                byte[] cWbN6pumKk = oooOO0O.publicSeed;
                if (cWbN6pumKk == null) {
                    this.publicSeed = new byte[BsUTWEAMAI];
                } else if (cWbN6pumKk.length == BsUTWEAMAI) {
                    this.publicSeed = cWbN6pumKk;
                } else {
                    throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
                }
                byte[] SJowARcXwM = oooOO0O.root;
                if (SJowARcXwM == null) {
                    this.root = new byte[BsUTWEAMAI];
                } else if (SJowARcXwM.length == BsUTWEAMAI) {
                    this.root = SJowARcXwM;
                } else {
                    throw new IllegalArgumentException("size of root needs to be equal size of digest");
                }
                BDSStateMap OyIbF7L6XB = oooOO0O.bdsState;
                if (OyIbF7L6XB == null) {
                    OyIbF7L6XB = (!C9591OooOO0o.OooOoO0(HISPj7KHQ7.HISPj7KHQ7(), oooOO0O.index) || cWbN6pumKk == null || BsUTWEAMAI2 == null) ? new BDSStateMap(oooOO0O.maxIndex + 1) : new BDSStateMap(HISPj7KHQ7, oooOO0O.index, cWbN6pumKk, BsUTWEAMAI2);
                }
                this.bdsState = OyIbF7L6XB;
                if (oooOO0O.maxIndex >= 0 && oooOO0O.maxIndex != this.bdsState.getMaxIndex()) {
                    throw new IllegalArgumentException("maxIndex set but not reflected in state");
                }
            } else if (oooOO0O.xmss != null) {
                int HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
                int i = (HISPj7KHQ72 + 7) / 8;
                this.index = C9591OooOO0o.OooO0O0(i, Wja3o2vx62);
                if (C9591OooOO0o.OooOoO0(HISPj7KHQ72, this.index)) {
                    this.secretKeySeed = C9591OooOO0o.OooOO0(i, BsUTWEAMAI, Wja3o2vx62);
                    int i2 = i + BsUTWEAMAI;
                    this.secretKeyPRF = C9591OooOO0o.OooOO0(i2, BsUTWEAMAI, Wja3o2vx62);
                    int i3 = i2 + BsUTWEAMAI;
                    this.publicSeed = C9591OooOO0o.OooOO0(i3, BsUTWEAMAI, Wja3o2vx62);
                    int i4 = i3 + BsUTWEAMAI;
                    this.root = C9591OooOO0o.OooOO0(i4, BsUTWEAMAI, Wja3o2vx62);
                    int i5 = i4 + BsUTWEAMAI;
                    try {
                        this.bdsState = ((BDSStateMap) C9591OooOO0o.OooO0oO(C9591OooOO0o.OooOO0(i5, Wja3o2vx62.length - i5, Wja3o2vx62), BDSStateMap.class)).withWOTSDigest(oooOO0O.xmss.R7N8DF4OVS());
                    } catch (IOException e) {
                        throw new IllegalArgumentException(e.getMessage(), e);
                    } catch (ClassNotFoundException e2) {
                        throw new IllegalArgumentException(e2.getMessage(), e2);
                    }
                } else {
                    throw new IllegalArgumentException("index out of bounds");
                }
            } else {
                throw new NullPointerException("xmss == null");
            }
        } else {
            throw new NullPointerException("params == null");
        }
    }

    public final long BsUTWEAMAI() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (this.bdsState.getMaxIndex() - this.index) + 1;
        }
        return maxIndex;
    }

    public final C9166OooOO0 DxDJysLV5r() {
        return this.params;
    }

    public final void R7N8DF4OVS() {
        synchronized (this) {
            try {
                if (this.index < this.bdsState.getMaxIndex()) {
                    this.bdsState.updateState(this.params, this.index, this.publicSeed, this.secretKeySeed);
                    this.index++;
                } else {
                    this.index = this.bdsState.getMaxIndex() + 1;
                    this.bdsState = new BDSStateMap(this.bdsState.getMaxIndex());
                }
                this.used = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C9168OooOO0o Wja3o2vx62(int i) {
        C9168OooOO0o oooOO0o;
        if (i >= 1) {
            synchronized (this) {
                long j = (long) i;
                try {
                    if (j <= BsUTWEAMAI()) {
                        C9167OooOO0O oooOO0O = new C9167OooOO0O(this.params);
                        oooOO0O.OooO0oo(this.secretKeySeed);
                        oooOO0O.OooO0oO(this.secretKeyPRF);
                        oooOO0O.OooO0o0(this.publicSeed);
                        oooOO0O.OooO0o(this.root);
                        oooOO0O.OooO0OO(this.index);
                        oooOO0O.OooO0O0(new BDSStateMap(this.bdsState, (this.index + j) - 1));
                        oooOO0o = new C9168OooOO0o(oooOO0O);
                        for (int i2 = 0; i2 != i; i2++) {
                            R7N8DF4OVS();
                        }
                    } else {
                        throw new IllegalArgumentException("usageCount exceeds usages remaining");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return oooOO0o;
        }
        throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
    }

    public final byte[] cWbN6pumKk() {
        byte[] OooOOO0;
        synchronized (this) {
            try {
                int BsUTWEAMAI = this.params.BsUTWEAMAI();
                int HISPj7KHQ7 = (this.params.HISPj7KHQ7() + 7) / 8;
                int i = HISPj7KHQ7 + BsUTWEAMAI;
                int i2 = i + BsUTWEAMAI;
                int i3 = i2 + BsUTWEAMAI;
                byte[] bArr = new byte[(BsUTWEAMAI + i3)];
                C9591OooOO0o.OooO0o(bArr, 0, C9591OooOO0o.Oooo0o0(HISPj7KHQ7, this.index));
                C9591OooOO0o.OooO0o(bArr, HISPj7KHQ7, this.secretKeySeed);
                C9591OooOO0o.OooO0o(bArr, i, this.secretKeyPRF);
                C9591OooOO0o.OooO0o(bArr, i2, this.publicSeed);
                C9591OooOO0o.OooO0o(bArr, i3, this.root);
                BDSStateMap bDSStateMap = this.bdsState;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(bDSStateMap);
                objectOutputStream.flush();
                OooOOO0 = C3607eyd3OXAZgV.OooOOO0(bArr, byteArrayOutputStream.toByteArray());
            } catch (IOException e) {
                throw new IllegalStateException("error serializing bds state: " + e.getMessage(), e);
            } catch (Throwable th) {
                throw th;
            }
        }
        return OooOOO0;
    }

    public final long eyd3OXAZgV() {
        return this.index;
    }

    public final byte[] getEncoded() {
        byte[] cWbN6pumKk;
        synchronized (this) {
            cWbN6pumKk = cWbN6pumKk();
        }
        return cWbN6pumKk;
    }
}
