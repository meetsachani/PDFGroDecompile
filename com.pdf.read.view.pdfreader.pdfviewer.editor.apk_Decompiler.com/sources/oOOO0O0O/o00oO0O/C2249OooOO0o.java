package oOOO0O0O.o00OO0O;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;
import java.io.Serializable;
import java.util.UUID;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OO0O.OooOO0o  reason: case insensitive filesystem */
public abstract class C2249OooOO0o {
    private static final String TAG = "PsshAtomUtil";

    /* JADX WARNING: type inference failed for: r2v1, types: [byte[], java.io.Serializable] */
    public static OyIbF7L6XB HISPj7KHQ7(byte[] bArr) {
        C1913OooOOOo oooOOOo = new C1913OooOOOo(bArr);
        if (oooOOOo.R7N8DF4OVS() < 32) {
            return null;
        }
        oooOOOo.OooOooO(0);
        int HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
        int OooO0OO = oooOOOo.OooO0OO();
        if (OooO0OO != HISPj7KHQ7) {
            OooO.R7N8DF4OVS(TAG, "Advertised atom size (" + OooO0OO + ") does not match buffer size: " + HISPj7KHQ7);
            return null;
        }
        int OooO0OO2 = oooOOOo.OooO0OO();
        if (OooO0OO2 != 1886614376) {
            C8900eyd3OXAZgV.OooO00o(OooO0OO2, "Atom type is not pssh: ", TAG);
            return null;
        }
        int eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV(oooOOOo.OooO0OO());
        if (eyd3OXAZgV > 1) {
            C8900eyd3OXAZgV.OooO00o(eyd3OXAZgV, "Unsupported pssh version: ", TAG);
            return null;
        }
        UUID uuid = new UUID(oooOOOo.OooOO0o(), oooOOOo.OooOO0o());
        if (eyd3OXAZgV == 1) {
            int OooOo0O = oooOOOo.OooOo0O();
            UUID[] uuidArr = new UUID[OooOo0O];
            for (int i = 0; i < OooOo0O; i++) {
                uuidArr[i] = new UUID(oooOOOo.OooOO0o(), oooOOOo.OooOO0o());
            }
        }
        int OooOo0O2 = oooOOOo.OooOo0O();
        int HISPj7KHQ72 = oooOOOo.HISPj7KHQ7();
        if (OooOo0O2 != HISPj7KHQ72) {
            OooO.R7N8DF4OVS(TAG, "Atom data size (" + OooOo0O2 + ") does not match the bytes left: " + HISPj7KHQ72);
            return null;
        }
        ? r2 = new byte[OooOo0O2];
        oooOOOo.OooO00o(r2, 0, OooOo0O2);
        return new OyIbF7L6XB((Object) uuid, eyd3OXAZgV, (Serializable) r2, 1);
    }

    public static byte[] Wja3o2vx62(byte[] bArr, UUID uuid) {
        OyIbF7L6XB HISPj7KHQ7 = HISPj7KHQ7(bArr);
        if (HISPj7KHQ7 == null) {
            return null;
        }
        UUID uuid2 = (UUID) HISPj7KHQ7.o0000OOO;
        if (uuid.equals(uuid2)) {
            return (byte[]) HISPj7KHQ7.o0000OOo;
        }
        OooO.R7N8DF4OVS(TAG, "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
