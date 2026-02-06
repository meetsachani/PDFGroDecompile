package oOOO0O0O.oOO0oo00;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.bouncycastle.pqc.crypto.xmss.BDS;

/* renamed from: oOOO0O0O.oOO0oo00.OooOOo  reason: case insensitive filesystem */
public final class C9173OooOOo extends C9165OooO0oo implements C9191DxDJysLV5r {
    private volatile BDS bdsState;
    private final C9172OooOOOo params;
    private final byte[] publicSeed;
    private final byte[] root;
    private final byte[] secretKeyPRF;
    private final byte[] secretKeySeed;

    public C9173OooOOo(C9174OooOOo0 oooOOo0) {
        super(true, oooOOo0.params.BsUTWEAMAI());
        C9172OooOOOo HISPj7KHQ7 = oooOOo0.params;
        this.params = HISPj7KHQ7;
        if (HISPj7KHQ7 != null) {
            int cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk();
            byte[] Wja3o2vx62 = oooOOo0.privateKey;
            if (Wja3o2vx62 != null) {
                int HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
                int OooO0Oo = C4651Wja3o2vx62.OooO0Oo(0, Wja3o2vx62);
                if (C9591OooOO0o.OooOoO0(HISPj7KHQ72, (long) OooO0Oo)) {
                    this.secretKeySeed = C9591OooOO0o.OooOO0(4, cWbN6pumKk, Wja3o2vx62);
                    int i = 4 + cWbN6pumKk;
                    this.secretKeyPRF = C9591OooOO0o.OooOO0(i, cWbN6pumKk, Wja3o2vx62);
                    int i2 = i + cWbN6pumKk;
                    this.publicSeed = C9591OooOO0o.OooOO0(i2, cWbN6pumKk, Wja3o2vx62);
                    int i3 = i2 + cWbN6pumKk;
                    this.root = C9591OooOO0o.OooOO0(i3, cWbN6pumKk, Wja3o2vx62);
                    int i4 = i3 + cWbN6pumKk;
                    try {
                        BDS bds = (BDS) C9591OooOO0o.OooO0oO(C9591OooOO0o.OooOO0(i4, Wja3o2vx62.length - i4, Wja3o2vx62), BDS.class);
                        if (bds.getIndex() == OooO0Oo) {
                            this.bdsState = bds.withWOTSDigest(oooOOo0.params.R7N8DF4OVS());
                            return;
                        }
                        throw new IllegalStateException("serialized BDS has wrong index");
                    } catch (IOException e) {
                        throw new IllegalArgumentException(e.getMessage(), e);
                    } catch (ClassNotFoundException e2) {
                        throw new IllegalArgumentException(e2.getMessage(), e2);
                    }
                } else {
                    throw new IllegalArgumentException("index out of bounds");
                }
            } else {
                byte[] eyd3OXAZgV = oooOOo0.secretKeySeed;
                if (eyd3OXAZgV == null) {
                    this.secretKeySeed = new byte[cWbN6pumKk];
                } else if (eyd3OXAZgV.length == cWbN6pumKk) {
                    this.secretKeySeed = eyd3OXAZgV;
                } else {
                    throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
                }
                byte[] DxDJysLV5r = oooOOo0.secretKeyPRF;
                if (DxDJysLV5r == null) {
                    this.secretKeyPRF = new byte[cWbN6pumKk];
                } else if (DxDJysLV5r.length == cWbN6pumKk) {
                    this.secretKeyPRF = DxDJysLV5r;
                } else {
                    throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
                }
                byte[] BsUTWEAMAI = oooOOo0.publicSeed;
                if (BsUTWEAMAI == null) {
                    this.publicSeed = new byte[cWbN6pumKk];
                } else if (BsUTWEAMAI.length == cWbN6pumKk) {
                    this.publicSeed = BsUTWEAMAI;
                } else {
                    throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
                }
                byte[] R7N8DF4OVS = oooOOo0.root;
                if (R7N8DF4OVS == null) {
                    this.root = new byte[cWbN6pumKk];
                } else if (R7N8DF4OVS.length == cWbN6pumKk) {
                    this.root = R7N8DF4OVS;
                } else {
                    throw new IllegalArgumentException("size of root needs to be equal size of digest");
                }
                BDS cWbN6pumKk2 = oooOOo0.bdsState;
                this.bdsState = cWbN6pumKk2 == null ? (oooOOo0.index >= (1 << HISPj7KHQ7.HISPj7KHQ7()) + -2 || BsUTWEAMAI == null || eyd3OXAZgV == null) ? new BDS(HISPj7KHQ7, (1 << HISPj7KHQ7.HISPj7KHQ7()) - 1, oooOOo0.index) : new BDS(HISPj7KHQ7, BsUTWEAMAI, eyd3OXAZgV, new C9158OooO00o(new C9178OyIbF7L6XB()), oooOOo0.index) : cWbN6pumKk2;
                if (oooOOo0.maxIndex >= 0 && oooOOo0.maxIndex != this.bdsState.getMaxIndex()) {
                    throw new IllegalArgumentException("maxIndex set but not reflected in state");
                }
            }
        } else {
            throw new NullPointerException("params == null");
        }
    }

