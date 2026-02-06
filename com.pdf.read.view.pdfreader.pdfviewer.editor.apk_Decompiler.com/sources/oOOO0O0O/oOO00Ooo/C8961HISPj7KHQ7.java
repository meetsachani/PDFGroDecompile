package oOOO0O0O.oOO00oOO;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.Arrays;
import java.util.Hashtable;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO00Ooo.C8941OooO0OO;
import oOOO0O0O.oOO00o0o.C8958HISPj7KHQ7;
import oOOO0O0O.ooooO0oo.C10028Wja3o2vx62;
import oOOO0O0O.ooooOOo0.C10051OooOOoo;

/* renamed from: oOOO0O0O.oOO00oOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8961HISPj7KHQ7 implements C8963eyd3OXAZgV {
    private static final int MAX_BITS_REQUEST = 262144;
    private static final long RESEED_MAX = 140737488355328L;
    private byte[] _K;
    private byte[] _V;
    private C10028Wja3o2vx62 _entropySource;
    private C8941OooO0OO _hMac;
    private long _reseedCounter;
    private int _securityStrength;

    public C8961HISPj7KHQ7(C8941OooO0OO oooO0OO, int i, C10028Wja3o2vx62 wja3o2vx62, byte[] bArr, byte[] bArr2) {
        Hashtable hashtable = C8960DxDJysLV5r.HISPj7KHQ7;
        C8958HISPj7KHQ7 hISPj7KHQ7 = (C8958HISPj7KHQ7) oooO0OO;
        String Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
        if (i > ((Integer) C8960DxDJysLV5r.HISPj7KHQ7.get(Wja3o2vx62.substring(0, Wja3o2vx62.indexOf(RemoteSettings.FORWARD_SLASH_STRING)))).intValue()) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        } else if (wja3o2vx62.eyd3OXAZgV() >= i) {
            this._securityStrength = i;
            this._entropySource = wja3o2vx62;
            this._hMac = oooO0OO;
            byte[] Wja3o2vx622 = wja3o2vx62.Wja3o2vx62();
            if (Wja3o2vx622.length >= (this._securityStrength + 7) / 8) {
                byte[] OooOOO = C3607eyd3OXAZgV.OooOOO(Wja3o2vx622, bArr2, bArr);
                int eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
                this._K = new byte[eyd3OXAZgV];
                byte[] bArr3 = new byte[eyd3OXAZgV];
                this._V = bArr3;
                Arrays.fill(bArr3, (byte) 1);
                eyd3OXAZgV(OooOOO, (byte) 0);
                if (OooOOO != null) {
                    eyd3OXAZgV(OooOOO, (byte) 1);
                }
                this._reseedCounter = 1;
                return;
            }
            throw new IllegalStateException("Insufficient entropy provided by entropy source");
        } else {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
    }

    public final int HISPj7KHQ7(boolean z, byte[] bArr) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        } else if (this._reseedCounter > RESEED_MAX) {
            return -1;
        } else {
            if (z) {
                Wja3o2vx62((byte[]) null);
            }
            int length2 = bArr.length;
            byte[] bArr2 = new byte[length2];
            int length3 = bArr.length / this._V.length;
            ((C8958HISPj7KHQ7) this._hMac).BsUTWEAMAI(new C10051OooOOoo(this._K));
            for (int i = 0; i < length3; i++) {
                C8941OooO0OO oooO0OO = this._hMac;
                byte[] bArr3 = this._V;
                ((C8958HISPj7KHQ7) oooO0OO).cWbN6pumKk(bArr3.length, bArr3);
                ((C8958HISPj7KHQ7) this._hMac).HISPj7KHQ7(this._V);
                byte[] bArr4 = this._V;
                System.arraycopy(bArr4, 0, bArr2, bArr4.length * i, bArr4.length);
            }
            byte[] bArr5 = this._V;
            if (bArr5.length * length3 < length2) {
                ((C8958HISPj7KHQ7) this._hMac).cWbN6pumKk(bArr5.length, bArr5);
                ((C8958HISPj7KHQ7) this._hMac).HISPj7KHQ7(this._V);
                byte[] bArr6 = this._V;
                System.arraycopy(bArr6, 0, bArr2, bArr6.length * length3, length2 - (length3 * bArr6.length));
            }
            eyd3OXAZgV((byte[]) null, (byte) 0);
            this._reseedCounter++;
            System.arraycopy(bArr2, 0, bArr, 0, bArr.length);
            return length;
        }
    }

    public final void Wja3o2vx62(byte[] bArr) {
        byte[] Wja3o2vx62 = this._entropySource.Wja3o2vx62();
        if (Wja3o2vx62.length >= (this._securityStrength + 7) / 8) {
            byte[] OooOOO0 = C3607eyd3OXAZgV.OooOOO0(Wja3o2vx62, bArr);
            eyd3OXAZgV(OooOOO0, (byte) 0);
            if (OooOOO0 != null) {
                eyd3OXAZgV(OooOOO0, (byte) 1);
            }
            this._reseedCounter = 1;
            return;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    public final void eyd3OXAZgV(byte[] bArr, byte b2) {
        ((C8958HISPj7KHQ7) this._hMac).BsUTWEAMAI(new C10051OooOOoo(this._K));
        C8941OooO0OO oooO0OO = this._hMac;
        byte[] bArr2 = this._V;
        ((C8958HISPj7KHQ7) oooO0OO).cWbN6pumKk(bArr2.length, bArr2);
        ((C8958HISPj7KHQ7) this._hMac).R7N8DF4OVS(b2);
        if (bArr != null) {
            ((C8958HISPj7KHQ7) this._hMac).cWbN6pumKk(bArr.length, bArr);
        }
        ((C8958HISPj7KHQ7) this._hMac).HISPj7KHQ7(this._K);
        ((C8958HISPj7KHQ7) this._hMac).BsUTWEAMAI(new C10051OooOOoo(this._K));
        C8941OooO0OO oooO0OO2 = this._hMac;
        byte[] bArr3 = this._V;
        ((C8958HISPj7KHQ7) oooO0OO2).cWbN6pumKk(bArr3.length, bArr3);
        ((C8958HISPj7KHQ7) this._hMac).HISPj7KHQ7(this._V);
    }
}
