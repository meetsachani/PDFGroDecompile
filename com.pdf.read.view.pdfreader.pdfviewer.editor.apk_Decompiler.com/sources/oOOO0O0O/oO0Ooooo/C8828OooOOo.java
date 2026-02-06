package oOOO0O0O.oO0oooOo;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.bouncycastle.asn1.ASN1Exception;

/* renamed from: oOOO0O0O.oO0oooOo.OooOOo  reason: case insensitive filesystem */
public final class C8828OooOOo {
    private final InputStream _in;
    private final int _limit;
    private final byte[][] tmpBuffers;

    public C8828OooOOo(o0Oo0oo o0oo0oo, int i, byte[][] bArr) {
        this._in = o0oo0oo;
        this._limit = i;
        this.tmpBuffers = bArr;
    }

    public final C8875SJowARcXwM BsUTWEAMAI() {
        int read = this._in.read();
        if (read < 0) {
            return new C8875SJowARcXwM(0);
        }
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        do {
            C8877cWbN6pumKk HISPj7KHQ7 = HISPj7KHQ7(read);
            sJowARcXwM.HISPj7KHQ7(HISPj7KHQ7 instanceof C8882o0ooOO0 ? ((C8882o0ooOO0) HISPj7KHQ7).DxDJysLV5r() : HISPj7KHQ7.BsUTWEAMAI());
            read = this._in.read();
        } while (read >= 0);
        return sJowARcXwM;
    }

    public final C8877cWbN6pumKk DxDJysLV5r() {
        int read = this._in.read();
        if (read < 0) {
            return null;
        }
        return HISPj7KHQ7(read);
    }

    public final C8877cWbN6pumKk HISPj7KHQ7(int i) {
        InputStream inputStream = this._in;
        boolean z = false;
        if (inputStream instanceof o0ooOOo) {
            ((o0ooOOo) inputStream).OyIbF7L6XB(false);
        }
        int OooOOO = C8815OooO0OO.OooOOO(this._in, i);
        int OooO0O0 = C8815OooO0OO.OooO0O0(this._in, this._limit, OooOOO == 3 || OooOOO == 4 || OooOOO == 16 || OooOOO == 17 || OooOOO == 8);
        if (OooO0O0 >= 0) {
            o00oO0O o00oo0o = new o00oO0O(this._in, OooO0O0, this._limit);
            if ((i & 224) != 0) {
                C8828OooOOo oooOOo = new C8828OooOOo(o00oo0o, o00oo0o.Wja3o2vx62(), this.tmpBuffers);
                int i2 = i & PsExtractor.AUDIO_STREAM;
                if (i2 != 0) {
                    if ((i & 32) != 0) {
                        z = true;
                    }
                    return 64 == i2 ? (C8869Oooooo) oooOOo.Wja3o2vx62(i2, OooOOO, z) : new oo000o(i2, OooOOO, z, oooOOo);
                } else if (OooOOO == 3) {
                    return new C8836OooOoO(oooOOo);
                } else {
                    if (OooOOO == 4) {
                        return new C8839OooOoo(oooOOo);
                    }
                    if (OooOOO == 8) {
                        return new C8853Oooo0oo(oooOOo);
                    }
                    if (OooOOO == 16) {
                        return new o00Oo0(oooOOo);
                    }
                    if (OooOOO == 17) {
                        return new C8879o00o0O(oooOOo);
                    }
                    throw new ASN1Exception(C0810OooO0o.OyIbF7L6XB(OooOOO, new StringBuilder("unknown DL object encountered: 0x")));
                }
            } else if (OooOOO == 3) {
                return new C8872Ooooooo(o00oo0o);
            } else {
                if (OooOOO == 4) {
                    return new C8859OoooOOO(o00oo0o);
                }
                if (OooOOO == 8) {
                    throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
                } else if (OooOOO == 16) {
                    throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
                } else if (OooOOO != 17) {
                    try {
                        return C8815OooO0OO.eyd3OXAZgV(OooOOO, o00oo0o, this.tmpBuffers);
                    } catch (IllegalArgumentException e) {
                        throw new ASN1Exception("corrupted stream detected", e);
                    }
                } else {
                    throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
                }
            }
        } else if ((i & 32) != 0) {
            C8828OooOOo oooOOo2 = new C8828OooOOo(new o0ooOOo(this._in, this._limit), this._limit, this.tmpBuffers);
            int i3 = i & PsExtractor.AUDIO_STREAM;
            if (i3 != 0) {
                return 64 == i3 ? new C8844Oooo0(64, OooOOO, oooOOo2) : new C8844Oooo0(i3, OooOOO, oooOOo2);
            }
            if (OooOOO == 3) {
                return new C8836OooOoO(oooOOo2);
            }
            if (OooOOO == 4) {
                return new C8839OooOoo(oooOOo2);
            }
            if (OooOOO == 8) {
                return new C8853Oooo0oo(oooOOo2);
            }
            if (OooOOO == 16) {
                return new C8842OooOooo(oooOOo2);
            }
            if (OooOOO == 17) {
                return new C8846Oooo00O(oooOOo2);
            }
            throw new ASN1Exception(C0810OooO0o.OyIbF7L6XB(OooOOO, new StringBuilder("unknown BER object encountered: 0x")));
        } else {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
    }

    public final C8833OooOo00 Wja3o2vx62(int i, int i2, boolean z) {
        if (z) {
            return C8833OooOo00.OooOO0O(i, i2, BsUTWEAMAI());
        }
        C8833OooOo00 oooOo00 = new C8833OooOo00(4, i, i2, new C8821OooOO0(((o00oO0O) this._in).OooO0O0()));
        return i != 64 ? oooOo00 : new C8811HISPj7KHQ7(oooOo00);
    }

    public final C8833OooOo00 eyd3OXAZgV(int i, int i2) {
        C8833OooOo00 oooOo00;
        C8875SJowARcXwM BsUTWEAMAI = BsUTWEAMAI();
        if (BsUTWEAMAI.DxDJysLV5r() == 1) {
            oooOo00 = new C8833OooOo00(3, i, i2, BsUTWEAMAI.eyd3OXAZgV(0));
        } else {
            C8841OooOooO oooOooO = C8838OooOoOO.HISPj7KHQ7;
            oooOo00 = new C8833OooOo00(4, i, i2, BsUTWEAMAI.DxDJysLV5r() < 1 ? C8838OooOoOO.HISPj7KHQ7 : new C8827OooOOOo(BsUTWEAMAI));
        }
        return i != 64 ? oooOo00 : new C8835OooOo0o(oooOo00, 0);
    }
}
