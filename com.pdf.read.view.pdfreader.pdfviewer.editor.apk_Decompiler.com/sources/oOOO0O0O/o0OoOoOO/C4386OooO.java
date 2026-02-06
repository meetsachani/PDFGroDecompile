package oOOO0O0O.o0OOoOOO;

import java.util.UUID;
import oOOO0O0O.o00OO0O.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOOO.OooO  reason: case insensitive filesystem */
public abstract class C4386OooO {
    private static final String TAG = "PsshAtomUtil";

    public static C4394OooO0oo HISPj7KHQ7(byte[] bArr) {
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(bArr);
        if (oooOoo0.R7N8DF4OVS() < 32) {
            return null;
        }
        oooOoo0.OooOoOO(0);
        if (oooOoo0.OooO00o() != oooOoo0.HISPj7KHQ7() + 4 || oooOoo0.OooO00o() != 1886614376) {
            return null;
        }
        int DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(oooOoo0.OooO00o());
        if (DxDJysLV5r > 1) {
            C3038OoooO.OooOO0(DxDJysLV5r, "Unsupported pssh version: ", TAG);
            return null;
        }
        UUID uuid = new UUID(oooOoo0.OooOO0(), oooOoo0.OooOO0());
        if (DxDJysLV5r == 1) {
            oooOoo0.OooOoo0(oooOoo0.OooOo00() * 16);
        }
        int OooOo00 = oooOoo0.OooOo00();
        if (OooOo00 != oooOoo0.HISPj7KHQ7()) {
            return null;
        }
        byte[] bArr2 = new byte[OooOo00];
        oooOoo0.OyIbF7L6XB(bArr2, 0, OooOo00);
        return new C4394OooO0oo(uuid, DxDJysLV5r, bArr2);
    }

    public static byte[] Wja3o2vx62(byte[] bArr, UUID uuid) {
        C4394OooO0oo HISPj7KHQ7 = HISPj7KHQ7(bArr);
        if (HISPj7KHQ7 == null) {
            return null;
        }
        if (uuid.equals(HISPj7KHQ7.uuid)) {
            return HISPj7KHQ7.schemeData;
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "UUID mismatch. Expected: " + uuid + ", got: " + HISPj7KHQ7.uuid + ".");
        return null;
    }
}
