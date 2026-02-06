package oOOO0O0O.oO0O0O00;

import io.ktor.client.request.HISPj7KHQ7;
import io.ktor.util.eyd3OXAZgV;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0o0O.R7N8DF4OVS;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r extends HISPj7KHQ7 {
    @NotNull
    private final C7701OooO0oO headers;
    @NotNull
    private final String nonce;

    public DxDJysLV5r() {
        StringBuilder sb = new StringBuilder();
        int i = R7N8DF4OVS.HISPj7KHQ7;
        C7738DxDJysLV5r dxDJysLV5r = new C7738DxDJysLV5r();
        while (dxDJysLV5r.OooOoOO() < 16) {
            try {
                C9591OooOO0o.OoooO0O(dxDJysLV5r, eyd3OXAZgV.HISPj7KHQ7(), 0, eyd3OXAZgV.HISPj7KHQ7().length(), oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7);
            } catch (Throwable th) {
                dxDJysLV5r.close();
                throw th;
            }
        }
        C7737BsUTWEAMAI o000000 = dxDJysLV5r.o000000();
        C8255OooO0o0.OooOOO0(o000000, "<this>");
        byte[] bArr = new byte[16];
        C8258OooOO0.OooOoo0(o000000, bArr, 0, 16);
        sb.append(oOOO0O0O.oO0O0o0O.eyd3OXAZgV.Wja3o2vx62(bArr));
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        this.nonce = sb2;
        C7702OooO0oo oooO0oo = new C7702OooO0oo();
        oooO0oo.DxDJysLV5r(OooOO0.OooOOoo(), "websocket");
        oooO0oo.DxDJysLV5r(OooOO0.BsUTWEAMAI(), "Upgrade");
        oooO0oo.DxDJysLV5r(OooOO0.OooOOO(), sb2);
        oooO0oo.DxDJysLV5r(OooOO0.OooOOOO(), "13");
        this.headers = oooO0oo.OooO0o0();
    }

    public final C7701OooO0oO eyd3OXAZgV() {
        return this.headers;
    }

    public final String toString() {
        return "WebSocketContent";
    }
}
