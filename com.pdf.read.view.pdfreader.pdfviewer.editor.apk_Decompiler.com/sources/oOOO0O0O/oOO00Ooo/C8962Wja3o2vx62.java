package oOOO0O0O.oOO00oOO;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Hashtable;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.ooooO0oo.C10028Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO00oOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8962Wja3o2vx62 implements C8963eyd3OXAZgV {
    private static final int MAX_BITS_REQUEST = 262144;
    private static final byte[] ONE = {1};
    private static final long RESEED_MAX = 140737488355328L;
    private static final Hashtable seedlens;
    private byte[] _C;
    private byte[] _V;
    private C8939OooO00o _digest;
    private C10028Wja3o2vx62 _entropySource;
    private long _reseedCounter;
    private int _securityStrength;
    private int _seedLength;

    static {
        Hashtable hashtable = new Hashtable();
        seedlens = hashtable;
        hashtable.put("SHA-1", 440);
        hashtable.put("SHA-224", 440);
        hashtable.put("SHA-256", 440);
        hashtable.put("SHA-512/256", 440);
        hashtable.put("SHA-512/224", 440);
        hashtable.put("SHA-384", 888);
        hashtable.put("SHA-512", 888);
    }

    public C8962Wja3o2vx62(C8939OooO00o oooO00o, int i, C10028Wja3o2vx62 wja3o2vx62, byte[] bArr, byte[] bArr2) {
        if (i > ((Integer) C8960DxDJysLV5r.HISPj7KHQ7.get(oooO00o.eyd3OXAZgV())).intValue()) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        } else if (wja3o2vx62.eyd3OXAZgV() >= i) {
            this._digest = oooO00o;
            this._entropySource = wja3o2vx62;
            this._securityStrength = i;
            this._seedLength = ((Integer) seedlens.get(oooO00o.eyd3OXAZgV())).intValue();
            byte[] Wja3o2vx62 = this._entropySource.Wja3o2vx62();
            if (Wja3o2vx62.length >= (this._securityStrength + 7) / 8) {
                byte[] HISPj7KHQ7 = C8960DxDJysLV5r.HISPj7KHQ7(this._digest, C3607eyd3OXAZgV.OooOOO(Wja3o2vx62, bArr2, bArr), this._seedLength);
                this._V = HISPj7KHQ7;
                byte[] bArr3 = new byte[(HISPj7KHQ7.length + 1)];
                System.arraycopy(HISPj7KHQ7, 0, bArr3, 1, HISPj7KHQ7.length);
                this._C = C8960DxDJysLV5r.HISPj7KHQ7(this._digest, bArr3, this._seedLength);
                this._reseedCounter = 1;
                return;
            }
            throw new IllegalStateException("Insufficient entropy provided by entropy source");
        } else {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
    }

    public static void eyd3OXAZgV(byte[] bArr, byte[] bArr2) {
        byte b2 = 0;
        for (int i = 1; i <= bArr2.length; i++) {
            int i2 = (bArr[bArr.length - i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (bArr2[bArr2.length - i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + b2;
            b2 = i2 > 255 ? (byte) 1 : 0;
            bArr[bArr.length - i] = (byte) i2;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i3 = (bArr[bArr.length - length] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + b2;
            b2 = i3 > 255 ? (byte) 1 : 0;
            bArr[bArr.length - length] = (byte) i3;
        }
    }

    public final int HISPj7KHQ7(boolean z, byte[] bArr) {
        byte[] bArr2 = bArr;
        int length = bArr2.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        } else if (this._reseedCounter > RESEED_MAX) {
            return -1;
        } else {
            if (z) {
                Wja3o2vx62((byte[]) null);
            }
            byte[] bArr3 = this._V;
            int i = length / 8;
            int DxDJysLV5r = i / this._digest.DxDJysLV5r();
            int length2 = bArr3.length;
            byte[] bArr4 = new byte[length2];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            byte[] bArr5 = new byte[i];
            int DxDJysLV5r2 = this._digest.DxDJysLV5r();
            byte[] bArr6 = new byte[DxDJysLV5r2];
            for (int i2 = 0; i2 <= DxDJysLV5r; i2++) {
                this._digest.cWbN6pumKk(0, length2, bArr4);
                this._digest.R7N8DF4OVS(0, bArr6);
                int i3 = i2 * DxDJysLV5r2;
                int i4 = i - i3;
                if (i4 > DxDJysLV5r2) {
                    i4 = DxDJysLV5r2;
                }
                System.arraycopy(bArr6, 0, bArr5, i3, i4);
                eyd3OXAZgV(bArr4, ONE);
            }
            byte[] bArr7 = this._V;
            int length3 = bArr7.length + 1;
            byte[] bArr8 = new byte[length3];
            System.arraycopy(bArr7, 0, bArr8, 1, bArr7.length);
            bArr8[0] = 3;
            byte[] bArr9 = new byte[this._digest.DxDJysLV5r()];
            this._digest.cWbN6pumKk(0, length3, bArr8);
            this._digest.R7N8DF4OVS(0, bArr9);
            eyd3OXAZgV(this._V, bArr9);
            eyd3OXAZgV(this._V, this._C);
            long j = this._reseedCounter;
            eyd3OXAZgV(this._V, new byte[]{(byte) ((int) (j >> 24)), (byte) ((int) (j >> 16)), (byte) ((int) (j >> 8)), (byte) ((int) j)});
            this._reseedCounter++;
            System.arraycopy(bArr5, 0, bArr2, 0, bArr2.length);
            return length;
        }
    }

    public final void Wja3o2vx62(byte[] bArr) {
        byte[] Wja3o2vx62 = this._entropySource.Wja3o2vx62();
        if (Wja3o2vx62.length >= (this._securityStrength + 7) / 8) {
            byte[] HISPj7KHQ7 = C8960DxDJysLV5r.HISPj7KHQ7(this._digest, C3607eyd3OXAZgV.OooOOOO(ONE, this._V, Wja3o2vx62, bArr), this._seedLength);
            this._V = HISPj7KHQ7;
            byte[] bArr2 = new byte[(HISPj7KHQ7.length + 1)];
            bArr2[0] = 0;
            System.arraycopy(HISPj7KHQ7, 0, bArr2, 1, HISPj7KHQ7.length);
            this._C = C8960DxDJysLV5r.HISPj7KHQ7(this._digest, bArr2, this._seedLength);
            this._reseedCounter = 1;
            return;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }
}