    public final long BsUTWEAMAI() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (long) ((this.bdsState.getMaxIndex() - this.bdsState.getIndex()) + 1);
        }
        return maxIndex;
    }

    public final C9172OooOOOo DxDJysLV5r() {
        return this.params;
    }

    public final byte[] R7N8DF4OVS() {
        byte[] OooOOO0;
        synchronized (this) {
            try {
                int cWbN6pumKk = this.params.cWbN6pumKk();
                int i = cWbN6pumKk + 4;
                int i2 = i + cWbN6pumKk;
                int i3 = i2 + cWbN6pumKk;
                byte[] bArr = new byte[(cWbN6pumKk + i3)];
                C4651Wja3o2vx62.OooOoo0(this.bdsState.getIndex(), 0, bArr);
                C9591OooOO0o.OooO0o(bArr, 4, this.secretKeySeed);
                C9591OooOO0o.OooO0o(bArr, i, this.secretKeyPRF);
                C9591OooOO0o.OooO0o(bArr, i2, this.publicSeed);
                C9591OooOO0o.OooO0o(bArr, i3, this.root);
                BDS bds = this.bdsState;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(bds);
                objectOutputStream.flush();
                OooOOO0 = C3607eyd3OXAZgV.OooOOO0(bArr, byteArrayOutputStream.toByteArray());
            } catch (IOException e) {
                throw new RuntimeException("error serializing bds state: " + e.getMessage());
            } catch (Throwable th) {
                throw th;
            }
        }
        return OooOOO0;
    }

    public final C9173OooOOo Wja3o2vx62(int i) {
        C9173OooOOo oooOOo;
        if (i >= 1) {
            synchronized (this) {
                long j = (long) i;
                try {
                    if (j <= BsUTWEAMAI()) {
                        C9174OooOOo0 oooOOo0 = new C9174OooOOo0(this.params);
                        oooOOo0.OooO0oO(this.secretKeySeed);
                        oooOOo0.OooO0o(this.secretKeyPRF);
                        oooOOo0.OooO0Oo(this.publicSeed);
                        oooOOo0.OooO0o0(this.root);
                        oooOOo0.OooO0O0(this.bdsState.getIndex());
                        oooOOo0.OooO00o(this.bdsState.withMaxIndex((this.bdsState.getIndex() + i) - 1, this.params.R7N8DF4OVS()));
                        oooOOo = new C9173OooOOo(oooOOo0);
                        if (j == BsUTWEAMAI()) {
                            this.bdsState = new BDS(this.params, this.bdsState.getMaxIndex(), this.bdsState.getIndex() + i);
                        } else {
                            C9158OooO00o oooO00o = new C9158OooO00o(new C9178OyIbF7L6XB());
                            for (int i2 = 0; i2 != i; i2++) {
                                this.bdsState = this.bdsState.getNextState(this.publicSeed, this.secretKeySeed, oooO00o);
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("usageCount exceeds usages remaining");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return oooOOo;
        }
        throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
    }

    public final int eyd3OXAZgV() {
        return this.bdsState.getIndex();
    }

    public final byte[] getEncoded() {
        byte[] R7N8DF4OVS;
        synchronized (this) {
            R7N8DF4OVS = R7N8DF4OVS();
        }
        return R7N8DF4OVS;
    }
}
